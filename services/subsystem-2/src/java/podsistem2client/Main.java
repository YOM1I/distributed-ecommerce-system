package podsistem2client;

import entities.*;

import javax.annotation.Resource;
import javax.jms.*;
import javax.json.*;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import java.io.StringReader;
import java.util.List;

public class Main {

    @Resource(lookup = "jms/__defaultConnectionFactory")
    private static ConnectionFactory connectionFactory;

    @Resource(lookup = "Podsistem2Server")
    private static Queue podsistemQueue;

    @Resource(lookup = "ServerPodsistem2")
    private static Queue replyQueue;

    private EntityManagerFactory emf;
    private EntityManager em;

    public void start() {

        emf = Persistence.createEntityManagerFactory("Podsistem2ClientPU");
        em = emf.createEntityManager();

        try {

            Connection connection = connectionFactory.createConnection();
            connection.start();

            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            MessageConsumer consumer = session.createConsumer(podsistemQueue);
            MessageProducer producer = session.createProducer(null);

            System.out.println("Podsistem2 sluša JMS poruke...");

            while (true) {

                Message msg = consumer.receive();

                if (!(msg instanceof TextMessage)) {
                    continue;
                }

                String rezultat = "Greška u obradi zahteva";

                try {

                    String raw = ((TextMessage) msg).getText();
                    JsonObject jsonObj = Json.createReader(new StringReader(raw)).readObject();

                    int idZahtjeva = jsonObj.getInt("idZahtjeva");
                    JsonArray listaStringova = jsonObj.getJsonArray("listaStringova");
                    JsonArray listaIntova = jsonObj.getJsonArray("listaIntova");

                    switch (idZahtjeva) {

                        // ================= KATEGORIJA =================

                        case 6: {
                            try {

                                em.getTransaction().begin();

                                Kategorija kategorija = new Kategorija();
                                kategorija.setNaziv(listaStringova.getString(0));

                                int parentId = listaIntova.getInt(0);

                                if (parentId != 0) {

                                    Kategorija parent = em.find(Kategorija.class, parentId);

                                    if (parent == null) {
                                        em.getTransaction().rollback();
                                        rezultat = "Nema roditeljske kategorije";
                                        break;
                                    }

                                    kategorija.setIdKatPar(parent);
                                }

                                em.persist(kategorija);
                                em.getTransaction().commit();

                                rezultat = "Dodata je kategorija " + kategorija.getNaziv();

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška pri kreiranju kategorije";
                            }

                            break;
                        }

                        // ================= ARTIKAL =================

                        case 7: {
                            try {

                                em.getTransaction().begin();

                                Artikal artikal = new Artikal();
                                artikal.setNaziv(listaStringova.getString(0));
                                artikal.setOpis(listaStringova.getString(1));
                                artikal.setCijena(listaIntova.getInt(0));
                                artikal.setPopust(listaIntova.getInt(1));

                                Kategorija kat = em.find(Kategorija.class, listaIntova.getInt(2));
                                Korisnik kor = em.find(Korisnik.class, listaIntova.getInt(3));

                                if (kat == null || kor == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji kategorija ili korisnik";
                                    break;
                                }

                                artikal.setIdKatFK(kat);
                                artikal.setIdKorFK(kor);

                                em.persist(artikal);
                                em.getTransaction().commit();

                                rezultat = "Dodat je artikal " + artikal.getNaziv();

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška pri dodavanju artikla";
                            }

                            break;
                        }

                        case 8: {
                            try {

                                em.getTransaction().begin();

                                Artikal artikal = em.find(Artikal.class, listaIntova.getInt(0));

                                if (artikal == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji artikal";
                                    break;
                                }

                                artikal.setCijena(listaIntova.getInt(1));

                                em.getTransaction().commit();
                                rezultat = "Promenjena cena artikla";

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška pri promeni cene";
                            }

                            break;
                        }

                        case 9: {
                            try {

                                em.getTransaction().begin();

                                Artikal artikal = em.find(Artikal.class, listaIntova.getInt(0));

                                if (artikal == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji artikal";
                                    break;
                                }

                                artikal.setPopust(listaIntova.getInt(1));

                                em.getTransaction().commit();
                                rezultat = "Postavljen popust";

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška pri postavljanju popusta";
                            }

                            break;
                        }

                        // ================= KORPA =================

                        case 10: {
                            try {

                                em.getTransaction().begin();

                                int idKor = listaIntova.getInt(0);
                                int idArt = listaIntova.getInt(1);
                                int kolicina = listaIntova.getInt(2);

                                Korisnik korisnik = em.find(Korisnik.class, idKor);
                                Artikal artikal = em.find(Artikal.class, idArt);

                                if (korisnik == null || artikal == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji korisnik ili artikal";
                                    break;
                                }

                                InternetKorpa korpa = em.createQuery(
                                        "SELECT k FROM InternetKorpa k WHERE k.idKorFK = :kor",
                                        InternetKorpa.class)
                                        .setParameter("kor", korisnik)
                                        .getResultStream()
                                        .findFirst()
                                        .orElse(null);

                                if (korpa == null) {
                                    korpa = new InternetKorpa();
                                    korpa.setIdKorFK(korisnik);
                                    korpa.setCijena(0.0);
                                    em.persist(korpa);
                                }

                                KorpaStavka stavka = em.createQuery(
                                        "SELECT s FROM KorpaStavka s WHERE s.idIntKorFK = :korpa AND s.idAFK = :art",
                                        KorpaStavka.class)
                                        .setParameter("korpa", korpa)
                                        .setParameter("art", artikal)
                                        .getResultStream()
                                        .findFirst()
                                        .orElse(null);

                                if (stavka == null) {
                                    stavka = new KorpaStavka();
                                    stavka.setIdIntKorFK(korpa);
                                    stavka.setIdAFK(artikal);
                                    stavka.setKolicina(kolicina);
                                    em.persist(stavka);
                                } else {
                                    stavka.setKolicina(stavka.getKolicina() + kolicina);
                                }

                                korpa.setCijena(korpa.getCijena() + artikal.getCijena() * kolicina);

                                em.getTransaction().commit();
                                rezultat = "Artikal dodat u korpu";

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška pri dodavanju u korpu";
                            }

                            break;
                        }

                        case 11: {
                            try {

                                em.getTransaction().begin();

                                int idKor = listaIntova.getInt(0);
                                int idArt = listaIntova.getInt(1);
                                int kolicina = listaIntova.getInt(2);

                                Korisnik korisnik = em.find(Korisnik.class, idKor);
                                Artikal artikal = em.find(Artikal.class, idArt);

                                if (korisnik == null || artikal == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji korisnik ili artikal";
                                    break;
                                }

                                InternetKorpa korpa = em.createQuery(
                                        "SELECT k FROM InternetKorpa k WHERE k.idKorFK = :kor",
                                        InternetKorpa.class)
                                        .setParameter("kor", korisnik)
                                        .getResultStream()
                                        .findFirst()
                                        .orElse(null);

                                if (korpa == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Korisnik nema korpu";
                                    break;
                                }

                                KorpaStavka stavka = em.createQuery(
                                        "SELECT s FROM KorpaStavka s WHERE s.idIntKorFK = :korpa AND s.idAFK = :art",
                                        KorpaStavka.class)
                                        .setParameter("korpa", korpa)
                                        .setParameter("art", artikal)
                                        .getResultStream()
                                        .findFirst()
                                        .orElse(null);

                                if (stavka == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Artikal nije u korpi";
                                    break;
                                }

                                if (stavka.getKolicina() <= kolicina) {
                                    em.remove(stavka);
                                } else {
                                    stavka.setKolicina(stavka.getKolicina() - kolicina);
                                }

                                korpa.setCijena(korpa.getCijena() - artikal.getCijena() * kolicina);

                                em.getTransaction().commit();
                                rezultat = "Artikal obrisan iz korpe";

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška pri uklanjanju iz korpe";
                            }

                            break;
                        }

                        // ================= LISTA ŽELJA =================

                        case 12: {
                            try {

                                em.getTransaction().begin();

                                int idKor = listaIntova.getInt(0);
                                int idArt = listaIntova.getInt(1);

                                Korisnik korisnik = em.find(Korisnik.class, idKor);
                                Artikal artikal = em.find(Artikal.class, idArt);

                                if (korisnik == null || artikal == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji korisnik ili artikal";
                                    break;
                                }

                                ListaZelja listaZelja = em.createQuery(
                                        "SELECT l FROM ListaZelja l WHERE l.idKorFK = :kor",
                                        ListaZelja.class)
                                        .setParameter("kor", korisnik)
                                        .getResultStream()
                                        .findFirst()
                                        .orElse(null);

                                if (listaZelja == null) {
                                    listaZelja = new ListaZelja();
                                    listaZelja.setIdKorFK(korisnik);
                                    listaZelja.setDatumKreiranja(new java.util.Date());
                                    em.persist(listaZelja);
                                }

                                ListaZeljaStavka postojecaStavka = em.createQuery(
                                        "SELECT s FROM ListaZeljaStavka s WHERE s.idLZFK = :lz AND s.idAFK = :art",
                                        ListaZeljaStavka.class)
                                        .setParameter("lz", listaZelja)
                                        .setParameter("art", artikal)
                                        .getResultStream()
                                        .findFirst()
                                        .orElse(null);

                                if (postojecaStavka != null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Artikal je već u listi želja";
                                    break;
                                }

                                ListaZeljaStavka novaStavka = new ListaZeljaStavka();
                                novaStavka.setIdLZFK(listaZelja);
                                novaStavka.setIdAFK(artikal);
                                novaStavka.setVrijemeKreiranja(new java.util.Date());

                                em.persist(novaStavka);
                                em.getTransaction().commit();

                                rezultat = "Artikal dodat u listu želja";

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška pri dodavanju u listu želja";
                            }

                            break;
                        }

                        case 13: {
                            try {

                                em.getTransaction().begin();

                                int idKor = listaIntova.getInt(0);
                                int idArt = listaIntova.getInt(1);

                                Korisnik korisnik = em.find(Korisnik.class, idKor);
                                Artikal artikal = em.find(Artikal.class, idArt);

                                if (korisnik == null || artikal == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji korisnik ili artikal";
                                    break;
                                }

                                ListaZelja listaZelja = em.createQuery(
                                        "SELECT l FROM ListaZelja l WHERE l.idKorFK = :kor",
                                        ListaZelja.class)
                                        .setParameter("kor", korisnik)
                                        .getResultStream()
                                        .findFirst()
                                        .orElse(null);

                                if (listaZelja == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Lista želja ne postoji";
                                    break;
                                }

                                ListaZeljaStavka stavka = em.createQuery(
                                        "SELECT s FROM ListaZeljaStavka s WHERE s.idLZFK = :lz AND s.idAFK = :art",
                                        ListaZeljaStavka.class)
                                        .setParameter("lz", listaZelja)
                                        .setParameter("art", artikal)
                                        .getResultStream()
                                        .findFirst()
                                        .orElse(null);

                                if (stavka == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Artikal nije u listi želja";
                                    break;
                                }

                                em.remove(stavka);
                                em.getTransaction().commit();

                                rezultat = "Artikal uklonjen iz liste želja";

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška pri uklanjanju iz liste želja";
                            }

                            break;
                        }

                        // ================= PREGLEDI =================

                        case 17: {
                            List<Kategorija> listaKategorija = em.createQuery(
                                    "SELECT k FROM Kategorija k",
                                    Kategorija.class)
                                    .getResultList();

                            if (listaKategorija.isEmpty()) {
                                rezultat = "Nema kategorija";
                                break;
                            }

                            StringBuilder sb17 = new StringBuilder();

                            for (int i = 0; i < listaKategorija.size(); i++) {
                                Kategorija k = listaKategorija.get(i);
                                sb17.append(k.getIdKat())
                                        .append(" - ")
                                        .append(k.getNaziv())
                                        .append("\n");
                            }

                            rezultat = sb17.toString();
                            break;
                        }

                        case 18: {
                            int idKor18 = listaIntova.getInt(0);

                            List<Artikal> listaArtikala = em.createQuery(
                                    "SELECT a FROM Artikal a WHERE a.idKorFK.idKor = :id",
                                    Artikal.class)
                                    .setParameter("id", idKor18)
                                    .getResultList();

                            if (listaArtikala.isEmpty()) {
                                rezultat = "Korisnik nema artikala";
                                break;
                            }

                            StringBuilder sb18 = new StringBuilder();

                            for (int i = 0; i < listaArtikala.size(); i++) {
                                Artikal a = listaArtikala.get(i);
                                sb18.append(a.getIdA())
                                        .append(" - ")
                                        .append(a.getNaziv())
                                        .append("\n");
                            }

                            rezultat = sb18.toString();
                            break;
                        }

                        case 19: {
                            int idKor19 = listaIntova.getInt(0);

                            InternetKorpa korpa = em.createQuery(
                                    "SELECT k FROM InternetKorpa k WHERE k.idKorFK.idKor = :id",
                                    InternetKorpa.class)
                                    .setParameter("id", idKor19)
                                    .getResultStream()
                                    .findFirst()
                                    .orElse(null);

                            if (korpa == null) {
                                rezultat = "Korisnik nema korpu";
                                break;
                            }

                            List<KorpaStavka> listaStavki = em.createQuery(
                                    "SELECT s FROM KorpaStavka s WHERE s.idIntKorFK.idIntKor = :id",
                                    KorpaStavka.class)
                                    .setParameter("id", korpa.getIdIntKor())
                                    .getResultList();

                            if (listaStavki.isEmpty()) {
                                rezultat = "Korpa je prazna";
                                break;
                            }

                            StringBuilder sb19 = new StringBuilder();

                            for (int i = 0; i < listaStavki.size(); i++) {

                                KorpaStavka stavka = listaStavki.get(i);
                                Artikal artikal = stavka.getIdAFK();

                                sb19.append("Artikal: ")
                                        .append(artikal.getNaziv())
                                        .append(" | Kolicina: ")
                                        .append(stavka.getKolicina())
                                        .append(" | Cena: ")
                                        .append(artikal.getCijena())
                                        .append("\n");
                            }

                            sb19.append("Ukupna cena: ")
                                    .append(korpa.getCijena());

                            rezultat = sb19.toString();
                            break;
                        }

                        case 20: {
                            int idKor = listaIntova.getInt(0);

                            ListaZelja listaZelja = em.createQuery(
                                    "SELECT l FROM ListaZelja l WHERE l.idKorFK.idKor = :id",
                                    ListaZelja.class)
                                    .setParameter("id", idKor)
                                    .getResultStream()
                                    .findFirst()
                                    .orElse(null);

                            if (listaZelja == null) {
                                rezultat = "Lista želja je prazna";
                                break;
                            }

                            List<ListaZeljaStavka> listaStavki = em.createQuery(
                                    "SELECT s FROM ListaZeljaStavka s WHERE s.idLZFK.idLZ = :id",
                                    ListaZeljaStavka.class)
                                    .setParameter("id", listaZelja.getIdLZ())
                                    .getResultList();

                            if (listaStavki.isEmpty()) {
                                rezultat = "Lista želja je prazna";
                                break;
                            }

                            StringBuilder sb20 = new StringBuilder();

                            for (int i = 0; i < listaStavki.size(); i++) {
                                ListaZeljaStavka stavka = listaStavki.get(i);
                                sb20.append(stavka.getIdAFK().getNaziv())
                                        .append(" - dodato: ")
                                        .append(stavka.getVrijemeKreiranja())
                                        .append("\n");
                            }

                            rezultat = sb20.toString();
                            break;
                        }

                        default:
                            rezultat = "Nepoznat zahtev za Podsistem2";
                    }

                } catch (Exception e) {

                    e.printStackTrace();
                    rezultat = "Greška u podsistemu";
                }

                try {

                    TextMessage odgovor = session.createTextMessage(rezultat);
                    Destination dest = msg.getJMSReplyTo();

                    if (dest != null) {
                        producer.send(dest, odgovor);
                    } else {
                        producer.send(replyQueue, odgovor);
                    }

                } catch (Exception ex) {

                    ex.printStackTrace();
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Main().start();
    }
}
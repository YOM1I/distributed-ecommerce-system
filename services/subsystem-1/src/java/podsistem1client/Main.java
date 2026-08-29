package podsistem1client;

import entities.Grad;
import entities.Korisnik;
import entities.Uloga;

import javax.annotation.Resource;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.MessageProducer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;

import javax.json.Json;
import javax.json.JsonArray;
import javax.json.JsonObject;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import java.io.StringReader;
import java.util.List;

public class Main {

    @Resource(lookup = "jms/__defaultConnectionFactory")
    private static ConnectionFactory connectionFactory;

    @Resource(lookup = "Podsistem1Server")
    private static Queue podsistemQueue;

    @Resource(lookup = "ServerPodsistem1")
    private static Queue replyQueue;

    private EntityManagerFactory emf;
    private EntityManager em;

    public void start() {

        emf = Persistence.createEntityManagerFactory("Podsistem1ClientPU");
        em = emf.createEntityManager();

        try {

            Connection connection = connectionFactory.createConnection();
            connection.start();

            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            MessageConsumer consumer = session.createConsumer(podsistemQueue);
            MessageProducer producer = session.createProducer(null);

            System.out.println("Podsistem1 sluša JMS poruke...");

            while (true) {

                Message msg = consumer.receive();

                if (!(msg instanceof TextMessage))
                    continue;

                String rezultat = "Greška u obradi zahteva";

                try {

                    String raw = ((TextMessage) msg).getText();

                    JsonObject jsonObj =
                            Json.createReader(new StringReader(raw)).readObject();

                    int idZahtjeva = jsonObj.getInt("idZahtjeva");
                    JsonArray listaStringova = jsonObj.getJsonArray("listaStringova");
                    JsonArray listaIntova = jsonObj.getJsonArray("listaIntova");

                    switch (idZahtjeva) {

                        case 0: {

                            List<Korisnik> korisnici = em.createQuery(
                                    "SELECT k FROM Korisnik k " +
                                    "WHERE k.korisnickoIme = :ime AND k.sifra = :sifra",
                                    Korisnik.class)
                                    .setParameter("ime", listaStringova.getString(0))
                                    .setParameter("sifra", listaStringova.getString(1))
                                    .getResultList();

                            if (korisnici.isEmpty()) {
                                rezultat = "false";
                                break;
                            }

                            Korisnik korisnik = korisnici.get(0);

                            StringBuilder sb = new StringBuilder();

                            sb.append("true")
                              .append("//")
                              .append(korisnik.getIdKor())
                              .append("//");

                            List<Uloga> uloge = korisnik.getUlogaList();

                            for (int i = 0; i < uloge.size(); i++) {

                                Uloga uloga = uloge.get(i);

                                sb.append(uloga.getNaziv())
                                  .append("//");
                            }

                            rezultat = sb.toString();
                            break;
                        }

                        case 1: {

                            List<Korisnik> korisnici = em.createQuery(
                                    "SELECT k FROM Korisnik k WHERE k.korisnickoIme = :ime",
                                    Korisnik.class)
                                    .setParameter("ime", listaStringova.getString(0))
                                    .getResultList();

                            if (korisnici.isEmpty())
                                rezultat = "Nema usera sa trazenim kred";
                            else
                                rezultat = korisnici.get(0).getIme() + " " +
                                           korisnici.get(0).getPrezime();

                            break;
                        }

                        case 2: {

                            try {

                                em.getTransaction().begin();

                                Grad noviGrad = new Grad();
                                noviGrad.setNaziv(listaStringova.getString(0));

                                em.persist(noviGrad);

                                em.getTransaction().commit();
                                rezultat = "Kreiran grad: " + noviGrad.getNaziv();

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive())
                                    em.getTransaction().rollback();

                                ex.printStackTrace();
                                rezultat = "Greška pri kreiranju grada";
                            }

                            break;
                        }

                        case 3: {

                            try {

                                em.getTransaction().begin();

                                Korisnik noviKorisnik = new Korisnik();

                                noviKorisnik.setKorisnickoIme(listaStringova.getString(0));
                                noviKorisnik.setSifra(listaStringova.getString(1));
                                noviKorisnik.setIme(listaStringova.getString(2));
                                noviKorisnik.setPrezime(listaStringova.getString(3));
                                noviKorisnik.setAdresa(listaStringova.getString(4));
                                noviKorisnik.setStanjeNovca((double) listaIntova.getInt(0));

                                int idG = listaIntova.getInt(1);

                                Grad grad = em.find(Grad.class, idG);

                                if (grad == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji trazeni grad";
                                    break;
                                }

                                noviKorisnik.setIdGFK(grad);

                                em.persist(noviKorisnik);

                                em.getTransaction().commit();
                                rezultat = "Kreiran korisnik: " +
                                           noviKorisnik.getKorisnickoIme();

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive())
                                    em.getTransaction().rollback();

                                ex.printStackTrace();
                                rezultat = "Greška pri kreiranju korisnika";
                            }

                            break;
                        }

                        case 4: {

                            try {

                                em.getTransaction().begin();

                                int idKor = listaIntova.getInt(0);

                                Korisnik korisnik = em.find(Korisnik.class, idKor);

                                if (korisnik == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Korisnik nije pronađen.";
                                    break;
                                }

                                int uplata = listaIntova.getInt(1);

                                double novoStanje = korisnik.getStanjeNovca() + (double) uplata;

                                korisnik.setStanjeNovca(novoStanje);

                                em.getTransaction().commit();
                                rezultat = "Promenjeno stanje novca korisnika: " +
                                           korisnik.getIdKor();

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive())
                                    em.getTransaction().rollback();

                                ex.printStackTrace();
                                rezultat = "Greška pri promeni stanja";
                            }

                            break;
                        }

                        case 5: {

                            try {

                                em.getTransaction().begin();

                                int idKor = listaIntova.getInt(0);
                                int idG = listaIntova.getInt(1);

                                Korisnik korisnik = em.find(Korisnik.class, idKor);
                                Grad grad = em.find(Grad.class, idG);

                                if (korisnik == null || grad == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Korisnik ili grad nisu pronađeni.";
                                    break;
                                }

                                korisnik.setAdresa(listaStringova.getString(0));
                                korisnik.setIdGFK(grad);

                                em.getTransaction().commit();
                                rezultat = "Promenjeni podaci korisnika: " +
                                           korisnik.getIdKor();

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive())
                                    em.getTransaction().rollback();

                                ex.printStackTrace();
                                rezultat = "Greška pri promeni podataka";
                            }

                            break;
                        }

                        case 15: {

                            List<Grad> gradovi = em.createQuery(
                                    "SELECT g FROM Grad g",
                                    Grad.class)
                                    .getResultList();

                            if (gradovi.isEmpty()) {
                                rezultat = "Nema grada";
                                break;
                            }

                            StringBuilder sb = new StringBuilder();

                            for (int i = 0; i < gradovi.size(); i++) {

                                Grad g = gradovi.get(i);

                                sb.append(g.getIdG())
                                  .append(" ")
                                  .append(g.getNaziv())
                                  .append(" | ");
                            }

                            rezultat = sb.toString();
                            break;
                        }

                        case 16: {

                            List<Korisnik> korisnici = em.createQuery(
                                    "SELECT k FROM Korisnik k",
                                    Korisnik.class)
                                    .getResultList();

                            if (korisnici.isEmpty()) {
                                rezultat = "Nema korisnika";
                                break;
                            }

                            StringBuilder sb = new StringBuilder();

                            for (int i = 0; i < korisnici.size(); i++) {

                                Korisnik k = korisnici.get(i);

                                sb.append(k.getKorisnickoIme())
                                  .append(" | ");
                            }

                            rezultat = sb.toString();
                            break;
                        }

                        default:
                            rezultat = "Nepoznat zahtev za Podsistem1";
                    }

                } catch (Exception e) {

                    e.printStackTrace();
                    rezultat = "Greška u podsistemu";
                }

                try {

                    TextMessage odgovor = session.createTextMessage(rezultat);

                    Destination dest = msg.getJMSReplyTo();

                    if (dest != null)
                        producer.send(dest, odgovor);
                    else
                        producer.send(replyQueue, odgovor);

                } catch (Exception ignored) {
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
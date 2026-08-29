/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package podsistem3client;

import entities.InternetKorpa;
import entities.Korisnik;
import entities.KorpaStavka;
import entities.Narudzbina;
import entities.NarudzbinaStavka;
import entities.Transakcija;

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
import javax.json.JsonReader;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import java.io.StringReader;
import java.util.List;

public class Main {

    @Resource(lookup = "jms/__defaultConnectionFactory")
    private static ConnectionFactory connectionFactory;

    @Resource(lookup = "Podsistem3Server")
    private static Queue podsistemQueue;

    @Resource(lookup = "ServerPodsistem3")
    private static Queue replyQueue;

    private EntityManagerFactory emf;
    private EntityManager em;

    public void start() {

        emf = Persistence.createEntityManagerFactory("Podsistem3ClientPU");
        em = emf.createEntityManager();

        try {

            Connection connection = connectionFactory.createConnection();
            connection.start();

            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            MessageConsumer consumer = session.createConsumer(podsistemQueue);
            MessageProducer producer = session.createProducer(null);

            System.out.println("Podsistem3 sluša JMS poruke...");

            while (true) {

                Message msg = consumer.receive();

                if (!(msg instanceof TextMessage)) {
                    continue;
                }

                String rezultat = "Greška u obradi zahteva";

                try {

                    String rawData = ((TextMessage) msg).getText();
                    JsonReader reader = Json.createReader(new StringReader(rawData));
                    JsonObject jsonObj = reader.readObject();

                    int idZahtjeva = jsonObj.getInt("idZahtjeva");
                    JsonArray listaStringova = jsonObj.getJsonArray("listaStringova");
                    JsonArray listaIntova = jsonObj.getJsonArray("listaIntova");

                    switch (idZahtjeva) {

                        // ================= PLACANJE =================

                        case 14: {

                            try {

                                em.getTransaction().begin();

                                int idKor14 = listaIntova.getInt(0);

                                Korisnik korisnik14 = em.find(Korisnik.class, idKor14);

                                if (korisnik14 == null) {
                                    em.getTransaction().rollback();
                                    rezultat = "Ne postoji korisnik";
                                    break;
                                }

                                List<InternetKorpa> listaKorpi = em.createQuery(
                                        "SELECT k FROM InternetKorpa k WHERE k.idKorFK.idKor = :id",
                                        InternetKorpa.class)
                                        .setParameter("id", idKor14)
                                        .getResultList();

                                if (listaKorpi.isEmpty()) {
                                    em.getTransaction().rollback();
                                    rezultat = "Korisnik nema korpu";
                                    break;
                                }

                                InternetKorpa korpa14 = listaKorpi.get(0);

                                if (korpa14.getCijena() == 0) {
                                    em.getTransaction().rollback();
                                    rezultat = "Korpa je prazna";
                                    break;
                                }

                                List<KorpaStavka> stavke = em.createQuery(
                                        "SELECT s FROM KorpaStavka s WHERE s.idIntKorFK.idIntKor = :idKorpa",
                                        KorpaStavka.class)
                                        .setParameter("idKorpa", korpa14.getIdIntKor())
                                        .getResultList();

                                if (stavke.isEmpty()) {
                                    em.getTransaction().rollback();
                                    rezultat = "Korpa nema stavke";
                                    break;
                                }

                                Narudzbina nar = new Narudzbina();
                                nar.setCijena(korpa14.getCijena());
                                nar.setVrijeme(new java.util.Date());
                                nar.setAdresa(korisnik14.getAdresa());
                                nar.setIdGFK(korisnik14.getIdGFK());
                                nar.setIdKorFK(korisnik14);

                                em.persist(nar);
                                em.flush();

                                for (int i = 0; i < stavke.size(); i++) {

                                    KorpaStavka ks = stavke.get(i);

                                    NarudzbinaStavka ns = new NarudzbinaStavka();
                                    ns.setIdNFK(nar);
                                    ns.setIdAFK(ks.getIdAFK());
                                    ns.setKolicina(ks.getKolicina());

                                    em.persist(ns);
                                }

                                Transakcija t = new Transakcija();
                                t.setIdNFK(nar);
                                t.setSuma(nar.getCijena());
                                t.setVrijemePlacanja(new java.util.Date());

                                em.persist(t);

                                for (int i = 0; i < stavke.size(); i++) {
                                    em.remove(stavke.get(i));
                                }

                                korpa14.setCijena(0);

                                em.getTransaction().commit();
                                rezultat = "Plaćanje uspešno izvršeno";

                            } catch (Exception ex) {

                                if (em.getTransaction().isActive()) {
                                    em.getTransaction().rollback();
                                }

                                ex.printStackTrace();
                                rezultat = "Greška u plaćanju: " + ex.getMessage();
                            }

                            break;
                        }

                        // ================= PREGLEDI =================

                        case 21: {

                            try {

                                int idKor21 = listaIntova.getInt(0);

                                Korisnik korisnik21 = em.find(Korisnik.class, idKor21);

                                if (korisnik21 == null) {
                                    rezultat = "Ne postoji korisnik";
                                    break;
                                }

                                List<Narudzbina> list21 = em.createQuery(
                                        "SELECT n FROM Narudzbina n WHERE n.idKorFK = :kor",
                                        Narudzbina.class)
                                        .setParameter("kor", korisnik21)
                                        .getResultList();

                                if (list21.isEmpty()) {
                                    rezultat = "Nema narudzbina";
                                    break;
                                }

                                StringBuilder sb21 = new StringBuilder();

                                for (int i = 0; i < list21.size(); i++) {

                                    Narudzbina n = list21.get(i);

                                    sb21.append(n.getIdN())
                                            .append(" ")
                                            .append(n.getCijena())
                                            .append(" | ");
                                }

                                rezultat = sb21.toString();

                            } catch (Exception ex) {

                                ex.printStackTrace();
                                rezultat = "Greška pri dohvatanju narudžbina";
                            }

                            break;
                        }

                        case 22: {

                            try {

                                List<Narudzbina> list22 = em.createQuery(
                                        "SELECT n FROM Narudzbina n",
                                        Narudzbina.class)
                                        .getResultList();

                                if (list22.isEmpty()) {
                                    rezultat = "Nema narudzbina";
                                    break;
                                }

                                StringBuilder sb22 = new StringBuilder();

                                for (int i = 0; i < list22.size(); i++) {

                                    Narudzbina n = list22.get(i);

                                    sb22.append(n.getIdN())
                                            .append(" ")
                                            .append(n.getCijena())
                                            .append(" | ");
                                }

                                rezultat = sb22.toString();

                            } catch (Exception ex) {

                                ex.printStackTrace();
                                rezultat = "Greška pri dohvatanju narudžbina";
                            }

                            break;
                        }

                        case 23: {

                            try {

                                List<Transakcija> list23 = em.createQuery(
                                        "SELECT t FROM Transakcija t",
                                        Transakcija.class)
                                        .getResultList();

                                if (list23.isEmpty()) {
                                    rezultat = "Nema transakcija";
                                    break;
                                }

                                StringBuilder sb23 = new StringBuilder();

                                for (int i = 0; i < list23.size(); i++) {

                                    Transakcija t = list23.get(i);

                                    sb23.append(t.getIdT())
                                            .append(" ")
                                            .append(t.getSuma())
                                            .append(" | ");
                                }

                                rezultat = sb23.toString();

                            } catch (Exception ex) {

                                ex.printStackTrace();
                                rezultat = "Greška pri dohvatanju transakcija";
                            }

                            break;
                        }

                        default:
                            rezultat = "Nepoznat zahtev za Podsistem3";
                    }

                } catch (Exception e) {

                    e.printStackTrace();
                    rezultat = "Greška u podsistemu";
                }

                try {

                    TextMessage replyMsg = session.createTextMessage(rezultat);
                    Destination dest = msg.getJMSReplyTo();

                    if (dest != null) {
                        producer.send(dest, replyMsg);
                    } else {
                        producer.send(replyQueue, replyMsg);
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
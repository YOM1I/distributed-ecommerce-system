/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.mavenproject32;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public class MyClient {

    static int thisIdK = 0;
    static boolean isAdmin = false;

    private static final String BASE_URL = System.getProperty(
            "ecommerce.api.url",
            "http://localhost:8080/testiramweb/resources/myServer"
    );
    private static final Scanner sc = new Scanner(System.in);

    private static boolean sendRequest(Client client, Zahtjev zahtjev, boolean auth) {

        Response response = null;

        try {

            response = client
                    .target(BASE_URL)
                    .request(MediaType.APPLICATION_JSON)
                    .post(Entity.entity(zahtjev, MediaType.APPLICATION_JSON));

            if (!auth) {

                String autentifikacija = response.readEntity(String.class);

                System.out.println();
                System.out.println(autentifikacija);
                System.out.println();

                if (!autentifikacija.contains("true//")) {

                    System.out.println("Invalid username or password");
                    System.out.println();

                    return false;
                }

                if (autentifikacija.contains("administator"))
                    isAdmin = true;

                String[] parts = autentifikacija.split("//");
                thisIdK = Integer.parseInt(parts[1]);

                return true;
            }

            System.out.println();
            System.out.println("HTTP Status: " + response.getStatus());
            System.out.println("Response Body: " + response.readEntity(String.class));

            String messageHeader = response.getHeaderString("X-Message");

            if (messageHeader != null) {
                System.out.println("Server poruka: " + messageHeader);
            }

            System.out.println();

            return false;

        } catch (Exception e) {

            System.out.println();
            System.out.println("Greska pri slanju zahteva: " + e.getMessage());
            System.out.println();

            return false;

        } finally {

            if (response != null)
                response.close();
        }
    }

    private static void printMenu() {

        System.out.println();
        System.out.println("========== MENI ==========");
        System.out.println(" 1  - Provera korisnika (username)");
        System.out.println(" 2  - Kreiranje grada (admin)");
        System.out.println(" 3  - Kreiranje korisnika (admin)");
        System.out.println(" 4  - Dodavanje novca korisniku (admin)");
        System.out.println(" 5  - Promena adrese i grada (admin)");
        System.out.println(" 6  - Kreiranje kategorije");
        System.out.println(" 7  - Kreiranje artikla");
        System.out.println(" 8  - Menjanje cene artikla");
        System.out.println(" 9  - Postavljanje popusta");
        System.out.println("10  - Dodaj artikal u korpu");
        System.out.println("11  - Obrisi artikal iz korpe");
        System.out.println("12  - Dodaj artikal u listu zelja");
        System.out.println("13  - Obrisi artikal iz liste zelja");
        System.out.println("14  - Placanje (moja korpa)");
        System.out.println("15  - Svi gradovi (admin)");
        System.out.println("16  - Svi korisnici (admin)");
        System.out.println("17  - Sve kategorije");
        System.out.println("18  - Svi moji artikli");
        System.out.println("19  - Moja korpa");
        System.out.println("20  - Moja lista zelja");
        System.out.println("21  - Moje narudzbine");
        System.out.println("22  - Sve narudzbine");
        System.out.println("23  - Sve transakcije");
        System.out.println("==========================");
        System.out.print("Izaberi opciju: ");
    }

    private static int readIntSafe() {

        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            return Integer.MIN_VALUE;
        }
    }

    public static void main(String[] args) {

        Client client = ClientBuilder.newClient();

        boolean auth = false;

        System.out.println("PROGRAM");
        System.out.println();

        while (!auth) {

            System.out.println("username:");
            String loginusername = sc.nextLine();

            System.out.println("password:");
            String loginpassword = sc.nextLine();

            Zahtjev zah = new Zahtjev(0, Arrays.asList(loginusername, loginpassword), new ArrayList<>());
            auth = sendRequest(client, zah, auth);
        }

        System.out.println();
        System.out.println("Ulogovan korisnik: " + thisIdK + (isAdmin ? " (admin)" : ""));
        System.out.println();

        while (true) {

            printMenu();

            int choice = readIntSafe();

            if (choice == Integer.MIN_VALUE) {
                System.out.println("Neispravan unos opcije.");
                continue;
            }

            Zahtjev zahtjev = null;

            try {

                switch (choice) {

                    case 1: {

                        System.out.println("Username: ");
                        String user = sc.nextLine();

                        zahtjev = new Zahtjev(1, Arrays.asList(user), new ArrayList<>());
                        break;
                    }

                    case 2: {

                        if (!isAdmin) {
                            System.out.println("Privilegde restriction");
                            continue;
                        }

                        System.out.println("Naziv: ");
                        String g = sc.nextLine();

                        zahtjev = new Zahtjev(2, Arrays.asList(g), new ArrayList<>());
                        break;
                    }

                    case 3: {

                        if (!isAdmin) {
                            System.out.println("Privilegde restriction");
                            continue;
                        }

                        System.out.println("Username: ");
                        String username = sc.nextLine();

                        System.out.println("Password: ");
                        String password = sc.nextLine();

                        System.out.println("Ime: ");
                        String ime = sc.nextLine();

                        System.out.println("Prezime: ");
                        String prezime = sc.nextLine();

                        System.out.println("Adresa: ");
                        String adresa = sc.nextLine();

                        System.out.println("IdGrad: ");
                        int grad = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("StanjeNovca: ");
                        int stanjeNovca = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(
                                3,
                                Arrays.asList(username, password, ime, prezime, adresa),
                                Arrays.asList(stanjeNovca, grad)
                        );

                        break;
                    }

                    case 4: {

                        if (!isAdmin) {
                            System.out.println("Privilegde restriction");
                            continue;
                        }

                        System.out.println("ID korisnika: ");
                        int idK4 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("Kolicina Novca: ");
                        int kolicinaNovca = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(4, new ArrayList<>(), Arrays.asList(idK4, kolicinaNovca));
                        break;
                    }

                    case 5: {

                        if (!isAdmin) {
                            System.out.println("Privilegde restriction");
                            continue;
                        }

                        System.out.println("ID korisnika: ");
                        int idK5 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("Adresa: ");
                        String novaAdresa = sc.nextLine();

                        System.out.println("Grad: ");
                        int noviGrad = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(5, Arrays.asList(novaAdresa), Arrays.asList(idK5, noviGrad));
                        break;
                    }

                    case 6: {

                        System.out.println("Naziv: ");
                        String nazivKategorije = sc.nextLine();

                        System.out.println("idKatPar: ");
                        int idKatPar = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(6, Arrays.asList(nazivKategorije), Arrays.asList(idKatPar));
                        break;
                    }

                    case 7: {

                        System.out.println("Naziv: ");
                        String nazivArtikla = sc.nextLine();

                        System.out.println("Opis: ");
                        String opisArtikla = sc.nextLine();

                        System.out.println("Cijena: ");
                        int cijenaArtikla = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("Popust: ");
                        int popustArtikla = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("idKat: ");
                        int idKatArtikal = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("idKor: ");
                        int idKorArtikla = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(
                                7,
                                Arrays.asList(nazivArtikla, opisArtikla),
                                Arrays.asList(cijenaArtikla, popustArtikla, idKatArtikal, idKorArtikla)
                        );

                        break;
                    }

                    case 8: {

                        System.out.println("ID artikla: ");
                        int idArt8 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("Nova cena: ");
                        int novaCena = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(8, new ArrayList<>(), Arrays.asList(idArt8, novaCena));
                        break;
                    }

                    case 9: {

                        System.out.println("ID artikla: ");
                        int idArt9 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("Novi popust: ");
                        int noviPopust = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(9, new ArrayList<>(), Arrays.asList(idArt9, noviPopust));
                        break;
                    }

                    case 10: {

                        System.out.println("ID korisnika: ");
                        int idKor10 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("ID artikla: ");
                        int idArt10 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("Kolicina: ");
                        int kol10 = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(10, new ArrayList<>(), Arrays.asList(idKor10, idArt10, kol10));
                        break;
                    }

                    case 11: {

                        System.out.println("ID korisnika: ");
                        int idKor11 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("ID artikla: ");
                        int idArt11 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("Kolicina: ");
                        int kol11 = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(11, new ArrayList<>(), Arrays.asList(idKor11, idArt11, kol11));
                        break;
                    }

                    case 12: {

                        System.out.println("ID korisnika: ");
                        int idKor12 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("ID artikla: ");
                        int idArt12 = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(12, new ArrayList<>(), Arrays.asList(idKor12, idArt12));
                        break;
                    }

                    case 13: {

                        System.out.println("ID korisnika: ");
                        int idKor13 = Integer.parseInt(sc.nextLine().trim());

                        System.out.println("ID artikla: ");
                        int idArt13 = Integer.parseInt(sc.nextLine().trim());

                        zahtjev = new Zahtjev(13, new ArrayList<>(), Arrays.asList(idKor13, idArt13));
                        break;
                    }

                    case 14: {

                        zahtjev = new Zahtjev(14, new ArrayList<>(), Arrays.asList(thisIdK));
                        break;
                    }

                    case 15: {

                        if (!isAdmin) {
                            System.out.println("Privilegde restriction");
                            continue;
                        }

                        zahtjev = new Zahtjev(15, new ArrayList<>(), new ArrayList<>());
                        break;
                    }

                    case 16: {

                        if (!isAdmin) {
                            System.out.println("Privilegde restriction");
                            continue;
                        }

                        zahtjev = new Zahtjev(16, new ArrayList<>(), new ArrayList<>());
                        break;
                    }

                    case 17: {
                        zahtjev = new Zahtjev(17, new ArrayList<>(), new ArrayList<>());
                        break;
                    }

                    case 18: {
                        zahtjev = new Zahtjev(18, new ArrayList<>(), Arrays.asList(thisIdK));
                        break;
                    }

                    case 19: {
                        zahtjev = new Zahtjev(19, new ArrayList<>(), Arrays.asList(thisIdK));
                        break;
                    }

                    case 20: {
                        zahtjev = new Zahtjev(20, new ArrayList<>(), Arrays.asList(thisIdK));
                        break;
                    }

                    case 21: {
                        zahtjev = new Zahtjev(21, new ArrayList<>(), Arrays.asList(thisIdK));
                        break;
                    }

                    case 22: {
                        zahtjev = new Zahtjev(22, new ArrayList<>(), new ArrayList<>());
                        break;
                    }

                    case 23: {
                        zahtjev = new Zahtjev(23, new ArrayList<>(), new ArrayList<>());
                        break;
                    }

                    default: {
                        System.out.println("Neispravna opcija.");
                        continue;
                    }
                }

            } catch (Exception e) {

                System.out.println("Neispravan unos podataka.");
                continue;
            }

            if (zahtjev != null)
                sendRequest(client, zahtjev, auth);
            else
                break;
        }

        client.close();
        System.out.println("Klijent zavrsio rad.");
    }
}

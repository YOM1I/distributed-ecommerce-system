package com.mycompany.testiramweb.resources;


import javax.annotation.Resource;
import javax.jms.*;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 *
 * @author 
 */
@Path("myServer")
public class MyServer {
    
    
    @Resource(lookup = "jms/__defaultConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(lookup = "Podsistem1Server")
    private Queue Podsistem1Server;

    @Resource(lookup = "Podsistem2Server")
    private Queue Podsistem2Server;

    @Resource(lookup = "Podsistem3Server")
    private Queue Podsistem3Server;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response receiveZahtjev(Zahtjev zahtjev) {
        if (zahtjev == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Zahtjev je null")
                    .build();
        }
       
        
        
        Queue targetQueue;
        int idZ = zahtjev.getIdZ();

        switch (idZ) {
            case 0: case 1: case 2: case 3: case 4: case 5: case 15: case 16:
                targetQueue = Podsistem1Server;
                break;

            case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 17: case 18: case 19: case 20:
                targetQueue = Podsistem2Server;
                break;

            case 14: case 21: case 22: case 23:
                targetQueue = Podsistem3Server;
                break;

            default:
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Nepoznat idZ: " + idZ)
                        .build();
        }

       try (Connection connection = connectionFactory.createConnection()) {
                connection.start();
                Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

                String rawData = serializeToJSON(zahtjev);

                MessageProducer producer = session.createProducer(targetQueue);
                TextMessage txtMsg = session.createTextMessage(rawData);
                // Each HTTP request receives an isolated temporary reply queue.
                TemporaryQueue tempReply = session.createTemporaryQueue();

                txtMsg.setJMSReplyTo(tempReply);
                producer.send(txtMsg);

                // Wait only for the response correlated with this request.
                MessageConsumer consumer = session.createConsumer(tempReply);
                Message reply = consumer.receive(5000);

                if (reply instanceof TextMessage) {
                    String responseData = ((TextMessage) reply).getText();
                    return Response.ok(responseData)
                            .header("X-Message", "Podaci poslati podsistemu " + targetQueue.getQueueName())
                            .build();
                } else {
                    return Response.status(Response.Status.GATEWAY_TIMEOUT)
                            .entity("Nema odgovora od podsistema")
                            .build();
                }
            }
         catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Greška: " + e.getMessage())
                    .build();
        }
    }
           
    private String serializeToJSON(Zahtjev zahtjev) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"idZahtjeva\":").append(zahtjev.getIdZ()).append(",");

        sb.append("\"listaStringova\":[");
        List<String> strList = zahtjev.getStringLista();
        for (int i = 0; i < strList.size(); i++) {
            sb.append("\"").append(strList.get(i)).append("\"");
            if (i < strList.size() - 1) sb.append(",");
        }
        sb.append("],");

        sb.append("\"listaIntova\":[");
        List<Integer> intList = zahtjev.getIntLista();
        for (int i = 0; i < intList.size(); i++) {
            sb.append(intList.get(i));
            if (i < intList.size() - 1) sb.append(",");
        }
        sb.append("]");

        sb.append("}");
        return sb.toString();
    }
}

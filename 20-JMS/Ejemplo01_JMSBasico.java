/**
 * Ejemplo 1: JMS Básico
 * Enviar y recibir mensajes simples
 */
import javax.jms.*;
import javax.naming.InitialContext;

public class Ejemplo01_JMSBasico {
    
    public static void enviarMensaje() throws Exception {
        InitialContext ctx = new InitialContext();
        ConnectionFactory factory = (ConnectionFactory) ctx.lookup("ConnectionFactory");
        Queue queue = (Queue) ctx.lookup("queue/ejemplo");
        
        Connection connection = factory.createConnection();
        Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
        MessageProducer producer = session.createProducer(queue);
        
        TextMessage message = session.createTextMessage("Hola desde JMS");
        producer.send(message);
        
        System.out.println("Mensaje enviado");
        
        connection.close();
    }
    
    public static void recibirMensaje() throws Exception {
        InitialContext ctx = new InitialContext();
        ConnectionFactory factory = (ConnectionFactory) ctx.lookup("ConnectionFactory");
        Queue queue = (Queue) ctx.lookup("queue/ejemplo");
        
        Connection connection = factory.createConnection();
        connection.start();
        Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
        MessageConsumer consumer = session.createConsumer(queue);
        
        Message message = consumer.receive();
        if (message instanceof TextMessage) {
            TextMessage textMessage = (TextMessage) message;
            System.out.println("Mensaje recibido: " + textMessage.getText());
        }
        
        connection.close();
    }
    
    public static void main(String[] args) throws Exception {
        enviarMensaje();
        recibirMensaje();
    }
}



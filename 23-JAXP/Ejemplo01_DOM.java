/**
 * Ejemplo 1: DOM (Document Object Model)
 * Parsear XML usando DOM
 */
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class Ejemplo01_DOM {
    public static void main(String[] args) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse("archivo.xml");
            
            Element root = doc.getDocumentElement();
            NodeList usuarios = root.getElementsByTagName("usuario");
            
            for (int i = 0; i < usuarios.getLength(); i++) {
                Element usuario = (Element) usuarios.item(i);
                String nombre = usuario.getElementsByTagName("nombre").item(0).getTextContent();
                String email = usuario.getElementsByTagName("email").item(0).getTextContent();
                System.out.println("Nombre: " + nombre + ", Email: " + email);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



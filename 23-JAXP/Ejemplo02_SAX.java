/**
 * Ejemplo 2: SAX (Simple API for XML)
 * Parsear XML usando SAX (event-based)
 */
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class Ejemplo02_SAX {
    public static void main(String[] args) {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser parser = factory.newSAXParser();
            
            DefaultHandler handler = new DefaultHandler() {
                boolean bNombre = false;
                boolean bEmail = false;
                
                @Override
                public void startElement(String uri, String localName, 
                                       String qName, Attributes attributes) {
                    if (qName.equals("nombre")) bNombre = true;
                    if (qName.equals("email")) bEmail = true;
                }
                
                @Override
                public void characters(char[] ch, int start, int length) {
                    if (bNombre) {
                        System.out.println("Nombre: " + new String(ch, start, length));
                        bNombre = false;
                    }
                    if (bEmail) {
                        System.out.println("Email: " + new String(ch, start, length));
                        bEmail = false;
                    }
                }
            };
            
            parser.parse("archivo.xml", handler);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



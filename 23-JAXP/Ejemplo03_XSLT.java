/**
 * Ejemplo 3: XSLT
 * Transformar XML usando XSLT
 */
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.transform.stream.StreamResult;

public class Ejemplo03_XSLT {
    public static void main(String[] args) {
        try {
            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer(
                new StreamSource("transformacion.xsl"));
            
            transformer.transform(
                new StreamSource("entrada.xml"),
                new StreamResult("salida.html"));
            
            System.out.println("Transformación completada");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



package adminsfa;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author CesarR
 */
public class Constancia_Salida {
    String nombre;
    String apellidos;
    String fecha;
    String dni;
    String fechasalida;
    
    Document documento;
    FileOutputStream archivo;
    Paragraph titulo;  
    BaseFont base;

 public Constancia_Salida(String nombre, String apellido, String fecha, String dni, String fechasalida){
        this.nombre = nombre;
        this.apellidos = apellido;
        this.fecha = fecha;
        this.dni= dni;
        this.fechasalida=fechasalida;
        
        try {
            base = BaseFont.createFont(
                    "C:/Windows/Fonts/times.ttf",
                    BaseFont.IDENTITY_H,
                    BaseFont.EMBEDDED
            );

            Font fuente = new Font(base, 20, Font.BOLD);
            titulo = new Paragraph("CONSTANCIA", fuente);

        } catch (Exception e) {
            e.printStackTrace();
        }
 }
 public void crearPlantilla() throws IOException{
        Font fuente1 = new Font(base, 14, Font.NORMAL);
        Font fuente2 = new Font(base, 14, Font.BOLD);
        try {
            File carpeta = new File("Constancia Salida");
            if (!carpeta.exists()) {
                carpeta.mkdirs(); // crea la carpeta si no existe
            }
            archivo = new FileOutputStream(
                    carpeta + "/" + nombre + " " + apellidos + ".pdf"
            );
            documento = new Document();
            PdfWriter.getInstance(documento, archivo);
            documento.open();
            titulo.setAlignment(1);
            
            Image imagen=Image.getInstance("IMG/sanfran1.png");
            imagen.scaleAbsoluteWidth(430);
            imagen.setAlignment(1);
            documento.add(imagen);
            
            documento.add(titulo);
            
            documento.add(Chunk.NEWLINE);
            
            Paragraph texto = new Paragraph("El presidente de la fundación SAN FRANCISCO DE ASIS de Sullana HACE CONSTAR:",fuente1);
            texto.setAlignment(Element.ALIGN_JUSTIFIED);
            texto.setLeading(0,3);
            documento.add(texto);
            
            
            documento.add(Chunk.NEWLINE);
            
            Paragraph texto1 = new Paragraph();
            texto1.setAlignment(Element.ALIGN_JUSTIFIED);
            texto1.setLeading(0,4);

            texto1.add(new Chunk("Que el Sr ", fuente1));
            texto1.add(new Chunk(nombre+" "+apellidos, fuente2));
            texto1.add(new Chunk(", identificado con DNI N°: ",fuente1)); 
            texto1.add(new Chunk(dni,fuente2));
            texto1.add(new Chunk(", ha pertenecido a nuestra fundación por padecer de una enfermedad clínica de alcoholismo, drogadicción y/o mala conducta"
                            + ", desde de la fecha: "+fecha+" hasta el "+fechasalida+", según consta en los archivos de nuestra institución,\n"
                                    + "Se expide la presente constancia para los fines convenientes del interesado.",fuente1));
                    
            texto1.setAlignment(Element.ALIGN_JUSTIFIED);
            texto1.setLeading(0,3);
            documento.add(texto1);            
            
            documento.add(Chunk.NEWLINE);
        
            Paragraph texto2 = new Paragraph("Sullana: "+fechasalida,fuente1);
            texto2.setAlignment(Element.ALIGN_RIGHT);
            documento.add(texto2);
            //documento.add(new Paragraph("Fecha: "+fecha, fuente1));
            documento.add(Chunk.NEWLINE);
            documento.add(Chunk.NEWLINE);
            documento.add(Chunk.NEWLINE);
            documento.add(Chunk.NEWLINE);
            documento.add(Chunk.NEWLINE);
            documento.add(Chunk.NEWLINE);
            
            Paragraph texto3 = new Paragraph("_________________________\n"
                                             + "FRANCISCO RAMÍREZ ESTRADA\n" +
                                               "PRESIDENTE\n"
                                            + "DNI N°: 03568458",fuente2);
            texto3.setAlignment(1);
            documento.add(texto3);
            
            documento.close();                    
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Constancia_Ingreso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (DocumentException ex) {
            Logger.getLogger(Constancia_Ingreso.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

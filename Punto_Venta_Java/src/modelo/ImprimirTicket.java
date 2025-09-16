package modelo;

import java.awt.Graphics;
import java.awt.print.*;
import java.awt.Graphics;
import java.awt.Font;
import java.awt.print.*;
public class ImprimirTicket {

	public static void imprimirTicket(String contenidoTicket) {
        PrinterJob printerJob = PrinterJob.getPrinterJob();
        printerJob.setJobName("Impresión de Ticket");

        // Definir el trabajo de impresión
        printerJob.setPrintable(new Printable() {
            @Override
            public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
                if (pageIndex > 0) {
                    return NO_SUCH_PAGE; // Solo imprimimos una página
                }

                // Convertir el contenido a una fuente gráfica
                graphics.setFont(new Font("Monospaced", Font.PLAIN, 12));
                graphics.drawString(contenidoTicket, 100, 100);  // Posición inicial para dibujar el texto
                return PAGE_EXISTS;
            }
        });

        // Mostrar el diálogo de impresión
        if (printerJob.printDialog()) {
            try {
                printerJob.print();  // Imprimir
            } catch (PrinterException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        String contenidoTicket = "********** TICKET **********\n" +
                                 "Fecha: 2024-12-09\n" +
                                 "Producto 1 - $10.00\n" +
                                 "Producto 2 - $5.00\n" +
                                 "Total: $22.00\n" +
                                 "¡Gracias por tu compra!";
        
        // Imprimir el ticket
        imprimirTicket(contenidoTicket);
    }
}

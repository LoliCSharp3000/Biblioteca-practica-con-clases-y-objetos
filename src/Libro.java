import java.time.LocalDate;
import javax.swing.JOptionPane;

public class Libro {
    private String nombre;
    private  String author;
    private boolean prestado;
    private LocalDate fechaDePublicacion;
    private int numeroPaginas;
    
    public Libro(String nombre, String author, LocalDate fechaDePublicacion, int numeroPaginas){
        if (nombre == null || nombre.trim().isEmpty() || author.trim().isEmpty() || author == null) {
            throw new IllegalArgumentException("Nombre o autor estan vacios");
        }
        this.nombre = nombre;
        this.author = author;
        if (fechaDePublicacion == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula");
        }
        this.fechaDePublicacion = fechaDePublicacion;
        this.prestado = false;
        if (numeroPaginas < 0) {
            throw new IllegalArgumentException("El numero de paginas no puede estar vacio");
        }
        this.numeroPaginas = numeroPaginas;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        if(nombre != null && !nombre.trim().isEmpty()) this.nombre = nombre;
    }
    public String getAuthor(){
        return author;
    }
    public void setAutor(String author){
        if(author != null && !author.trim().isEmpty()) this.author = author;
    }
    public boolean isPrestado(){
        return prestado;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setFechaDePublicacion(LocalDate fechaDePublicacion) {
        this.fechaDePublicacion = fechaDePublicacion;
    }
    public LocalDate getFechaDePublicacion() {
        return fechaDePublicacion;
    }
    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }
    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void prestar(){
        if(!prestado){
            prestado = true;
            JOptionPane.showMessageDialog(null, "el libro esta pedido");
            
        }else{
            JOptionPane.showMessageDialog(null, "ya esta prestado");
        }
    }

    public void devolver(){
        if(prestado){
            prestado = false;
            JOptionPane.showMessageDialog(null, "devolviste el libro");
        }else{
            JOptionPane.showMessageDialog(null, "no lo cogiste");
        }
    }

    @Override
    public String toString() {
        return "Libro [nombre=" + nombre + ", author=" + author + ", prestado=" + prestado + ", fechaDePublicacion="
                + fechaDePublicacion + ", numeroPaginas=" + numeroPaginas + "]";
    }
}

//La clase se llama 'Producto', representa una entidad manteniendo su estructura

public class Producto {

    //los valores deben ser validados al ingresar
    //debe haber una llamada para LISTAR productos
    //debe haber una llamada para BUSCAR/ACTUALIZAR/BORRAR productos

    //ATRIBUTOS

    private int id;
    private String nombre;
    private double precio;
    private String categoria;
    private int stock;

    //debo agregar el id para cada producto

    //CONSTRUCTORES

    public Producto (String nombre, double precio, int stock, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    //Constructor vacío
    public Producto() {
        }


    //GETTERS/SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    //METODOS

    // toString() sobreescribe el método heredado de Object.
    // Sirve para mostrar el producto de forma legible al listarlo
    // en consola. Cuando hagamos System.out.println(producto), Java
    // llama automáticamente a este método.
    @Override
    public String toString() {
        return "ID: " + id +
                " | " + nombre +
                " | $" + precio +
                " | Stock: " + stock +
                " | Categoría: " + categoria;
    }

}

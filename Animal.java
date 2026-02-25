
public class Animal {
    //Atributos
    protected String nombre;
    protected int edad;

    //Constructor
    public Animal(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;

    }

    //Metodo de la Mama
    public void hacerSonido(){
        System.out.println("El animal hace un sonido");
        System.out.println("El nombre de tu animal es  "+this.nombre);
        System.out.println("Su edad es  "+this.edad);
    }
}
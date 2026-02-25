public class Hereda extends Animal{
    //Atributos
    protected String raza;

    // constructor 
    public Hereda(String nombre,int edad, String raza){
      
       // llamar al constructor de Animal

       super(nombre, edad);

       //constructor 
       this.raza = raza;
       
    }
    //sobrecarga de metodos/ Polimorfismo
    @Override
    public void hacerSonido (){
        System.out.println("su nuevo sonido");
        System.out.println("Su nombre es  "+this.nombre);
        System.out.println("Su edad es  " +this.edad);
        System.out.println("Su raza es " +this.raza);
        

    }

}
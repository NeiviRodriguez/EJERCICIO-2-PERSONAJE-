public class PERSONAJE {

    //ATRIBUTOS
    private String nombre;
    private int nivel;
    private int experiencia;
    private int vida= 100;
    private boolean vivo;

    //CONSTRUCTOR VACIO
    public PERSONAJE() {
    }

    //CONSTRUCTOR

    public PERSONAJE(String nombre, int nivel, int experiencia, int vida, boolean vivo) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.vida = vida;
        this.vivo = vivo;
    }

    //GETTER AND SETTER

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    //TO STRING

    @Override
    public String toString() {
        return "PERSONAJE{" +
                "nombre='" + nombre + '\'' +
                ", nivel=" + nivel +
                ", experiencia=" + experiencia +
                ", vida=" + vida +
                ", vivo=" + vivo +
                '}';
    }

    //METODOS

    //METODO GANAR EXPERIENCIA

    public int ganar_experiencia (int cantidad){
        return experiencia+cantidad;

    }

    //METODO SUBIR NIVEL

    public void subir_nivel() {
           int aumentar_nivel=  this.nivel + 1;
           int aumentar_experiencia= this.experiencia*0;

    }
    //METODO RECIBIR DANIO

    public int recibir_danio (int danio){
        if(danio<vida){
            this.vivo=false;

        }else{
                return vida -15;
            }
        }
    //METODO CURARSE
    public int curarse(int aumentar_vida){
        return this.vida+20;
    }

    //MOSTRAR ESTADO

    public void mostrar_estado(){
        System.out.println(toString());
    }





}

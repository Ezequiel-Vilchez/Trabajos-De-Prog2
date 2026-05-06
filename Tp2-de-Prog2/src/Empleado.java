class Empleado implements Comparable<Empleado> {
    private double edad;
    private String nombre;

    public Empleado(double edad, String nombre) {
        this.edad = edad;
        this.nombre = nombre;
    }
    public double getEdad() {
        return edad;
    }
    public String getNombre() {
        return nombre;
    }
    public void setEdad(double edad) {
        this.edad = edad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public int compareTo(Empleado otro) {
        return Double.compare(this.edad, otro.edad);
    }
    @Override
    public String toString() {
        return "Nombre:"+nombre + " Edad:" + edad;
    }
}
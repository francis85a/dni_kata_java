package edu.teamrocket.dni.dni;

public class TablaAsignacion {

    private final char[] tabla = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};



    public TablaAsignacion() {};

    
    public char calcularLetra(String DNI){

        int dni = Integer.parseInt(DNI);
        int posicion = dni % getModulo();
        return getLetra(posicion);

    }


    private int getModulo(){
        return this.tabla.length;
    }

    public char getLetra(int posicion) throws ArrayIndexOutOfBoundsException{

        try{
            return this.tabla[posicion];
        }

        catch(ArrayIndexOutOfBoundsException exception){
            throw new ArrayIndexOutOfBoundsException(
                "Posición fuera de los límites de la tabalde asignación."
                );
        }
        
    }


    public Boolean isLetraPermitida(char letra){

        String tablaString = String.valueOf(tabla);
        return tablaString.contains(Character.toString(letra));

    }

};


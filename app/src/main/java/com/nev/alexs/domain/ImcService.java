package com.nev.alexs.domain;

public class ImcService {
    public String validar(double pesokg, double atura){
    if (pesokg<=0) return  "El peso debe ser mayor a 0";
    if (atura<=0) return  "La altura debe ser mayor a 0";
    if (atura > 3) return "Altura imvalida (ejm: 1.70)";
    return null;
}

    //METODO PARA CALCULAR IMC
    public double calcularimc (double pesokg, double altura){
        return pesokg / (altura*altura);
    }

    //MEOTDO PARA CATEGORIZAR
    public String categoria(double imc){
        if (imc < 18.5) return "Bajo de peso";
        if (imc < 25.0) return "Normal";
        if (imc < 30.0) return "sobrepeso";
        return "Obesidad";
    }
}

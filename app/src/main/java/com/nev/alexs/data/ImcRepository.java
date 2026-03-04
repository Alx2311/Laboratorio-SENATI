package com.nev.alexs.data;
import com.nev.alexs.R;
import com.nev.alexs.domain.ImcService;

public class ImcRepository {
    private final ImcService service = new ImcService();

    //MERODO CALCULAR
    public Result calcular (double pesokg, double alturaM){

        //VALIDAMOS
        String error = service.validar(pesokg,alturaM);
        if (error != null)return  Result.error(error);

        //CALCULADO IMC
        double imc  = service.calcularimc(pesokg, alturaM);

        //OBTENEMOS LA CATEGORIA
        String cat =service.categoria(imc);

        //RETORNAMOS EL RESULT
        return Result.ok (imc, cat);

        }
        public static class Result{

            public final boolean ok;
            public final String error;
            public final double imc;
            public final String categoria;

            private Result(boolean ok, String error, double imc, String categoria){
                this.ok = ok;
                this.error = error;
                this.imc = imc;
                this.categoria = categoria;
            }
            public static Result ok (double imc, String categoria){
                return  new Result(true, null, imc, categoria);
            }

            public static Result error(String msg){
                return new Result(false,msg, 0, "N/A");
            }

        }


    }


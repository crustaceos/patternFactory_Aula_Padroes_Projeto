public class app_paint {
    public static void main (String[] arg){
        desenhista paint = new desenhista();

        //paint recebe os dados de desenhista, desenhista recebe os dados da fabrica de criar uma forma,
        // e fabrica recebe desenhar de iForma e iforma é instanciado em circulo e retangulo
        paint.desenhar(new fabrica_triangulo());
    }
}

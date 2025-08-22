public class desenhista {

    public void desenhar(iFabrica fabrica){
        //fabrica cria a forma, e a forma faz o desenho. Nesse caso, a fabrica tem um metodo forma criar, para criar uma forma,
        //mas como ele já esta instanciando forma, e forma desenha, eu consigo chamar desenahr junto tbm 
        fabrica.criar().desenhar();
    }

}

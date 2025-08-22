public class fabrica_circulo implements iFabrica{

    //no caso o desenhista vai colocar um iFabrica.circulo, a fabrica vai na iForma, cria o circulo, e devolve pro desenhista
    @Override
    public iForma criar(){
        return new circulo();
    }
    
}

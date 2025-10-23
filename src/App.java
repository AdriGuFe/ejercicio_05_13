public class App {
    public static void main(String[] args) throws Exception {
        try{
            System.out.println("Por favor introduzca 10 números:");
        int positivos =0;
        int negativos= 0;
        for (int i=1; i<=10;i++){
            int num=Integer.parseInt(System.console().readLine());
            if (num<0)
                negativos++;
            else
                positivos++;
        }
        System.out.printf("Ha introducido %d positivos y %d negativos",positivos,negativos);
        }catch(NumberFormatException e){
            System.out.println("Error, entrada no válida");
        }catch(Exception e){
            System.out.println("Error inesperado");
        }
        
    }
}

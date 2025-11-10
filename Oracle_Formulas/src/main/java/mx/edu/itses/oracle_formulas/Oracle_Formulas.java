package mx.edu.itses.oracle_formulas;
public class Oracle_Formulas {

    public static void main(String[] args) {
        double x = 1, y = 2, z = 3;
        double a,b,c,d,e,f;
        
        a = Math.sqrt((Math.pow(x, 5) - 6) / 4);
        b = Math.pow(x, y) - 6 * x;
        c = 4 * Math.cos(Math.pow(z, 5)) - Math.cos(Math.pow(x, 2));
        d = Math.pow(x, 4) - Math.sqrt(6 * x - Math.pow(y, 3));
        e = (1 / y) - (1 / (x - 2 * y));
        f = 7 * Math.cos(Math.sqrt(5 - Math.cos(Math.sqrt(3 * x - 4))));

    }
}

public class App {
    public static void main(String[] args) throws Exception {
        double base = 22.75;
        double iva = 4.78;
        int total = (int)(base + iva);

        System.out.printf("%-20s%f\n","Base imponible", base);
        System.out.printf("%-20s%f\n","IVA", iva);
        System.out.printf("-----------------------------\n");
        System.out.printf("%-20s%d\n","Total", total);
    }
}

public class TestMain {
    public static void maind(String[]args) {
        Date d = null;
        try {
            d = new Date(12, 5, 2024);
        } catch (NombreJourExeption e) {
            System.out.println("erreur jour:" + e.getMessage());
        } catch (NumeroMoisExeption e) {
            System.out.println("erreur mois:" + e.getMessage());
        } finally {
            if (d == null) {
                d = new Date();
            }
        }
        System.out.println("Date finale:" + d.affichage());
    }
}

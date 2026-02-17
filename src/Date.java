public class Date {
    private int jour;
    private int mois;
    private int annee;

    public Date() {
        this.jour = 1;
        this.mois = 1:
        this.annee = 2000;
    }

    public Date(int j, int m, int a)
            throws NombreJourExeption,
            NumeroMoisExeption {
        if (j < 1 || j > 31) {
            throw new
                    NombreJourExeption();

        }
        if (m < 1 || m > 12) {
            throw new
                    NumeroMoisExeption();
        }
        this.jour = j;
        this.mois = m:
        this.annee = a;
    }

    public String affichage() {
        return jour + "/" mois + "/" + annee;
    }
}


}

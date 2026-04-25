class Giro extends Rekening {
    private double limitPenarikan;

    public Giro(String nama, String no, double saldo, double limit) {
        super(nama, no, saldo);
        this.limitPenarikan = limit;
    }

    @Override
    public void tarik(double jumlah) {
        if (jumlah <= saldo + limitPenarikan) {
            saldo -= jumlah;
            System.out.println("Tarik Giro: Rp" + jumlah + " | Saldo: Rp" + saldo);
        } else {
            System.out.println("Melebihi limit giro!");
        }
    }
}

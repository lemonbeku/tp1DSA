public class Mahasiswa{
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    //constructor untuk mengisi data mahasiswa
    public Mahasiswa(String nama, String nim, String jurusan, double ipk){
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public String getNama(){
        return nama;
    }

    public String getNim(){
        return nim;
    }

    public String getJurusan(){
        return jurusan;
    }

    public double getIpk(){
        return ipk;
    }

    //setter ipk, nilainya 0-4
    public void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK harus antara 0.00 sampai 4.00");
        }
    }

    //menampilkan data mahasiswa
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + String.format("%.2f", ipk));
    }

    //cek status kelulusan dari ipk
    public String cekKelulusan() {
        if (ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    //mengubah ipk dengan nilai baru
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    //menentukan predikat akademik
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    //output data lengkap + status + predikat
    public void tampilkanLengkap() {
        tampilkanInfo();
        System.out.println("Status: " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
    }
}
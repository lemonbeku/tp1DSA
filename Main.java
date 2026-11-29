import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //array untuk 5 mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Mamang", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Bambang", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Nadia Kusuma", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Bima Saputra", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Sinta Maharani", "2440005", "Akuntansi", 3.20);

        //output data menggunakan loop
        System.out.println("=== Data Mahasiswa ===");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo();
            System.out.println();
        }

        //input nim mahasiswa yang mau diupdate
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nim = sc.nextLine();

        //cari mahasiswa dengan nim yang sama
        int index = -1;
        for (int i = 0; i < daftar.length; i++){
            if (daftar[i].getNim().equals(nim)){
                index = i;
            }
        }

        if (index == -1){
            System.out.println("NIM tidak ditemukan");
        } 
        else{
            System.out.print("Masukkan IPK baru: ");
            double ipkBaru = Double.parseDouble(sc.nextLine());
            daftar[index].updateIpk(ipkBaru);
            System.out.println("Data berhasil diperbarui!");
            System.out.println();

            // tampilkan data yang sudah diupdate
            System.out.println("=== Data Mahasiswa ===");
            daftar[index].tampilkanLengkap();
        }

        //output semua mahasiswa beserta dengan status dan predikat
        System.out.println();
        System.out.println("=== Data Mahasiswa ===");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanLengkap();
            System.out.println();
        }

        sc.close();
    }
}
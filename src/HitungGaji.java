import java.util.Scanner;

public class HitungGaji {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String nama;
        double gajiPokok, upahLembur, totalLembur;
        double gajiBruto, pajak, bpjs, gajiBersih;
        int jamLembur;

        System.out.println("=== SISTEM PAYROLL PERUSAHAAN ===");

        System.out.print("Nama Karyawan : ");
        nama = input.nextLine();

        System.out.print("Gaji Pokok (Rp) : ");
        gajiPokok = input.nextDouble();

        System.out.print("Jumlah Jam Lembur : ");
        jamLembur = input.nextInt();

        upahLembur = gajiPokok / 173;
        totalLembur = jamLembur * upahLembur;

        gajiBruto = gajiPokok + totalLembur;

        pajak = gajiBruto * 0.05;
        bpjs = gajiPokok * 0.01;

        gajiBersih = gajiBruto - pajak - bpjs;

        System.out.println("\n=== SLIP GAJI ===");
        System.out.println("Karyawan : " + nama);
        System.out.println("Upah Lembur/Jam : Rp " + upahLembur);
        System.out.println("Total Uang Lembur: Rp " + totalLembur);
        System.out.println("Gaji Bruto : Rp " + gajiBruto);
        System.out.println("---------------------------------");
        System.out.println("Potongan Pajak : Rp " + pajak);
        System.out.println("Potongan BPJS : Rp " + bpjs);
        System.out.println("---------------------------------");
        System.out.println("GAJI BERSIH : Rp " + gajiBersih);
        System.out.println("=================================");
    }
}

public class Main {
    public static void main(String[] args) {
        // [A] Inisialisasi array
        int[] data = {9, 11, 6, 5, 2};

        // [B] Loop luar untuk jumlah pass
        for (int i = 0; i < data.length - 1; i++) {
            boolean swapped = false; // [C] Penanda apakah ada pertukaran

            // [D] Loop dalam, dikurangi i karena bagian akhir sudah terurut
            for (int j = 0; j < data.length - 1 - i; j++) {
                // [E] Tukar jika urutan salah
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    swapped = true; // [F] Tandai bahwa ada pertukaran
                }
            }

            // [G] Jika tidak ada pertukaran, array sudah terurut
            if (!swapped) {
                break;
            }
        }

        // [H] Cetak hasil akhir
        System.out.print("Bubble Sort Optimal: ");
        for (int num : data) {
            System.out.print(num + " ");
        }
    }
}
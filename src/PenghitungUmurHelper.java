import java.time.LocalDate;
import java.time.Period;
import java.time.DayOfWeek;

public class PenghitungUmurHelper {

    // Hitung umur secara detail (tahun, bulan, hari)
    public static String hitungUmurDetail(LocalDate lahir, LocalDate sekarang) {
        Period umur = Period.between(lahir, sekarang);
        return umur.getYears() + " tahun, " + umur.getMonths() + " bulan, " + umur.getDays() + " hari";
    }

    // Hitung tanggal ulang tahun berikutnya
    public static LocalDate hariUlangTahunBerikutnya(LocalDate lahir, LocalDate sekarang) {
        LocalDate ulangTahunBerikutnya = lahir.withYear(sekarang.getYear());
        if (!ulangTahunBerikutnya.isAfter(sekarang)) {
            ulangTahunBerikutnya = ulangTahunBerikutnya.plusYears(1);
        }
        return ulangTahunBerikutnya;
    }

    // Dapatkan nama hari dalam bahasa Indonesia
    public static String getDayOfWeekInIndonesian(LocalDate tanggal) {
        DayOfWeek day = tanggal.getDayOfWeek();
        return switch (day) {
            case MONDAY -> "Senin";
            case TUESDAY -> "Selasa";
            case WEDNESDAY -> "Rabu";
            case THURSDAY -> "Kamis";
            case FRIDAY -> "Jumat";
            case SATURDAY -> "Sabtu";
            case SUNDAY -> "Minggu";
            default -> "";
        };
    }
}

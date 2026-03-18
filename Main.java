package Perpus;
public class Main {

    public static void main(String[] args) {

        Perpus perpus = new Perpus("Perpustakaan RAFI ANJAY");

        // TEKNOLOGI
        perpus.tambahBuku(new Buku("Clean Code","Teknologi",
        "Buku ini membahas konsep dasar teknologi informasi serta perannya dalam kehidupan modern masyarakat","Robert C. Martin"));

        perpus.tambahBuku(new Buku("The Pragmatic Programmer","Teknologi",
        "Buku ini menjelaskan logika pemrograman serta struktur dasar dalam pembuatan program sederhana","Andrew Hunt"));

        perpus.tambahBuku(new Buku("Computer Networking: A Top-Down Approach","Teknologi",
        "Buku ini menjelaskan konsep jaringan komputer serta proses komunikasi data antar perangkat","James Kurose"));

        perpus.tambahBuku(new Buku("Artificial Intelligence: A Modern Approach","Teknologi",
        "Buku ini membahas perkembangan kecerdasan buatan serta penerapannya dalam berbagai teknologi modern","Stuart Russell"));

        perpus.tambahBuku(new Buku("Cybersecurity Essentials","Teknologi",
        "Buku ini membahas cara perlindungan data digital dari berbagai ancaman keamanan sistem informasi","Charles Brooks"));


        // FILSAFAT
        perpus.tambahBuku(new Buku("Meditations","Filsafat",
        "Buku ini membahas makna kehidupan manusia melalui berbagai pemikiran filsafat klasik dan modern","Marcus Aurelius"));

        perpus.tambahBuku(new Buku("Critique of Pure Reason","Filsafat",
        "Buku ini menjelaskan cara berpikir logis dan kritis dalam memahami berbagai masalah kehidupan","Immanuel Kant"));

        perpus.tambahBuku(new Buku("The Republic","Filsafat",
        "Buku ini mengulas pemikiran para filsuf besar yang berpengaruh sepanjang sejarah dunia","Plato"));

        perpus.tambahBuku(new Buku("Nicomachean Ethics","Filsafat",
        "Buku ini membahas nilai etika dan moral yang membentuk perilaku manusia dalam masyarakat","Aristotle"));

        perpus.tambahBuku(new Buku("Thus Spoke Zarathustra","Filsafat",
        "Buku ini menjelaskan hubungan manusia dengan akal pikiran serta realitas kehidupan","Friedrich Nietzsche"));


        // SEJARAH
        perpus.tambahBuku(new Buku("Sapiens: A Brief History of Humankind","Sejarah",
        "Buku ini menjelaskan perkembangan peradaban manusia dari masa kuno hingga modern","Yuval Noah Harari"));

        perpus.tambahBuku(new Buku("The History of Indonesia","Sejarah",
        "Buku ini membahas sejarah kerajaan besar yang pernah berjaya di wilayah Indonesia","M.C. Ricklefs"));

        perpus.tambahBuku(new Buku("Indonesia Menggugat","Sejarah",
        "Buku ini menjelaskan perjuangan panjang bangsa Indonesia menuju kemerdekaan dan persatuan nasional","Soekarno"));

        perpus.tambahBuku(new Buku("The Second World War","Sejarah",
        "Buku ini membahas peristiwa besar perang dunia serta dampaknya bagi kehidupan manusia","Winston Churchill"));

        perpus.tambahBuku(new Buku("Guns, Germs, and Steel","Sejarah",
        "Buku ini menjelaskan perubahan sosial masyarakat yang terjadi sepanjang perjalanan sejarah manusia","Jared Diamond"));


        // AGAMA
        perpus.tambahBuku(new Buku("The Power of Now","Agama",
        "Buku ini menjelaskan pentingnya nilai spiritual dalam membentuk kehidupan manusia yang seimbang","Eckhart Tolle"));

        perpus.tambahBuku(new Buku("The Purpose Driven Life","Agama",
        "Buku ini membahas hubungan antara ajaran agama dengan kehidupan sosial masyarakat","Rick Warren"));

        perpus.tambahBuku(new Buku("The World's Religions","Agama",
        "Buku ini menjelaskan perkembangan berbagai agama besar yang mempengaruhi kehidupan manusia","Huston Smith"));

        perpus.tambahBuku(new Buku("In the Footsteps of the Prophet","Agama",
        "Buku ini membahas makna ibadah serta nilai spiritual dalam kehidupan manusia","Tariq Ramadan"));

        perpus.tambahBuku(new Buku("Ethics in Religion","Agama",
        "Buku ini membahas nilai moral serta etika yang diajarkan dalam berbagai agama","Richard Swinburne"));


        // PSIKOLOGI
        perpus.tambahBuku(new Buku("Psychology","Psikologi",
        "Buku ini menjelaskan konsep dasar psikologi serta perilaku manusia dalam kehidupan sehari hari","David Myers"));

        perpus.tambahBuku(new Buku("Personality: Theory and Research","Psikologi",
        "Buku ini membahas perkembangan kepribadian manusia sejak masa anak hingga dewasa","Daniel Cervone"));

        perpus.tambahBuku(new Buku("Emotional Intelligence","Psikologi",
        "Buku ini menjelaskan pentingnya memahami emosi untuk membangun hubungan sosial yang baik","Daniel Goleman"));

        perpus.tambahBuku(new Buku("Social Psychology","Psikologi",
        "Buku ini membahas hubungan perilaku manusia dengan lingkungan sosial di sekitarnya","Elliot Aronson"));

        perpus.tambahBuku(new Buku("The Happiness Hypothesis","Psikologi",
        "Buku ini menjelaskan cara menjaga kesehatan mental agar tetap seimbang dalam kehidupan modern","Jonathan Haidt"));


        // POLITIK
        perpus.tambahBuku(new Buku("Politics","Politik",
        "Buku ini membahas konsep dasar ilmu politik serta sistem pemerintahan dalam suatu negara","Aristotle"));

        perpus.tambahBuku(new Buku("On Democracy","Politik",
        "Buku ini menjelaskan perkembangan demokrasi serta penerapannya dalam sistem pemerintahan modern","Robert Dahl"));

        perpus.tambahBuku(new Buku("The Prince","Politik",
        "Buku ini membahas hubungan antara kekuasaan dengan praktik politik dalam pemerintahan","Niccolò Machiavelli"));

        perpus.tambahBuku(new Buku("Political Parties","Politik",
        "Buku ini menjelaskan peran penting partai politik dalam sistem demokrasi modern","Maurice Duverger"));

        perpus.tambahBuku(new Buku("World Politics","Politik",
        "Buku ini membahas dinamika politik internasional yang mempengaruhi hubungan antar negara","Charles Kegley"));


        // FIKSI
        perpus.tambahBuku(new Buku("Laskar Pelangi","Fiksi",
        "Buku ini menceritakan perjalanan seorang pemuda yang menjelajahi berbagai tempat penuh tantangan","Andrea Hirata"));

        perpus.tambahBuku(new Buku("Bumi Manusia","Fiksi",
        "Buku ini mengisahkan perjuangan seorang anak desa dalam meraih impian besar","Pramoedya Ananta Toer"));

        perpus.tambahBuku(new Buku("Perahu Kertas","Fiksi",
        "Buku ini menceritakan kisah persahabatan serta cinta remaja di sebuah kota kecil","Dewi Lestari"));

        perpus.tambahBuku(new Buku("Kambing Jantan","Fiksi",
        "Buku ini berisi berbagai kisah unik kehidupan sehari hari yang penuh makna","Raditya Dika"));

        perpus.tambahBuku(new Buku("Ayat-Ayat Cinta","Fiksi",
        "Buku ini menceritakan perjalanan spiritual seorang tokoh dalam menemukan makna hidup","Habiburrahman El Shirazy"));

        perpus.tampilkanSemuaBuku();

        Buku b1 = new Buku("Dasar Java","Teknologi",
        "Buku ini menjelaskan pemrograman Java dan konsep dasar OOP modern","Hardiyanto");

        Buku b2 = b1.copy();

        System.out.println("\nKesamaan buku : " + b1.cekKesamaan(b2) + "%");

        System.out.println("\n========== UJI METHOD BAB 3 ==========");

        b1.simpanFile("buku.txt");

        Buku b3 = new Buku("", "", "", "");
        b3.bacaFile("buku.txt");
        System.out.println("Data setelah dibaca dari file:");
        b3.tampilkanInfo();

        b1.hitungRoyalti(85000);

        b1.hitungRoyalti(85000, 15);
    }
}
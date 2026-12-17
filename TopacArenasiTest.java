import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

public class TopacArenasiTest {
	static final PrintStream EKRAN = System.out;

	static void kontrol(boolean dogru, String aciklama) {
		if (!dogru) {
			throw new AssertionError(aciklama);
		}
	}

	static String oyna(String girilenler) throws Exception {
		ByteArrayOutputStream cikti = new ByteArrayOutputStream();
		System.setOut(new PrintStream(cikti, true, "UTF-8"));
		try {
			TopacArenasi.oyna(new Scanner(girilenler), new Random(1));
		} finally {
			System.setOut(EKRAN);
		}
		return cikti.toString("UTF-8");
	}

	public static void main(String[] args) throws Exception {
		// Harf, boş satır ve aralık dışı sayı oyunu çökertmez
		String ekran = oyna("abc\n\n0\n6\n1\nq\n");
		kontrol(ekran.split("Hatalı seçim", -1).length - 1 == 4, "dört hatalı giriş");
		kontrol(ekran.contains("Skor: 1 maçta"), "maç oynanır");

		// Giriş biterse program düzgün kapanır
		kontrol(oyna("2\n").contains("Çıkılıyor"), "giriş biterse çıkılır");

		// Can eksiye düşmez
		Topac topac = new Yildiz();
		topac.hasarAl(99999);
		kontrol(topac.getCan() == 0, "can sıfırın altına inmez");

		// Hızlı olan başlar: Kartal en hızlı, Aslan en yavaş
		ByteArrayOutputStream cikti = new ByteArrayOutputStream();
		System.setOut(new PrintStream(cikti, true, "UTF-8"));
		new Arena(new Random(1)).savas(new Kartal(), new Aslan());
		new Arena(new Random(1)).savas(new Aslan(), new Kartal());
		System.setOut(EKRAN);
		String maclar = cikti.toString("UTF-8");
		kontrol(maclar.indexOf("İlk hamle: sen") >= 0
				&& maclar.indexOf("İlk hamle: sen") < maclar.indexOf("İlk hamle: rakip"), "hızlı olan başlar");

		// Denge: her topaç, diğerlerine karşı maçların %40-60'ını kazanır
		int tur = 5000;
		Random random = new Random(7);
		for (int a = 1; a <= TopacArenasi.TOPAC_SAYISI; a++) {
			int galibiyet = 0;
			System.setOut(new PrintStream(new ByteArrayOutputStream()));
			for (int b = 1; b <= TopacArenasi.TOPAC_SAYISI; b++) {
				for (int i = 0; a != b && i < tur; i++) {
					if (new Arena(random).savas(TopacArenasi.topacSec("" + a), TopacArenasi.topacSec("" + b))) {
						galibiyet++;
					}
				}
			}
			System.setOut(EKRAN);
			int yuzde = 100 * galibiyet / (tur * (TopacArenasi.TOPAC_SAYISI - 1));
			System.out.println(TopacArenasi.topacSec("" + a).getIsim() + ": %" + yuzde);
			kontrol(yuzde >= 40 && yuzde <= 60, "denge bozuk");
		}
		System.out.println("Bütün testler geçti");
	}
}

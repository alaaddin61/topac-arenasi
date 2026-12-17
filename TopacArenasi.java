import java.util.Random;
import java.util.Scanner;

abstract class Topac {
	private final String isim;
	private final int saldiri;
	private final int savunma;
	private final int hiz;
	private int can;

	public Topac(String isim, int saldiri, int savunma, int hiz, int can) {
		this.isim = isim;
		this.saldiri = saldiri;
		this.savunma = savunma;
		this.hiz = hiz;
		this.can = can;
	}

	public String getIsim() {
		return isim;
	}

	public int getHiz() {
		return hiz;
	}

	public int getCan() {
		return can;
	}

	public void hasarAl(int hasar) {
		can = Math.max(0, can - hasar);
	}

	public void saldir(Topac rakip) {
		int hasar = Math.max(50, saldiri - rakip.savunma / 2);
		System.out.println(isim + " saldırıyor! Hasar: " + hasar);
		rakip.hasarAl(hasar);
	}

	protected void ozelVurus(Topac rakip, String hamle, int hasar) {
		System.out.println(isim + " özel hamle yapıyor: " + hamle + "! Hasar: " + hasar);
		rakip.hasarAl(hasar);
	}

	// Her topacın özel hamlesi farklıdır, savunma bu hasarı azaltmaz
	public abstract void ozelHamle(Topac rakip);

	public String ozellikler() {
		return isim + " (saldırı " + saldiri + ", savunma " + savunma + ", hız " + hiz + ", can " + can + ")";
	}
}

class Yildiz extends Topac {
	public Yildiz() {
		super("Yıldız", 340, 260, 300, 850);
	}

	@Override
	public void ozelHamle(Topac rakip) {
		ozelVurus(rakip, "Yıldız Patlaması", 520);
	}
}

class Ejder extends Topac {
	public Ejder() {
		super("Ejder", 380, 220, 200, 850);
	}

	@Override
	public void ozelHamle(Topac rakip) {
		ozelVurus(rakip, "Ateş Dalgası", 600);
	}
}

class Aslan extends Topac {
	public Aslan() {
		super("Aslan", 310, 380, 150, 1000);
	}

	@Override
	public void ozelHamle(Topac rakip) {
		ozelVurus(rakip, "Aslan Pençesi", 500);
	}
}

class Kartal extends Topac {
	public Kartal() {
		super("Kartal", 340, 220, 400, 820);
	}

	@Override
	public void ozelHamle(Topac rakip) {
		ozelVurus(rakip, "Kanat Darbesi", 560);
	}
}

class Golge extends Topac {
	public Golge() {
		super("Gölge", 320, 300, 250, 850);
	}

	@Override
	public void ozelHamle(Topac rakip) {
		ozelVurus(rakip, "Gece Kılıcı", 620);
	}
}

class Arena {
	private static final int OZEL_HAMLE_YUZDESI = 30;
	private final Random random;

	public Arena(Random random) {
		this.random = random;
	}

	/** Maçı oynatır, oyuncu kazanırsa true döndürür. */
	public boolean savas(Topac oyuncu, Topac rakip) {
		System.out.println("\nSen: " + oyuncu.getIsim() + " - Rakip: " + rakip.getIsim());
		boolean siraOyuncuda = ilkHamleOyuncuda(oyuncu, rakip);
		System.out.println("İlk hamle: " + (siraOyuncuda ? "sen" : "rakip"));
		while (oyuncu.getCan() > 0 && rakip.getCan() > 0) {
			System.out.println("-----------------------------------------");
			if (siraOyuncuda) {
				hamleYap(oyuncu, rakip);
			} else {
				hamleYap(rakip, oyuncu);
			}
			System.out.println("Senin can: " + oyuncu.getCan() + " | Rakip can: " + rakip.getCan());
			siraOyuncuda = !siraOyuncuda;
		}
		System.out.println("-----------------------------------------");
		boolean kazandi = oyuncu.getCan() > 0;
		System.out.println(kazandi ? "Kazandınız!" : "Kaybettiniz!");
		return kazandi;
	}

	// Hızlı olan başlar, hızlar eşitse kura çekilir
	private boolean ilkHamleOyuncuda(Topac oyuncu, Topac rakip) {
		if (oyuncu.getHiz() == rakip.getHiz()) {
			return random.nextBoolean();
		}
		return oyuncu.getHiz() > rakip.getHiz();
	}

	private void hamleYap(Topac saldiran, Topac savunan) {
		if (random.nextInt(100) < OZEL_HAMLE_YUZDESI) {
			saldiran.ozelHamle(savunan);
		} else {
			saldiran.saldir(savunan);
		}
	}
}

public class TopacArenasi {
	static final int TOPAC_SAYISI = 5;

	public static Topac topacSec(String secim) {
		switch (secim) {
		case "1": return new Yildiz();
		case "2": return new Ejder();
		case "3": return new Aslan();
		case "4": return new Kartal();
		case "5": return new Golge();
		default: return null;
		}
	}

	private static void menu() {
		System.out.println("\n==== TOPAÇ ARENASI ====");
		for (int i = 1; i <= TOPAC_SAYISI; i++) {
			System.out.println(i + " - " + topacSec(String.valueOf(i)).ozellikler());
		}
		System.out.println("Çıkış için q");
		System.out.print("Seçim yap: ");
	}

	public static void oyna(Scanner scanner, Random random) {
		Arena arena = new Arena(random);
		int galibiyet = 0;
		int mac = 0;
		menu();
		while (scanner.hasNextLine()) {
			String secim = scanner.nextLine().trim();
			if (secim.equalsIgnoreCase("q")) {
				break;
			}
			Topac oyuncu = topacSec(secim);
			if (oyuncu == null) {
				System.out.print("Hatalı seçim. 1-" + TOPAC_SAYISI + " arası bir sayı veya q girin: ");
				continue;
			}
			Topac rakip = topacSec(String.valueOf(random.nextInt(TOPAC_SAYISI) + 1));
			mac++;
			if (arena.savas(oyuncu, rakip)) {
				galibiyet++;
			}
			System.out.println("Skor: " + mac + " maçta " + galibiyet + " galibiyet");
			menu();
		}
		System.out.println("\nÇıkılıyor...");
	}

	public static void main(String[] args) {
		oyna(new Scanner(System.in), new Random());
	}
}

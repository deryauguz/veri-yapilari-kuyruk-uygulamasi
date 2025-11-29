package _23010310075_Esma_Uğuz;

import java.io.*;
import java.util.*;

public class _23010310075_Esma_Uğuz {

    public static void main(String[] args) {
        try (Scanner dosyaOkuyucu = new Scanner(new File("Kuyruk.txt"))) {


            String kapasiteSatiri = dosyaOkuyucu.nextLine().trim();
            int baslangicKapasitesi = Integer.parseInt(kapasiteSatiri);

            if (baslangicKapasitesi < 2) {
                System.out.println("Hata: Başlangıç kapasitesi en az 2 olmalıdır!");
                return;
            }
            if (baslangicKapasitesi % 2 != 0) {
                System.out.println("Hata: Başlangıç kapasitesi çift sayı olmalıdır!");
                return;
            }

            if (!dosyaOkuyucu.hasNextLine()) {
                System.out.println("Hata: Veri türü satırı bulunamadı!");
                return;
            }
            String veriTuruSatiri = dosyaOkuyucu.nextLine().trim();
            if (veriTuruSatiri.isEmpty()) {
                System.out.println("Hata: Veri türü satırı boş!");
                return;
            }
            System.out.println("Veri türü satırı: " + veriTuruSatiri);

            _23010310075_Kuyruk kuyruk = new _23010310075_Kuyruk(baslangicKapasitesi);
            System.out.println("Kuyruk.txt dosyası okundu.");

            while (dosyaOkuyucu.hasNextLine()) {
                String satir = dosyaOkuyucu.nextLine().trim();
                if (satir.isEmpty()) continue;

                String[] komutBolumleri = satir.split("\\s+");
                String komut = komutBolumleri[0];

                if (komut.equalsIgnoreCase("ekle")) {
                    if (komutBolumleri.length > 1) {
                        String degerStr = komutBolumleri[1];
                        Object eklenenEleman = kuyruk.donustur(degerStr);

                        kuyruk.Enqueue(eklenenEleman);

                        if (eklenenEleman instanceof Character) {
                            System.out.println("‘" + eklenenEleman + "’ kuyruğa eklendi.");
                        } else {
                            System.out.println(eklenenEleman + " kuyruğa eklendi.");
                        }
                        kuyruk.Kuyrugu_yazdir();
                    }
                } else if (komut.equalsIgnoreCase("çıkar")) {
                    Object cikarilan = kuyruk.Dequeue();
                    if (cikarilan != null) {
                        if (cikarilan instanceof Character) {
                            System.out.println("‘" + cikarilan + "’ kuyruktan çıktı.");
                        } else {
                            System.out.println(cikarilan + " kuyruktan çıktı.");
                        }
                        kuyruk.Kuyrugu_yazdir();
                    }
                } else if (komut.equalsIgnoreCase("peek")) {
                    Object peekSonuc = kuyruk.Peek();
                    if (peekSonuc != null) {
                        System.out.println("Peek sonucu: " + 
                            (peekSonuc instanceof Character ? "‘" + peekSonuc + "’" : peekSonuc)
                        );
                        kuyruk.Kuyrugu_yazdir();
                    }
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Hata: Kuyruk.txt dosyası bulunamadı.");
        } catch (NumberFormatException e) {
            System.out.println("Hata: Kapasite satırı sayı formatında değil.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
}

class _23010310075_Kuyruk {
    private Object[] dizi;
    private int bas;
    private int son;
    private int elemanSayisi;
    private int kapasite;

    public _23010310075_Kuyruk(int baslangicKapasitesi) {
        if (baslangicKapasitesi < 2) baslangicKapasitesi = 2;
        if (baslangicKapasitesi % 2 != 0) baslangicKapasitesi++;
        this.kapasite = baslangicKapasitesi;
        dizi = new Object[kapasite];
        bas = 0;
        son = -1;
        elemanSayisi = 0;
    }

    public boolean isEmpty() {
        return elemanSayisi == 0;
    }

    public boolean isFull() {
        return elemanSayisi == kapasite;
    }

    public void Resize(int yeniKapasite) {
        if (yeniKapasite < 2) yeniKapasite = 2;
        if (yeniKapasite % 2 != 0) yeniKapasite++;

        Object[] yeni = new Object[yeniKapasite];
        for (int i = 0; i < elemanSayisi; i++) {
            yeni[i] = dizi[(bas + i) % kapasite];
        }
        dizi = yeni;
        bas = 0;
        son = elemanSayisi -1 ;
        kapasite = yeniKapasite;
    }
    public void Enqueue(Object eleman) {
        if (isFull()) {
            Resize(kapasite * 2);
        }
        son = (son + 1) % kapasite; 
        dizi[son] = eleman;         
        elemanSayisi++;
    }

    public Object Dequeue() {
        if (isEmpty()) return null;

        Object eleman = dizi[bas];
        dizi[bas] = null;
        bas = (bas + 1) % kapasite;
        elemanSayisi--;

        if (elemanSayisi > 0 && elemanSayisi < kapasite / 2 && kapasite > 2) {
            Resize(Math.max(2, kapasite / 2));
        }

        return eleman;
    }
   
    public Object Peek() {
        if (isEmpty()) return null;
        return dizi[bas];
    }

    public Object donustur(String veri) {
        if (veri.startsWith("'") && veri.endsWith("'") && veri.length() == 3) {
            return veri.charAt(1);
        }
        try {
            if (veri.contains(".")) return Double.parseDouble(veri);
            return Integer.parseInt(veri);
        } catch (NumberFormatException e) {
            return veri;
        }
    }

    private String formatEleman(Object eleman) {
        if (eleman instanceof Character) {
            return "‘" + eleman + "’";
        }
        return eleman.toString();
    }

    public void Kuyrugu_yazdir() {
        System.out.print("Kapasite:" + kapasite + " Eleman Sayısı:" + elemanSayisi + " Başı ");

        if (elemanSayisi == 0) {
            System.out.println(" Sonu");
            return;
        }

        for (int i = 0; i < elemanSayisi; i++) {
            System.out.print(formatEleman(dizi[(bas + i) % kapasite]));
            if (i < elemanSayisi - 1)
                System.out.print(", ");
        }
        System.out.println(" Sonu");
    }
}
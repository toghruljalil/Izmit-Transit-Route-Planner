import java.util.Scanner;
import java.util.List;

public class Main {
    static String yolcuTipi;
    static float indirim;
    static float bakiye;
    public static void main(String[] args) {

        String baslangic;
        String hedef;
        String baslangic_durak;
        String hedef_durak;
        String odemeYontemi;
        double[] taksiRotasi;
        double[] baslangic_kordinat;
        double[] hedef_kordinat;
        float[] rota_detaylari;
        StringBuilder Rota = new StringBuilder();
        StringBuilder Rota2 = new StringBuilder();
        StringBuilder Rota3 = new StringBuilder();
        String Rotastr;
        String Rotastr2;
        String Rotastr3;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Suanki konumunuzu giriniz : ");
        baslangic = scanner.nextLine();
        System.out.println("Hedef konumunuzu giriniz : ");
        hedef = scanner.nextLine();

        String filePath = "C:\\Users\\USER\\Desktop\\Proje\\data.json";
        Graph graph = JsonReader.durakBilgileriniOku(filePath);

        baslangic_kordinat = LocationFinder.getCoordinates(baslangic);
        hedef_kordinat = LocationFinder.getCoordinates(hedef);

        System.out.println("Odeme Yontemi giriniz : ");
        odemeYontemi = scanner.nextLine().toLowerCase();

        if(OdemeHesaplayici.odemeIndirimi(odemeYontemi) == 1)
        {
            System.out.println("Yolcu Tipini giriniz : ");
            yolcuTipi = scanner.nextLine().toLowerCase();
            Yolcu yolcu = switch (yolcuTipi) {
                case "ogrenci" -> new Yolcu(new OgrenciIndirimi());
                case "yasli" -> new Yolcu(new YasliIndirimi());
                case "ogretmen" -> new Yolcu(new OgretmenIndirimi());
                default -> new Yolcu(new NormalYolcuIndirimi());
            };
            indirim = yolcu.getIndirimCarpani();
            String format = String.format("%.1f", yolcu.getIndirimOrani());
            Rota.append("\nUygulanacak İndirim : %").append(format).append(" (").append(yolcuTipi).append(")");
            Rota2.append("\nUygulanacak İndirim : %").append(format).append(" (").append(yolcuTipi).append(")");
            Rota3.append("\nUygulanacak İndirim : %").append(format).append(" (").append(yolcuTipi).append(")");
            System.out.println("\nUygulanacak İndirim : %" + format + " (" + yolcuTipi + ")");
        }
        else if(OdemeHesaplayici.odemeIndirimi(odemeYontemi) == 0)
        {
            indirim = 1;
        }
        System.out.println("Bakiyenizi giriniz : ");
        bakiye = scanner.nextFloat();
        scanner.close();


        if (baslangic_kordinat != null && hedef_kordinat != null) {
            baslangic_durak = EnYakinDurak.findNearest(graph, baslangic_kordinat[0], baslangic_kordinat[1]);
            hedef_durak = EnYakinDurak.findNearest(graph, hedef_kordinat[0], hedef_kordinat[1]);

            if (baslangic_durak == null || hedef_durak == null) {
                System.err.println("ERROR: Baslangic veya hedef durak bulunamadı.");
                return;
            }

            System.out.println("\nBaslangic Konum: " + baslangic_durak);
            System.out.println("Enlem: " + baslangic_kordinat[0]);
            System.out.println("Boylam: " + baslangic_kordinat[1]);

            System.out.println("\nHedef Konum: " + hedef_durak);
            System.out.println("Enlem: " + hedef_kordinat[0]);
            System.out.println("Boylam: " + hedef_kordinat[1]);

        }
        else {
            System.err.println("ERROR: Geçersiz konum. Lütfen doğru bir başlangıç ve hedef konum girin.");
            return;
        }

        GraphNodes startNode = graph.getNode(baslangic_durak);
        GraphNodes goalNode = graph.getNode(hedef_durak);
        List<GraphNodes> shortestPath = EnKisaRota.findShortestPath(startNode, goalNode);
        if(OdemeHesaplayici.odemeIndirimi(odemeYontemi) == 2)
        {
            taksiRotasi = TaksiRota.UcretHesapla(baslangic_kordinat[0],baslangic_kordinat[1],hedef_kordinat[0],hedef_kordinat[1]);
            System.out.printf("Taksi Rotasi : \n Toplam Mesafe : %.2f km\n Toplam Sure : %.0f dakika\n Toplam Ucret : %.2f", taksiRotasi[0], taksiRotasi[1], taksiRotasi[2]);
            String format = String.format("Taksi Rotasi : \n Toplam Mesafe : %.2f km\n Toplam Sure : %.0f dakika\n Toplam Ucret : %.2f", taksiRotasi[0], taksiRotasi[1], taksiRotasi[2]);
            MapWiew.gorsellestir(baslangic_kordinat, hedef_kordinat,shortestPath, format, "Boş", "Boş",true);
            return;
        }

        rota_detaylari = EnKisaRota.PathDetails(shortestPath);
        System.out.println("\nEn kısa rota:");
        Rota.append("\nEn Kısa Rota : \n");
        Rota.append(printRouteDetails(rota_detaylari, shortestPath, graph, baslangic_kordinat, hedef_kordinat));
        Rotastr = Rota.toString();

        List<GraphNodes> cheapestPath = EnUcuzRota.findCheapestPath(startNode, goalNode);
        rota_detaylari = EnUcuzRota.PathDetails(cheapestPath);
        System.out.println("\nEn ucuz rota:");
        Rota2.append("\nEn ucuz Rota : \n");
        Rota2.append(printRouteDetails(rota_detaylari, cheapestPath, graph, baslangic_kordinat, hedef_kordinat));
        Rotastr2 = Rota2.toString();

        List<GraphNodes> fastestPath = EnHizliRota.findFastestPath(startNode, goalNode);
        rota_detaylari = EnHizliRota.PathDetails(fastestPath);
        System.out.println("\nEn hizli rota:");
        Rota3.append("\nEn hizli Rota : \n");
        Rota3.append(printRouteDetails(rota_detaylari, fastestPath, graph, baslangic_kordinat, hedef_kordinat));
        Rotastr3 = Rota3.toString();
        MapWiew.gorsellestir(baslangic_kordinat, hedef_kordinat, shortestPath, Rotastr, Rotastr2, Rotastr3,false);
    }

    public static StringBuilder printRouteDetails(float[] rota_detaylari, List<GraphNodes> Route, Graph graph, double[] baslangic_kordinat, double[] hedef_kordinat) {
        StringBuilder sb = new StringBuilder();
        double[] diger_detaylar_baslangic;
        double[] diger_detaylar_hedef;
        diger_detaylar_baslangic = EnYakinDuragaRota.TaksimiYayami(graph, baslangic_kordinat, sb);
        for (GraphNodes node : Route) {
            System.out.println(node.getID());
            sb.append(node.name).append("\n");
        }
        diger_detaylar_hedef = EnYakinDuragaRota.TaksimiYayami(graph, hedef_kordinat, sb);
        for (int i = 0; i < rota_detaylari.length; i++) {
            String format;
            if(i == 0) {
                format = String.format("%.2f km\n", (rota_detaylari[i] + diger_detaylar_baslangic[i] + diger_detaylar_hedef[i]));
                sb.append("Toplam Mesafe : ").append(format);
                System.out.println("Toplam Mesafe : " + format);
            } else if (i == 1) {
                format = String.format("%.0f dakika\n", (rota_detaylari[i] + diger_detaylar_baslangic[i] + diger_detaylar_hedef[i]));
                sb.append("Toplam Süre : ").append(format);
                System.out.println("Toplam Sure : " + format);
            } else if (i == 2) {
                if(bakiye - (rota_detaylari[i]  * indirim) >= 0){
                    format = String.format("%.2f TL\n", ((rota_detaylari[i]  * indirim) + diger_detaylar_baslangic[i] + diger_detaylar_hedef[i]));
                    sb.append("Toplam Ücret : ").append(format).append("Kalan bakiye: ").append(bakiye - (rota_detaylari[i]  * indirim) - diger_detaylar_baslangic[i] - diger_detaylar_hedef[i]).append(" TL");
                    System.out.println("Toplam Ucret : " + format);
                }
                else
                {
                    format = String.format("%.2f TL\n", ((rota_detaylari[i]  * indirim) + diger_detaylar_baslangic[i] + diger_detaylar_hedef[i]));
                    sb.append("Toplam Ücret : ").append(format).append("\nBakiyeniz yeterli değil!\nYolculuk için bakiyenizi arttırınız.");
                    System.out.println("Toplam Ucret : " + format);
                }
            }
        }
        return sb;
    }
}
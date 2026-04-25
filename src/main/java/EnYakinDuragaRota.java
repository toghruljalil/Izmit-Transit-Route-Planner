public class EnYakinDuragaRota {
    public static double[] TaksimiYayami(Graph graph, double[] mevcut_kordinat, StringBuilder sb)
    {
        double[] durak_kordinat = EnYakinDurak.findNearestCoordinats(graph, mevcut_kordinat[0],mevcut_kordinat[1]);
        double mesafe = DistanceCalculator.haversine(mevcut_kordinat[0], mevcut_kordinat[1], durak_kordinat[0], durak_kordinat[1]);
        if(mesafe > 3){
            return Taksi(mevcut_kordinat[0], mevcut_kordinat[1], durak_kordinat[0], durak_kordinat[1], sb);
        }
        else{
            return Yaya(mevcut_kordinat[0], mevcut_kordinat[1], durak_kordinat[0], durak_kordinat[1], sb);
        }
    }
    public static double[] Taksi(double lat1, double lon1, double lat2, double lon2, StringBuilder sb)
    {
        String format;
        double[] taksiRotasi = TaksiRota.UcretHesapla(lat1,lon1,lat2,lon2);
        format = String.format("Taksiye binin : \n Mesafe : %.2f km\n Süre : %.0f dakika\n Ücret : %.2f TL\n", taksiRotasi[0], taksiRotasi[1], taksiRotasi[2]);
        sb.append(format);
        System.out.printf("Taksiye binin : \n Mesafe : %.2f km\n Sure : %.0f dakika\n Ucret : %.2f TL\n", taksiRotasi[0], taksiRotasi[1], taksiRotasi[2]);
        return new double[]{taksiRotasi[0], taksiRotasi[1], taksiRotasi[2]};
    }
    public static double[] Yaya(double lat1, double lon1, double lat2, double lon2, StringBuilder sb)
    {
        String format;
        double[] yayaRotasi = YayaRota.RotaHesapla(lat1,lon1,lat2,lon2);
        format = String.format("Yürüyün : \n Mesafe : %.0f m\n Süre : %.0f dakika\n", yayaRotasi[0] * 1000, yayaRotasi[1]);
        sb.append(format);
        System.out.printf("Yuruyun : \n Mesafe : %.0f m\n Sure : %.0f dakika\n", yayaRotasi[0] * 1000, yayaRotasi[1]);
        return new double[]{yayaRotasi[0], yayaRotasi[1], 0};
    }
}

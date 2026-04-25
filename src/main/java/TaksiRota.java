public class TaksiRota {

    public static double[] UcretHesapla(double lat1, double lon1, double lat2, double lon2)
    {
        double mesafeBasinaUcret = 0;
        double acilisUcreti = 0;
        double[] veriler = JsonReader.taksiBilgileriniOku("C:\\Users\\USER\\Desktop\\Proje\\data.json");
        double ortalamaHiz = 50;// (km/saat)
        double mesafe = DistanceCalculator.haversine(lat1,lon1,lat2,lon2);
        double sure = mesafe / ortalamaHiz * 60;// (dakika)
        if(veriler != null)
        {
            mesafeBasinaUcret = veriler[1];
            acilisUcreti = veriler[0];
        }
        double ucret = acilisUcreti + mesafeBasinaUcret * mesafe;
        return new double[]{mesafe, sure, ucret};
    }
}

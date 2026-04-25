public class YayaRota {

    public static double[] RotaHesapla(double lat1, double lon1, double lat2, double lon2)
    {
        double ortalamaHiz = 5;// (m/san)
        double mesafe = DistanceCalculator.haversine(lat1,lon1,lat2,lon2);
        double sure = mesafe / ortalamaHiz * 60;// (dakika)
        return new double[]{mesafe, sure};
    }
}

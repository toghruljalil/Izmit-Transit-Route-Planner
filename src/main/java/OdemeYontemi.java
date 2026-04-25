import java.util.HashMap;
import java.util.Map;

abstract class OdemeYontemi {
    abstract int indirimMiktari();
}

class KentKart extends OdemeYontemi {
    public int indirimMiktari() {
        return 1;
    }
}

class KrediKarti extends OdemeYontemi {
    public int indirimMiktari() {
        return 0;
    }
}

class BankaKarti extends OdemeYontemi {
    public int indirimMiktari() {
        return 0;
    }
}

class Kart extends OdemeYontemi {
    public int indirimMiktari() {
        return 0;
    }
}

class Nakit extends OdemeYontemi {
    public int indirimMiktari() {
        return 2;
    }
}

class OdemeHesaplayici {
    private static final Map<String, OdemeYontemi> odemeYontemleri = new HashMap<>();

    static {
        odemeYontemleri.put("kent kart", new KentKart());
        odemeYontemleri.put("kredi karti", new KrediKarti());
        odemeYontemleri.put("banka karti", new BankaKarti());
        odemeYontemleri.put("kart", new Kart());
        odemeYontemleri.put("nakit", new Nakit());
    }

    public static int odemeIndirimi(String odemeYontemi) {
        return odemeYontemleri.getOrDefault(odemeYontemi.toLowerCase(), new Kart()).indirimMiktari();
    }
}

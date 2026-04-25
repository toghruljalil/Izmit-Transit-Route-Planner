public interface Indirim {
    float getIndirimCarpani();
}

class OgrenciIndirimi implements Indirim {
    public float getIndirimCarpani() {
        return 0.5f;
    }
}

class YasliIndirimi implements Indirim {
    public float getIndirimCarpani() {
        return 0.0f;
    }
}

class OgretmenIndirimi implements Indirim {
    public float getIndirimCarpani() {
        return 0.7f;
    }
}

class NormalYolcuIndirimi implements Indirim {
    public float getIndirimCarpani() {
        return 1f;
    }
}

class Yolcu {
    private final Indirim indirim;

    public Yolcu(Indirim indirim) {
        this.indirim = indirim;
    }

    public float getIndirimOrani() {
        return (1 - indirim.getIndirimCarpani()) * 100;
    }

    public float getIndirimCarpani() {
        return indirim.getIndirimCarpani();
    }
}

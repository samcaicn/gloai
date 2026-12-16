package jxl.biff.drawing;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BStoreContainer extends EscherContainer {
    private int numBlips;

    public BStoreContainer(EscherRecordData escherRecordData) {
        super(escherRecordData);
        this.numBlips = getInstance();
    }

    public void getDrawing(int i2) {
    }

    public int getNumBlips() {
        return this.numBlips;
    }

    public void setNumBlips(int i2) {
        this.numBlips = i2;
        setInstance(i2);
    }

    public BStoreContainer() {
        super(EscherRecordType.BSTORE_CONTAINER);
    }
}

package jxl.biff.drawing;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class EscherRecord {
    public static final int HEADER_LENGTH = 8;
    public EscherRecordData data;

    public EscherRecord(EscherRecordData escherRecordData) {
        this.data = escherRecordData;
    }

    public byte[] getBytes() {
        return this.data.getBytes();
    }

    public abstract byte[] getData();

    public final EscherStream getEscherStream() {
        return this.data.getEscherStream();
    }

    public final int getInstance() {
        return this.data.getInstance();
    }

    public int getLength() {
        return this.data.getLength() + 8;
    }

    public final int getPos() {
        return this.data.getPos();
    }

    public int getStreamLength() {
        return this.data.getStreamLength();
    }

    public EscherRecordType getType() {
        return this.data.getType();
    }

    public void setContainer(boolean z) {
        this.data.setContainer(z);
    }

    public final byte[] setHeaderData(byte[] bArr) {
        return this.data.setHeaderData(bArr);
    }

    public final void setInstance(int i2) {
        this.data.setInstance(i2);
    }

    public final void setVersion(int i2) {
        this.data.setVersion(i2);
    }

    public EscherRecord(EscherRecordType escherRecordType) {
        this.data = new EscherRecordData(escherRecordType);
    }
}

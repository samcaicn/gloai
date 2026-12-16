package jxl.write.biff;

import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class MMSRecord extends WritableRecordData {
    private byte[] data;
    private byte numMenuItemsAdded;
    private byte numMenuItemsDeleted;

    public MMSRecord(int i2, int i3) {
        super(Type.MMS);
        byte b = (byte) i2;
        this.numMenuItemsAdded = b;
        byte b2 = (byte) i3;
        this.numMenuItemsDeleted = b2;
        this.data = r0;
        byte[] bArr = {b, b2};
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}

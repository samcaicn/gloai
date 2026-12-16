package jxl.write.biff;

import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Prot4RevPassRecord extends WritableRecordData {
    private byte[] data;

    public Prot4RevPassRecord() {
        super(Type.PROT4REVPASS);
        this.data = new byte[2];
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}

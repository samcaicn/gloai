package jxl.write.biff;

import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class PLSRecord extends WritableRecordData {
    private byte[] data;

    public PLSRecord(jxl.read.biff.PLSRecord pLSRecord) {
        super(Type.PLS);
        this.data = pLSRecord.getData();
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }

    public PLSRecord(PLSRecord pLSRecord) {
        super(Type.PLS);
        byte[] bArr = new byte[pLSRecord.data.length];
        this.data = bArr;
        System.arraycopy(pLSRecord.data, 0, bArr, 0, bArr.length);
    }
}

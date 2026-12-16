package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class SCLRecord extends WritableRecordData {
    private int zoomFactor;

    public SCLRecord(int i2) {
        super(Type.SCL);
        this.zoomFactor = i2;
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = new byte[4];
        IntegerHelper.getTwoBytes(this.zoomFactor, bArr, 0);
        IntegerHelper.getTwoBytes(100, bArr, 2);
        return bArr;
    }
}

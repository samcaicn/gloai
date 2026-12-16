package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class TabIdRecord extends WritableRecordData {
    private byte[] data;

    public TabIdRecord(int i2) {
        super(Type.TABID);
        this.data = new byte[i2 * 2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 + 1;
            IntegerHelper.getTwoBytes(i4, this.data, i3 * 2);
            i3 = i4;
        }
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}

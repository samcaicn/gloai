package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class HorizontalPageBreaksRecord extends WritableRecordData {
    private int[] rowBreaks;

    public HorizontalPageBreaksRecord(int[] iArr) {
        super(Type.HORIZONTALPAGEBREAKS);
        this.rowBreaks = iArr;
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        int[] iArr = this.rowBreaks;
        int i2 = 2;
        byte[] bArr = new byte[(iArr.length * 6) + 2];
        int i3 = 0;
        IntegerHelper.getTwoBytes(iArr.length, bArr, 0);
        while (true) {
            int[] iArr2 = this.rowBreaks;
            if (i3 >= iArr2.length) {
                return bArr;
            }
            IntegerHelper.getTwoBytes(iArr2[i3], bArr, i2);
            IntegerHelper.getTwoBytes(255, bArr, i2 + 4);
            i2 += 6;
            i3++;
        }
    }
}

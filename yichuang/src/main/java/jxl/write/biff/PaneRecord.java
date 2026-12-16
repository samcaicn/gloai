package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class PaneRecord extends WritableRecordData {
    private static final int bottomLeftPane = 2;
    private static final int bottomRightPane = 0;
    private static final int topLeftPane = 3;
    private static final int topRightPane = 1;
    private int columnsVisible;
    private int rowsVisible;

    public PaneRecord(int i2, int i3) {
        super(Type.PANE);
        this.rowsVisible = i3;
        this.columnsVisible = i2;
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = new byte[10];
        int i2 = 0;
        IntegerHelper.getTwoBytes(this.columnsVisible, bArr, 0);
        IntegerHelper.getTwoBytes(this.rowsVisible, bArr, 2);
        int i3 = this.rowsVisible;
        if (i3 > 0) {
            IntegerHelper.getTwoBytes(i3, bArr, 4);
        }
        int i4 = this.columnsVisible;
        if (i4 > 0) {
            IntegerHelper.getTwoBytes(i4, bArr, 6);
        }
        int i5 = this.rowsVisible;
        if (i5 > 0 && this.columnsVisible == 0) {
            i2 = 2;
        } else if (i5 == 0 && this.columnsVisible > 0) {
            i2 = 1;
        } else if (i5 <= 0 || this.columnsVisible <= 0) {
            i2 = 3;
        }
        IntegerHelper.getTwoBytes(i2, bArr, 8);
        return bArr;
    }
}

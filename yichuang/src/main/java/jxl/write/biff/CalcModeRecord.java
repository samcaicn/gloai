package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class CalcModeRecord extends WritableRecordData {
    private CalcMode calculationMode;
    public static CalcMode manual = new CalcMode(0);
    public static CalcMode automatic = new CalcMode(1);
    public static CalcMode automaticNoTables = new CalcMode(-1);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class CalcMode {
        public int value;

        public CalcMode(int i2) {
            this.value = i2;
        }
    }

    public CalcModeRecord(CalcMode calcMode) {
        super(Type.CALCMODE);
        this.calculationMode = calcMode;
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = new byte[2];
        IntegerHelper.getTwoBytes(this.calculationMode.value, bArr, 0);
        return bArr;
    }
}

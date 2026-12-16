package jxl.write;

import jxl.format.CellFormat;
import jxl.write.biff.FormulaRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Formula extends FormulaRecord implements WritableCell {
    public Formula(int i2, int i3, String str) {
        super(i2, i3, str);
    }

    @Override // jxl.write.biff.FormulaRecord, jxl.write.WritableCell
    public WritableCell copyTo(int i2, int i3) {
        return new Formula(i2, i3, this);
    }

    public Formula(int i2, int i3, String str, CellFormat cellFormat) {
        super(i2, i3, str, cellFormat);
    }

    public Formula(int i2, int i3, Formula formula) {
        super(i2, i3, formula);
    }
}

package jxl.write;

import jxl.NumberCell;
import jxl.format.CellFormat;
import jxl.write.biff.NumberRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Number extends NumberRecord implements WritableCell, NumberCell {
    public Number(int i2, int i3, double d) {
        super(i2, i3, d);
    }

    @Override // jxl.write.WritableCell
    public WritableCell copyTo(int i2, int i3) {
        return new Number(i2, i3, this);
    }

    @Override // jxl.write.biff.NumberRecord
    public void setValue(double d) {
        super.setValue(d);
    }

    public Number(int i2, int i3, double d, CellFormat cellFormat) {
        super(i2, i3, d, cellFormat);
    }

    public Number(NumberCell numberCell) {
        super(numberCell);
    }

    public Number(int i2, int i3, Number number) {
        super(i2, i3, number);
    }
}

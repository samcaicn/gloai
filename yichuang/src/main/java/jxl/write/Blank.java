package jxl.write;

import jxl.Cell;
import jxl.format.CellFormat;
import jxl.write.biff.BlankRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Blank extends BlankRecord implements WritableCell {
    public Blank(int i2, int i3) {
        super(i2, i3);
    }

    @Override // jxl.write.WritableCell
    public WritableCell copyTo(int i2, int i3) {
        return new Blank(i2, i3, this);
    }

    public Blank(int i2, int i3, CellFormat cellFormat) {
        super(i2, i3, cellFormat);
    }

    public Blank(Cell cell) {
        super(cell);
    }

    public Blank(int i2, int i3, Blank blank) {
        super(i2, i3, blank);
    }
}

package jxl.write.biff;

import common.Logger;
import jxl.Cell;
import jxl.CellType;
import jxl.biff.Type;
import jxl.format.CellFormat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class BlankRecord extends CellValue {
    public static /* synthetic */ Class class$jxl$write$biff$BlankRecord;
    private static Logger logger;

    static {
        Class cls = class$jxl$write$biff$BlankRecord;
        if (cls == null) {
            cls = class$("jxl.write.biff.BlankRecord");
            class$jxl$write$biff$BlankRecord = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public BlankRecord(int i2, int i3) {
        super(Type.BLANK, i2, i3);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // jxl.Cell
    public String getContents() {
        return "";
    }

    @Override // jxl.Cell
    public CellType getType() {
        return CellType.EMPTY;
    }

    public BlankRecord(int i2, int i3, CellFormat cellFormat) {
        super(Type.BLANK, i2, i3, cellFormat);
    }

    public BlankRecord(Cell cell) {
        super(Type.BLANK, cell);
    }

    public BlankRecord(int i2, int i3, BlankRecord blankRecord) {
        super(Type.BLANK, i2, i3, blankRecord);
    }
}

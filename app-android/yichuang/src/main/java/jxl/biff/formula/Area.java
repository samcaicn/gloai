package jxl.biff.formula;

import common.Assert;
import common.Logger;
import jxl.biff.CellReferenceHelper;
import jxl.biff.IntegerHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Area extends Operand implements ParsedThing {
    public static /* synthetic */ Class class$jxl$biff$formula$Area;
    private static Logger logger;
    private int columnFirst;
    private boolean columnFirstRelative;
    private int columnLast;
    private boolean columnLastRelative;
    private int rowFirst;
    private boolean rowFirstRelative;
    private int rowLast;
    private boolean rowLastRelative;

    static {
        Class cls = class$jxl$biff$formula$Area;
        if (cls == null) {
            cls = class$("jxl.biff.formula.Area");
            class$jxl$biff$formula$Area = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public Area() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void adjustRelativeCellReferences(int i2, int i3) {
        if (this.columnFirstRelative) {
            this.columnFirst += i2;
        }
        if (this.columnLastRelative) {
            this.columnLast += i2;
        }
        if (this.rowFirstRelative) {
            this.rowFirst += i3;
        }
        if (this.rowLastRelative) {
            this.rowLast += i3;
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void columnInserted(int i2, int i3, boolean z) {
        if (z) {
            int i4 = this.columnFirst;
            if (i3 <= i4) {
                this.columnFirst = i4 + 1;
            }
            int i5 = this.columnLast;
            if (i3 <= i5) {
                this.columnLast = i5 + 1;
            }
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void columnRemoved(int i2, int i3, boolean z) {
        if (z) {
            int i4 = this.columnFirst;
            if (i3 < i4) {
                this.columnFirst = i4 - 1;
            }
            int i5 = this.columnLast;
            if (i3 <= i5) {
                this.columnLast = i5 - 1;
            }
        }
    }

    @Override // jxl.biff.formula.ParseItem
    public byte[] getBytes() {
        byte[] bArr = new byte[9];
        bArr[0] = !useAlternateCode() ? Token.AREA.getCode() : Token.AREA.getCode2();
        IntegerHelper.getTwoBytes(this.rowFirst, bArr, 1);
        IntegerHelper.getTwoBytes(this.rowLast, bArr, 3);
        int i2 = this.columnFirst;
        if (this.rowFirstRelative) {
            i2 |= 32768;
        }
        if (this.columnFirstRelative) {
            i2 |= 16384;
        }
        IntegerHelper.getTwoBytes(i2, bArr, 5);
        int i3 = this.columnLast;
        if (this.rowLastRelative) {
            i3 |= 32768;
        }
        if (this.columnLastRelative) {
            i3 |= 16384;
        }
        IntegerHelper.getTwoBytes(i3, bArr, 7);
        return bArr;
    }

    public int getFirstColumn() {
        return this.columnFirst;
    }

    public int getFirstRow() {
        return this.rowFirst;
    }

    public int getLastColumn() {
        return this.columnLast;
    }

    public int getLastRow() {
        return this.rowLast;
    }

    @Override // jxl.biff.formula.ParseItem
    public void getString(StringBuffer stringBuffer) {
        CellReferenceHelper.getCellReference(this.columnFirst, this.rowFirst, stringBuffer);
        stringBuffer.append(':');
        CellReferenceHelper.getCellReference(this.columnLast, this.rowLast, stringBuffer);
    }

    @Override // jxl.biff.formula.ParsedThing
    public int read(byte[] bArr, int i2) {
        this.rowFirst = IntegerHelper.getInt(bArr[i2], bArr[i2 + 1]);
        this.rowLast = IntegerHelper.getInt(bArr[i2 + 2], bArr[i2 + 3]);
        int i3 = IntegerHelper.getInt(bArr[i2 + 4], bArr[i2 + 5]);
        this.columnFirst = i3 & 255;
        this.columnFirstRelative = (i3 & 16384) != 0;
        this.rowFirstRelative = (i3 & 32768) != 0;
        int i4 = IntegerHelper.getInt(bArr[i2 + 6], bArr[i2 + 7]);
        this.columnLast = i4 & 255;
        this.columnLastRelative = (i4 & 16384) != 0;
        this.rowLastRelative = (i4 & 32768) != 0;
        return 8;
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void rowInserted(int i2, int i3, boolean z) {
        if (z) {
            int i4 = this.rowFirst;
            if (i3 <= i4) {
                this.rowFirst = i4 + 1;
            }
            int i5 = this.rowLast;
            if (i3 <= i5) {
                this.rowLast = i5 + 1;
            }
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void rowRemoved(int i2, int i3, boolean z) {
        if (z) {
            int i4 = this.rowFirst;
            if (i3 < i4) {
                this.rowFirst = i4 - 1;
            }
            int i5 = this.rowLast;
            if (i3 <= i5) {
                this.rowLast = i5 - 1;
            }
        }
    }

    public Area(String str) {
        int indexOf = str.indexOf(":");
        Assert.verify(indexOf != -1);
        String substring = str.substring(0, indexOf);
        String substring2 = str.substring(indexOf + 1);
        this.columnFirst = CellReferenceHelper.getColumn(substring);
        this.rowFirst = CellReferenceHelper.getRow(substring);
        this.columnLast = CellReferenceHelper.getColumn(substring2);
        this.rowLast = CellReferenceHelper.getRow(substring2);
        this.columnFirstRelative = CellReferenceHelper.isColumnRelative(substring);
        this.rowFirstRelative = CellReferenceHelper.isRowRelative(substring);
        this.columnLastRelative = CellReferenceHelper.isColumnRelative(substring2);
        this.rowLastRelative = CellReferenceHelper.isRowRelative(substring2);
    }
}

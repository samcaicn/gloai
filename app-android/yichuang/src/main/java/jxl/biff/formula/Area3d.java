package jxl.biff.formula;

import common.Assert;
import common.Logger;
import jxl.biff.CellReferenceHelper;
import jxl.biff.IntegerHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Area3d extends Operand implements ParsedThing {
    public static /* synthetic */ Class class$jxl$biff$formula$Area3d;
    private static Logger logger;
    private int columnFirst;
    private boolean columnFirstRelative;
    private int columnLast;
    private boolean columnLastRelative;
    private int rowFirst;
    private boolean rowFirstRelative;
    private int rowLast;
    private boolean rowLastRelative;
    private int sheet;
    private ExternalSheet workbook;

    static {
        Class cls = class$jxl$biff$formula$Area3d;
        if (cls == null) {
            cls = class$("jxl.biff.formula.Area3d");
            class$jxl$biff$formula$Area3d = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public Area3d(ExternalSheet externalSheet) {
        this.workbook = externalSheet;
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
        if (i2 != this.sheet) {
            return;
        }
        int i4 = this.columnFirst;
        if (i4 >= i3) {
            this.columnFirst = i4 + 1;
        }
        int i5 = this.columnLast;
        if (i5 >= i3) {
            this.columnLast = i5 + 1;
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void columnRemoved(int i2, int i3, boolean z) {
        if (i2 != this.sheet) {
            return;
        }
        int i4 = this.columnFirst;
        if (i3 < i4) {
            this.columnFirst = i4 - 1;
        }
        int i5 = this.columnLast;
        if (i3 <= i5) {
            this.columnLast = i5 - 1;
        }
    }

    @Override // jxl.biff.formula.ParseItem
    public byte[] getBytes() {
        byte[] bArr = new byte[11];
        bArr[0] = Token.AREA3D.getCode();
        IntegerHelper.getTwoBytes(this.sheet, bArr, 1);
        IntegerHelper.getTwoBytes(this.rowFirst, bArr, 3);
        IntegerHelper.getTwoBytes(this.rowLast, bArr, 5);
        int i2 = this.columnFirst;
        if (this.rowFirstRelative) {
            i2 |= 32768;
        }
        if (this.columnFirstRelative) {
            i2 |= 16384;
        }
        IntegerHelper.getTwoBytes(i2, bArr, 7);
        int i3 = this.columnLast;
        if (this.rowLastRelative) {
            i3 |= 32768;
        }
        if (this.columnLastRelative) {
            i3 |= 16384;
        }
        IntegerHelper.getTwoBytes(i3, bArr, 9);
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
        CellReferenceHelper.getCellReference(this.sheet, this.columnFirst, this.rowFirst, this.workbook, stringBuffer);
        stringBuffer.append(':');
        CellReferenceHelper.getCellReference(this.columnLast, this.rowLast, stringBuffer);
    }

    @Override // jxl.biff.formula.ParsedThing
    public int read(byte[] bArr, int i2) {
        this.sheet = IntegerHelper.getInt(bArr[i2], bArr[i2 + 1]);
        this.rowFirst = IntegerHelper.getInt(bArr[i2 + 2], bArr[i2 + 3]);
        this.rowLast = IntegerHelper.getInt(bArr[i2 + 4], bArr[i2 + 5]);
        int i3 = IntegerHelper.getInt(bArr[i2 + 6], bArr[i2 + 7]);
        this.columnFirst = i3 & 255;
        this.columnFirstRelative = (i3 & 16384) != 0;
        this.rowFirstRelative = (i3 & 32768) != 0;
        int i4 = IntegerHelper.getInt(bArr[i2 + 8], bArr[i2 + 9]);
        this.columnLast = i4 & 255;
        this.columnLastRelative = (i4 & 16384) != 0;
        this.rowLastRelative = (i4 & 32768) != 0;
        return 10;
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void rowInserted(int i2, int i3, boolean z) {
        if (i2 != this.sheet) {
            return;
        }
        int i4 = this.rowFirst;
        if (i3 <= i4) {
            this.rowFirst = i4 + 1;
        }
        int i5 = this.rowLast;
        if (i3 <= i5) {
            this.rowLast = i5 + 1;
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void rowRemoved(int i2, int i3, boolean z) {
        if (i2 != this.sheet) {
            return;
        }
        int i4 = this.rowFirst;
        if (i3 < i4) {
            this.rowFirst = i4 - 1;
        }
        int i5 = this.rowLast;
        if (i3 <= i5) {
            this.rowLast = i5 - 1;
        }
    }

    public Area3d(String str, ExternalSheet externalSheet) {
        this.workbook = externalSheet;
        int lastIndexOf = str.lastIndexOf(":");
        Assert.verify(lastIndexOf != -1);
        str.substring(0, lastIndexOf);
        String substring = str.substring(lastIndexOf + 1);
        int indexOf = str.indexOf(33);
        String substring2 = str.substring(indexOf + 1, lastIndexOf);
        this.columnFirst = CellReferenceHelper.getColumn(substring2);
        this.rowFirst = CellReferenceHelper.getRow(substring2);
        String substring3 = str.substring(0, indexOf);
        substring3.lastIndexOf(93);
        if (substring3.charAt(0) == '\'' && substring3.charAt(substring3.length() - 1) == '\'') {
            substring3 = substring3.substring(1, substring3.length() - 1);
        }
        int externalSheetIndex = externalSheet.getExternalSheetIndex(substring3);
        this.sheet = externalSheetIndex;
        if (externalSheetIndex >= 0) {
            this.columnLast = CellReferenceHelper.getColumn(substring);
            this.rowLast = CellReferenceHelper.getRow(substring);
            this.columnFirstRelative = true;
            this.rowFirstRelative = true;
            this.columnLastRelative = true;
            this.rowLastRelative = true;
            return;
        }
        throw new FormulaException(FormulaException.sheetRefNotFound, substring3);
    }
}

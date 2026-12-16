package jxl.biff.formula;

import common.Logger;
import jxl.Cell;
import jxl.biff.CellReferenceHelper;
import jxl.biff.IntegerHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class CellReference extends Operand implements ParsedThing {
    public static /* synthetic */ Class class$jxl$biff$formula$CellReference;
    private static Logger logger;
    private int column;
    private boolean columnRelative;
    private Cell relativeTo;
    private int row;
    private boolean rowRelative;

    static {
        Class cls = class$jxl$biff$formula$CellReference;
        if (cls == null) {
            cls = class$("jxl.biff.formula.CellReference");
            class$jxl$biff$formula$CellReference = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public CellReference(Cell cell) {
        this.relativeTo = cell;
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
        if (this.columnRelative) {
            this.column += i2;
        }
        if (this.rowRelative) {
            this.row += i3;
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void columnInserted(int i2, int i3, boolean z) {
        int i4;
        if (z && (i4 = this.column) >= i3) {
            this.column = i4 + 1;
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void columnRemoved(int i2, int i3, boolean z) {
        int i4;
        if (z && (i4 = this.column) >= i3) {
            this.column = i4 - 1;
        }
    }

    @Override // jxl.biff.formula.ParseItem
    public byte[] getBytes() {
        byte[] bArr = new byte[5];
        bArr[0] = !useAlternateCode() ? Token.REF.getCode() : Token.REF.getCode2();
        IntegerHelper.getTwoBytes(this.row, bArr, 1);
        int i2 = this.column;
        if (this.rowRelative) {
            i2 |= 32768;
        }
        if (this.columnRelative) {
            i2 |= 16384;
        }
        IntegerHelper.getTwoBytes(i2, bArr, 3);
        return bArr;
    }

    public int getColumn() {
        return this.column;
    }

    public int getRow() {
        return this.row;
    }

    @Override // jxl.biff.formula.ParseItem
    public void getString(StringBuffer stringBuffer) {
        CellReferenceHelper.getCellReference(this.column, !this.columnRelative, this.row, !this.rowRelative, stringBuffer);
    }

    @Override // jxl.biff.formula.ParsedThing
    public int read(byte[] bArr, int i2) {
        this.row = IntegerHelper.getInt(bArr[i2], bArr[i2 + 1]);
        int i3 = IntegerHelper.getInt(bArr[i2 + 2], bArr[i2 + 3]);
        this.column = i3 & 255;
        this.columnRelative = (i3 & 16384) != 0;
        this.rowRelative = (i3 & 32768) != 0;
        return 4;
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void rowInserted(int i2, int i3, boolean z) {
        int i4;
        if (z && (i4 = this.row) >= i3) {
            this.row = i4 + 1;
        }
    }

    @Override // jxl.biff.formula.Operand, jxl.biff.formula.ParseItem
    public void rowRemoved(int i2, int i3, boolean z) {
        int i4;
        if (z && (i4 = this.row) >= i3) {
            this.row = i4 - 1;
        }
    }

    public CellReference() {
    }

    public CellReference(String str) {
        this.column = CellReferenceHelper.getColumn(str);
        this.row = CellReferenceHelper.getRow(str);
        this.columnRelative = CellReferenceHelper.isColumnRelative(str);
        this.rowRelative = CellReferenceHelper.isRowRelative(str);
    }
}

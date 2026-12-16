package jxl.read.biff;

import common.Assert;
import common.Logger;
import jxl.CellType;
import jxl.LabelCell;
import jxl.StringFormulaCell;
import jxl.WorkbookSettings;
import jxl.biff.FormattingRecords;
import jxl.biff.FormulaData;
import jxl.biff.IntegerHelper;
import jxl.biff.StringHelper;
import jxl.biff.Type;
import jxl.biff.WorkbookMethods;
import jxl.biff.formula.ExternalSheet;
import jxl.biff.formula.FormulaException;
import jxl.biff.formula.FormulaParser;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class SharedStringFormulaRecord extends BaseSharedFormulaRecord implements LabelCell, FormulaData, StringFormulaCell {
    public static /* synthetic */ Class class$jxl$read$biff$SharedStringFormulaRecord;
    private static Logger logger;
    private String value;

    static {
        Class cls = class$jxl$read$biff$SharedStringFormulaRecord;
        if (cls == null) {
            cls = class$("jxl.read.biff.SharedStringFormulaRecord");
            class$jxl$read$biff$SharedStringFormulaRecord = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public SharedStringFormulaRecord(Record record, File file, FormattingRecords formattingRecords, ExternalSheet externalSheet, WorkbookMethods workbookMethods, SheetImpl sheetImpl, WorkbookSettings workbookSettings) {
        super(record, formattingRecords, externalSheet, workbookMethods, sheetImpl, file.getPos());
        int pos = file.getPos();
        int pos2 = file.getPos();
        Record next = file.next();
        boolean z = false;
        int i2 = 0;
        while (next.getType() != Type.STRING && i2 < 4) {
            next = file.next();
            i2++;
        }
        boolean z2 = i2 < 4;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(" @ ");
        stringBuffer.append(pos);
        Assert.verify(z2, stringBuffer.toString());
        byte[] data = next.getData();
        int i3 = IntegerHelper.getInt(data[0], data[1]);
        int i4 = 3;
        if (data.length == i3 + 2) {
            i4 = 2;
        } else if (data[2] == 1) {
            z = true;
        }
        if (!z) {
            this.value = StringHelper.getString(data, i3, i4, workbookSettings);
        } else {
            this.value = StringHelper.getUnicodeString(data, i3, i4);
        }
        file.setPos(pos2);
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
        return this.value;
    }

    @Override // jxl.biff.FormulaData
    public byte[] getFormulaData() {
        if (getSheet().getWorkbookBof().isBiff8()) {
            FormulaParser formulaParser = new FormulaParser(getTokens(), this, getExternalSheet(), getNameTable(), getSheet().getWorkbook().getSettings());
            formulaParser.parse();
            byte[] bytes = formulaParser.getBytes();
            int length = bytes.length + 22;
            byte[] bArr = new byte[length];
            IntegerHelper.getTwoBytes(getRow(), bArr, 0);
            IntegerHelper.getTwoBytes(getColumn(), bArr, 2);
            IntegerHelper.getTwoBytes(getXFIndex(), bArr, 4);
            bArr[6] = 0;
            bArr[12] = -1;
            bArr[13] = -1;
            System.arraycopy(bytes, 0, bArr, 22, bytes.length);
            IntegerHelper.getTwoBytes(bytes.length, bArr, 20);
            int i2 = length - 6;
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, 6, bArr2, 0, i2);
            return bArr2;
        }
        throw new FormulaException(FormulaException.biff8Supported);
    }

    @Override // jxl.LabelCell
    public String getString() {
        return this.value;
    }

    @Override // jxl.Cell
    public CellType getType() {
        return CellType.STRING_FORMULA;
    }
}

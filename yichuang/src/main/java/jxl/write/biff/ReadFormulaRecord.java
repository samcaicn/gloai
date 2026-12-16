package jxl.write.biff;

import common.Assert;
import common.Logger;
import jxl.CellReferenceHelper;
import jxl.CellType;
import jxl.FormulaCell;
import jxl.Sheet;
import jxl.biff.FormattingRecords;
import jxl.biff.FormulaData;
import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.formula.FormulaException;
import jxl.biff.formula.FormulaParser;
import jxl.write.WritableCell;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class ReadFormulaRecord extends CellValue implements FormulaData {
    public static /* synthetic */ Class class$jxl$write$biff$ReadFormulaRecord;
    private static Logger logger;
    private FormulaData formula;
    private FormulaParser parser;

    static {
        Class cls = class$jxl$write$biff$ReadFormulaRecord;
        if (cls == null) {
            cls = class$("jxl.write.biff.ReadFormulaRecord");
            class$jxl$write$biff$ReadFormulaRecord = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public ReadFormulaRecord(FormulaData formulaData) {
        super(Type.FORMULA, formulaData);
        this.formula = formulaData;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // jxl.write.biff.CellValue
    public void columnInserted(Sheet sheet, int i2, int i3) {
        try {
            if (this.parser == null) {
                byte[] formulaData = this.formula.getFormulaData();
                int length = formulaData.length - 16;
                byte[] bArr = new byte[length];
                System.arraycopy(formulaData, 16, bArr, 0, length);
                FormulaParser formulaParser = new FormulaParser(bArr, this, getSheet().getWorkbook(), getSheet().getWorkbook(), getSheet().getWorkbookSettings());
                this.parser = formulaParser;
                formulaParser.parse();
            }
            this.parser.columnInserted(i2, i3, sheet == getSheet());
        } catch (FormulaException e) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("cannot insert column within formula:  ");
            stringBuffer.append(e.getMessage());
            logger2.warn(stringBuffer.toString());
        }
    }

    @Override // jxl.write.biff.CellValue
    public void columnRemoved(Sheet sheet, int i2, int i3) {
        try {
            if (this.parser == null) {
                byte[] formulaData = this.formula.getFormulaData();
                int length = formulaData.length - 16;
                byte[] bArr = new byte[length];
                System.arraycopy(formulaData, 16, bArr, 0, length);
                FormulaParser formulaParser = new FormulaParser(bArr, this, getSheet().getWorkbook(), getSheet().getWorkbook(), getSheet().getWorkbookSettings());
                this.parser = formulaParser;
                formulaParser.parse();
            }
            this.parser.columnRemoved(i2, i3, sheet == getSheet());
        } catch (FormulaException e) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("cannot remove column within formula:  ");
            stringBuffer.append(e.getMessage());
            logger2.warn(stringBuffer.toString());
        }
    }

    @Override // jxl.write.WritableCell
    public WritableCell copyTo(int i2, int i3) {
        return new FormulaRecord(i2, i3, this);
    }

    @Override // jxl.Cell
    public String getContents() {
        return this.formula.getContents();
    }

    @Override // jxl.write.biff.CellValue, jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr;
        byte[] bArr2;
        FormulaParser formulaParser;
        byte[] data = super.getData();
        try {
            formulaParser = this.parser;
        } catch (FormulaException e) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(CellReferenceHelper.getCellReference(getColumn(), getRow()));
            stringBuffer.append(" ");
            stringBuffer.append(e.getMessage());
            logger2.warn(stringBuffer.toString());
            WritableWorkbookImpl workbook = getSheet().getWorkbook();
            if (this.formula.getType() == CellType.STRING_FORMULA) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("\"");
                stringBuffer2.append(getContents());
                stringBuffer2.append("\"");
                this.parser = new FormulaParser(stringBuffer2.toString(), workbook, workbook, workbook.getSettings());
            } else {
                this.parser = new FormulaParser(getContents(), workbook, workbook, workbook.getSettings());
            }
            try {
                this.parser.parse();
            } catch (FormulaException e2) {
                logger.warn(e2.getMessage());
                FormulaParser formulaParser2 = new FormulaParser("\"ERROR\"", workbook, workbook, workbook.getSettings());
                this.parser = formulaParser2;
                try {
                    formulaParser2.parse();
                } catch (FormulaException unused) {
                    Assert.verify(false);
                }
            }
            byte[] bytes = this.parser.getBytes();
            bArr = new byte[bytes.length + 16];
            IntegerHelper.getTwoBytes(bytes.length, bArr, 14);
            System.arraycopy(bytes, 0, bArr, 16, bytes.length);
        }
        if (formulaParser == null) {
            bArr2 = this.formula.getFormulaData();
            bArr2[8] = (byte) (bArr2[8] | 2);
            byte[] bArr3 = new byte[data.length + bArr2.length];
            System.arraycopy(data, 0, bArr3, 0, data.length);
            System.arraycopy(bArr2, 0, bArr3, data.length, bArr2.length);
            return bArr3;
        }
        byte[] bytes2 = formulaParser.getBytes();
        bArr = new byte[bytes2.length + 16];
        IntegerHelper.getTwoBytes(bytes2.length, bArr, 14);
        System.arraycopy(bytes2, 0, bArr, 16, bytes2.length);
        bArr2 = bArr;
        bArr2[8] = (byte) (bArr2[8] | 2);
        byte[] bArr32 = new byte[data.length + bArr2.length];
        System.arraycopy(data, 0, bArr32, 0, data.length);
        System.arraycopy(bArr2, 0, bArr32, data.length, bArr2.length);
        return bArr32;
    }

    public String getFormula() {
        return ((FormulaCell) this.formula).getFormula();
    }

    @Override // jxl.biff.FormulaData
    public byte[] getFormulaData() {
        byte[] formulaData = this.formula.getFormulaData();
        byte[] bArr = new byte[formulaData.length];
        System.arraycopy(formulaData, 0, bArr, 0, formulaData.length);
        bArr[8] = (byte) (bArr[8] | 2);
        return bArr;
    }

    public FormulaData getReadFormula() {
        return this.formula;
    }

    @Override // jxl.Cell
    public CellType getType() {
        return this.formula.getType();
    }

    @Override // jxl.write.biff.CellValue
    public void rowInserted(Sheet sheet, int i2, int i3) {
        try {
            if (this.parser == null) {
                byte[] formulaData = this.formula.getFormulaData();
                int length = formulaData.length - 16;
                byte[] bArr = new byte[length];
                System.arraycopy(formulaData, 16, bArr, 0, length);
                FormulaParser formulaParser = new FormulaParser(bArr, this, getSheet().getWorkbook(), getSheet().getWorkbook(), getSheet().getWorkbookSettings());
                this.parser = formulaParser;
                formulaParser.parse();
            }
            this.parser.rowInserted(i2, i3, sheet == getSheet());
        } catch (FormulaException e) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("cannot insert row within formula:  ");
            stringBuffer.append(e.getMessage());
            logger2.warn(stringBuffer.toString());
        }
    }

    @Override // jxl.write.biff.CellValue
    public void rowRemoved(Sheet sheet, int i2, int i3) {
        try {
            if (this.parser == null) {
                byte[] formulaData = this.formula.getFormulaData();
                int length = formulaData.length - 16;
                byte[] bArr = new byte[length];
                System.arraycopy(formulaData, 16, bArr, 0, length);
                FormulaParser formulaParser = new FormulaParser(bArr, this, getSheet().getWorkbook(), getSheet().getWorkbook(), getSheet().getWorkbookSettings());
                this.parser = formulaParser;
                formulaParser.parse();
            }
            this.parser.rowRemoved(i2, i3, sheet == getSheet());
        } catch (FormulaException e) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("cannot remove row within formula:  ");
            stringBuffer.append(e.getMessage());
            logger2.warn(stringBuffer.toString());
        }
    }

    @Override // jxl.write.biff.CellValue
    public void setCellDetails(FormattingRecords formattingRecords, SharedStrings sharedStrings, WritableSheetImpl writableSheetImpl) {
        super.setCellDetails(formattingRecords, sharedStrings, writableSheetImpl);
        writableSheetImpl.getWorkbook().addRCIRCell(this);
    }
}

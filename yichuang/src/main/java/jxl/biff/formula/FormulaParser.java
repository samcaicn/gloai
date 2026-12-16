package jxl.biff.formula;

import jxl.Cell;
import jxl.WorkbookSettings;
import jxl.biff.WorkbookMethods;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class FormulaParser {
    private Parser parser;

    public FormulaParser(byte[] bArr, Cell cell, ExternalSheet externalSheet, WorkbookMethods workbookMethods, WorkbookSettings workbookSettings) {
        if (externalSheet.getWorkbookBof() != null && !externalSheet.getWorkbookBof().isBiff8()) {
            throw new FormulaException(FormulaException.biff8Supported);
        }
        this.parser = new TokenFormulaParser(bArr, cell, externalSheet, workbookMethods, workbookSettings);
    }

    public void adjustRelativeCellReferences(int i2, int i3) {
        this.parser.adjustRelativeCellReferences(i2, i3);
    }

    public void columnInserted(int i2, int i3, boolean z) {
        this.parser.columnInserted(i2, i3, z);
    }

    public void columnRemoved(int i2, int i3, boolean z) {
        this.parser.columnRemoved(i2, i3, z);
    }

    public byte[] getBytes() {
        return this.parser.getBytes();
    }

    public String getFormula() {
        return this.parser.getFormula();
    }

    public void parse() {
        this.parser.parse();
    }

    public void rowInserted(int i2, int i3, boolean z) {
        this.parser.rowInserted(i2, i3, z);
    }

    public void rowRemoved(int i2, int i3, boolean z) {
        this.parser.rowRemoved(i2, i3, z);
    }

    public FormulaParser(String str, ExternalSheet externalSheet, WorkbookMethods workbookMethods, WorkbookSettings workbookSettings) {
        this.parser = new StringFormulaParser(str, externalSheet, workbookMethods, workbookSettings);
    }
}

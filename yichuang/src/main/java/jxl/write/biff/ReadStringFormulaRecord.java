package jxl.write.biff;

import jxl.StringFormulaCell;
import jxl.biff.FormulaData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class ReadStringFormulaRecord extends ReadFormulaRecord implements StringFormulaCell {
    public ReadStringFormulaRecord(FormulaData formulaData) {
        super(formulaData);
    }

    @Override // jxl.LabelCell
    public String getString() {
        return ((StringFormulaCell) getReadFormula()).getString();
    }
}

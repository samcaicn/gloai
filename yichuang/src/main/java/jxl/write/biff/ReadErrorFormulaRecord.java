package jxl.write.biff;

import jxl.ErrorFormulaCell;
import jxl.biff.FormulaData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class ReadErrorFormulaRecord extends ReadFormulaRecord implements ErrorFormulaCell {
    public ReadErrorFormulaRecord(FormulaData formulaData) {
        super(formulaData);
    }

    @Override // jxl.ErrorCell
    public int getErrorCode() {
        return ((ErrorFormulaCell) getReadFormula()).getErrorCode();
    }
}

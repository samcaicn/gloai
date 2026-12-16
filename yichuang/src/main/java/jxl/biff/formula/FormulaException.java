package jxl.biff.formula;

import jxl.JXLException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class FormulaException extends JXLException {
    public static FormulaMessage unrecognizedToken = new FormulaMessage("Unrecognized token");
    public static FormulaMessage unrecognizedFunction = new FormulaMessage("Unrecognized function");
    public static FormulaMessage biff8Supported = new FormulaMessage("Only biff8 formulas are supported");
    public static FormulaMessage lexicalError = new FormulaMessage("Lexical error:  ");
    public static FormulaMessage incorrectArguments = new FormulaMessage("Incorrect arguments supplied to function");
    public static FormulaMessage sheetRefNotFound = new FormulaMessage("Could not find sheet");
    public static FormulaMessage cellNameNotFound = new FormulaMessage("Could not find named cell");

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class FormulaMessage {
        public String message;

        public FormulaMessage(String str) {
            this.message = str;
        }
    }

    public FormulaException(FormulaMessage formulaMessage) {
        super(formulaMessage.message);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FormulaException(jxl.biff.formula.FormulaException.FormulaMessage r2, int r3) {
        /*
            r1 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            java.lang.String r2 = r2.message
            r0.append(r2)
            java.lang.String r2 = " "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jxl.biff.formula.FormulaException.<init>(jxl.biff.formula.FormulaException$FormulaMessage, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FormulaException(jxl.biff.formula.FormulaException.FormulaMessage r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            java.lang.String r2 = r2.message
            r0.append(r2)
            java.lang.String r2 = " "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jxl.biff.formula.FormulaException.<init>(jxl.biff.formula.FormulaException$FormulaMessage, java.lang.String):void");
    }
}

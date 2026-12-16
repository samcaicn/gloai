package jxl.biff.formula;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class GreaterEqual extends BinaryOperator implements ParsedThing {
    @Override // jxl.biff.formula.Operator
    public int getPrecedence() {
        return 5;
    }

    @Override // jxl.biff.formula.BinaryOperator
    public String getSymbol() {
        return ">=";
    }

    @Override // jxl.biff.formula.BinaryOperator
    public Token getToken() {
        return Token.GREATER_EQUAL;
    }
}

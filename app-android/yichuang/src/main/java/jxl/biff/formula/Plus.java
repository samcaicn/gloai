package jxl.biff.formula;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Plus extends StringOperator {
    @Override // jxl.biff.formula.StringOperator
    public Operator getBinaryOperator() {
        return new Add();
    }

    @Override // jxl.biff.formula.StringOperator
    public Operator getUnaryOperator() {
        return new UnaryPlus();
    }
}

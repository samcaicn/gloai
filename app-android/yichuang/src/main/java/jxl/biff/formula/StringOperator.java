package jxl.biff.formula;

import common.Assert;
import java.util.Stack;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class StringOperator extends Operator {
    @Override // jxl.biff.formula.ParseItem
    public void adjustRelativeCellReferences(int i2, int i3) {
        Assert.verify(false);
    }

    @Override // jxl.biff.formula.ParseItem
    public void columnInserted(int i2, int i3, boolean z) {
        Assert.verify(false);
    }

    @Override // jxl.biff.formula.ParseItem
    public void columnRemoved(int i2, int i3, boolean z) {
        Assert.verify(false);
    }

    public abstract Operator getBinaryOperator();

    @Override // jxl.biff.formula.ParseItem
    public byte[] getBytes() {
        Assert.verify(false);
        return null;
    }

    @Override // jxl.biff.formula.Operator
    public void getOperands(Stack stack) {
        Assert.verify(false);
    }

    @Override // jxl.biff.formula.Operator
    public int getPrecedence() {
        Assert.verify(false);
        return 0;
    }

    @Override // jxl.biff.formula.ParseItem
    public void getString(StringBuffer stringBuffer) {
        Assert.verify(false);
    }

    public abstract Operator getUnaryOperator();

    @Override // jxl.biff.formula.ParseItem
    public void rowInserted(int i2, int i3, boolean z) {
        Assert.verify(false);
    }

    @Override // jxl.biff.formula.ParseItem
    public void rowRemoved(int i2, int i3, boolean z) {
        Assert.verify(false);
    }
}

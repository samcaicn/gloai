package org.apache.xalan.templates;

import org.apache.xpath.ExpressionOwner;
import org.apache.xpath.XPathVisitor;
import org.apache.xpath.axes.LocPathIterator;
import org.apache.xpath.functions.FuncCurrent;
import org.apache.xpath.functions.FuncExtFunction;
import org.apache.xpath.functions.Function;
import org.apache.xpath.operations.Variable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class AbsPathChecker extends XPathVisitor {
    private boolean m_isAbs = true;

    public boolean checkAbsolute(LocPathIterator path) {
        this.m_isAbs = true;
        path.callVisitors(null, this);
        return this.m_isAbs;
    }

    @Override // org.apache.xpath.XPathVisitor
    public boolean visitFunction(ExpressionOwner owner, Function func) {
        if ((func instanceof FuncCurrent) || (func instanceof FuncExtFunction)) {
            this.m_isAbs = false;
            return true;
        }
        return true;
    }

    @Override // org.apache.xpath.XPathVisitor
    public boolean visitVariableRef(ExpressionOwner owner, Variable var) {
        this.m_isAbs = false;
        return true;
    }
}

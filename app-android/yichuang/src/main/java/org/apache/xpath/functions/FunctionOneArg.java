package org.apache.xpath.functions;

import java.util.Vector;
import org.apache.xalan.res.XSLMessages;
import org.apache.xpath.Expression;
import org.apache.xpath.ExpressionOwner;
import org.apache.xpath.XPathVisitor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FunctionOneArg extends Function implements ExpressionOwner {
    static final long serialVersionUID = -5180174180765609758L;
    Expression m_arg0;

    public Expression getArg0() {
        return this.m_arg0;
    }

    @Override // org.apache.xpath.functions.Function
    public void setArg(Expression arg, int argNum) throws WrongNumberArgsException {
        if (argNum == 0) {
            this.m_arg0 = arg;
            arg.exprSetParent(this);
        } else {
            reportWrongNumberArgs();
        }
    }

    @Override // org.apache.xpath.functions.Function
    public void checkNumberArgs(int argNum) throws WrongNumberArgsException {
        if (argNum != 1) {
            reportWrongNumberArgs();
        }
    }

    @Override // org.apache.xpath.functions.Function
    protected void reportWrongNumberArgs() throws WrongNumberArgsException {
        throw new WrongNumberArgsException(XSLMessages.createXPATHMessage("one", null));
    }

    @Override // org.apache.xpath.Expression
    public boolean canTraverseOutsideSubtree() {
        return this.m_arg0.canTraverseOutsideSubtree();
    }

    @Override // org.apache.xpath.Expression
    public void fixupVariables(Vector vars, int globalsSize) {
        if (this.m_arg0 != null) {
            this.m_arg0.fixupVariables(vars, globalsSize);
        }
    }

    @Override // org.apache.xpath.functions.Function
    public void callArgVisitors(XPathVisitor visitor) {
        if (this.m_arg0 != null) {
            this.m_arg0.callVisitors(this, visitor);
        }
    }

    @Override // org.apache.xpath.ExpressionOwner
    public Expression getExpression() {
        return this.m_arg0;
    }

    @Override // org.apache.xpath.ExpressionOwner
    public void setExpression(Expression exp) {
        exp.exprSetParent(this);
        this.m_arg0 = exp;
    }

    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    public boolean deepEquals(Expression expr) {
        if (super.deepEquals(expr)) {
            return this.m_arg0 != null ? ((FunctionOneArg) expr).m_arg0 != null && this.m_arg0.deepEquals(((FunctionOneArg) expr).m_arg0) : ((FunctionOneArg) expr).m_arg0 == null;
        }
        return false;
    }
}

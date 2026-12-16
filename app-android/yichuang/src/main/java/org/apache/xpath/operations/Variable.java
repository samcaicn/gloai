package org.apache.xpath.operations;

import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.templates.ElemVariable;
import org.apache.xml.utils.QName;
import org.apache.xml.utils.WrappedRuntimeException;
import org.apache.xpath.Expression;
import org.apache.xpath.ExpressionNode;
import org.apache.xpath.ExpressionOwner;
import org.apache.xpath.XPath;
import org.apache.xpath.XPathContext;
import org.apache.xpath.XPathVisitor;
import org.apache.xpath.axes.PathComponent;
import org.apache.xpath.axes.WalkerFactory;
import org.apache.xpath.objects.XNodeSet;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.res.XPATHErrorResources;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class Variable extends Expression implements PathComponent {
    static final java.lang.String PSUEDOVARNAMESPACE = "http://xml.apache.org/xalan/psuedovar";
    static final long serialVersionUID = -4334975375609297049L;
    protected int m_index;
    protected QName m_qname;
    private boolean m_fixUpWasCalled = false;
    protected boolean m_isGlobal = false;

    public void setIndex(int index) {
        this.m_index = index;
    }

    public int getIndex() {
        return this.m_index;
    }

    public void setIsGlobal(boolean isGlobal) {
        this.m_isGlobal = isGlobal;
    }

    public boolean getGlobal() {
        return this.m_isGlobal;
    }

    @Override // org.apache.xpath.Expression
    public void fixupVariables(Vector vars, int globalsSize) {
        this.m_fixUpWasCalled = true;
        vars.size();
        for (int i = vars.size() - 1; i >= 0; i--) {
            QName qn = (QName) vars.elementAt(i);
            if (qn.equals(this.m_qname)) {
                if (i < globalsSize) {
                    this.m_isGlobal = true;
                    this.m_index = i;
                    return;
                } else {
                    this.m_index = i - globalsSize;
                    return;
                }
            }
        }
        java.lang.String msg = XSLMessages.createXPATHMessage(XPATHErrorResources.ER_COULD_NOT_FIND_VAR, new Object[]{this.m_qname.toString()});
        TransformerException te = new TransformerException(msg, this);
        throw new WrappedRuntimeException(te);
    }

    public void setQName(QName qname) {
        this.m_qname = qname;
    }

    public QName getQName() {
        return this.m_qname;
    }

    @Override // org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        return execute(xctxt, false);
    }

    @Override // org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt, boolean destructiveOK) throws TransformerException {
        XObject result;
        xctxt.getNamespaceContext();
        if (this.m_fixUpWasCalled) {
            if (this.m_isGlobal) {
                result = xctxt.getVarStack().getGlobalVariable(xctxt, this.m_index, destructiveOK);
            } else {
                result = xctxt.getVarStack().getLocalVariable(xctxt, this.m_index, destructiveOK);
            }
        } else {
            result = xctxt.getVarStack().getVariableOrParam(xctxt, this.m_qname);
        }
        if (result == null) {
            warn(xctxt, XPATHErrorResources.WG_ILLEGAL_VARIABLE_REFERENCE, new Object[]{this.m_qname.getLocalPart()});
            XObject result2 = new XNodeSet(xctxt.getDTMManager());
            return result2;
        }
        return result;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003a, code lost:
    
        r2 = r3.getParentElem();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.apache.xalan.templates.ElemVariable getElemVariable() {
        /*
            r6 = this;
            r0 = 0
            org.apache.xpath.ExpressionNode r1 = r6.getExpressionOwner()
            if (r1 == 0) goto L4b
            boolean r2 = r1 instanceof org.apache.xalan.templates.ElemTemplateElement
            if (r2 == 0) goto L4b
            r2 = r1
            org.apache.xalan.templates.ElemTemplateElement r2 = (org.apache.xalan.templates.ElemTemplateElement) r2
            boolean r3 = r2 instanceof org.apache.xalan.templates.Stylesheet
            if (r3 != 0) goto L3f
        L12:
            if (r2 == 0) goto L3f
            org.w3c.dom.Node r3 = r2.getParentNode()
            boolean r3 = r3 instanceof org.apache.xalan.templates.Stylesheet
            if (r3 != 0) goto L3f
            r3 = r2
        L1d:
            org.apache.xalan.templates.ElemTemplateElement r4 = r2.getPreviousSiblingElem()
            r2 = r4
            if (r4 == 0) goto L3a
            boolean r4 = r2 instanceof org.apache.xalan.templates.ElemVariable
            if (r4 == 0) goto L1d
            r0 = r2
            org.apache.xalan.templates.ElemVariable r0 = (org.apache.xalan.templates.ElemVariable) r0
            org.apache.xml.utils.QName r4 = r0.getName()
            org.apache.xml.utils.QName r5 = r6.m_qname
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L38
            return r0
        L38:
            r0 = 0
            goto L1d
        L3a:
            org.apache.xalan.templates.ElemTemplateElement r2 = r3.getParentElem()
            goto L12
        L3f:
            if (r2 == 0) goto L4b
            org.apache.xalan.templates.StylesheetRoot r3 = r2.getStylesheetRoot()
            org.apache.xml.utils.QName r4 = r6.m_qname
            org.apache.xalan.templates.ElemVariable r0 = r3.getVariableOrParamComposed(r4)
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xpath.operations.Variable.getElemVariable():org.apache.xalan.templates.ElemVariable");
    }

    @Override // org.apache.xpath.Expression
    public boolean isStableNumber() {
        return true;
    }

    @Override // org.apache.xpath.axes.PathComponent
    public int getAnalysisBits() {
        XPath xpath;
        ExpressionNode expression;
        ElemVariable vvar = getElemVariable();
        if (vvar != null && (xpath = vvar.getSelect()) != null && (expression = xpath.getExpression()) != null && (expression instanceof PathComponent)) {
            return ((PathComponent) expression).getAnalysisBits();
        }
        return WalkerFactory.BIT_FILTER;
    }

    @Override // org.apache.xpath.XPathVisitable
    public void callVisitors(ExpressionOwner owner, XPathVisitor visitor) {
        visitor.visitVariableRef(owner, this);
    }

    @Override // org.apache.xpath.Expression
    public boolean deepEquals(Expression expr) {
        return isSameClass(expr) && this.m_qname.equals(((Variable) expr).m_qname) && getElemVariable() == ((Variable) expr).getElemVariable();
    }

    public boolean isPsuedoVarRef() {
        java.lang.String ns = this.m_qname.getNamespaceURI();
        if (ns != null && ns.equals(PSUEDOVARNAMESPACE) && this.m_qname.getLocalName().startsWith("#")) {
            return true;
        }
        return false;
    }
}

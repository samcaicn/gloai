package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import org.apache.xpath.Expression;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class XUnresolvedVariableSimple extends XObject {
    static final long serialVersionUID = -1224413807443958985L;

    public XUnresolvedVariableSimple(ElemVariable obj) {
        super(obj);
    }

    @Override // org.apache.xpath.objects.XObject, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        Expression expr = ((ElemVariable) this.m_obj).getSelect().getExpression();
        XObject xobj = expr.execute(xctxt);
        xobj.allowDetachToRelease(false);
        return xobj;
    }

    @Override // org.apache.xpath.objects.XObject
    public int getType() {
        return XObject.CLASS_UNRESOLVEDVARIABLE;
    }

    @Override // org.apache.xpath.objects.XObject
    public String getTypeString() {
        return "XUnresolvedVariableSimple (" + object().getClass().getName() + ")";
    }
}

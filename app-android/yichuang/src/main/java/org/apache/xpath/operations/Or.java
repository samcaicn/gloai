package org.apache.xpath.operations;

import javax.xml.transform.TransformerException;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XBoolean;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class Or extends Operation {
    static final long serialVersionUID = -644107191353853079L;

    @Override // org.apache.xpath.operations.Operation, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        XObject expr1 = this.m_left.execute(xctxt);
        if (!expr1.bool()) {
            XObject expr2 = this.m_right.execute(xctxt);
            return expr2.bool() ? XBoolean.S_TRUE : XBoolean.S_FALSE;
        }
        XObject expr22 = XBoolean.S_TRUE;
        return expr22;
    }

    @Override // org.apache.xpath.Expression
    public boolean bool(XPathContext xctxt) throws TransformerException {
        return this.m_left.bool(xctxt) || this.m_right.bool(xctxt);
    }
}

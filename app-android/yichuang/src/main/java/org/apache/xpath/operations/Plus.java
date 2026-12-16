package org.apache.xpath.operations;

import javax.xml.transform.TransformerException;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class Plus extends Operation {
    static final long serialVersionUID = -4492072861616504256L;

    @Override // org.apache.xpath.operations.Operation
    public XObject operate(XObject left, XObject right) throws TransformerException {
        return new XNumber(left.num() + right.num());
    }

    @Override // org.apache.xpath.Expression
    public double num(XPathContext xctxt) throws TransformerException {
        return this.m_right.num(xctxt) + this.m_left.num(xctxt);
    }
}

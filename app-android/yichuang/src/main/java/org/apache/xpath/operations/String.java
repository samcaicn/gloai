package org.apache.xpath.operations;

import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class String extends UnaryOperation {
    static final long serialVersionUID = 2973374377453022888L;

    @Override // org.apache.xpath.operations.UnaryOperation
    public XObject operate(XObject right) throws TransformerException {
        return (XString) right.xstr();
    }
}

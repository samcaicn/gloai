package org.apache.xpath.operations;

import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class Quo extends Operation {
    static final long serialVersionUID = 693765299196169905L;

    @Override // org.apache.xpath.operations.Operation
    public XObject operate(XObject left, XObject right) throws TransformerException {
        return new XNumber((int) (left.num() / right.num()));
    }
}

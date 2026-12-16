package org.apache.xpath.functions;

import javax.xml.transform.TransformerException;
import org.apache.xml.utils.XMLString;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FuncSubstringAfter extends Function2Args {
    static final long serialVersionUID = -8119731889862512194L;

    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        XMLString s1 = this.m_arg0.execute(xctxt).xstr();
        XMLString s2 = this.m_arg1.execute(xctxt).xstr();
        int index = s1.indexOf(s2);
        if (-1 == index) {
            return XString.EMPTYSTRING;
        }
        return (XString) s1.substring(s2.length() + index);
    }
}

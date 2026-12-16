package org.apache.xpath.functions;

import javax.xml.transform.TransformerException;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FuncTranslate extends Function3Args {
    static final long serialVersionUID = -1672834340026116482L;

    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        String theFirstString = this.m_arg0.execute(xctxt).str();
        String theSecondString = this.m_arg1.execute(xctxt).str();
        String theThirdString = this.m_arg2.execute(xctxt).str();
        int theFirstStringLength = theFirstString.length();
        int theThirdStringLength = theThirdString.length();
        StringBuffer sbuffer = new StringBuffer();
        for (int i = 0; i < theFirstStringLength; i++) {
            char theCurrentChar = theFirstString.charAt(i);
            int theIndex = theSecondString.indexOf(theCurrentChar);
            if (theIndex < 0) {
                sbuffer.append(theCurrentChar);
            } else if (theIndex < theThirdStringLength) {
                sbuffer.append(theThirdString.charAt(theIndex));
            }
        }
        return new XString(sbuffer.toString());
    }
}

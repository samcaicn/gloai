package org.apache.xpath.functions;

import javax.xml.transform.TransformerException;
import org.apache.xalan.templates.Constants;
import org.apache.xml.dtm.DTM;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FuncNamespace extends FunctionDef1Arg {
    static final long serialVersionUID = -4695674566722321237L;

    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        String s;
        int context = getArg0AsNode(xctxt);
        if (context != -1) {
            DTM dtm = xctxt.getDTM(context);
            int t = dtm.getNodeType(context);
            if (t == 1) {
                s = dtm.getNamespaceURI(context);
            } else if (t == 2) {
                String s2 = dtm.getNodeName(context);
                if (s2.startsWith(Constants.ATTRNAME_XMLNS) || s2.equals("xmlns")) {
                    return XString.EMPTYSTRING;
                }
                s = dtm.getNamespaceURI(context);
            } else {
                return XString.EMPTYSTRING;
            }
            return s == null ? XString.EMPTYSTRING : new XString(s);
        }
        return XString.EMPTYSTRING;
    }
}

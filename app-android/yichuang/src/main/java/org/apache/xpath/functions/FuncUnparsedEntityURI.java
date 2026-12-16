package org.apache.xpath.functions;

import javax.xml.transform.TransformerException;
import org.apache.xml.dtm.DTM;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FuncUnparsedEntityURI extends FunctionOneArg {
    static final long serialVersionUID = 845309759097448178L;

    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        String name = this.m_arg0.execute(xctxt).str();
        int context = xctxt.getCurrentNode();
        DTM dtm = xctxt.getDTM(context);
        dtm.getDocument();
        String uri = dtm.getUnparsedEntityURI(name);
        return new XString(uri);
    }
}

package org.apache.xalan.processor;

import java.util.List;
import javax.xml.transform.TransformerConfigurationException;
import org.apache.xalan.templates.ElemLiteralResult;
import org.apache.xalan.templates.ElemTemplateElement;
import org.apache.xalan.templates.Stylesheet;
import org.apache.xalan.templates.StylesheetRoot;
import org.apache.xalan.templates.XMLNSDecl;
import org.apache.xml.utils.Constants;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ProcessorLRE extends ProcessorTemplateElem {
    static final long serialVersionUID = -1490218021772101404L;

    /* JADX WARN: Removed duplicated region for block: B:64:0x0240 A[Catch: TransformerException -> 0x026e, TryCatch #0 {TransformerException -> 0x026e, blocks: (B:37:0x00fc, B:38:0x0100, B:39:0x016d, B:41:0x017c, B:43:0x0180, B:52:0x01c2, B:53:0x01ea, B:55:0x0203, B:58:0x022d, B:60:0x0232, B:62:0x0236, B:64:0x0240, B:65:0x0269, B:69:0x01d1, B:71:0x01db, B:74:0x01e3, B:75:0x01e7, B:79:0x0228, B:85:0x0221, B:45:0x01b2, B:86:0x0189, B:88:0x018d, B:91:0x0199, B:93:0x01a1, B:101:0x0137, B:103:0x0140, B:106:0x0147, B:107:0x014c, B:108:0x014d, B:109:0x0159), top: B:4:0x0016, inners: #4, #6 }] */
    @Override // org.apache.xalan.processor.ProcessorTemplateElem, org.apache.xalan.processor.XSLTElementProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startElement(org.apache.xalan.processor.StylesheetHandler r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, org.xml.sax.Attributes r42) throws org.xml.sax.SAXException {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xalan.processor.ProcessorLRE.startElement(org.apache.xalan.processor.StylesheetHandler, java.lang.String, java.lang.String, java.lang.String, org.xml.sax.Attributes):void");
    }

    protected Stylesheet getStylesheetRoot(StylesheetHandler handler) throws TransformerConfigurationException {
        StylesheetRoot stylesheet = new StylesheetRoot(handler.getSchema(), handler.getStylesheetProcessor().getErrorListener());
        if (handler.getStylesheetProcessor().isSecureProcessing()) {
            stylesheet.setSecureProcessing(true);
        }
        return stylesheet;
    }

    @Override // org.apache.xalan.processor.ProcessorTemplateElem, org.apache.xalan.processor.XSLTElementProcessor
    public void endElement(StylesheetHandler handler, String uri, String localName, String rawName) throws SAXException {
        ElemTemplateElement elem = handler.getElemTemplateElement();
        if ((elem instanceof ElemLiteralResult) && ((ElemLiteralResult) elem).getIsLiteralResultAsStylesheet()) {
            handler.popStylesheet();
        }
        super.endElement(handler, uri, localName, rawName);
    }

    private boolean declaredXSLNS(Stylesheet stylesheet) {
        List declaredPrefixes = stylesheet.getDeclaredPrefixes();
        int n = declaredPrefixes.size();
        for (int i = 0; i < n; i++) {
            XMLNSDecl decl = (XMLNSDecl) declaredPrefixes.get(i);
            if (decl.getURI().equals(Constants.S_XSLNAMESPACEURL)) {
                return true;
            }
        }
        return false;
    }
}

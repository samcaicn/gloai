package org.apache.xalan.processor;

import org.apache.xalan.templates.ElemParam;
import org.apache.xalan.templates.ElemTemplateElement;
import org.xml.sax.SAXException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ProcessorGlobalParamDecl extends ProcessorTemplateElem {
    static final long serialVersionUID = 1900450872353587350L;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xalan.processor.ProcessorTemplateElem
    public void appendAndPush(StylesheetHandler handler, ElemTemplateElement elem) throws SAXException {
        handler.pushElemTemplateElement(elem);
    }

    @Override // org.apache.xalan.processor.ProcessorTemplateElem, org.apache.xalan.processor.XSLTElementProcessor
    public void endElement(StylesheetHandler handler, String uri, String localName, String rawName) throws SAXException {
        ElemParam v = (ElemParam) handler.getElemTemplateElement();
        handler.getStylesheet().appendChild((ElemTemplateElement) v);
        handler.getStylesheet().setParam(v);
        super.endElement(handler, uri, localName, rawName);
    }
}

package org.apache.xalan.processor;

import org.apache.xalan.templates.ElemTemplateElement;
import org.apache.xalan.templates.ElemVariable;
import org.xml.sax.SAXException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ProcessorGlobalVariableDecl extends ProcessorTemplateElem {
    static final long serialVersionUID = -5954332402269819582L;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xalan.processor.ProcessorTemplateElem
    public void appendAndPush(StylesheetHandler handler, ElemTemplateElement elem) throws SAXException {
        handler.pushElemTemplateElement(elem);
    }

    @Override // org.apache.xalan.processor.ProcessorTemplateElem, org.apache.xalan.processor.XSLTElementProcessor
    public void endElement(StylesheetHandler handler, String uri, String localName, String rawName) throws SAXException {
        ElemVariable v = (ElemVariable) handler.getElemTemplateElement();
        handler.getStylesheet().appendChild((ElemTemplateElement) v);
        handler.getStylesheet().setVariable(v);
        super.endElement(handler, uri, localName, rawName);
    }
}

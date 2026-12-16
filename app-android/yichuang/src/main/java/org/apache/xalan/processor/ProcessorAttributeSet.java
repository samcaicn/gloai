package org.apache.xalan.processor;

import javax.xml.transform.TransformerException;
import org.apache.xalan.templates.ElemAttributeSet;
import org.apache.xalan.templates.ElemTemplateElement;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ProcessorAttributeSet extends XSLTElementProcessor {
    static final long serialVersionUID = -6473739251316787552L;

    @Override // org.apache.xalan.processor.XSLTElementProcessor
    public void startElement(StylesheetHandler handler, String uri, String localName, String rawName, Attributes attributes) throws SAXException {
        ElemAttributeSet eat = new ElemAttributeSet();
        eat.setLocaterInfo(handler.getLocator());
        try {
            eat.setPrefixes(handler.getNamespaceSupport());
            eat.setDOMBackPointer(handler.getOriginatingNode());
            setPropertiesFromAttributes(handler, rawName, attributes, eat);
            handler.getStylesheet().setAttributeSet(eat);
            ElemTemplateElement parent = handler.getElemTemplateElement();
            parent.appendChild((ElemTemplateElement) eat);
            handler.pushElemTemplateElement(eat);
        } catch (TransformerException te) {
            throw new SAXException(te);
        }
    }

    @Override // org.apache.xalan.processor.XSLTElementProcessor
    public void endElement(StylesheetHandler handler, String uri, String localName, String rawName) throws SAXException {
        handler.popElemTemplateElement();
    }
}

package org.apache.xalan.processor;

import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.templates.ElemTemplateElement;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ProcessorTemplateElem extends XSLTElementProcessor {
    static final long serialVersionUID = 8344994001943407235L;

    @Override // org.apache.xalan.processor.XSLTElementProcessor
    public void startElement(StylesheetHandler handler, String uri, String localName, String rawName, Attributes attributes) throws SAXException {
        super.startElement(handler, uri, localName, rawName, attributes);
        try {
            XSLTElementDef def = getElemDef();
            Class classObject = def.getClassObject();
            ElemTemplateElement elem = null;
            try {
                try {
                    elem = (ElemTemplateElement) classObject.newInstance();
                    elem.setDOMBackPointer(handler.getOriginatingNode());
                    elem.setLocaterInfo(handler.getLocator());
                    elem.setPrefixes(handler.getNamespaceSupport());
                } catch (InstantiationException ie) {
                    handler.error(XSLTErrorResources.ER_FAILED_CREATING_ELEMTMPL, null, ie);
                }
            } catch (IllegalAccessException iae) {
                handler.error(XSLTErrorResources.ER_FAILED_CREATING_ELEMTMPL, null, iae);
            }
            setPropertiesFromAttributes(handler, rawName, attributes, elem);
            appendAndPush(handler, elem);
        } catch (TransformerException te) {
            throw new SAXException(te);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void appendAndPush(StylesheetHandler handler, ElemTemplateElement elem) throws SAXException {
        ElemTemplateElement parent = handler.getElemTemplateElement();
        if (parent != null) {
            parent.appendChild(elem);
            handler.pushElemTemplateElement(elem);
        }
    }

    @Override // org.apache.xalan.processor.XSLTElementProcessor
    public void endElement(StylesheetHandler handler, String uri, String localName, String rawName) throws SAXException {
        super.endElement(handler, uri, localName, rawName);
        handler.popElemTemplateElement().setEndLocaterInfo(handler.getLocator());
    }
}

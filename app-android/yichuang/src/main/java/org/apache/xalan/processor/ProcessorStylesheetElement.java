package org.apache.xalan.processor;

import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import org.apache.xalan.templates.Stylesheet;
import org.apache.xalan.templates.StylesheetComposed;
import org.apache.xalan.templates.StylesheetRoot;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ProcessorStylesheetElement extends XSLTElementProcessor {
    static final long serialVersionUID = -877798927447840792L;

    @Override // org.apache.xalan.processor.XSLTElementProcessor
    public void startElement(StylesheetHandler handler, String uri, String localName, String rawName, Attributes attributes) throws SAXException {
        Stylesheet parent;
        super.startElement(handler, uri, localName, rawName, attributes);
        try {
            int stylesheetType = handler.getStylesheetType();
            if (stylesheetType == 1) {
                try {
                    parent = getStylesheetRoot(handler);
                } catch (TransformerConfigurationException tfe) {
                    throw new TransformerException(tfe);
                }
            } else {
                Stylesheet parent2 = handler.getStylesheet();
                if (stylesheetType == 3) {
                    StylesheetComposed sc = new StylesheetComposed(parent2);
                    parent2.setImport(sc);
                    parent = sc;
                } else {
                    Stylesheet stylesheet = new Stylesheet(parent2);
                    parent2.setInclude(stylesheet);
                    parent = stylesheet;
                }
            }
            parent.setDOMBackPointer(handler.getOriginatingNode());
            parent.setLocaterInfo(handler.getLocator());
            parent.setPrefixes(handler.getNamespaceSupport());
            handler.pushStylesheet(parent);
            setPropertiesFromAttributes(handler, rawName, attributes, handler.getStylesheet());
            handler.pushElemTemplateElement(handler.getStylesheet());
        } catch (TransformerException te) {
            throw new SAXException(te);
        }
    }

    protected Stylesheet getStylesheetRoot(StylesheetHandler handler) throws TransformerConfigurationException {
        StylesheetRoot stylesheet = new StylesheetRoot(handler.getSchema(), handler.getStylesheetProcessor().getErrorListener());
        if (handler.getStylesheetProcessor().isSecureProcessing()) {
            stylesheet.setSecureProcessing(true);
        }
        return stylesheet;
    }

    @Override // org.apache.xalan.processor.XSLTElementProcessor
    public void endElement(StylesheetHandler handler, String uri, String localName, String rawName) throws SAXException {
        super.endElement(handler, uri, localName, rawName);
        handler.popElemTemplateElement();
        handler.popStylesheet();
    }
}

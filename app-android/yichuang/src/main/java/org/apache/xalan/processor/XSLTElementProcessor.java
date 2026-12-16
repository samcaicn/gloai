package org.apache.xalan.processor;

import java.util.ArrayList;
import java.util.List;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.templates.Constants;
import org.apache.xalan.templates.ElemTemplateElement;
import org.apache.xml.utils.IntStack;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class XSLTElementProcessor extends ElemTemplateElement {
    static final long serialVersionUID = 5597421564955304421L;
    private XSLTElementDef m_elemDef;
    private IntStack m_savedLastOrder;

    /* JADX INFO: Access modifiers changed from: package-private */
    public XSLTElementDef getElemDef() {
        return this.m_elemDef;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setElemDef(XSLTElementDef def) {
        this.m_elemDef = def;
    }

    public InputSource resolveEntity(StylesheetHandler handler, String publicId, String systemId) throws SAXException {
        return null;
    }

    public void notationDecl(StylesheetHandler handler, String name, String publicId, String systemId) {
    }

    public void unparsedEntityDecl(StylesheetHandler handler, String name, String publicId, String systemId, String notationName) {
    }

    public void startNonText(StylesheetHandler handler) throws SAXException {
    }

    public void startElement(StylesheetHandler handler, String uri, String localName, String rawName, Attributes attributes) throws SAXException {
        if (this.m_savedLastOrder == null) {
            this.m_savedLastOrder = new IntStack();
        }
        this.m_savedLastOrder.push(getElemDef().getLastOrder());
        getElemDef().setLastOrder(-1);
    }

    public void endElement(StylesheetHandler handler, String uri, String localName, String rawName) throws SAXException {
        if (this.m_savedLastOrder != null && !this.m_savedLastOrder.empty()) {
            getElemDef().setLastOrder(this.m_savedLastOrder.pop());
        }
        if (!getElemDef().getRequiredFound()) {
            handler.error(XSLTErrorResources.ER_REQUIRED_ELEM_NOT_FOUND, new Object[]{getElemDef().getRequiredElem()}, null);
        }
    }

    public void characters(StylesheetHandler handler, char[] ch, int start, int length) throws SAXException {
        handler.error(XSLTErrorResources.ER_CHARS_NOT_ALLOWED, null, null);
    }

    public void ignorableWhitespace(StylesheetHandler handler, char[] ch, int start, int length) throws SAXException {
    }

    public void processingInstruction(StylesheetHandler handler, String target, String data) throws SAXException {
    }

    public void skippedEntity(StylesheetHandler handler, String name) throws SAXException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPropertiesFromAttributes(StylesheetHandler handler, String rawName, Attributes attributes, ElemTemplateElement target) throws SAXException {
        setPropertiesFromAttributes(handler, rawName, attributes, target, true);
    }

    Attributes setPropertiesFromAttributes(StylesheetHandler handler, String rawName, Attributes attributes, ElemTemplateElement target, boolean throwError) throws SAXException {
        AttributesImpl undefines;
        XSLTAttributeDef[] attrDefs;
        String attrUri;
        int i;
        XSLTElementDef def = getElemDef();
        boolean isCompatibleMode = (handler.getStylesheet() != null && handler.getStylesheet().getCompatibleMode()) || !throwError;
        if (!isCompatibleMode) {
            undefines = null;
        } else {
            AttributesImpl undefines2 = new AttributesImpl();
            undefines = undefines2;
        }
        List processedDefs = new ArrayList();
        List errorDefs = new ArrayList();
        int nAttrs = attributes.getLength();
        int i2 = 0;
        while (i2 < nAttrs) {
            String attrUri2 = attributes.getURI(i2);
            if (attrUri2 != null && attrUri2.length() == 0 && (attributes.getQName(i2).startsWith(Constants.ATTRNAME_XMLNS) || attributes.getQName(i2).equals("xmlns"))) {
                attrUri = "http://www.w3.org/XML/1998/namespace";
            } else {
                attrUri = attrUri2;
            }
            String attrLocalName = attributes.getLocalName(i2);
            XSLTAttributeDef attrDef = def.getAttributeDef(attrUri, attrLocalName);
            if (attrDef == null) {
                if (!isCompatibleMode) {
                    handler.error(XSLTErrorResources.ER_ATTR_NOT_ALLOWED, new Object[]{attributes.getQName(i2), rawName}, null);
                    i = i2;
                } else {
                    undefines.addAttribute(attrUri, attrLocalName, attributes.getQName(i2), attributes.getType(i2), attributes.getValue(i2));
                    i = i2;
                }
            } else {
                String attrUri3 = attrUri;
                if (handler.getStylesheetProcessor() == null) {
                    System.out.println("stylesheet processor null");
                }
                if (attrDef.getName().compareTo("*") == 0 && handler.getStylesheetProcessor().isSecureProcessing()) {
                    handler.error(XSLTErrorResources.ER_ATTR_NOT_ALLOWED, new Object[]{attributes.getQName(i2), rawName}, null);
                    i = i2;
                } else {
                    i = i2;
                    boolean success = attrDef.setAttrValue(handler, attrUri3, attrLocalName, attributes.getQName(i2), attributes.getValue(i2), target);
                    if (success) {
                        processedDefs.add(attrDef);
                    } else {
                        errorDefs.add(attrDef);
                    }
                }
            }
            i2 = i + 1;
        }
        XSLTAttributeDef[] attrDefs2 = def.getAttributes();
        int nAttrDefs = attrDefs2.length;
        int i3 = 0;
        while (i3 < nAttrDefs) {
            XSLTAttributeDef attrDef2 = attrDefs2[i3];
            String defVal = attrDef2.getDefault();
            if (defVal != null && !processedDefs.contains(attrDef2)) {
                attrDef2.setDefAttrValue(handler, target);
            }
            if (!attrDef2.getRequired()) {
                attrDefs = attrDefs2;
            } else if (processedDefs.contains(attrDef2) || errorDefs.contains(attrDef2)) {
                attrDefs = attrDefs2;
            } else {
                attrDefs = attrDefs2;
                handler.error(XSLMessages.createMessage(XSLTErrorResources.ER_REQUIRES_ATTRIB, new Object[]{rawName, attrDef2.getName()}), null);
            }
            i3++;
            attrDefs2 = attrDefs;
        }
        return undefines;
    }
}

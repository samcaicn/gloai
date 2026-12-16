package org.apache.xalan.templates;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.templates.StylesheetRoot;
import org.apache.xml.utils.StringVector;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.TypeInfo;
import org.w3c.dom.UserDataHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemLiteralResult extends ElemUse {
    private static final String EMPTYSTRING = "";
    static final long serialVersionUID = -8703409074421657260L;
    private StringVector m_ExtensionElementURIs;
    private StringVector m_excludeResultPrefixes;
    private String m_localName;
    private String m_namespace;
    private String m_rawName;
    private String m_version;
    private boolean isLiteralResultAsStylesheet = false;
    private List m_avts = null;
    private List m_xslAttr = null;

    public void setIsLiteralResultAsStylesheet(boolean b) {
        this.isLiteralResultAsStylesheet = b;
    }

    public boolean getIsLiteralResultAsStylesheet() {
        return this.isLiteralResultAsStylesheet;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void compose(StylesheetRoot sroot) throws TransformerException {
        super.compose(sroot);
        StylesheetRoot.ComposeState cstate = sroot.getComposeState();
        Vector vnames = cstate.getVariableNames();
        if (this.m_avts != null) {
            int nAttrs = this.m_avts.size();
            for (int i = nAttrs - 1; i >= 0; i--) {
                AVT avt = (AVT) this.m_avts.get(i);
                avt.fixupVariables(vnames, cstate.getGlobalsSize());
            }
        }
    }

    public void addLiteralResultAttribute(AVT avt) {
        if (this.m_avts == null) {
            this.m_avts = new ArrayList();
        }
        this.m_avts.add(avt);
    }

    public void addLiteralResultAttribute(String att) {
        if (this.m_xslAttr == null) {
            this.m_xslAttr = new ArrayList();
        }
        this.m_xslAttr.add(att);
    }

    public void setXmlSpace(AVT avt) {
        addLiteralResultAttribute(avt);
        String val = avt.getSimpleString();
        if (val.equals(Constants.ATTRNAME_DEFAULT)) {
            super.setXmlSpace(2);
        } else if (val.equals("preserve")) {
            super.setXmlSpace(1);
        }
    }

    public AVT getLiteralResultAttributeNS(String namespaceURI, String localName) {
        if (this.m_avts != null) {
            int nAttrs = this.m_avts.size();
            for (int i = nAttrs - 1; i >= 0; i--) {
                AVT avt = (AVT) this.m_avts.get(i);
                if (avt.getName().equals(localName) && avt.getURI().equals(namespaceURI)) {
                    return avt;
                }
            }
            return null;
        }
        return null;
    }

    @Override // org.apache.xml.utils.UnImplNode, org.w3c.dom.Element
    public String getAttributeNS(String namespaceURI, String localName) {
        AVT avt = getLiteralResultAttributeNS(namespaceURI, localName);
        if (avt != null) {
            return avt.getSimpleString();
        }
        return "";
    }

    public AVT getLiteralResultAttribute(String name) {
        if (this.m_avts != null) {
            int nAttrs = this.m_avts.size();
            for (int i = nAttrs - 1; i >= 0; i--) {
                AVT avt = (AVT) this.m_avts.get(i);
                String namespace = avt.getURI();
                if ((namespace != null && !namespace.equals("") && (namespace + ":" + avt.getName()).equals(name)) || ((namespace == null || namespace.equals("")) && avt.getRawName().equals(name))) {
                    return avt;
                }
            }
            return null;
        }
        return null;
    }

    @Override // org.apache.xml.utils.UnImplNode, org.w3c.dom.Element
    public String getAttribute(String rawName) {
        AVT avt = getLiteralResultAttribute(rawName);
        if (avt != null) {
            return avt.getSimpleString();
        }
        return "";
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public boolean containsExcludeResultPrefix(String prefix, String uri) {
        if (uri == null || (this.m_excludeResultPrefixes == null && this.m_ExtensionElementURIs == null)) {
            return super.containsExcludeResultPrefix(prefix, uri);
        }
        if (prefix.length() == 0) {
            prefix = "#default";
        }
        if (this.m_excludeResultPrefixes != null) {
            for (int i = 0; i < this.m_excludeResultPrefixes.size(); i++) {
                if (uri.equals(getNamespaceForPrefix(this.m_excludeResultPrefixes.elementAt(i)))) {
                    return true;
                }
            }
        }
        if (this.m_ExtensionElementURIs == null || !this.m_ExtensionElementURIs.contains(uri)) {
            return super.containsExcludeResultPrefix(prefix, uri);
        }
        return true;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void resolvePrefixTables() throws TransformerException {
        NamespaceAlias nsa;
        NamespaceAlias nsa2;
        super.resolvePrefixTables();
        StylesheetRoot stylesheet = getStylesheetRoot();
        if (this.m_namespace != null && this.m_namespace.length() > 0 && (nsa2 = stylesheet.getNamespaceAliasComposed(this.m_namespace)) != null) {
            this.m_namespace = nsa2.getResultNamespace();
            String resultPrefix = nsa2.getStylesheetPrefix();
            if (resultPrefix != null && resultPrefix.length() > 0) {
                this.m_rawName = resultPrefix + ":" + this.m_localName;
            } else {
                this.m_rawName = this.m_localName;
            }
        }
        if (this.m_avts != null) {
            int n = this.m_avts.size();
            for (int i = 0; i < n; i++) {
                AVT avt = (AVT) this.m_avts.get(i);
                String ns = avt.getURI();
                if (ns != null && ns.length() > 0 && (nsa = stylesheet.getNamespaceAliasComposed(this.m_namespace)) != null) {
                    String namespace = nsa.getResultNamespace();
                    String resultPrefix2 = nsa.getStylesheetPrefix();
                    String rawName = avt.getName();
                    if (resultPrefix2 != null && resultPrefix2.length() > 0) {
                        rawName = resultPrefix2 + ":" + rawName;
                    }
                    avt.setURI(namespace);
                    avt.setRawName(rawName);
                }
            }
        }
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    boolean needToCheckExclude() {
        if (this.m_excludeResultPrefixes == null && getPrefixTable() == null && this.m_ExtensionElementURIs == null) {
            return false;
        }
        if (getPrefixTable() == null) {
            setPrefixTable(new ArrayList());
            return true;
        }
        return true;
    }

    public void setNamespace(String ns) {
        if (ns == null) {
            ns = "";
        }
        this.m_namespace = ns;
    }

    public String getNamespace() {
        return this.m_namespace;
    }

    public void setLocalName(String localName) {
        this.m_localName = localName;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getLocalName() {
        return this.m_localName;
    }

    public void setRawName(String rawName) {
        this.m_rawName = rawName;
    }

    public String getRawName() {
        return this.m_rawName;
    }

    @Override // org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getPrefix() {
        int len = (this.m_rawName.length() - this.m_localName.length()) - 1;
        if (len > 0) {
            return this.m_rawName.substring(0, len);
        }
        return "";
    }

    public void setExtensionElementPrefixes(StringVector v) {
        this.m_ExtensionElementURIs = v;
    }

    @Override // org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return new LiteralElementAttributes();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class LiteralElementAttributes implements NamedNodeMap {
        private int m_count = -1;

        public LiteralElementAttributes() {
        }

        @Override // org.w3c.dom.NamedNodeMap
        public int getLength() {
            if (this.m_count == -1) {
                if (ElemLiteralResult.this.m_avts != null) {
                    this.m_count = ElemLiteralResult.this.m_avts.size();
                } else {
                    this.m_count = 0;
                }
            }
            return this.m_count;
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node getNamedItem(String name) {
            if (getLength() == 0) {
                return null;
            }
            String uri = null;
            String localName = name;
            int index = name.indexOf(":");
            if (-1 != index) {
                uri = name.substring(0, index);
                localName = name.substring(index + 1);
            }
            for (AVT avt : ElemLiteralResult.this.m_avts) {
                if (localName.equals(avt.getName())) {
                    String nsURI = avt.getURI();
                    if ((uri == null && nsURI == null) || (uri != null && uri.equals(nsURI))) {
                        Node retNode = new Attribute(avt, ElemLiteralResult.this);
                        return retNode;
                    }
                }
            }
            return null;
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node getNamedItemNS(String namespaceURI, String localName) {
            if (getLength() == 0) {
                return null;
            }
            for (AVT avt : ElemLiteralResult.this.m_avts) {
                if (localName.equals(avt.getName())) {
                    String nsURI = avt.getURI();
                    if ((namespaceURI == null && nsURI == null) || (namespaceURI != null && namespaceURI.equals(nsURI))) {
                        Node retNode = new Attribute(avt, ElemLiteralResult.this);
                        return retNode;
                    }
                }
            }
            return null;
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node item(int i) {
            if (getLength() == 0 || i >= ElemLiteralResult.this.m_avts.size()) {
                return null;
            }
            return new Attribute((AVT) ElemLiteralResult.this.m_avts.get(i), ElemLiteralResult.this);
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node removeNamedItem(String name) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
            return null;
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node removeNamedItemNS(String namespaceURI, String localName) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
            return null;
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node setNamedItem(Node arg) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
            return null;
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node setNamedItemNS(Node arg) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class Attribute implements Attr {
        private AVT m_attribute;
        private Element m_owner;

        public Attribute(AVT avt, Element elem) {
            this.m_owner = null;
            this.m_attribute = avt;
            this.m_owner = elem;
        }

        @Override // org.w3c.dom.Node
        public Node appendChild(Node newChild) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
            return null;
        }

        @Override // org.w3c.dom.Node
        public Node cloneNode(boolean deep) {
            return new Attribute(this.m_attribute, this.m_owner);
        }

        @Override // org.w3c.dom.Node
        public NamedNodeMap getAttributes() {
            return null;
        }

        @Override // org.w3c.dom.Node
        public NodeList getChildNodes() {
            return new NodeList() { // from class: org.apache.xalan.templates.ElemLiteralResult.Attribute.1
                @Override // org.w3c.dom.NodeList
                public int getLength() {
                    return 0;
                }

                @Override // org.w3c.dom.NodeList
                public Node item(int index) {
                    return null;
                }
            };
        }

        @Override // org.w3c.dom.Node
        public Node getFirstChild() {
            return null;
        }

        @Override // org.w3c.dom.Node
        public Node getLastChild() {
            return null;
        }

        @Override // org.w3c.dom.Node
        public String getLocalName() {
            return this.m_attribute.getName();
        }

        @Override // org.w3c.dom.Node
        public String getNamespaceURI() {
            String uri = this.m_attribute.getURI();
            if (uri.equals("")) {
                return null;
            }
            return uri;
        }

        @Override // org.w3c.dom.Node
        public Node getNextSibling() {
            return null;
        }

        @Override // org.w3c.dom.Node
        public String getNodeName() {
            String uri = this.m_attribute.getURI();
            String localName = getLocalName();
            return uri.equals("") ? localName : uri + ":" + localName;
        }

        @Override // org.w3c.dom.Node
        public short getNodeType() {
            return (short) 2;
        }

        @Override // org.w3c.dom.Node
        public String getNodeValue() throws DOMException {
            return this.m_attribute.getSimpleString();
        }

        @Override // org.w3c.dom.Node
        public Document getOwnerDocument() {
            return this.m_owner.getOwnerDocument();
        }

        @Override // org.w3c.dom.Node
        public Node getParentNode() {
            return this.m_owner;
        }

        @Override // org.w3c.dom.Node
        public String getPrefix() {
            String uri = this.m_attribute.getURI();
            String rawName = this.m_attribute.getRawName();
            if (uri.equals("")) {
                return null;
            }
            return rawName.substring(0, rawName.indexOf(":"));
        }

        @Override // org.w3c.dom.Node
        public Node getPreviousSibling() {
            return null;
        }

        @Override // org.w3c.dom.Node
        public boolean hasAttributes() {
            return false;
        }

        @Override // org.w3c.dom.Node
        public boolean hasChildNodes() {
            return false;
        }

        @Override // org.w3c.dom.Node
        public Node insertBefore(Node newChild, Node refChild) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
            return null;
        }

        @Override // org.w3c.dom.Node
        public boolean isSupported(String feature, String version) {
            return false;
        }

        @Override // org.w3c.dom.Node
        public void normalize() {
        }

        @Override // org.w3c.dom.Node
        public Node removeChild(Node oldChild) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
            return null;
        }

        @Override // org.w3c.dom.Node
        public Node replaceChild(Node newChild, Node oldChild) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
            return null;
        }

        @Override // org.w3c.dom.Node
        public void setNodeValue(String nodeValue) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
        }

        @Override // org.w3c.dom.Node
        public void setPrefix(String prefix) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
        }

        @Override // org.w3c.dom.Attr
        public String getName() {
            return this.m_attribute.getName();
        }

        @Override // org.w3c.dom.Attr
        public String getValue() {
            return this.m_attribute.getSimpleString();
        }

        @Override // org.w3c.dom.Attr
        public Element getOwnerElement() {
            return this.m_owner;
        }

        @Override // org.w3c.dom.Attr
        public boolean getSpecified() {
            return true;
        }

        @Override // org.w3c.dom.Attr
        public void setValue(String value) throws DOMException {
            ElemLiteralResult.this.throwDOMException((short) 7, XSLTErrorResources.NO_MODIFICATION_ALLOWED_ERR);
        }

        @Override // org.w3c.dom.Attr
        public TypeInfo getSchemaTypeInfo() {
            return null;
        }

        @Override // org.w3c.dom.Attr
        public boolean isId() {
            return false;
        }

        @Override // org.w3c.dom.Node
        public Object setUserData(String key, Object data, UserDataHandler handler) {
            return getOwnerDocument().setUserData(key, data, handler);
        }

        @Override // org.w3c.dom.Node
        public Object getUserData(String key) {
            return getOwnerDocument().getUserData(key);
        }

        @Override // org.w3c.dom.Node
        public Object getFeature(String feature, String version) {
            if (isSupported(feature, version)) {
                return this;
            }
            return null;
        }

        @Override // org.w3c.dom.Node
        public boolean isEqualNode(Node arg) {
            return arg == this;
        }

        @Override // org.w3c.dom.Node
        public String lookupNamespaceURI(String specifiedPrefix) {
            return null;
        }

        @Override // org.w3c.dom.Node
        public boolean isDefaultNamespace(String namespaceURI) {
            return false;
        }

        @Override // org.w3c.dom.Node
        public String lookupPrefix(String namespaceURI) {
            return null;
        }

        @Override // org.w3c.dom.Node
        public boolean isSameNode(Node other) {
            return this == other;
        }

        @Override // org.w3c.dom.Node
        public void setTextContent(String textContent) throws DOMException {
            setNodeValue(textContent);
        }

        @Override // org.w3c.dom.Node
        public String getTextContent() throws DOMException {
            return getNodeValue();
        }

        @Override // org.w3c.dom.Node
        public short compareDocumentPosition(Node other) throws DOMException {
            return (short) 0;
        }

        @Override // org.w3c.dom.Node
        public String getBaseURI() {
            return null;
        }
    }

    public String getExtensionElementPrefix(int i) throws ArrayIndexOutOfBoundsException {
        if (this.m_ExtensionElementURIs == null) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.m_ExtensionElementURIs.elementAt(i);
    }

    public int getExtensionElementPrefixCount() {
        if (this.m_ExtensionElementURIs != null) {
            return this.m_ExtensionElementURIs.size();
        }
        return 0;
    }

    public boolean containsExtensionElementURI(String uri) {
        if (this.m_ExtensionElementURIs == null) {
            return false;
        }
        return this.m_ExtensionElementURIs.contains(uri);
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 77;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getNodeName() {
        return this.m_rawName;
    }

    public void setVersion(String v) {
        this.m_version = v;
    }

    public String getVersion() {
        return this.m_version;
    }

    public void setExcludeResultPrefixes(StringVector v) {
        this.m_excludeResultPrefixes = v;
    }

    private boolean excludeResultNSDecl(String prefix, String uri) throws TransformerException {
        if (this.m_excludeResultPrefixes != null) {
            return containsExcludeResultPrefix(prefix, uri);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    @Override // org.apache.xalan.templates.ElemUse, org.apache.xalan.templates.ElemTemplateElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void execute(org.apache.xalan.transformer.TransformerImpl r17) throws javax.xml.transform.TransformerException {
        /*
            r16 = this;
            r1 = r16
            org.apache.xml.serializer.SerializationHandler r9 = r17.getSerializationHandler()
            java.lang.String r0 = r16.getPrefix()     // Catch: org.xml.sax.SAXException -> Lb4
            java.lang.String r2 = r16.getNamespace()     // Catch: org.xml.sax.SAXException -> Lb4
            r9.startPrefixMapping(r0, r2)     // Catch: org.xml.sax.SAXException -> Lb4
            r16.executeNSDecls(r17)     // Catch: org.xml.sax.SAXException -> Lb4
            java.lang.String r0 = r16.getNamespace()     // Catch: org.xml.sax.SAXException -> Lb4
            java.lang.String r2 = r16.getLocalName()     // Catch: org.xml.sax.SAXException -> Lb4
            java.lang.String r3 = r16.getRawName()     // Catch: org.xml.sax.SAXException -> Lb4
            r9.startElement(r0, r2, r3)     // Catch: org.xml.sax.SAXException -> Lb4
            r10 = 0
            super.execute(r17)     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            java.util.List r0 = r1.m_avts     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            if (r0 == 0) goto L6a
            java.util.List r0 = r1.m_avts     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            int r0 = r0.size()     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            int r2 = r0 + (-1)
            r11 = r2
        L35:
            if (r11 < 0) goto L6a
            java.util.List r2 = r1.m_avts     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            java.lang.Object r2 = r2.get(r11)     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            org.apache.xalan.templates.AVT r2 = (org.apache.xalan.templates.AVT) r2     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            r12 = r2
            org.apache.xpath.XPathContext r2 = r17.getXPathContext()     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            r13 = r2
            int r2 = r13.getCurrentNode()     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            r14 = r2
            java.lang.String r2 = r12.evaluate(r13, r14, r1)     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            r15 = r2
            if (r15 == 0) goto L67
        L53:
            java.lang.String r3 = r12.getURI()     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            java.lang.String r4 = r12.getName()     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            java.lang.String r5 = r12.getRawName()     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
            java.lang.String r6 = "CDATA"
            r8 = 0
            r2 = r9
            r7 = r15
            r2.addAttribute(r3, r4, r5, r6, r7, r8)     // Catch: org.xml.sax.SAXException -> L75 javax.xml.transform.TransformerException -> L7f
        L67:
            int r11 = r11 + (-1)
            goto L35
        L6a:
            r0 = 1
            r2 = r17
            r2.executeChildTemplates(r1, r0)     // Catch: org.xml.sax.SAXException -> L71 javax.xml.transform.TransformerException -> L73
            goto L83
        L71:
            r0 = move-exception
            goto L78
        L73:
            r0 = move-exception
            goto L82
        L75:
            r0 = move-exception
            r2 = r17
        L78:
            javax.xml.transform.TransformerException r3 = new javax.xml.transform.TransformerException
            r3.<init>(r0)
            r10 = r3
            goto L84
        L7f:
            r0 = move-exception
            r2 = r17
        L82:
            r10 = r0
        L83:
        L84:
            java.lang.String r0 = r16.getNamespace()     // Catch: org.xml.sax.SAXException -> Laa
            java.lang.String r3 = r16.getLocalName()     // Catch: org.xml.sax.SAXException -> Laa
            java.lang.String r4 = r16.getRawName()     // Catch: org.xml.sax.SAXException -> Laa
            r9.endElement(r0, r3, r4)     // Catch: org.xml.sax.SAXException -> Laa
            if (r10 != 0) goto La9
            r16.unexecuteNSDecls(r17)
            java.lang.String r0 = r16.getPrefix()     // Catch: org.xml.sax.SAXException -> La2
            r9.endPrefixMapping(r0)     // Catch: org.xml.sax.SAXException -> La2
            return
        La2:
            r0 = move-exception
            javax.xml.transform.TransformerException r3 = new javax.xml.transform.TransformerException
            r3.<init>(r0)
            throw r3
        La9:
            throw r10
        Laa:
            r0 = move-exception
            if (r10 == 0) goto Lae
            throw r10
        Lae:
            javax.xml.transform.TransformerException r3 = new javax.xml.transform.TransformerException
            r3.<init>(r0)
            throw r3
        Lb4:
            r0 = move-exception
            r2 = r17
            javax.xml.transform.TransformerException r3 = new javax.xml.transform.TransformerException
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xalan.templates.ElemLiteralResult.execute(org.apache.xalan.transformer.TransformerImpl):void");
    }

    public Iterator enumerateLiteralResultAttributes() {
        if (this.m_avts == null) {
            return null;
        }
        return this.m_avts.iterator();
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    protected boolean accept(XSLTVisitor visitor) {
        return visitor.visitLiteralResultElement(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void callChildVisitors(XSLTVisitor visitor, boolean callAttrs) {
        if (callAttrs && this.m_avts != null) {
            int nAttrs = this.m_avts.size();
            for (int i = nAttrs - 1; i >= 0; i--) {
                AVT avt = (AVT) this.m_avts.get(i);
                avt.callVisitors(visitor);
            }
        }
        super.callChildVisitors(visitor, callAttrs);
    }

    public void throwDOMException(short code, String msg) {
        String themsg = XSLMessages.createMessage(msg, null);
        throw new DOMException(code, themsg);
    }
}

package org.apache.xml.serializer;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Set;
import javax.xml.transform.SourceLocator;
import javax.xml.transform.Transformer;
import org.apache.xalan.templates.Constants;
import org.apache.xml.serializer.dom3.DOM3SerializerImpl;
import org.apache.xml.serializer.utils.MsgKey;
import org.apache.xml.serializer.utils.Utils;
import org.w3c.dom.Node;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public abstract class SerializerBase implements SerializationHandler, SerializerConstants {
    public static final String PKG_NAME;
    public static final String PKG_PATH;
    private HashMap m_OutputProps;
    private HashMap m_OutputPropsDefault;
    protected String m_doctypePublic;
    protected String m_doctypeSystem;
    protected String m_mediatype;
    protected NamespaceMappings m_prefixMap;
    protected SourceLocator m_sourceLocator;
    private String m_standalone;
    protected SerializerTrace m_tracer;
    private Transformer m_transformer;
    protected boolean m_needToCallStartDocument = true;
    protected boolean m_cdataTagOpen = false;
    protected AttributesImplSerializer m_attributes = new AttributesImplSerializer();
    protected boolean m_inEntityRef = false;
    protected boolean m_inExternalDTD = false;
    boolean m_needToOutputDocTypeDecl = true;
    protected boolean m_shouldNotWriteXMLHeader = false;
    protected boolean m_standaloneWasSpecified = false;
    protected boolean m_doIndent = false;
    protected int m_indentAmount = 0;
    protected String m_version = null;
    protected Writer m_writer = null;
    protected ElemContext m_elemContext = new ElemContext();
    protected char[] m_charsBuff = new char[60];
    protected char[] m_attrBuff = new char[30];
    protected String m_StringOfCDATASections = null;
    boolean m_docIsEmpty = true;
    protected Hashtable m_CdataElems = null;

    static {
        String fullyQualifiedName = SerializerBase.class.getName();
        int lastDot = fullyQualifiedName.lastIndexOf(46);
        if (lastDot < 0) {
            PKG_NAME = "";
        } else {
            PKG_NAME = fullyQualifiedName.substring(0, lastDot);
        }
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < PKG_NAME.length(); i++) {
            char ch = PKG_NAME.charAt(i);
            if (ch == '.') {
                sb.append('/');
            } else {
                sb.append(ch);
            }
        }
        PKG_PATH = sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireEndElem(String name) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(4, name, (Attributes) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireCharEvent(char[] chars, int start, int length) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(5, chars, start, length);
        }
    }

    @Override // org.apache.xml.serializer.ExtendedLexicalHandler
    public void comment(String data) throws SAXException {
        this.m_docIsEmpty = false;
        int length = data.length();
        if (length > this.m_charsBuff.length) {
            this.m_charsBuff = new char[(length * 2) + 1];
        }
        data.getChars(0, length, this.m_charsBuff, 0);
        comment(this.m_charsBuff, 0, length);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String patchName(String qname) {
        int lastColon = qname.lastIndexOf(58);
        if (lastColon > 0) {
            int firstColon = qname.indexOf(58);
            String prefix = qname.substring(0, firstColon);
            String localName = qname.substring(lastColon + 1);
            String uri = this.m_prefixMap.lookupNamespace(prefix);
            if (uri != null && uri.length() == 0) {
                return localName;
            }
            if (firstColon != lastColon) {
                return prefix + ':' + localName;
            }
        }
        return qname;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String getLocalName(String qname) {
        int col = qname.lastIndexOf(58);
        return col > 0 ? qname.substring(col + 1) : qname;
    }

    @Override // org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void addAttribute(String uri, String localName, String rawName, String type, String value, boolean XSLAttribute) throws SAXException {
        if (this.m_elemContext.m_startTagOpen) {
            addAttributeAlways(uri, localName, rawName, type, value, XSLAttribute);
        }
    }

    public boolean addAttributeAlways(String uri, String localName, String rawName, String type, String value, boolean XSLAttribute) {
        int index;
        if (localName == null || uri == null || uri.length() == 0) {
            index = this.m_attributes.getIndex(rawName);
        } else {
            index = this.m_attributes.getIndex(uri, localName);
        }
        if (index >= 0) {
            this.m_attributes.setValue(index, value);
            return false;
        }
        this.m_attributes.addAttribute(uri, localName, rawName, type, value);
        return true;
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void addAttribute(String name, String value) {
        if (this.m_elemContext.m_startTagOpen) {
            String patchedName = patchName(name);
            String localName = getLocalName(patchedName);
            String uri = getNamespaceURI(patchedName, false);
            addAttributeAlways(uri, localName, patchedName, "CDATA", value, false);
        }
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void addXSLAttribute(String name, String value, String uri) {
        if (this.m_elemContext.m_startTagOpen) {
            String patchedName = patchName(name);
            String localName = getLocalName(patchedName);
            addAttributeAlways(uri, localName, patchedName, "CDATA", value, true);
        }
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void addAttributes(Attributes atts) throws SAXException {
        int nAtts = atts.getLength();
        for (int i = 0; i < nAtts; i++) {
            String uri = atts.getURI(i);
            if (uri == null) {
                uri = "";
            }
            addAttributeAlways(uri, atts.getLocalName(i), atts.getQName(i), atts.getType(i), atts.getValue(i), false);
        }
    }

    @Override // org.apache.xml.serializer.Serializer
    public ContentHandler asContentHandler() throws IOException {
        return this;
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endEntity(String name) throws SAXException {
        if (name.equals("[dtd]")) {
            this.m_inExternalDTD = false;
        }
        this.m_inEntityRef = false;
        if (this.m_tracer != null) {
            fireEndEntity(name);
        }
    }

    @Override // org.apache.xml.serializer.SerializationHandler
    public void close() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initCDATA() {
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public String getEncoding() {
        return getOutputProperty("encoding");
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setEncoding(String encoding) {
        setOutputProperty("encoding", encoding);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setOmitXMLDeclaration(boolean b) {
        String val = b ? "yes" : "no";
        setOutputProperty("omit-xml-declaration", val);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public boolean getOmitXMLDeclaration() {
        return this.m_shouldNotWriteXMLHeader;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public String getDoctypePublic() {
        return this.m_doctypePublic;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setDoctypePublic(String doctypePublic) {
        setOutputProperty(Constants.ATTRNAME_OUTPUT_DOCTYPE_PUBLIC, doctypePublic);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public String getDoctypeSystem() {
        return this.m_doctypeSystem;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setDoctypeSystem(String doctypeSystem) {
        setOutputProperty(Constants.ATTRNAME_OUTPUT_DOCTYPE_SYSTEM, doctypeSystem);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setDoctype(String doctypeSystem, String doctypePublic) {
        setOutputProperty(Constants.ATTRNAME_OUTPUT_DOCTYPE_SYSTEM, doctypeSystem);
        setOutputProperty(Constants.ATTRNAME_OUTPUT_DOCTYPE_PUBLIC, doctypePublic);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setStandalone(String standalone) {
        setOutputProperty(Constants.ATTRNAME_OUTPUT_STANDALONE, standalone);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setStandaloneInternal(String standalone) {
        if ("yes".equals(standalone)) {
            this.m_standalone = "yes";
        } else {
            this.m_standalone = "no";
        }
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public String getStandalone() {
        return this.m_standalone;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public boolean getIndent() {
        return this.m_doIndent;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public String getMediaType() {
        return this.m_mediatype;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public String getVersion() {
        return this.m_version;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setVersion(String version) {
        setOutputProperty("version", version);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setMediaType(String mediaType) {
        setOutputProperty(Constants.ATTRNAME_OUTPUT_MEDIATYPE, mediaType);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public int getIndentAmount() {
        return this.m_indentAmount;
    }

    @Override // org.apache.xml.serializer.SerializationHandler
    public void setIndentAmount(int m_indentAmount) {
        this.m_indentAmount = m_indentAmount;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setIndent(boolean doIndent) {
        String val = doIndent ? "yes" : "no";
        setOutputProperty("indent", val);
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void namespaceAfterStartElement(String uri, String prefix) throws SAXException {
    }

    @Override // org.apache.xml.serializer.Serializer
    public DOMSerializer asDOMSerializer() throws IOException {
        return this;
    }

    private static final boolean subPartMatch(String p, String t) {
        return p == t || (p != null && p.equals(t));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final String getPrefixPart(String qname) {
        int col = qname.indexOf(58);
        if (col > 0) {
            return qname.substring(0, col);
        }
        return null;
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public NamespaceMappings getNamespaceMappings() {
        return this.m_prefixMap;
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public String getPrefix(String namespaceURI) {
        String prefix = this.m_prefixMap.lookupPrefix(namespaceURI);
        return prefix;
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public String getNamespaceURI(String qname, boolean isElement) {
        String uri = "";
        int col = qname.lastIndexOf(58);
        String prefix = col > 0 ? qname.substring(0, col) : "";
        if ((!"".equals(prefix) || isElement) && this.m_prefixMap != null && (uri = this.m_prefixMap.lookupNamespace(prefix)) == null && !prefix.equals("xmlns")) {
            throw new RuntimeException(Utils.messages.createMessage(MsgKey.ER_NAMESPACE_PREFIX, new Object[]{qname.substring(0, col)}));
        }
        return uri;
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public String getNamespaceURIFromPrefix(String prefix) {
        if (this.m_prefixMap == null) {
            return null;
        }
        String uri = this.m_prefixMap.lookupNamespace(prefix);
        return uri;
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void entityReference(String name) throws SAXException {
        flushPending();
        startEntity(name);
        endEntity(name);
        if (this.m_tracer != null) {
            fireEntityReference(name);
        }
    }

    @Override // org.apache.xml.serializer.SerializationHandler
    public void setTransformer(Transformer t) {
        this.m_transformer = t;
        if ((this.m_transformer instanceof SerializerTrace) && ((SerializerTrace) this.m_transformer).hasTraceListeners()) {
            this.m_tracer = (SerializerTrace) this.m_transformer;
        } else {
            this.m_tracer = null;
        }
    }

    @Override // org.apache.xml.serializer.SerializationHandler
    public Transformer getTransformer() {
        return this.m_transformer;
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void characters(Node node) throws SAXException {
        flushPending();
        String data = node.getNodeValue();
        if (data != null) {
            int length = data.length();
            if (length > this.m_charsBuff.length) {
                this.m_charsBuff = new char[(length * 2) + 1];
            }
            data.getChars(0, length, this.m_charsBuff, 0);
            characters(this.m_charsBuff, 0, length);
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void error(SAXParseException exc) throws SAXException {
    }

    @Override // org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException exc) throws SAXException {
        this.m_elemContext.m_startTagOpen = false;
    }

    @Override // org.xml.sax.ErrorHandler
    public void warning(SAXParseException exc) throws SAXException {
    }

    protected void fireStartEntity(String name) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(9, name);
        }
    }

    private void flushMyWriter() {
        if (this.m_writer != null) {
            try {
                this.m_writer.flush();
            } catch (IOException e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireCDATAEvent(char[] chars, int start, int length) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(10, chars, start, length);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireCommentEvent(char[] chars, int start, int length) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(8, new String(chars, start, length));
        }
    }

    public void fireEndEntity(String name) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
        }
    }

    protected void fireStartDoc() throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireEndDoc() throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireStartElem(String elemName) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(3, elemName, this.m_attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireEscapingEvent(String name, String data) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(7, name, data);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireEntityReference(String name) throws SAXException {
        if (this.m_tracer != null) {
            flushMyWriter();
            this.m_tracer.fireGenerateEvent(9, name, (Attributes) null);
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        startDocumentInternal();
        this.m_needToCallStartDocument = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void startDocumentInternal() throws SAXException {
        if (this.m_tracer != null) {
            fireStartDoc();
        }
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void setSourceLocator(SourceLocator locator) {
        this.m_sourceLocator = locator;
    }

    @Override // org.apache.xml.serializer.SerializationHandler
    public void setNamespaceMappings(NamespaceMappings mappings) {
        this.m_prefixMap = mappings;
    }

    @Override // org.apache.xml.serializer.Serializer
    public boolean reset() {
        resetSerializerBase();
        return true;
    }

    private void resetSerializerBase() {
        this.m_attributes.clear();
        this.m_CdataElems = null;
        this.m_cdataTagOpen = false;
        this.m_docIsEmpty = true;
        this.m_doctypePublic = null;
        this.m_doctypeSystem = null;
        this.m_doIndent = false;
        this.m_elemContext = new ElemContext();
        this.m_indentAmount = 0;
        this.m_inEntityRef = false;
        this.m_inExternalDTD = false;
        this.m_mediatype = null;
        this.m_needToCallStartDocument = true;
        this.m_needToOutputDocTypeDecl = false;
        if (this.m_OutputProps != null) {
            this.m_OutputProps.clear();
        }
        if (this.m_OutputPropsDefault != null) {
            this.m_OutputPropsDefault.clear();
        }
        if (this.m_prefixMap != null) {
            this.m_prefixMap.reset();
        }
        this.m_shouldNotWriteXMLHeader = false;
        this.m_sourceLocator = null;
        this.m_standalone = null;
        this.m_standaloneWasSpecified = false;
        this.m_StringOfCDATASections = null;
        this.m_tracer = null;
        this.m_transformer = null;
        this.m_version = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean inTemporaryOutputState() {
        return getEncoding() == null;
    }

    @Override // org.apache.xml.serializer.ExtendedContentHandler
    public void addAttribute(String uri, String localName, String rawName, String type, String value) throws SAXException {
        if (this.m_elemContext.m_startTagOpen) {
            addAttributeAlways(uri, localName, rawName, type, value, false);
        }
    }

    @Override // org.xml.sax.DTDHandler
    public void notationDecl(String arg0, String arg1, String arg2) throws SAXException {
    }

    @Override // org.xml.sax.DTDHandler
    public void unparsedEntityDecl(String arg0, String arg1, String arg2, String arg3) throws SAXException {
    }

    @Override // org.apache.xml.serializer.SerializationHandler
    public void setDTDEntityExpansion(boolean expand) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initCdataElems(String s) {
        if (s != null) {
            int max = s.length();
            boolean inCurly = false;
            boolean foundURI = false;
            StringBuffer buf = new StringBuffer();
            String uri = null;
            for (int i = 0; i < max; i++) {
                char c = s.charAt(i);
                if (Character.isWhitespace(c)) {
                    if (!inCurly) {
                        if (buf.length() > 0) {
                            String localName = buf.toString();
                            if (!foundURI) {
                                uri = "";
                            }
                            addCDATAElement(uri, localName);
                            buf.setLength(0);
                            foundURI = false;
                        }
                    } else {
                        buf.append(c);
                    }
                } else if ('{' == c) {
                    inCurly = true;
                } else if ('}' == c) {
                    foundURI = true;
                    uri = buf.toString();
                    buf.setLength(0);
                    inCurly = false;
                } else {
                    buf.append(c);
                }
            }
            int i2 = buf.length();
            if (i2 > 0) {
                String localName2 = buf.toString();
                if (!foundURI) {
                    uri = "";
                }
                addCDATAElement(uri, localName2);
            }
        }
    }

    private void addCDATAElement(String uri, String localName) {
        if (this.m_CdataElems == null) {
            this.m_CdataElems = new Hashtable();
        }
        Hashtable h = (Hashtable) this.m_CdataElems.get(localName);
        if (h == null) {
            h = new Hashtable();
            this.m_CdataElems.put(localName, h);
        }
        h.put(uri, uri);
    }

    public boolean documentIsEmpty() {
        return this.m_docIsEmpty && this.m_elemContext.m_currentElemDepth == 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isCdataSection() {
        if (this.m_StringOfCDATASections == null) {
            return false;
        }
        if (this.m_elemContext.m_elementLocalName == null) {
            String localName = getLocalName(this.m_elemContext.m_elementName);
            this.m_elemContext.m_elementLocalName = localName;
        }
        if (this.m_elemContext.m_elementURI == null) {
            this.m_elemContext.m_elementURI = getElementURI();
        } else if (this.m_elemContext.m_elementURI.length() == 0) {
            if (this.m_elemContext.m_elementName == null) {
                this.m_elemContext.m_elementName = this.m_elemContext.m_elementLocalName;
            } else if (this.m_elemContext.m_elementLocalName.length() < this.m_elemContext.m_elementName.length()) {
                this.m_elemContext.m_elementURI = getElementURI();
            }
        }
        Hashtable h = (Hashtable) this.m_CdataElems.get(this.m_elemContext.m_elementLocalName);
        if (h == null) {
            return false;
        }
        Object obj = h.get(this.m_elemContext.m_elementURI);
        if (obj == null) {
            return false;
        }
        return true;
    }

    private String getElementURI() {
        String uri;
        String prefix = getPrefixPart(this.m_elemContext.m_elementName);
        if (prefix == null) {
            uri = this.m_prefixMap.lookupNamespace("");
        } else {
            uri = this.m_prefixMap.lookupNamespace(prefix);
        }
        if (uri == null) {
            return "";
        }
        return uri;
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public String getOutputProperty(String name) {
        String val = getOutputPropertyNonDefault(name);
        if (val == null) {
            return getOutputPropertyDefault(name);
        }
        return val;
    }

    public String getOutputPropertyNonDefault(String name) {
        return getProp(name, false);
    }

    @Override // org.apache.xml.serializer.Serializer
    public Object asDOM3Serializer() throws IOException {
        return new DOM3SerializerImpl(this);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public String getOutputPropertyDefault(String name) {
        return getProp(name, true);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setOutputProperty(String name, String val) {
        setProp(name, val, false);
    }

    @Override // org.apache.xml.serializer.XSLOutputAttributes
    public void setOutputPropertyDefault(String name, String val) {
        setProp(name, val, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set getOutputPropDefaultKeys() {
        return this.m_OutputPropsDefault.keySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set getOutputPropKeys() {
        return this.m_OutputProps.keySet();
    }

    private String getProp(String name, boolean defaultVal) {
        if (this.m_OutputProps == null) {
            this.m_OutputProps = new HashMap();
            this.m_OutputPropsDefault = new HashMap();
        }
        if (defaultVal) {
            String val = (String) this.m_OutputPropsDefault.get(name);
            return val;
        }
        String val2 = (String) this.m_OutputProps.get(name);
        return val2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setProp(String name, String val, boolean defaultVal) {
        String newVal;
        if (this.m_OutputProps == null) {
            this.m_OutputProps = new HashMap();
            this.m_OutputPropsDefault = new HashMap();
        }
        if (defaultVal) {
            this.m_OutputPropsDefault.put(name, val);
            return;
        }
        if (Constants.ATTRNAME_OUTPUT_CDATA_SECTION_ELEMENTS.equals(name) && val != null) {
            initCdataElems(val);
            String oldVal = (String) this.m_OutputProps.get(name);
            if (oldVal == null) {
                newVal = oldVal + ' ' + val;
            } else {
                newVal = val;
            }
            this.m_OutputProps.put(name, newVal);
            return;
        }
        this.m_OutputProps.put(name, val);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static char getFirstCharLocName(String name) {
        int i = name.indexOf(125);
        if (i < 0) {
            char first = name.charAt(0);
            return first;
        }
        char first2 = name.charAt(i + 1);
        return first2;
    }
}

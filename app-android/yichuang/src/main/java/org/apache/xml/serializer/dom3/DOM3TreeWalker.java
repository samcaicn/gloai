package org.apache.xml.serializer.dom3;

import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import org.apache.xalan.templates.Constants;
import org.apache.xml.serializer.OutputPropertiesFactory;
import org.apache.xml.serializer.SerializationHandler;
import org.apache.xml.serializer.SerializerConstants;
import org.apache.xml.serializer.utils.MsgKey;
import org.apache.xml.serializer.utils.Utils;
import org.apache.xml.serializer.utils.XML11Char;
import org.apache.xml.serializer.utils.XMLChar;
import org.w3c.dom.Attr;
import org.w3c.dom.CDATASection;
import org.w3c.dom.Comment;
import org.w3c.dom.DOMErrorHandler;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.Entity;
import org.w3c.dom.EntityReference;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.w3c.dom.ls.LSSerializerFilter;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.LocatorImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
final class DOM3TreeWalker {
    private static final int CANONICAL = 1;
    private static final int CDATA = 2;
    private static final int CHARNORMALIZE = 4;
    private static final int COMMENTS = 8;
    private static final int DISCARDDEFAULT = 32768;
    private static final int DTNORMALIZE = 16;
    private static final int ELEM_CONTENT_WHITESPACE = 32;
    private static final int ENTITIES = 64;
    private static final int IGNORE_CHAR_DENORMALIZE = 131072;
    private static final int INFOSET = 128;
    private static final int NAMESPACEDECLS = 512;
    private static final int NAMESPACES = 256;
    private static final int NORMALIZECHARS = 1024;
    private static final int PRETTY_PRINT = 65536;
    private static final int SCHEMAVALIDATE = 8192;
    private static final int SPLITCDATA = 2048;
    private static final int VALIDATE = 4096;
    private static final int WELLFORMED = 16384;
    private static final int XMLDECL = 262144;
    private static final String XMLNS_PREFIX = "xmlns";
    private static final String XMLNS_URI = "http://www.w3.org/2000/xmlns/";
    private static final String XML_PREFIX = "xml";
    private static final String XML_URI = "http://www.w3.org/XML/1998/namespace";
    private static final Hashtable s_propKeys = new Hashtable();
    private Properties fDOMConfigProperties;
    private DOMErrorHandler fErrorHandler;
    private LSSerializerFilter fFilter;
    private LexicalHandler fLexicalHandler;
    private String fNewLine;
    private SerializationHandler fSerializer;
    private int fWhatToShowFilter;
    private LocatorImpl fLocator = new LocatorImpl();
    private boolean fInEntityRef = false;
    private String fXMLVersion = null;
    private boolean fIsXMLVersion11 = false;
    private boolean fIsLevel3DOM = false;
    private int fFeatures = 0;
    boolean fNextIsRaw = false;
    private int fElementDepth = 0;
    protected NamespaceSupport fNSBinder = new NamespaceSupport();
    protected NamespaceSupport fLocalNSBinder = new NamespaceSupport();

    /* JADX INFO: Access modifiers changed from: package-private */
    public DOM3TreeWalker(SerializationHandler serialHandler, DOMErrorHandler errHandler, LSSerializerFilter filter, String newLine) {
        this.fSerializer = null;
        this.fErrorHandler = null;
        this.fFilter = null;
        this.fLexicalHandler = null;
        this.fNewLine = null;
        this.fDOMConfigProperties = null;
        this.fSerializer = serialHandler;
        this.fErrorHandler = errHandler;
        this.fFilter = filter;
        this.fLexicalHandler = null;
        this.fNewLine = newLine;
        this.fDOMConfigProperties = this.fSerializer.getOutputFormat();
        this.fSerializer.setDocumentLocator(this.fLocator);
        initProperties(this.fDOMConfigProperties);
        try {
            this.fLocator.setSystemId(System.getProperty("user.dir") + File.separator + "dummy.xsl");
        } catch (SecurityException e) {
        }
    }

    public void traverse(Node pos) throws SAXException {
        this.fSerializer.startDocument();
        if (pos.getNodeType() != 9) {
            Document ownerDoc = pos.getOwnerDocument();
            if (ownerDoc != null && ownerDoc.getImplementation().hasFeature("Core", "3.0")) {
                this.fIsLevel3DOM = true;
            }
        } else if (((Document) pos).getImplementation().hasFeature("Core", "3.0")) {
            this.fIsLevel3DOM = true;
        }
        if (this.fSerializer instanceof LexicalHandler) {
            this.fLexicalHandler = this.fSerializer;
        }
        if (this.fFilter != null) {
            this.fWhatToShowFilter = this.fFilter.getWhatToShow();
        }
        while (pos != null) {
            startNode(pos);
            Node nextNode = pos.getFirstChild();
            while (nextNode == null) {
                endNode(pos);
                if (!pos.equals(pos)) {
                    nextNode = pos.getNextSibling();
                    if (nextNode == null && ((pos = pos.getParentNode()) == null || pos.equals(pos))) {
                        if (pos != null) {
                            endNode(pos);
                        }
                        nextNode = null;
                    }
                }
                pos = nextNode;
            }
            pos = nextNode;
        }
        this.fSerializer.endDocument();
    }

    public void traverse(Node pos, Node top) throws SAXException {
        this.fSerializer.startDocument();
        if (pos.getNodeType() != 9) {
            Document ownerDoc = pos.getOwnerDocument();
            if (ownerDoc != null && ownerDoc.getImplementation().hasFeature("Core", "3.0")) {
                this.fIsLevel3DOM = true;
            }
        } else if (((Document) pos).getImplementation().hasFeature("Core", "3.0")) {
            this.fIsLevel3DOM = true;
        }
        if (this.fSerializer instanceof LexicalHandler) {
            this.fLexicalHandler = this.fSerializer;
        }
        if (this.fFilter != null) {
            this.fWhatToShowFilter = this.fFilter.getWhatToShow();
        }
        while (pos != null) {
            startNode(pos);
            Node nextNode = pos.getFirstChild();
            while (nextNode == null) {
                endNode(pos);
                if (top == null || !top.equals(pos)) {
                    nextNode = pos.getNextSibling();
                    if (nextNode == null && ((pos = pos.getParentNode()) == null || (top != null && top.equals(pos)))) {
                        nextNode = null;
                        break;
                    }
                }
            }
            pos = nextNode;
        }
        this.fSerializer.endDocument();
    }

    private final void dispatachChars(Node node) throws SAXException {
        if (this.fSerializer != null) {
            this.fSerializer.characters(node);
        } else {
            String data = ((Text) node).getData();
            this.fSerializer.characters(data.toCharArray(), 0, data.length());
        }
    }

    protected void startNode(Node node) throws SAXException {
        if (node instanceof Locator) {
            Locator loc = (Locator) node;
            this.fLocator.setColumnNumber(loc.getColumnNumber());
            this.fLocator.setLineNumber(loc.getLineNumber());
            this.fLocator.setPublicId(loc.getPublicId());
            this.fLocator.setSystemId(loc.getSystemId());
        } else {
            this.fLocator.setColumnNumber(0);
            this.fLocator.setLineNumber(0);
        }
        switch (node.getNodeType()) {
            case 1:
                serializeElement((Element) node, true);
                return;
            case 2:
            case 6:
            case 9:
            case 11:
            default:
                return;
            case 3:
                serializeText((Text) node);
                return;
            case 4:
                serializeCDATASection((CDATASection) node);
                return;
            case 5:
                serializeEntityReference((EntityReference) node, true);
                return;
            case 7:
                serializePI((ProcessingInstruction) node);
                return;
            case 8:
                serializeComment((Comment) node);
                return;
            case 10:
                serializeDocType((DocumentType) node, true);
                return;
        }
    }

    protected void endNode(Node node) throws SAXException {
        switch (node.getNodeType()) {
            case 1:
                serializeElement((Element) node, false);
                return;
            case 4:
            case 9:
            default:
                return;
            case 5:
                serializeEntityReference((EntityReference) node, false);
                return;
            case 10:
                serializeDocType((DocumentType) node, false);
                return;
        }
    }

    protected boolean applyFilter(Node node, int nodeType) {
        if (this.fFilter != null && (this.fWhatToShowFilter & nodeType) != 0) {
            short code = this.fFilter.acceptNode(node);
            switch (code) {
                case 2:
                case 3:
                    return false;
                default:
                    return true;
            }
        }
        return true;
    }

    protected void serializeDocType(DocumentType node, boolean bStart) throws SAXException {
        String docTypeName = node.getNodeName();
        String publicId = node.getPublicId();
        String systemId = node.getSystemId();
        String internalSubset = node.getInternalSubset();
        if (internalSubset != null && !"".equals(internalSubset)) {
            if (bStart) {
                try {
                    Writer writer = this.fSerializer.getWriter();
                    StringBuffer dtd = new StringBuffer();
                    dtd.append("<!DOCTYPE ");
                    dtd.append(docTypeName);
                    if (publicId != null) {
                        dtd.append(" PUBLIC \"");
                        dtd.append(publicId);
                        dtd.append('\"');
                    }
                    if (systemId != null) {
                        if (publicId == null) {
                            dtd.append(" SYSTEM \"");
                        } else {
                            dtd.append(" \"");
                        }
                        dtd.append(systemId);
                        dtd.append('\"');
                    }
                    dtd.append(" [ ");
                    dtd.append(this.fNewLine);
                    dtd.append(internalSubset);
                    dtd.append("]>");
                    dtd.append(new String(this.fNewLine));
                    writer.write(dtd.toString());
                    writer.flush();
                    return;
                } catch (IOException e) {
                    throw new SAXException(Utils.messages.createMessage(MsgKey.ER_WRITING_INTERNAL_SUBSET, null), e);
                }
            }
            return;
        }
        if (bStart) {
            if (this.fLexicalHandler != null) {
                this.fLexicalHandler.startDTD(docTypeName, publicId, systemId);
            }
        } else if (this.fLexicalHandler != null) {
            this.fLexicalHandler.endDTD();
        }
    }

    protected void serializeComment(Comment node) throws SAXException {
        if ((this.fFeatures & 8) != 0) {
            String data = node.getData();
            if ((this.fFeatures & 16384) != 0) {
                isCommentWellFormed(data);
            }
            if (this.fLexicalHandler == null || !applyFilter(node, 128)) {
                return;
            }
            this.fLexicalHandler.comment(data.toCharArray(), 0, data.length());
        }
    }

    protected void serializeElement(Element node, boolean bStart) throws SAXException {
        if (bStart) {
            this.fElementDepth++;
            if ((this.fFeatures & 16384) != 0) {
                isElementWellFormed(node);
            }
            if (!applyFilter(node, 1)) {
                return;
            }
            if ((this.fFeatures & 256) != 0) {
                this.fNSBinder.pushContext();
                this.fLocalNSBinder.reset();
                recordLocalNSDecl(node);
                fixupElementNS(node);
            }
            this.fSerializer.startElement(node.getNamespaceURI(), node.getLocalName(), node.getNodeName());
            serializeAttList(node);
            return;
        }
        this.fElementDepth--;
        if (!applyFilter(node, 1)) {
            return;
        }
        this.fSerializer.endElement(node.getNamespaceURI(), node.getLocalName(), node.getNodeName());
        if ((this.fFeatures & 256) != 0) {
            this.fNSBinder.popContext();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x022c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02a7 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0257 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void serializeAttList(org.w3c.dom.Element r37) throws org.xml.sax.SAXException {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.serializer.dom3.DOM3TreeWalker.serializeAttList(org.w3c.dom.Element):void");
    }

    protected void serializePI(ProcessingInstruction node) throws SAXException {
        String name = node.getNodeName();
        if ((this.fFeatures & 16384) != 0) {
            isPIWellFormed(node);
        }
        if (!applyFilter(node, 64)) {
            return;
        }
        if (!name.equals("xslt-next-is-raw")) {
            this.fSerializer.processingInstruction(name, node.getData());
        } else {
            this.fNextIsRaw = true;
        }
    }

    protected void serializeCDATASection(CDATASection node) throws SAXException {
        if ((this.fFeatures & 16384) != 0) {
            isCDATASectionWellFormed(node);
        }
        if ((this.fFeatures & 2) != 0) {
            String nodeValue = node.getNodeValue();
            int endIndex = nodeValue.indexOf(SerializerConstants.CDATA_DELIMITER_CLOSE);
            if ((this.fFeatures & 2048) != 0) {
                if (endIndex >= 0) {
                    String relatedData = nodeValue.substring(0, endIndex + 2);
                    String msg = Utils.messages.createMessage(MsgKey.ER_CDATA_SECTIONS_SPLIT, null);
                    if (this.fErrorHandler != null) {
                        this.fErrorHandler.handleError(new DOMErrorImpl((short) 1, msg, MsgKey.ER_CDATA_SECTIONS_SPLIT, null, relatedData, null));
                    }
                }
            } else if (endIndex >= 0) {
                nodeValue.substring(0, endIndex + 2);
                String msg2 = Utils.messages.createMessage(MsgKey.ER_CDATA_SECTIONS_SPLIT, null);
                if (this.fErrorHandler != null) {
                    this.fErrorHandler.handleError(new DOMErrorImpl((short) 2, msg2, MsgKey.ER_CDATA_SECTIONS_SPLIT));
                    return;
                }
                return;
            }
            if (!applyFilter(node, 8)) {
                return;
            }
            if (this.fLexicalHandler != null) {
                this.fLexicalHandler.startCDATA();
            }
            dispatachChars(node);
            if (this.fLexicalHandler != null) {
                this.fLexicalHandler.endCDATA();
                return;
            }
            return;
        }
        dispatachChars(node);
    }

    protected void serializeText(Text node) throws SAXException {
        if (this.fNextIsRaw) {
            this.fNextIsRaw = false;
            this.fSerializer.processingInstruction("javax.xml.transform.disable-output-escaping", "");
            dispatachChars(node);
            this.fSerializer.processingInstruction("javax.xml.transform.enable-output-escaping", "");
            return;
        }
        boolean bDispatch = false;
        if ((this.fFeatures & 16384) != 0) {
            isTextWellFormed(node);
        }
        boolean isElementContentWhitespace = false;
        if (this.fIsLevel3DOM) {
            isElementContentWhitespace = node.isElementContentWhitespace();
        }
        if (isElementContentWhitespace) {
            if ((this.fFeatures & 32) != 0) {
                bDispatch = true;
            }
        } else {
            bDispatch = true;
        }
        if (applyFilter(node, 4) && bDispatch) {
            dispatachChars(node);
        }
    }

    protected void serializeEntityReference(EntityReference node, boolean bStart) throws SAXException {
        if (bStart) {
            if ((this.fFeatures & 64) != 0) {
                if ((this.fFeatures & 16384) != 0) {
                    isEntityReferneceWellFormed(node);
                }
                if ((this.fFeatures & 256) != 0) {
                    checkUnboundPrefixInEntRef(node);
                }
            }
            if (this.fLexicalHandler != null) {
                this.fLexicalHandler.startEntity(node.getNodeName());
                return;
            }
            return;
        }
        if (this.fLexicalHandler != null) {
            this.fLexicalHandler.endEntity(node.getNodeName());
        }
    }

    protected boolean isXMLName(String s, boolean xml11Version) {
        if (s == null) {
            return false;
        }
        if (!xml11Version) {
            return XMLChar.isValidName(s);
        }
        return XML11Char.isXML11ValidName(s);
    }

    protected boolean isValidQName(String prefix, String local, boolean xml11Version) {
        if (local == null) {
            return false;
        }
        if (!xml11Version) {
            if ((prefix != null && !XMLChar.isValidNCName(prefix)) || !XMLChar.isValidNCName(local)) {
                return false;
            }
            return true;
        }
        if ((prefix != null && !XML11Char.isXML11ValidNCName(prefix)) || !XML11Char.isXML11ValidNCName(local)) {
            return false;
        }
        return true;
    }

    protected boolean isWFXMLChar(String chardata, Character refInvalidChar) {
        if (chardata == null || chardata.length() == 0) {
            return true;
        }
        char[] dataarray = chardata.toCharArray();
        int datalength = dataarray.length;
        if (this.fIsXMLVersion11) {
            int i = 0;
            while (i < datalength) {
                int i2 = i + 1;
                if (!XML11Char.isXML11Invalid(dataarray[i])) {
                    i = i2;
                } else {
                    char ch = dataarray[i2 - 1];
                    if (XMLChar.isHighSurrogate(ch) && i2 < datalength) {
                        int i3 = i2 + 1;
                        char ch2 = dataarray[i2];
                        if (XMLChar.isLowSurrogate(ch2) && XMLChar.isSupplemental(XMLChar.supplemental(ch, ch2))) {
                            i = i3;
                        }
                    }
                    new Character(ch);
                    return false;
                }
            }
        } else {
            int i4 = 0;
            while (i4 < datalength) {
                int i5 = i4 + 1;
                if (!XMLChar.isInvalid(dataarray[i4])) {
                    i4 = i5;
                } else {
                    char ch3 = dataarray[i5 - 1];
                    if (XMLChar.isHighSurrogate(ch3) && i5 < datalength) {
                        int i6 = i5 + 1;
                        char ch22 = dataarray[i5];
                        if (XMLChar.isLowSurrogate(ch22) && XMLChar.isSupplemental(XMLChar.supplemental(ch3, ch22))) {
                            i4 = i6;
                        }
                    }
                    new Character(ch3);
                    return false;
                }
            }
        }
        return true;
    }

    protected Character isWFXMLChar(String chardata) {
        if (chardata == null || chardata.length() == 0) {
            return null;
        }
        char[] dataarray = chardata.toCharArray();
        int datalength = dataarray.length;
        if (this.fIsXMLVersion11) {
            int i = 0;
            while (i < datalength) {
                int i2 = i + 1;
                if (!XML11Char.isXML11Invalid(dataarray[i])) {
                    i = i2;
                } else {
                    char ch = dataarray[i2 - 1];
                    if (XMLChar.isHighSurrogate(ch) && i2 < datalength) {
                        int i3 = i2 + 1;
                        char ch2 = dataarray[i2];
                        if (XMLChar.isLowSurrogate(ch2) && XMLChar.isSupplemental(XMLChar.supplemental(ch, ch2))) {
                            i = i3;
                        }
                    }
                    Character refInvalidChar = new Character(ch);
                    return refInvalidChar;
                }
            }
        } else {
            int i4 = 0;
            while (i4 < datalength) {
                int i5 = i4 + 1;
                if (!XMLChar.isInvalid(dataarray[i4])) {
                    i4 = i5;
                } else {
                    char ch3 = dataarray[i5 - 1];
                    if (XMLChar.isHighSurrogate(ch3) && i5 < datalength) {
                        int i6 = i5 + 1;
                        char ch22 = dataarray[i5];
                        if (XMLChar.isLowSurrogate(ch22) && XMLChar.isSupplemental(XMLChar.supplemental(ch3, ch22))) {
                            i4 = i6;
                        }
                    }
                    Character refInvalidChar2 = new Character(ch3);
                    return refInvalidChar2;
                }
            }
        }
        return null;
    }

    protected void isCommentWellFormed(String data) {
        int i;
        if (data == null || data.length() == 0) {
            return;
        }
        char[] dataarray = data.toCharArray();
        int datalength = dataarray.length;
        char c = '-';
        if (this.fIsXMLVersion11) {
            int i2 = 0;
            while (i2 < datalength) {
                int i3 = i2 + 1;
                char c2 = dataarray[i2];
                if (XML11Char.isXML11Invalid(c2)) {
                    if (XMLChar.isHighSurrogate(c2) && i3 < datalength) {
                        int i4 = i3 + 1;
                        char c22 = dataarray[i3];
                        if (XMLChar.isLowSurrogate(c22) && XMLChar.isSupplemental(XMLChar.supplemental(c2, c22))) {
                            i2 = i4;
                        } else {
                            i3 = i4;
                        }
                    }
                    String msg = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_COMMENT, new Object[]{new Character(c2)});
                    if (this.fErrorHandler != null) {
                        this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg, MsgKey.ER_WF_INVALID_CHARACTER, null, null, null));
                    }
                } else if (c2 == c && i3 < datalength && dataarray[i3] == c) {
                    String msg2 = Utils.messages.createMessage(MsgKey.ER_WF_DASH_IN_COMMENT, null);
                    if (this.fErrorHandler != null) {
                        this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg2, MsgKey.ER_WF_INVALID_CHARACTER, null, null, null));
                    }
                }
                i2 = i3;
                c = '-';
            }
            return;
        }
        int i5 = 0;
        while (i5 < datalength) {
            int i6 = i5 + 1;
            char c3 = dataarray[i5];
            if (XMLChar.isInvalid(c3)) {
                if (XMLChar.isHighSurrogate(c3) && i6 < datalength) {
                    int i7 = i6 + 1;
                    char c23 = dataarray[i6];
                    if (XMLChar.isLowSurrogate(c23) && XMLChar.isSupplemental(XMLChar.supplemental(c3, c23))) {
                        i5 = i7;
                    } else {
                        i6 = i7;
                    }
                }
                String msg3 = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_COMMENT, new Object[]{new Character(c3)});
                if (this.fErrorHandler == null) {
                    i = i6;
                } else {
                    i = i6;
                    this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg3, MsgKey.ER_WF_INVALID_CHARACTER, null, null, null));
                }
                i5 = i;
            } else {
                if (c3 == '-' && i6 < datalength && dataarray[i6] == '-') {
                    String msg4 = Utils.messages.createMessage(MsgKey.ER_WF_DASH_IN_COMMENT, null);
                    if (this.fErrorHandler != null) {
                        this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg4, MsgKey.ER_WF_INVALID_CHARACTER, null, null, null));
                    }
                }
                i5 = i6;
            }
        }
    }

    protected void isElementWellFormed(Node node) {
        boolean isNameWF;
        if ((this.fFeatures & 256) != 0) {
            isNameWF = isValidQName(node.getPrefix(), node.getLocalName(), this.fIsXMLVersion11);
        } else {
            isNameWF = isXMLName(node.getNodeName(), this.fIsXMLVersion11);
        }
        if (!isNameWF) {
            String msg = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_NODE_NAME, new Object[]{"Element", node.getNodeName()});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg, MsgKey.ER_WF_INVALID_CHARACTER_IN_NODE_NAME, null, null, null));
            }
        }
    }

    protected void isAttributeWellFormed(Node node) {
        boolean isNameWF;
        if ((this.fFeatures & 256) != 0) {
            isNameWF = isValidQName(node.getPrefix(), node.getLocalName(), this.fIsXMLVersion11);
        } else {
            isNameWF = isXMLName(node.getNodeName(), this.fIsXMLVersion11);
        }
        if (!isNameWF) {
            String msg = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_NODE_NAME, new Object[]{"Attr", node.getNodeName()});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg, MsgKey.ER_WF_INVALID_CHARACTER_IN_NODE_NAME, null, null, null));
            }
        }
        String value = node.getNodeValue();
        if (value.indexOf(60) >= 0) {
            String msg2 = Utils.messages.createMessage(MsgKey.ER_WF_LT_IN_ATTVAL, new Object[]{((Attr) node).getOwnerElement().getNodeName(), node.getNodeName()});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg2, MsgKey.ER_WF_LT_IN_ATTVAL, null, null, null));
            }
        }
        NodeList children = node.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child != null) {
                switch (child.getNodeType()) {
                    case 3:
                        isTextWellFormed((Text) child);
                        break;
                    case 5:
                        isEntityReferneceWellFormed((EntityReference) child);
                        break;
                }
            }
        }
    }

    protected void isPIWellFormed(ProcessingInstruction node) {
        if (!isXMLName(node.getNodeName(), this.fIsXMLVersion11)) {
            String msg = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_NODE_NAME, new Object[]{"ProcessingInstruction", node.getTarget()});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg, MsgKey.ER_WF_INVALID_CHARACTER_IN_NODE_NAME, null, null, null));
            }
        }
        String msg2 = node.getData();
        Character invalidChar = isWFXMLChar(msg2);
        if (invalidChar != null) {
            String msg3 = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_PI, new Object[]{Integer.toHexString(Character.getNumericValue(invalidChar.charValue()))});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg3, MsgKey.ER_WF_INVALID_CHARACTER, null, null, null));
            }
        }
    }

    protected void isCDATASectionWellFormed(CDATASection node) {
        Character invalidChar = isWFXMLChar(node.getData());
        if (invalidChar != null) {
            String msg = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_CDATA, new Object[]{Integer.toHexString(Character.getNumericValue(invalidChar.charValue()))});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg, MsgKey.ER_WF_INVALID_CHARACTER, null, null, null));
            }
        }
    }

    protected void isTextWellFormed(Text node) {
        Character invalidChar = isWFXMLChar(node.getData());
        if (invalidChar != null) {
            String msg = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_TEXT, new Object[]{Integer.toHexString(Character.getNumericValue(invalidChar.charValue()))});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg, MsgKey.ER_WF_INVALID_CHARACTER, null, null, null));
            }
        }
    }

    protected void isEntityReferneceWellFormed(EntityReference node) {
        String nodeNamespaceURI;
        if (!isXMLName(node.getNodeName(), this.fIsXMLVersion11)) {
            String msg = Utils.messages.createMessage(MsgKey.ER_WF_INVALID_CHARACTER_IN_NODE_NAME, new Object[]{"EntityReference", node.getNodeName()});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg, MsgKey.ER_WF_INVALID_CHARACTER_IN_NODE_NAME, null, null, null));
            }
        }
        Node parent = node.getParentNode();
        DocumentType docType = node.getOwnerDocument().getDoctype();
        if (docType != null) {
            NamedNodeMap entities = docType.getEntities();
            for (int i = 0; i < entities.getLength(); i++) {
                Entity ent = (Entity) entities.item(i);
                String nodeName = node.getNodeName() == null ? "" : node.getNodeName();
                if (node.getNamespaceURI() == null) {
                    nodeNamespaceURI = "";
                } else {
                    nodeNamespaceURI = node.getNamespaceURI();
                }
                String entName = ent.getNodeName() == null ? "" : ent.getNodeName();
                String entNamespaceURI = ent.getNamespaceURI() != null ? ent.getNamespaceURI() : "";
                if (parent.getNodeType() == 1 && entNamespaceURI.equals(nodeNamespaceURI) && entName.equals(nodeName) && ent.getNotationName() != null) {
                    String msg2 = Utils.messages.createMessage(MsgKey.ER_WF_REF_TO_UNPARSED_ENT, new Object[]{node.getNodeName()});
                    if (this.fErrorHandler != null) {
                        this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg2, MsgKey.ER_WF_REF_TO_UNPARSED_ENT, null, null, null));
                    }
                }
                if (parent.getNodeType() == 2 && entNamespaceURI.equals(nodeNamespaceURI) && entName.equals(nodeName) && (ent.getPublicId() != null || ent.getSystemId() != null || ent.getNotationName() != null)) {
                    String msg3 = Utils.messages.createMessage(MsgKey.ER_WF_REF_TO_EXTERNAL_ENT, new Object[]{node.getNodeName()});
                    if (this.fErrorHandler != null) {
                        this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg3, MsgKey.ER_WF_REF_TO_EXTERNAL_ENT, null, null, null));
                    }
                }
            }
        }
    }

    protected void checkUnboundPrefixInEntRef(Node node) {
        Node child = node.getFirstChild();
        while (child != null) {
            Node next = child.getNextSibling();
            if (child.getNodeType() == 1) {
                String prefix = child.getPrefix();
                if (prefix != null && this.fNSBinder.getURI(prefix) == null) {
                    String msg = Utils.messages.createMessage("unbound-prefix-in-entity-reference", new Object[]{node.getNodeName(), child.getNodeName(), prefix});
                    if (this.fErrorHandler != null) {
                        this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg, "unbound-prefix-in-entity-reference", null, null, null));
                    }
                }
                NamedNodeMap attrs = child.getAttributes();
                for (int i = 0; i < attrs.getLength(); i++) {
                    String attrPrefix = attrs.item(i).getPrefix();
                    if (attrPrefix != null && this.fNSBinder.getURI(attrPrefix) == null) {
                        String msg2 = Utils.messages.createMessage("unbound-prefix-in-entity-reference", new Object[]{node.getNodeName(), child.getNodeName(), attrs.item(i)});
                        if (this.fErrorHandler != null) {
                            this.fErrorHandler.handleError(new DOMErrorImpl((short) 3, msg2, "unbound-prefix-in-entity-reference", null, null, null));
                        }
                    }
                }
            }
            if (child.hasChildNodes()) {
                checkUnboundPrefixInEntRef(child);
            }
            child = next;
        }
    }

    protected void recordLocalNSDecl(Node node) {
        NamedNodeMap atts = ((Element) node).getAttributes();
        int length = atts.getLength();
        for (int i = 0; i < length; i++) {
            Node attr = atts.item(i);
            String localName = attr.getLocalName();
            String attrPrefix = attr.getPrefix();
            String attrValue = attr.getNodeValue();
            String attrNS = attr.getNamespaceURI();
            String localName2 = (localName == null || "xmlns".equals(localName)) ? "" : localName;
            String attrPrefix2 = attrPrefix == null ? "" : attrPrefix;
            String attrValue2 = attrValue == null ? "" : attrValue;
            if ("http://www.w3.org/2000/xmlns/".equals(attrNS == null ? "" : attrNS)) {
                if ("http://www.w3.org/2000/xmlns/".equals(attrValue2)) {
                    String msg = Utils.messages.createMessage(MsgKey.ER_NS_PREFIX_CANNOT_BE_BOUND, new Object[]{attrPrefix2, "http://www.w3.org/2000/xmlns/"});
                    if (this.fErrorHandler != null) {
                        this.fErrorHandler.handleError(new DOMErrorImpl((short) 2, msg, MsgKey.ER_NS_PREFIX_CANNOT_BE_BOUND, null, null, null));
                    }
                } else if ("xmlns".equals(attrPrefix2)) {
                    if (attrValue2.length() != 0) {
                        this.fNSBinder.declarePrefix(localName2, attrValue2);
                    }
                } else {
                    this.fNSBinder.declarePrefix("", attrValue2);
                }
            }
        }
    }

    protected void fixupElementNS(Node node) throws SAXException {
        String namespaceURI = ((Element) node).getNamespaceURI();
        String prefix = ((Element) node).getPrefix();
        String localName = ((Element) node).getLocalName();
        if (namespaceURI != null) {
            String prefix2 = prefix == null ? "" : prefix;
            String inScopeNamespaceURI = this.fNSBinder.getURI(prefix2);
            if (inScopeNamespaceURI == null || !inScopeNamespaceURI.equals(namespaceURI)) {
                if ((this.fFeatures & 512) != 0) {
                    if ("".equals(prefix2) || "".equals(namespaceURI)) {
                        ((Element) node).setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", namespaceURI);
                    } else {
                        ((Element) node).setAttributeNS("http://www.w3.org/2000/xmlns/", Constants.ATTRNAME_XMLNS + prefix2, namespaceURI);
                    }
                }
                this.fLocalNSBinder.declarePrefix(prefix2, namespaceURI);
                this.fNSBinder.declarePrefix(prefix2, namespaceURI);
                return;
            }
            return;
        }
        if (localName == null || "".equals(localName)) {
            String msg = Utils.messages.createMessage(MsgKey.ER_NULL_LOCAL_ELEMENT_NAME, new Object[]{node.getNodeName()});
            if (this.fErrorHandler != null) {
                this.fErrorHandler.handleError(new DOMErrorImpl((short) 2, msg, MsgKey.ER_NULL_LOCAL_ELEMENT_NAME, null, null, null));
                return;
            }
            return;
        }
        String namespaceURI2 = this.fNSBinder.getURI("");
        if (namespaceURI2 != null && namespaceURI2.length() > 0) {
            ((Element) node).setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", "");
            this.fLocalNSBinder.declarePrefix("", "");
            this.fNSBinder.declarePrefix("", "");
        }
    }

    static {
        Integer val = new Integer(2);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}cdata-sections", val);
        Integer val2 = new Integer(8);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}comments", val2);
        Integer val3 = new Integer(32);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}element-content-whitespace", val3);
        Integer val4 = new Integer(64);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}entities", val4);
        Integer val5 = new Integer(256);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}namespaces", val5);
        Integer val6 = new Integer(512);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}namespace-declarations", val6);
        Integer val7 = new Integer(2048);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}split-cdata-sections", val7);
        Integer val8 = new Integer(16384);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}well-formed", val8);
        Integer val9 = new Integer(32768);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}discard-default-content", val9);
        s_propKeys.put("{http://www.w3.org/TR/DOM-Level-3-LS}format-pretty-print", "");
        s_propKeys.put("omit-xml-declaration", "");
        s_propKeys.put("{http://xml.apache.org/xerces-2j}xml-version", "");
        s_propKeys.put("encoding", "");
        s_propKeys.put("{http://xml.apache.org/xerces-2j}entities", "");
    }

    protected void initProperties(Properties properties) {
        Enumeration keys = properties.keys();
        while (keys.hasMoreElements()) {
            String key = (String) keys.nextElement();
            Object iobj = s_propKeys.get(key);
            if (iobj != null) {
                if (iobj instanceof Integer) {
                    int BITFLAG = ((Integer) iobj).intValue();
                    if (properties.getProperty(key).endsWith("yes")) {
                        this.fFeatures |= BITFLAG;
                    } else {
                        this.fFeatures &= ~BITFLAG;
                    }
                } else if ("{http://www.w3.org/TR/DOM-Level-3-LS}format-pretty-print".equals(key)) {
                    if (properties.getProperty(key).endsWith("yes")) {
                        this.fSerializer.setIndent(true);
                        this.fSerializer.setIndentAmount(3);
                    } else {
                        this.fSerializer.setIndent(false);
                    }
                } else if ("omit-xml-declaration".equals(key)) {
                    if (properties.getProperty(key).endsWith("yes")) {
                        this.fSerializer.setOmitXMLDeclaration(true);
                    } else {
                        this.fSerializer.setOmitXMLDeclaration(false);
                    }
                } else if ("{http://xml.apache.org/xerces-2j}xml-version".equals(key)) {
                    String version = properties.getProperty(key);
                    if (SerializerConstants.XMLVERSION11.equals(version)) {
                        this.fIsXMLVersion11 = true;
                        this.fSerializer.setVersion(version);
                    } else {
                        this.fSerializer.setVersion(SerializerConstants.XMLVERSION10);
                    }
                } else if ("encoding".equals(key)) {
                    String encoding = properties.getProperty(key);
                    if (encoding != null) {
                        this.fSerializer.setEncoding(encoding);
                    }
                } else if ("{http://xml.apache.org/xerces-2j}entities".equals(key)) {
                    if (properties.getProperty(key).endsWith("yes")) {
                        this.fSerializer.setDTDEntityExpansion(false);
                    } else {
                        this.fSerializer.setDTDEntityExpansion(true);
                    }
                }
            }
        }
        if (this.fNewLine != null) {
            this.fSerializer.setOutputProperty(OutputPropertiesFactory.S_KEY_LINE_SEPARATOR, this.fNewLine);
        }
    }
}

package org.apache.xalan.processor;

import java.util.EmptyStackException;
import java.util.Stack;
import java.util.Vector;
import javax.xml.transform.ErrorListener;
import javax.xml.transform.Source;
import javax.xml.transform.SourceLocator;
import javax.xml.transform.Templates;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.sax.TemplatesHandler;
import org.apache.xalan.extensions.ExpressionVisitor;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.templates.ElemForEach;
import org.apache.xalan.templates.ElemTemplateElement;
import org.apache.xalan.templates.FuncDocument;
import org.apache.xalan.templates.FuncFormatNumb;
import org.apache.xalan.templates.Stylesheet;
import org.apache.xalan.templates.StylesheetRoot;
import org.apache.xml.utils.BoolStack;
import org.apache.xml.utils.Constants;
import org.apache.xml.utils.NamespaceSupport2;
import org.apache.xml.utils.NodeConsumer;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xml.utils.SAXSourceLocator;
import org.apache.xml.utils.XMLCharacterRecognizer;
import org.apache.xpath.XPath;
import org.apache.xpath.compiler.FunctionTable;
import org.w3c.dom.Node;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.NamespaceSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class StylesheetHandler extends DefaultHandler implements TemplatesHandler, PrefixResolver, NodeConsumer {
    public static final int STYPE_IMPORT = 3;
    public static final int STYPE_INCLUDE = 2;
    public static final int STYPE_ROOT = 1;
    private String m_fragmentIDString;
    private boolean m_incremental;
    Stylesheet m_lastPoppedStylesheet;
    private boolean m_optimize;
    private Node m_originatingNode;
    private boolean m_source_location;
    private TransformerFactoryImpl m_stylesheetProcessor;
    StylesheetRoot m_stylesheetRoot;
    private FunctionTable m_funcTable = new FunctionTable();
    private int m_stylesheetLevel = -1;
    private boolean m_parsingComplete = false;
    private Vector m_prefixMappings = new Vector();
    private boolean m_shouldProcess = true;
    private int m_elementID = 0;
    private int m_fragmentID = 0;
    private int m_stylesheetType = 1;
    private Stack m_stylesheets = new Stack();
    private Stack m_processors = new Stack();
    private XSLTSchema m_schema = new XSLTSchema();
    private Stack m_elems = new Stack();
    private int m_docOrderCount = 0;
    Stack m_baseIdentifiers = new Stack();
    private Stack m_stylesheetLocatorStack = new Stack();
    private Stack m_importStack = new Stack();
    private Stack m_importSourceStack = new Stack();
    private boolean warnedAboutOldXSLTNamespace = false;
    Stack m_nsSupportStack = new Stack();
    private BoolStack m_spacePreserveStack = new BoolStack();

    public StylesheetHandler(TransformerFactoryImpl processor) throws TransformerConfigurationException {
        this.m_optimize = true;
        this.m_incremental = false;
        this.m_source_location = false;
        this.m_funcTable.installFunction("document", FuncDocument.class);
        this.m_funcTable.installFunction("format-number", FuncFormatNumb.class);
        this.m_optimize = ((Boolean) processor.getAttribute(TransformerFactoryImpl.FEATURE_OPTIMIZE)).booleanValue();
        this.m_incremental = ((Boolean) processor.getAttribute(TransformerFactoryImpl.FEATURE_INCREMENTAL)).booleanValue();
        this.m_source_location = ((Boolean) processor.getAttribute("http://xml.apache.org/xalan/properties/source-location")).booleanValue();
        init(processor);
    }

    void init(TransformerFactoryImpl processor) {
        this.m_stylesheetProcessor = processor;
        this.m_processors.push(this.m_schema.getElementProcessor());
        pushNewNamespaceSupport();
    }

    public XPath createXPath(String str, ElemTemplateElement owningTemplate) throws TransformerException {
        ErrorListener handler = this.m_stylesheetProcessor.getErrorListener();
        XPath xPath = new XPath(str, owningTemplate, this, 0, handler, this.m_funcTable);
        xPath.callVisitors(xPath, new ExpressionVisitor(getStylesheetRoot()));
        return xPath;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public XPath createMatchPatternXPath(String str, ElemTemplateElement owningTemplate) throws TransformerException {
        ErrorListener handler = this.m_stylesheetProcessor.getErrorListener();
        XPath xPath = new XPath(str, owningTemplate, this, 1, handler, this.m_funcTable);
        xPath.callVisitors(xPath, new ExpressionVisitor(getStylesheetRoot()));
        return xPath;
    }

    @Override // org.apache.xml.utils.PrefixResolver
    public String getNamespaceForPrefix(String prefix) {
        return getNamespaceSupport().getURI(prefix);
    }

    @Override // org.apache.xml.utils.PrefixResolver
    public String getNamespaceForPrefix(String prefix, Node context) {
        assertion(true, "can't process a context node in StylesheetHandler!");
        return null;
    }

    private boolean stackContains(Stack stack, String url) {
        int n = stack.size();
        for (int i = 0; i < n; i++) {
            String url2 = (String) stack.elementAt(i);
            if (url2.equals(url)) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.xml.transform.sax.TemplatesHandler
    public Templates getTemplates() {
        return getStylesheetRoot();
    }

    @Override // javax.xml.transform.sax.TemplatesHandler
    public void setSystemId(String baseID) {
        pushBaseIndentifier(baseID);
    }

    @Override // javax.xml.transform.sax.TemplatesHandler
    public String getSystemId() {
        return getBaseIdentifier();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.EntityResolver
    public InputSource resolveEntity(String publicId, String systemId) throws SAXException {
        return getCurrentProcessor().resolveEntity(this, publicId, systemId);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void notationDecl(String name, String publicId, String systemId) {
        getCurrentProcessor().notationDecl(this, name, publicId, systemId);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void unparsedEntityDecl(String name, String publicId, String systemId, String notationName) {
        getCurrentProcessor().unparsedEntityDecl(this, name, publicId, systemId, notationName);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public XSLTElementProcessor getProcessorFor(String uri, String localName, String rawName) throws SAXException {
        XSLTElementProcessor currentProcessor = getCurrentProcessor();
        XSLTElementDef def = currentProcessor.getElemDef();
        XSLTElementProcessor elemProcessor = def.getProcessorFor(uri, localName);
        if (elemProcessor == null && !(currentProcessor instanceof ProcessorStylesheetDoc) && (getStylesheet() == null || Double.valueOf(getStylesheet().getVersion()).doubleValue() > 1.0d || ((!uri.equals(Constants.S_XSLNAMESPACEURL) && (currentProcessor instanceof ProcessorStylesheetElement)) || getElemVersion() > 1.0d))) {
            elemProcessor = def.getProcessorForUnknown(uri, localName);
        }
        if (elemProcessor == null) {
            error(XSLMessages.createMessage(XSLTErrorResources.ER_NOT_ALLOWED_IN_POSITION, new Object[]{rawName}), null);
        }
        return elemProcessor;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        this.m_stylesheetLocatorStack.push(new SAXSourceLocator(locator));
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.m_stylesheetLevel++;
        pushSpaceHandling(false);
    }

    public boolean isStylesheetParsingComplete() {
        return this.m_parsingComplete;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        try {
            if (getStylesheetRoot() != null) {
                if (this.m_stylesheetLevel == 0) {
                    getStylesheetRoot().recompose();
                }
                XSLTElementProcessor elemProcessor = getCurrentProcessor();
                if (elemProcessor != null) {
                    elemProcessor.startNonText(this);
                }
                boolean z = true;
                this.m_stylesheetLevel--;
                popSpaceHandling();
                if (this.m_stylesheetLevel >= 0) {
                    z = false;
                }
                this.m_parsingComplete = z;
                return;
            }
            throw new TransformerException(XSLMessages.createMessage(XSLTErrorResources.ER_NO_STYLESHEETROOT, null));
        } catch (TransformerException te) {
            throw new SAXException(te);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startPrefixMapping(String prefix, String uri) throws SAXException {
        this.m_prefixMappings.addElement(prefix);
        this.m_prefixMappings.addElement(uri);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endPrefixMapping(String prefix) throws SAXException {
    }

    private void flushCharacters() throws SAXException {
        XSLTElementProcessor elemProcessor = getCurrentProcessor();
        if (elemProcessor != null) {
            elemProcessor.startNonText(this);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String rawName, Attributes attributes) throws SAXException {
        NamespaceSupport nssupport = getNamespaceSupport();
        nssupport.pushContext();
        int n = this.m_prefixMappings.size();
        int i = 0;
        while (i < n) {
            int i2 = i + 1;
            String prefix = (String) this.m_prefixMappings.elementAt(i);
            String nsURI = (String) this.m_prefixMappings.elementAt(i2);
            nssupport.declarePrefix(prefix, nsURI);
            i = i2 + 1;
        }
        this.m_prefixMappings.removeAllElements();
        this.m_elementID++;
        checkForFragmentID(attributes);
        if (!this.m_shouldProcess) {
            return;
        }
        flushCharacters();
        pushSpaceHandling(attributes);
        XSLTElementProcessor elemProcessor = getProcessorFor(uri, localName, rawName);
        if (elemProcessor != null) {
            pushProcessor(elemProcessor);
            elemProcessor.startElement(this, uri, localName, rawName, attributes);
        } else {
            this.m_shouldProcess = false;
            popSpaceHandling();
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String rawName) throws SAXException {
        this.m_elementID--;
        if (!this.m_shouldProcess) {
            return;
        }
        if (this.m_elementID + 1 == this.m_fragmentID) {
            this.m_shouldProcess = false;
        }
        flushCharacters();
        popSpaceHandling();
        XSLTElementProcessor p = getCurrentProcessor();
        p.endElement(this, uri, localName, rawName);
        popProcessor();
        getNamespaceSupport().popContext();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch, int start, int length) throws SAXException {
        if (!this.m_shouldProcess) {
            return;
        }
        XSLTElementProcessor elemProcessor = getCurrentProcessor();
        XSLTElementDef def = elemProcessor.getElemDef();
        if (def.getType() != 2) {
            elemProcessor = def.getProcessorFor(null, "text()");
        }
        if (elemProcessor == null) {
            if (!XMLCharacterRecognizer.isWhiteSpace(ch, start, length)) {
                error(XSLMessages.createMessage(XSLTErrorResources.ER_NONWHITESPACE_NOT_ALLOWED_IN_POSITION, null), null);
                return;
            }
            return;
        }
        elemProcessor.characters(this, ch, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] ch, int start, int length) throws SAXException {
        if (!this.m_shouldProcess) {
            return;
        }
        getCurrentProcessor().ignorableWhitespace(this, ch, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void processingInstruction(String target, String data) throws SAXException {
        if (!this.m_shouldProcess) {
            return;
        }
        String ns = "";
        String localName = target;
        int colon = target.indexOf(58);
        if (colon >= 0) {
            ns = getNamespaceForPrefix(target.substring(0, colon));
            localName = target.substring(colon + 1);
        }
        try {
            if ("xalan-doc-cache-off".equals(target) || "xalan:doc-cache-off".equals(target) || ("doc-cache-off".equals(localName) && ns.equals("org.apache.xalan.xslt.extensions.Redirect"))) {
                if (!(this.m_elems.peek() instanceof ElemForEach)) {
                    throw new TransformerException("xalan:doc-cache-off not allowed here!", getLocator());
                }
                ElemForEach elem = (ElemForEach) this.m_elems.peek();
                elem.m_doc_cache_off = true;
            }
        } catch (Exception e) {
        }
        flushCharacters();
        getCurrentProcessor().processingInstruction(this, target, data);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void skippedEntity(String name) throws SAXException {
        if (!this.m_shouldProcess) {
            return;
        }
        getCurrentProcessor().skippedEntity(this, name);
    }

    public void warn(String msg, Object[] args) throws SAXException {
        String formattedMsg = XSLMessages.createWarning(msg, args);
        SAXSourceLocator locator = getLocator();
        ErrorListener handler = this.m_stylesheetProcessor.getErrorListener();
        if (handler != null) {
            try {
                handler.warning(new TransformerException(formattedMsg, locator));
            } catch (TransformerException te) {
                throw new SAXException(te);
            }
        }
    }

    private void assertion(boolean condition, String msg) throws RuntimeException {
        if (!condition) {
            throw new RuntimeException(msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void error(String msg, Exception e) throws SAXException {
        TransformerException pe;
        SAXSourceLocator locator = getLocator();
        ErrorListener handler = this.m_stylesheetProcessor.getErrorListener();
        if (!(e instanceof TransformerException)) {
            if (e == null) {
                pe = new TransformerException(msg, locator);
            } else {
                pe = new TransformerException(msg, locator, e);
            }
        } else {
            pe = (TransformerException) e;
        }
        if (handler != null) {
            try {
                handler.error(pe);
                return;
            } catch (TransformerException te) {
                throw new SAXException(te);
            }
        }
        throw new SAXException(pe);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void error(String msg, Object[] args, Exception e) throws SAXException {
        String formattedMsg = XSLMessages.createMessage(msg, args);
        error(formattedMsg, e);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void warning(SAXParseException e) throws SAXException {
        String formattedMsg = e.getMessage();
        SAXSourceLocator locator = getLocator();
        ErrorListener handler = this.m_stylesheetProcessor.getErrorListener();
        try {
            handler.warning(new TransformerException(formattedMsg, locator));
        } catch (TransformerException te) {
            throw new SAXException(te);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void error(SAXParseException e) throws SAXException {
        String formattedMsg = e.getMessage();
        SAXSourceLocator locator = getLocator();
        ErrorListener handler = this.m_stylesheetProcessor.getErrorListener();
        try {
            handler.error(new TransformerException(formattedMsg, locator));
        } catch (TransformerException te) {
            throw new SAXException(te);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException e) throws SAXException {
        String formattedMsg = e.getMessage();
        SAXSourceLocator locator = getLocator();
        ErrorListener handler = this.m_stylesheetProcessor.getErrorListener();
        try {
            handler.fatalError(new TransformerException(formattedMsg, locator));
        } catch (TransformerException te) {
            throw new SAXException(te);
        }
    }

    private void checkForFragmentID(Attributes attributes) {
        if (!this.m_shouldProcess && attributes != null && this.m_fragmentIDString != null) {
            int n = attributes.getLength();
            for (int i = 0; i < n; i++) {
                String name = attributes.getQName(i);
                if (name.equals("id")) {
                    String val = attributes.getValue(i);
                    if (val.equalsIgnoreCase(this.m_fragmentIDString)) {
                        this.m_shouldProcess = true;
                        this.m_fragmentID = this.m_elementID;
                    }
                }
            }
        }
    }

    public TransformerFactoryImpl getStylesheetProcessor() {
        return this.m_stylesheetProcessor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getStylesheetType() {
        return this.m_stylesheetType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setStylesheetType(int type) {
        this.m_stylesheetType = type;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Stylesheet getStylesheet() {
        if (this.m_stylesheets.size() == 0) {
            return null;
        }
        return (Stylesheet) this.m_stylesheets.peek();
    }

    Stylesheet getLastPoppedStylesheet() {
        return this.m_lastPoppedStylesheet;
    }

    public StylesheetRoot getStylesheetRoot() {
        if (this.m_stylesheetRoot != null) {
            this.m_stylesheetRoot.setOptimizer(this.m_optimize);
            this.m_stylesheetRoot.setIncremental(this.m_incremental);
            this.m_stylesheetRoot.setSource_location(this.m_source_location);
        }
        return this.m_stylesheetRoot;
    }

    public void pushStylesheet(Stylesheet s) {
        if (this.m_stylesheets.size() == 0) {
            this.m_stylesheetRoot = (StylesheetRoot) s;
        }
        this.m_stylesheets.push(s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Stylesheet popStylesheet() {
        if (!this.m_stylesheetLocatorStack.isEmpty()) {
            this.m_stylesheetLocatorStack.pop();
        }
        if (!this.m_stylesheets.isEmpty()) {
            this.m_lastPoppedStylesheet = (Stylesheet) this.m_stylesheets.pop();
        }
        return this.m_lastPoppedStylesheet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public XSLTElementProcessor getCurrentProcessor() {
        return (XSLTElementProcessor) this.m_processors.peek();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void pushProcessor(XSLTElementProcessor processor) {
        this.m_processors.push(processor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public XSLTElementProcessor popProcessor() {
        return (XSLTElementProcessor) this.m_processors.pop();
    }

    public XSLTSchema getSchema() {
        return this.m_schema;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ElemTemplateElement getElemTemplateElement() {
        try {
            return (ElemTemplateElement) this.m_elems.peek();
        } catch (EmptyStackException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int nextUid() {
        int i = this.m_docOrderCount;
        this.m_docOrderCount = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void pushElemTemplateElement(ElemTemplateElement elem) {
        if (elem.getUid() == -1) {
            elem.setUid(nextUid());
        }
        this.m_elems.push(elem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ElemTemplateElement popElemTemplateElement() {
        return (ElemTemplateElement) this.m_elems.pop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void pushBaseIndentifier(String baseID) {
        if (baseID != null) {
            int posOfHash = baseID.indexOf(35);
            if (posOfHash > -1) {
                this.m_fragmentIDString = baseID.substring(posOfHash + 1);
                this.m_shouldProcess = false;
            } else {
                this.m_shouldProcess = true;
            }
        } else {
            this.m_shouldProcess = true;
        }
        this.m_baseIdentifiers.push(baseID);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String popBaseIndentifier() {
        return (String) this.m_baseIdentifiers.pop();
    }

    @Override // org.apache.xml.utils.PrefixResolver
    public String getBaseIdentifier() {
        String base = (String) (this.m_baseIdentifiers.isEmpty() ? null : this.m_baseIdentifiers.peek());
        if (base == null) {
            SourceLocator locator = getLocator();
            return locator == null ? "" : locator.getSystemId();
        }
        return base;
    }

    public SAXSourceLocator getLocator() {
        if (this.m_stylesheetLocatorStack.isEmpty()) {
            SAXSourceLocator locator = new SAXSourceLocator();
            locator.setSystemId(getStylesheetProcessor().getDOMsystemID());
            return locator;
        }
        return (SAXSourceLocator) this.m_stylesheetLocatorStack.peek();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void pushImportURL(String hrefUrl) {
        this.m_importStack.push(hrefUrl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void pushImportSource(Source sourceFromURIResolver) {
        this.m_importSourceStack.push(sourceFromURIResolver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean importStackContains(String hrefUrl) {
        return stackContains(this.m_importStack, hrefUrl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String popImportURL() {
        return (String) this.m_importStack.pop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String peekImportURL() {
        return (String) this.m_importStack.peek();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Source peekSourceFromURIResolver() {
        return (Source) this.m_importSourceStack.peek();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Source popImportSource() {
        return (Source) this.m_importSourceStack.pop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void pushNewNamespaceSupport() {
        this.m_nsSupportStack.push(new NamespaceSupport2());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void popNamespaceSupport() {
        this.m_nsSupportStack.pop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NamespaceSupport getNamespaceSupport() {
        return (NamespaceSupport) this.m_nsSupportStack.peek();
    }

    @Override // org.apache.xml.utils.NodeConsumer
    public void setOriginatingNode(Node n) {
        this.m_originatingNode = n;
    }

    public Node getOriginatingNode() {
        return this.m_originatingNode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isSpacePreserve() {
        return this.m_spacePreserveStack.peek();
    }

    void popSpaceHandling() {
        this.m_spacePreserveStack.pop();
    }

    void pushSpaceHandling(boolean b) throws SAXParseException {
        this.m_spacePreserveStack.push(b);
    }

    void pushSpaceHandling(Attributes attrs) throws SAXParseException {
        String value = attrs.getValue(org.apache.xalan.templates.Constants.ATTRNAME_XMLSPACE);
        if (value == null) {
            this.m_spacePreserveStack.push(this.m_spacePreserveStack.peekOrFalse());
            return;
        }
        if (value.equals("preserve")) {
            this.m_spacePreserveStack.push(true);
            return;
        }
        if (value.equals(org.apache.xalan.templates.Constants.ATTRNAME_DEFAULT)) {
            this.m_spacePreserveStack.push(false);
            return;
        }
        SAXSourceLocator locator = getLocator();
        ErrorListener handler = this.m_stylesheetProcessor.getErrorListener();
        try {
            handler.error(new TransformerException(XSLMessages.createMessage(XSLTErrorResources.ER_ILLEGAL_XMLSPACE_VALUE, null), locator));
            this.m_spacePreserveStack.push(this.m_spacePreserveStack.peek());
        } catch (TransformerException te) {
            throw new SAXParseException(te.getMessage(), locator, te);
        }
    }

    private double getElemVersion() {
        ElemTemplateElement elem = getElemTemplateElement();
        double version = -1.0d;
        while (true) {
            if ((version == -1.0d || version == 1.0d) && elem != null) {
                try {
                    version = Double.valueOf(elem.getXmlVersion()).doubleValue();
                } catch (Exception e) {
                    version = -1.0d;
                }
                elem = elem.getParentElem();
            }
        }
        if (version == -1.0d) {
            return 1.0d;
        }
        return version;
    }

    @Override // org.apache.xml.utils.PrefixResolver
    public boolean handlesNullPrefixes() {
        return false;
    }

    public boolean getOptimize() {
        return this.m_optimize;
    }

    public boolean getIncremental() {
        return this.m_incremental;
    }

    public boolean getSource_location() {
        return this.m_source_location;
    }
}

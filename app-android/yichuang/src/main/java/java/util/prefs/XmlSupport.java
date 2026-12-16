package java.util.prefs;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import sun.security.x509.PolicyMappingsExtension;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class XmlSupport {
    private static final String EXTERNAL_XML_VERSION = "1.0";
    private static final String MAP_XML_VERSION = "1.0";
    private static final String PREFS_DTD = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><!-- DTD for preferences --><!ELEMENT preferences (root) ><!ATTLIST preferences EXTERNAL_XML_VERSION CDATA \"0.0\"  ><!ELEMENT root (map, node*) ><!ATTLIST root          type (system|user) #REQUIRED ><!ELEMENT node (map, node*) ><!ATTLIST node          name CDATA #REQUIRED ><!ELEMENT map (entry*) ><!ATTLIST map  MAP_XML_VERSION CDATA \"0.0\"  ><!ELEMENT entry EMPTY ><!ATTLIST entry          key CDATA #REQUIRED          value CDATA #REQUIRED >";
    private static final String PREFS_DTD_URI = "http://java.sun.com/dtd/preferences.dtd";

    XmlSupport() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void export(OutputStream os, Preferences p, boolean subTree) throws IOException, BackingStoreException {
        if (((AbstractPreferences) p).isRemoved()) {
            throw new IllegalStateException("Node has been removed");
        }
        Document doc = createPrefsDoc("preferences");
        Element preferences = doc.getDocumentElement();
        preferences.setAttribute("EXTERNAL_XML_VERSION", "1.0");
        Element xmlRoot = (Element) preferences.appendChild(doc.createElement("root"));
        xmlRoot.setAttribute("type", p.isUserNode() ? "user" : "system");
        List<Preferences> ancestors = new ArrayList<>();
        Preferences kid = p;
        Preferences dad = kid.parent();
        while (dad != null) {
            ancestors.add(kid);
            kid = dad;
            dad = kid.parent();
        }
        Element e = xmlRoot;
        for (int i = ancestors.size() - 1; i >= 0; i--) {
            e.appendChild(doc.createElement(PolicyMappingsExtension.MAP));
            e = (Element) e.appendChild(doc.createElement("node"));
            e.setAttribute("name", ancestors.get(i).name());
        }
        putPreferencesInXml(e, doc, p, subTree);
        writeDoc(doc, os);
    }

    private static void putPreferencesInXml(Element elt, Document doc, Preferences prefs, boolean subTree) throws BackingStoreException {
        Preferences[] kidsCopy = null;
        String[] kidNames = null;
        synchronized (((AbstractPreferences) prefs).lock) {
            if (((AbstractPreferences) prefs).isRemoved()) {
                elt.getParentNode().removeChild(elt);
                return;
            }
            String[] keys = prefs.keys();
            Element map = (Element) elt.appendChild(doc.createElement(PolicyMappingsExtension.MAP));
            for (int i = 0; i < keys.length; i++) {
                Element entry = (Element) map.appendChild(doc.createElement("entry"));
                entry.setAttribute("key", keys[i]);
                entry.setAttribute("value", prefs.get(keys[i], null));
            }
            if (subTree) {
                kidNames = prefs.childrenNames();
                kidsCopy = new Preferences[kidNames.length];
                for (int i2 = 0; i2 < kidNames.length; i2++) {
                    kidsCopy[i2] = prefs.node(kidNames[i2]);
                }
            }
            if (subTree) {
                for (int i3 = 0; i3 < kidNames.length; i3++) {
                    Element xmlKid = (Element) elt.appendChild(doc.createElement("node"));
                    xmlKid.setAttribute("name", kidNames[i3]);
                    putPreferencesInXml(xmlKid, doc, kidsCopy[i3], subTree);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void importPreferences(InputStream is) throws IOException, InvalidPreferencesFormatException {
        try {
            Document doc = loadPrefsDoc(is);
            String xmlVersion = doc.getDocumentElement().getAttribute("EXTERNAL_XML_VERSION");
            if (xmlVersion.compareTo("1.0") > 0) {
                throw new InvalidPreferencesFormatException("Exported preferences file format version " + xmlVersion + " is not supported. This java installation can read versions 1.0 or older. You may need to install a newer version of JDK.");
            }
            NodeList elements = doc.getDocumentElement().getElementsByTagName("root");
            if (elements == null || elements.getLength() != 1) {
                throw new InvalidPreferencesFormatException("invalid root node");
            }
            Element xmlRoot = (Element) elements.item(0);
            Preferences prefsRoot = xmlRoot.getAttribute("type").equals("user") ? Preferences.userRoot() : Preferences.systemRoot();
            ImportSubtree(prefsRoot, xmlRoot);
        } catch (SAXException e) {
            throw new InvalidPreferencesFormatException(e);
        }
    }

    private static Document createPrefsDoc(String qname) {
        try {
            DOMImplementation di = DocumentBuilderFactory.newInstance().newDocumentBuilder().getDOMImplementation();
            DocumentType dt = di.createDocumentType(qname, null, PREFS_DTD_URI);
            return di.createDocument(null, qname, dt);
        } catch (ParserConfigurationException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Document loadPrefsDoc(InputStream inputStream) throws SAXException, IOException {
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setIgnoringElementContentWhitespace(true);
        newInstance.setCoalescing(true);
        newInstance.setIgnoringComments(true);
        try {
            DocumentBuilder newDocumentBuilder = newInstance.newDocumentBuilder();
            newDocumentBuilder.setEntityResolver(new Resolver());
            newDocumentBuilder.setErrorHandler(new EH());
            return newDocumentBuilder.parse(new InputSource(inputStream));
        } catch (ParserConfigurationException e) {
            throw new AssertionError(e);
        }
    }

    private static final void writeDoc(Document doc, OutputStream out) throws IOException {
        try {
            TransformerFactory tf = TransformerFactory.newInstance();
            try {
                tf.setAttribute("indent-number", new Integer(2));
            } catch (IllegalArgumentException e) {
            }
            Transformer t = tf.newTransformer();
            t.setOutputProperty("doctype-system", doc.getDoctype().getSystemId());
            t.setOutputProperty("indent", "yes");
            t.transform(new DOMSource(doc), new StreamResult(new BufferedWriter(new OutputStreamWriter(out, "UTF-8"))));
        } catch (TransformerException e2) {
            throw new AssertionError(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class NodeListAdapter implements NodeList {
        private final List<? extends Node> delegate;

        public NodeListAdapter(List<? extends Node> delegate) {
            this.delegate = (List) Objects.requireNonNull(delegate);
        }

        @Override // org.w3c.dom.NodeList
        public Node item(int index) {
            if (index < 0 || index >= this.delegate.size()) {
                return null;
            }
            return this.delegate.get(index);
        }

        @Override // org.w3c.dom.NodeList
        public int getLength() {
            return this.delegate.size();
        }
    }

    private static NodeList elementNodesOf(NodeList xmlKids) {
        List<Element> elements = new ArrayList<>(xmlKids.getLength());
        for (int i = 0; i < xmlKids.getLength(); i++) {
            Node node = xmlKids.item(i);
            if (node instanceof Element) {
                elements.add((Element) node);
            }
        }
        return new NodeListAdapter(elements);
    }

    private static void ImportSubtree(Preferences prefsNode, Element xmlNode) {
        NodeList xmlKids = elementNodesOf(xmlNode.getChildNodes());
        int numXmlKids = xmlKids.getLength();
        synchronized (((AbstractPreferences) prefsNode).lock) {
            if (((AbstractPreferences) prefsNode).isRemoved()) {
                return;
            }
            Element firstXmlKid = (Element) xmlKids.item(0);
            ImportPrefs(prefsNode, firstXmlKid);
            Preferences[] prefsKids = new Preferences[numXmlKids - 1];
            for (int i = 1; i < numXmlKids; i++) {
                Element xmlKid = (Element) xmlKids.item(i);
                prefsKids[i - 1] = prefsNode.node(xmlKid.getAttribute("name"));
            }
            for (int i2 = 1; i2 < numXmlKids; i2++) {
                ImportSubtree(prefsKids[i2 - 1], (Element) xmlKids.item(i2));
            }
        }
    }

    private static void ImportPrefs(Preferences prefsNode, Element map) {
        NodeList entries = elementNodesOf(map.getChildNodes());
        int numEntries = entries.getLength();
        for (int i = 0; i < numEntries; i++) {
            Element entry = (Element) entries.item(i);
            prefsNode.put(entry.getAttribute("key"), entry.getAttribute("value"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void exportMap(OutputStream os, Map<String, String> map) throws IOException {
        Document doc = createPrefsDoc(PolicyMappingsExtension.MAP);
        Element xmlMap = doc.getDocumentElement();
        xmlMap.setAttribute("MAP_XML_VERSION", "1.0");
        for (Map.Entry<String, String> e : map.entrySet()) {
            Element xe = (Element) xmlMap.appendChild(doc.createElement("entry"));
            xe.setAttribute("key", e.getKey());
            xe.setAttribute("value", e.getValue());
        }
        writeDoc(doc, os);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void importMap(InputStream is, Map<String, String> m) throws IOException, InvalidPreferencesFormatException {
        try {
            Document doc = loadPrefsDoc(is);
            Element xmlMap = doc.getDocumentElement();
            String mapVersion = xmlMap.getAttribute("MAP_XML_VERSION");
            if (mapVersion.compareTo("1.0") > 0) {
                throw new InvalidPreferencesFormatException("Preferences map file format version " + mapVersion + " is not supported. This java installation can read versions 1.0 or older. You may need to install a newer version of JDK.");
            }
            NodeList entries = xmlMap.getChildNodes();
            int numEntries = entries.getLength();
            for (int i = 0; i < numEntries; i++) {
                if (entries.item(i) instanceof Element) {
                    Element entry = (Element) entries.item(i);
                    m.put(entry.getAttribute("key"), entry.getAttribute("value"));
                }
            }
        } catch (SAXException e) {
            throw new InvalidPreferencesFormatException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Resolver implements EntityResolver {
        private Resolver() {
        }

        @Override // org.xml.sax.EntityResolver
        public InputSource resolveEntity(String pid, String sid) throws SAXException {
            if (sid.equals(XmlSupport.PREFS_DTD_URI)) {
                InputSource is = new InputSource(new StringReader(XmlSupport.PREFS_DTD));
                is.setSystemId(XmlSupport.PREFS_DTD_URI);
                return is;
            }
            throw new SAXException("Invalid system identifier: " + sid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class EH implements ErrorHandler {
        private EH() {
        }

        @Override // org.xml.sax.ErrorHandler
        public void error(SAXParseException x) throws SAXException {
            throw x;
        }

        @Override // org.xml.sax.ErrorHandler
        public void fatalError(SAXParseException x) throws SAXException {
            throw x;
        }

        @Override // org.xml.sax.ErrorHandler
        public void warning(SAXParseException x) throws SAXException {
            throw x;
        }
    }
}

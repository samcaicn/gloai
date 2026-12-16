package org.apache.harmony.xml.dom;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import javax.xml.XMLConstants;
import org.w3c.dom.Attr;
import org.w3c.dom.CharacterData;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.TypeInfo;
import org.w3c.dom.UserDataHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public abstract class NodeImpl implements Node {
    private static final NodeList EMPTY_LIST = new NodeListImpl();
    static final TypeInfo NULL_TYPE_INFO = new TypeInfo() { // from class: org.apache.harmony.xml.dom.NodeImpl.1
        @Override // org.w3c.dom.TypeInfo
        public String getTypeName() {
            return null;
        }

        @Override // org.w3c.dom.TypeInfo
        public String getTypeNamespace() {
            return null;
        }

        @Override // org.w3c.dom.TypeInfo
        public boolean isDerivedFrom(String typeNamespaceArg, String typeNameArg, int derivationMethod) {
            return false;
        }
    };
    DocumentImpl document;

    @Override // org.w3c.dom.Node
    public abstract short getNodeType();

    /* JADX INFO: Access modifiers changed from: package-private */
    public NodeImpl(DocumentImpl document) {
        this.document = document;
    }

    @Override // org.w3c.dom.Node
    public Node appendChild(Node newChild) throws DOMException {
        throw new DOMException((short) 3, null);
    }

    @Override // org.w3c.dom.Node
    public final Node cloneNode(boolean deep) {
        return this.document.cloneOrImportNode((short) 1, this, deep);
    }

    @Override // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public NodeList getChildNodes() {
        return EMPTY_LIST;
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
        return null;
    }

    @Override // org.w3c.dom.Node
    public String getNamespaceURI() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public Node getNextSibling() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public String getNodeName() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public String getNodeValue() throws DOMException {
        return null;
    }

    @Override // org.w3c.dom.Node
    public final Document getOwnerDocument() {
        if (this.document == this) {
            return null;
        }
        return this.document;
    }

    @Override // org.w3c.dom.Node
    public Node getParentNode() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public String getPrefix() {
        return null;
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
        throw new DOMException((short) 3, null);
    }

    @Override // org.w3c.dom.Node
    public boolean isSupported(String feature, String version) {
        return DOMImplementationImpl.getInstance().hasFeature(feature, version);
    }

    @Override // org.w3c.dom.Node
    public void normalize() {
    }

    @Override // org.w3c.dom.Node
    public Node removeChild(Node oldChild) throws DOMException {
        throw new DOMException((short) 3, null);
    }

    @Override // org.w3c.dom.Node
    public Node replaceChild(Node newChild, Node oldChild) throws DOMException {
        throw new DOMException((short) 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.w3c.dom.Node
    public final void setNodeValue(String nodeValue) throws DOMException {
        switch (getNodeType()) {
            case 1:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
            case 12:
                return;
            case 2:
                ((Attr) this).setValue(nodeValue);
                return;
            case 3:
            case 4:
            case 8:
                ((CharacterData) this).setData(nodeValue);
                return;
            case 7:
                ((ProcessingInstruction) this).setData(nodeValue);
                return;
            default:
                throw new DOMException((short) 9, "Unsupported node type " + ((int) getNodeType()));
        }
    }

    @Override // org.w3c.dom.Node
    public void setPrefix(String prefix) throws DOMException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String validatePrefix(String prefix, boolean namespaceAware, String namespaceURI) {
        if (!namespaceAware) {
            throw new DOMException((short) 14, prefix);
        }
        if (prefix != null && (namespaceURI == null || !DocumentImpl.isXMLIdentifier(prefix) || ((XMLConstants.XML_NS_PREFIX.equals(prefix) && !"http://www.w3.org/XML/1998/namespace".equals(namespaceURI)) || (XMLConstants.XMLNS_ATTRIBUTE.equals(prefix) && !XMLConstants.XMLNS_ATTRIBUTE_NS_URI.equals(namespaceURI))))) {
            throw new DOMException((short) 14, prefix);
        }
        return prefix;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setNameNS(NodeImpl node, String namespaceURI, String qualifiedName) {
        if (qualifiedName == null) {
            throw new DOMException((short) 14, qualifiedName);
        }
        String prefix = null;
        int p = qualifiedName.lastIndexOf(":");
        if (p != -1) {
            prefix = validatePrefix(qualifiedName.substring(0, p), true, namespaceURI);
            qualifiedName = qualifiedName.substring(p + 1);
        }
        if (!DocumentImpl.isXMLIdentifier(qualifiedName)) {
            throw new DOMException((short) 5, qualifiedName);
        }
        switch (node.getNodeType()) {
            case 1:
                ElementImpl element = (ElementImpl) node;
                element.namespaceAware = true;
                element.namespaceURI = namespaceURI;
                element.prefix = prefix;
                element.localName = qualifiedName;
                return;
            case 2:
                if (XMLConstants.XMLNS_ATTRIBUTE.equals(qualifiedName) && !XMLConstants.XMLNS_ATTRIBUTE_NS_URI.equals(namespaceURI)) {
                    throw new DOMException((short) 14, qualifiedName);
                }
                AttrImpl attr = (AttrImpl) node;
                attr.namespaceAware = true;
                attr.namespaceURI = namespaceURI;
                attr.prefix = prefix;
                attr.localName = qualifiedName;
                return;
            default:
                throw new DOMException((short) 9, "Cannot rename nodes of type " + ((int) node.getNodeType()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setName(NodeImpl node, String name) {
        int prefixSeparator = name.lastIndexOf(":");
        if (prefixSeparator != -1) {
            String prefix = name.substring(0, prefixSeparator);
            String localName = name.substring(prefixSeparator + 1);
            if (!DocumentImpl.isXMLIdentifier(prefix) || !DocumentImpl.isXMLIdentifier(localName)) {
                throw new DOMException((short) 5, name);
            }
        } else if (!DocumentImpl.isXMLIdentifier(name)) {
            throw new DOMException((short) 5, name);
        }
        switch (node.getNodeType()) {
            case 1:
                ElementImpl element = (ElementImpl) node;
                element.namespaceAware = false;
                element.localName = name;
                return;
            case 2:
                AttrImpl attr = (AttrImpl) node;
                attr.namespaceAware = false;
                attr.localName = name;
                return;
            default:
                throw new DOMException((short) 9, "Cannot rename nodes of type " + ((int) node.getNodeType()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.w3c.dom.Node
    public final String getBaseURI() {
        switch (getNodeType()) {
            case 1:
                Element element = (Element) this;
                String uri = element.getAttributeNS("http://www.w3.org/XML/1998/namespace", "base");
                if (uri != null) {
                    try {
                        if (!uri.isEmpty()) {
                            if (new URI(uri).isAbsolute()) {
                                return uri;
                            }
                            String parentUri = getParentBaseUri();
                            if (parentUri == null) {
                                return null;
                            }
                            return new URI(parentUri).resolve(uri).toString();
                        }
                    } catch (URISyntaxException e) {
                        return null;
                    }
                }
                return getParentBaseUri();
            case 2:
            case 3:
            case 4:
            case 8:
            case 10:
            case 11:
                return null;
            case 5:
                return null;
            case 6:
            case 12:
                return null;
            case 7:
                return getParentBaseUri();
            case 9:
                return sanitizeUri(((Document) this).getDocumentURI());
            default:
                throw new DOMException((short) 9, "Unsupported node type " + ((int) getNodeType()));
        }
    }

    private String getParentBaseUri() {
        Node parentNode = getParentNode();
        if (parentNode != null) {
            return parentNode.getBaseURI();
        }
        return null;
    }

    private String sanitizeUri(String uri) {
        if (uri == null || uri.length() == 0) {
            return null;
        }
        try {
            return new URI(uri).toString();
        } catch (URISyntaxException e) {
            return null;
        }
    }

    @Override // org.w3c.dom.Node
    public short compareDocumentPosition(Node other) throws DOMException {
        throw new UnsupportedOperationException();
    }

    @Override // org.w3c.dom.Node
    public String getTextContent() throws DOMException {
        return getNodeValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getTextContent(StringBuilder buf) throws DOMException {
        String content = getNodeValue();
        if (content != null) {
            buf.append(content);
        }
    }

    @Override // org.w3c.dom.Node
    public final void setTextContent(String textContent) throws DOMException {
        switch (getNodeType()) {
            case 1:
            case 5:
            case 6:
            case 11:
                break;
            case 2:
            case 3:
            case 4:
            case 7:
            case 8:
            case 12:
                setNodeValue(textContent);
                return;
            case 9:
            case 10:
                return;
            default:
                throw new DOMException((short) 9, "Unsupported node type " + ((int) getNodeType()));
        }
        while (true) {
            Node child = getFirstChild();
            if (child != null) {
                removeChild(child);
            } else {
                if (textContent != null && textContent.length() != 0) {
                    appendChild(this.document.createTextNode(textContent));
                    return;
                }
                return;
            }
        }
    }

    @Override // org.w3c.dom.Node
    public boolean isSameNode(Node other) {
        return this == other;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private NodeImpl getNamespacingElement() {
        switch (getNodeType()) {
            case 1:
                return this;
            case 2:
                return (NodeImpl) ((Attr) this).getOwnerElement();
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                return getContainingElement();
            case 6:
            case 10:
            case 11:
            case 12:
                return null;
            case 9:
                return (NodeImpl) ((Document) this).getDocumentElement();
            default:
                throw new DOMException((short) 9, "Unsupported node type " + ((int) getNodeType()));
        }
    }

    private NodeImpl getContainingElement() {
        for (Node p = getParentNode(); p != null; p = p.getParentNode()) {
            if (p.getNodeType() == 1) {
                return (NodeImpl) p;
            }
        }
        return null;
    }

    @Override // org.w3c.dom.Node
    public final String lookupPrefix(String namespaceURI) {
        if (namespaceURI == null) {
            return null;
        }
        NodeImpl target = getNamespacingElement();
        for (NodeImpl node = target; node != null; node = node.getContainingElement()) {
            if (namespaceURI.equals(node.getNamespaceURI()) && target.isPrefixMappedToUri(node.getPrefix(), namespaceURI)) {
                return node.getPrefix();
            }
            if (node.hasAttributes()) {
                NamedNodeMap attributes = node.getAttributes();
                int length = attributes.getLength();
                for (int i = 0; i < length; i++) {
                    Node attr = attributes.item(i);
                    if (XMLConstants.XMLNS_ATTRIBUTE_NS_URI.equals(attr.getNamespaceURI()) && XMLConstants.XMLNS_ATTRIBUTE.equals(attr.getPrefix()) && namespaceURI.equals(attr.getNodeValue()) && target.isPrefixMappedToUri(attr.getLocalName(), namespaceURI)) {
                        return attr.getLocalName();
                    }
                }
            }
        }
        return null;
    }

    boolean isPrefixMappedToUri(String prefix, String uri) {
        if (prefix == null) {
            return false;
        }
        String actual = lookupNamespaceURI(prefix);
        return uri.equals(actual);
    }

    @Override // org.w3c.dom.Node
    public final boolean isDefaultNamespace(String namespaceURI) {
        String actual = lookupNamespaceURI(null);
        if (namespaceURI == null) {
            return actual == null;
        }
        return namespaceURI.equals(actual);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // org.w3c.dom.Node
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String lookupNamespaceURI(java.lang.String r11) {
        /*
            r10 = this;
            org.apache.harmony.xml.dom.NodeImpl r0 = r10.getNamespacingElement()
            r1 = r0
        L5:
            r2 = 0
            if (r1 == 0) goto L7d
            java.lang.String r3 = r1.getPrefix()
            java.lang.String r4 = r1.getNamespaceURI()
            if (r4 == 0) goto L22
            if (r11 != 0) goto L17
            if (r3 != 0) goto L22
            goto L1d
        L17:
            boolean r4 = r11.equals(r3)
            if (r4 == 0) goto L22
        L1d:
            java.lang.String r2 = r1.getNamespaceURI()
            return r2
        L22:
            boolean r4 = r1.hasAttributes()
            if (r4 != 0) goto L29
            goto L78
        L29:
            org.w3c.dom.NamedNodeMap r4 = r1.getAttributes()
            r5 = 0
            int r6 = r4.getLength()
        L32:
            if (r5 >= r6) goto L78
            org.w3c.dom.Node r7 = r4.item(r5)
            java.lang.String r8 = "http://www.w3.org/2000/xmlns/"
            java.lang.String r9 = r7.getNamespaceURI()
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L45
            goto L75
        L45:
            java.lang.String r8 = "xmlns"
            if (r11 != 0) goto L54
            java.lang.String r9 = r7.getNodeName()
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L75
            goto L69
        L54:
            java.lang.String r9 = r7.getPrefix()
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L75
            java.lang.String r8 = r7.getLocalName()
            boolean r8 = r11.equals(r8)
            if (r8 == 0) goto L75
        L69:
            java.lang.String r8 = r7.getNodeValue()
            int r9 = r8.length()
            if (r9 <= 0) goto L74
            r2 = r8
        L74:
            return r2
        L75:
            int r5 = r5 + 1
            goto L32
        L78:
            org.apache.harmony.xml.dom.NodeImpl r1 = r1.getContainingElement()
            goto L5
        L7d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.harmony.xml.dom.NodeImpl.lookupNamespaceURI(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x007a, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<java.lang.Object> createEqualityKey(org.w3c.dom.Node r3) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            short r1 = r3.getNodeType()
            java.lang.Short r1 = java.lang.Short.valueOf(r1)
            r0.add(r1)
            java.lang.String r1 = r3.getNodeName()
            r0.add(r1)
            java.lang.String r1 = r3.getLocalName()
            r0.add(r1)
            java.lang.String r1 = r3.getNamespaceURI()
            r0.add(r1)
            java.lang.String r1 = r3.getPrefix()
            r0.add(r1)
            java.lang.String r1 = r3.getNodeValue()
            r0.add(r1)
            org.w3c.dom.Node r1 = r3.getFirstChild()
        L37:
            if (r1 == 0) goto L41
            r0.add(r1)
            org.w3c.dom.Node r1 = r1.getNextSibling()
            goto L37
        L41:
            short r1 = r3.getNodeType()
            switch(r1) {
                case 1: goto L70;
                case 10: goto L49;
                default: goto L48;
            }
        L48:
            goto L7a
        L49:
            r1 = r3
            org.apache.harmony.xml.dom.DocumentTypeImpl r1 = (org.apache.harmony.xml.dom.DocumentTypeImpl) r1
            java.lang.String r2 = r1.getPublicId()
            r0.add(r2)
            java.lang.String r2 = r1.getSystemId()
            r0.add(r2)
            java.lang.String r2 = r1.getInternalSubset()
            r0.add(r2)
            org.w3c.dom.NamedNodeMap r2 = r1.getEntities()
            r0.add(r2)
            org.w3c.dom.NamedNodeMap r2 = r1.getNotations()
            r0.add(r2)
            goto L7a
        L70:
            r1 = r3
            org.w3c.dom.Element r1 = (org.w3c.dom.Element) r1
            org.w3c.dom.NamedNodeMap r2 = r1.getAttributes()
            r0.add(r2)
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.harmony.xml.dom.NodeImpl.createEqualityKey(org.w3c.dom.Node):java.util.List");
    }

    @Override // org.w3c.dom.Node
    public final boolean isEqualNode(Node arg) {
        if (arg == this) {
            return true;
        }
        List<Object> listA = createEqualityKey(this);
        List<Object> listB = createEqualityKey(arg);
        if (listA.size() != listB.size()) {
            return false;
        }
        for (int i = 0; i < listA.size(); i++) {
            Object a = listA.get(i);
            Object b = listB.get(i);
            if (a != b) {
                if (a == null || b == null) {
                    return false;
                }
                if ((a instanceof String) || (a instanceof Short)) {
                    if (!a.equals(b)) {
                        return false;
                    }
                } else if (a instanceof NamedNodeMap) {
                    if (!(b instanceof NamedNodeMap) || !namedNodeMapsEqual((NamedNodeMap) a, (NamedNodeMap) b)) {
                        return false;
                    }
                } else if (a instanceof Node) {
                    if (!(b instanceof Node) || !((Node) a).isEqualNode((Node) b)) {
                        return false;
                    }
                } else {
                    throw new AssertionError();
                }
            }
        }
        return true;
    }

    private boolean namedNodeMapsEqual(NamedNodeMap a, NamedNodeMap b) {
        Node bNode;
        if (a.getLength() != b.getLength()) {
            return false;
        }
        for (int i = 0; i < a.getLength(); i++) {
            Node aNode = a.item(i);
            if (aNode.getLocalName() == null) {
                bNode = b.getNamedItem(aNode.getNodeName());
            } else {
                bNode = b.getNamedItemNS(aNode.getNamespaceURI(), aNode.getLocalName());
            }
            if (bNode == null || !aNode.isEqualNode(bNode)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.w3c.dom.Node
    public final Object getFeature(String feature, String version) {
        if (isSupported(feature, version)) {
            return this;
        }
        return null;
    }

    @Override // org.w3c.dom.Node
    public final Object setUserData(String key, Object data, UserDataHandler handler) {
        UserData previous;
        if (key == null) {
            throw new NullPointerException("key == null");
        }
        Map<String, UserData> map = this.document.getUserDataMap(this);
        if (data == null) {
            previous = map.remove(key);
        } else {
            previous = map.put(key, new UserData(data, handler));
        }
        if (previous != null) {
            return previous.value;
        }
        return null;
    }

    @Override // org.w3c.dom.Node
    public final Object getUserData(String key) {
        if (key == null) {
            throw new NullPointerException("key == null");
        }
        Map<String, UserData> map = this.document.getUserDataMapForRead(this);
        UserData userData = map.get(key);
        if (userData != null) {
            return userData.value;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class UserData {
        final UserDataHandler handler;
        final Object value;

        UserData(Object value, UserDataHandler handler) {
            this.value = value;
            this.handler = handler;
        }
    }
}

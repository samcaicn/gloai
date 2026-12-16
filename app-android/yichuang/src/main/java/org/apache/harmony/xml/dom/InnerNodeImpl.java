package org.apache.harmony.xml.dom;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.w3c.dom.DOMException;
import org.w3c.dom.DocumentFragment;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public abstract class InnerNodeImpl extends LeafNodeImpl {
    List<LeafNodeImpl> children;

    /* JADX INFO: Access modifiers changed from: protected */
    public InnerNodeImpl(DocumentImpl document) {
        super(document);
        this.children = new ArrayList();
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public Node appendChild(Node newChild) throws DOMException {
        return insertChildAt(newChild, this.children.size());
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public NodeList getChildNodes() {
        NodeListImpl list = new NodeListImpl();
        for (NodeImpl node : this.children) {
            list.add(node);
        }
        return list;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public Node getFirstChild() {
        if (this.children.isEmpty()) {
            return null;
        }
        return this.children.get(0);
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public Node getLastChild() {
        if (this.children.isEmpty()) {
            return null;
        }
        return this.children.get(this.children.size() - 1);
    }

    @Override // org.apache.harmony.xml.dom.LeafNodeImpl, org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public Node getNextSibling() {
        if (this.parent == null || this.index + 1 >= this.parent.children.size()) {
            return null;
        }
        return this.parent.children.get(this.index + 1);
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public boolean hasChildNodes() {
        return this.children.size() != 0;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public Node insertBefore(Node newChild, Node refChild) throws DOMException {
        LeafNodeImpl refChildImpl = (LeafNodeImpl) refChild;
        if (refChildImpl == null) {
            return appendChild(newChild);
        }
        if (refChildImpl.document != this.document) {
            throw new DOMException((short) 4, null);
        }
        if (refChildImpl.parent != this) {
            throw new DOMException((short) 3, null);
        }
        return insertChildAt(newChild, refChildImpl.index);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Node insertChildAt(Node newChild, int index) throws DOMException {
        if (newChild instanceof DocumentFragment) {
            NodeList toAdd = newChild.getChildNodes();
            for (int i = 0; i < toAdd.getLength(); i++) {
                insertChildAt(toAdd.item(i), index + i);
            }
            return newChild;
        }
        LeafNodeImpl toInsert = (LeafNodeImpl) newChild;
        if (toInsert.document != null && this.document != null && toInsert.document != this.document) {
            throw new DOMException((short) 4, null);
        }
        if (toInsert.isParentOf(this)) {
            throw new DOMException((short) 3, null);
        }
        if (toInsert.parent != null) {
            int oldIndex = toInsert.index;
            toInsert.parent.children.remove(oldIndex);
            toInsert.parent.refreshIndices(oldIndex);
        }
        if (index == this.children.size()) {
            this.children.add(toInsert);
        } else {
            this.children.add(index, toInsert);
        }
        toInsert.parent = this;
        refreshIndices(index);
        return newChild;
    }

    @Override // org.apache.harmony.xml.dom.LeafNodeImpl
    public boolean isParentOf(Node node) {
        for (LeafNodeImpl nodeImpl = (LeafNodeImpl) node; nodeImpl != null; nodeImpl = nodeImpl.parent) {
            if (nodeImpl == this) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public final void normalize() {
        Node node = getFirstChild();
        while (node != null) {
            Node next = node.getNextSibling();
            node.normalize();
            if (node.getNodeType() == 3) {
                ((TextImpl) node).minimize();
            }
            node = next;
        }
    }

    private void refreshIndices(int fromIndex) {
        for (int i = fromIndex; i < this.children.size(); i++) {
            this.children.get(i).index = i;
        }
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public Node removeChild(Node oldChild) throws DOMException {
        LeafNodeImpl oldChildImpl = (LeafNodeImpl) oldChild;
        if (oldChildImpl.document != this.document) {
            throw new DOMException((short) 4, null);
        }
        if (oldChildImpl.parent != this) {
            throw new DOMException((short) 3, null);
        }
        int index = oldChildImpl.index;
        this.children.remove(index);
        oldChildImpl.parent = null;
        refreshIndices(index);
        return oldChild;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public Node replaceChild(Node newChild, Node oldChild) throws DOMException {
        int index = ((LeafNodeImpl) oldChild).index;
        removeChild(oldChild);
        insertChildAt(newChild, index);
        return oldChild;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public String getTextContent() throws DOMException {
        Node child = getFirstChild();
        if (child == null) {
            return "";
        }
        Node next = child.getNextSibling();
        if (next == null) {
            return hasTextContent(child) ? child.getTextContent() : "";
        }
        StringBuilder buf = new StringBuilder();
        getTextContent(buf);
        return buf.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.harmony.xml.dom.NodeImpl
    public void getTextContent(StringBuilder buf) throws DOMException {
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if (hasTextContent(child)) {
                ((NodeImpl) child).getTextContent(buf);
            }
        }
    }

    final boolean hasTextContent(Node child) {
        return (child.getNodeType() == 8 || child.getNodeType() == 7) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getElementsByTagName(NodeListImpl out, String name) {
        for (NodeImpl node : this.children) {
            if (node.getNodeType() == 1) {
                ElementImpl element = (ElementImpl) node;
                if (matchesNameOrWildcard(name, element.getNodeName())) {
                    out.add(element);
                }
                element.getElementsByTagName(out, name);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getElementsByTagNameNS(NodeListImpl out, String namespaceURI, String localName) {
        boolean namespaceWildCard = "*".equals(namespaceURI);
        boolean localNameWildCard = "*".equals(localName);
        int size = this.children.size();
        if (!(namespaceWildCard | localNameWildCard)) {
            for (int i = 0; i < size; i++) {
                NodeImpl node = this.children.get(i);
                if (node.getNodeType() == 1) {
                    ElementImpl element = (ElementImpl) node;
                    String namespaceURITmp = element.getNamespaceURI();
                    String localNameTmp = element.getLocalName();
                    if ((namespaceURI == namespaceURITmp || (namespaceURI != null && namespaceURI.equals(namespaceURITmp))) && (localName == localNameTmp || (localName != null && localName.equals(localNameTmp)))) {
                        out.add(element);
                    }
                    element.getElementsByTagNameNS(out, namespaceURI, localName);
                }
            }
            return;
        }
        if (namespaceWildCard & localNameWildCard) {
            for (int i2 = 0; i2 < size; i2++) {
                NodeImpl node2 = this.children.get(i2);
                if (node2.getNodeType() == 1) {
                    ElementImpl element2 = (ElementImpl) node2;
                    out.add(element2);
                    element2.getElementsByTagNameNS(out, namespaceURI, localName);
                }
            }
            return;
        }
        if (namespaceWildCard) {
            for (int i3 = 0; i3 < size; i3++) {
                NodeImpl node3 = this.children.get(i3);
                if (node3.getNodeType() == 1) {
                    ElementImpl element3 = (ElementImpl) node3;
                    String localNameTmp2 = element3.getLocalName();
                    if (localName == localNameTmp2 || (localName != null && localName.equals(localNameTmp2))) {
                        out.add(element3);
                    }
                    element3.getElementsByTagNameNS(out, namespaceURI, localName);
                }
            }
            return;
        }
        if (localNameWildCard) {
            for (int i4 = 0; i4 < size; i4++) {
                NodeImpl node4 = this.children.get(i4);
                if (node4.getNodeType() == 1) {
                    ElementImpl element4 = (ElementImpl) node4;
                    String namespaceURITmp2 = element4.getNamespaceURI();
                    if (namespaceURI == namespaceURITmp2 || (namespaceURI != null && namespaceURI.equals(namespaceURITmp2))) {
                        out.add(element4);
                    }
                    element4.getElementsByTagNameNS(out, namespaceURI, localName);
                }
            }
        }
    }

    private static boolean matchesNameOrWildcard(String pattern, String s) {
        return "*".equals(pattern) || Objects.equals(pattern, s);
    }
}

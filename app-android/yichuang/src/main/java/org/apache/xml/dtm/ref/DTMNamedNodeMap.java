package org.apache.xml.dtm.ref;

import org.apache.xml.dtm.DTM;
import org.w3c.dom.DOMException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class DTMNamedNodeMap implements NamedNodeMap {
    DTM dtm;
    int element;
    short m_count = -1;

    public DTMNamedNodeMap(DTM dtm, int element) {
        this.dtm = dtm;
        this.element = element;
    }

    @Override // org.w3c.dom.NamedNodeMap
    public int getLength() {
        if (this.m_count == -1) {
            short count = 0;
            int n = this.dtm.getFirstAttribute(this.element);
            while (n != -1) {
                count = (short) (count + 1);
                n = this.dtm.getNextAttribute(n);
            }
            this.m_count = count;
        }
        short count2 = this.m_count;
        return count2;
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node getNamedItem(String name) {
        int n = this.dtm.getFirstAttribute(this.element);
        while (n != -1) {
            if (!this.dtm.getNodeName(n).equals(name)) {
                n = this.dtm.getNextAttribute(n);
            } else {
                return this.dtm.getNode(n);
            }
        }
        return null;
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node item(int i) {
        int count = 0;
        int n = this.dtm.getFirstAttribute(this.element);
        while (n != -1) {
            if (count == i) {
                return this.dtm.getNode(n);
            }
            count++;
            n = this.dtm.getNextAttribute(n);
        }
        return null;
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node setNamedItem(Node newNode) {
        throw new DTMException((short) 7);
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node removeNamedItem(String name) {
        throw new DTMException((short) 7);
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node getNamedItemNS(String namespaceURI, String localName) {
        int n = this.dtm.getFirstAttribute(this.element);
        while (n != -1) {
            if (localName.equals(this.dtm.getLocalName(n))) {
                String nsURI = this.dtm.getNamespaceURI(n);
                if ((namespaceURI == null && nsURI == null) || (namespaceURI != null && namespaceURI.equals(nsURI))) {
                    Node retNode = this.dtm.getNode(n);
                    return retNode;
                }
            }
            n = this.dtm.getNextAttribute(n);
        }
        return null;
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node setNamedItemNS(Node arg) throws DOMException {
        throw new DTMException((short) 7);
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node removeNamedItemNS(String namespaceURI, String localName) throws DOMException {
        throw new DTMException((short) 7);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class DTMException extends DOMException {
        static final long serialVersionUID = -8290238117162437678L;

        public DTMException(short code, String message) {
            super(code, message);
        }

        public DTMException(short code) {
            super(code, "");
        }
    }
}

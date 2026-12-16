package org.apache.xml.serializer.utils;

import org.w3c.dom.Attr;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.xml.sax.Attributes;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public final class AttList implements Attributes {
    NamedNodeMap m_attrs;
    DOM2Helper m_dh;
    int m_lastIndex;

    public AttList(NamedNodeMap attrs, DOM2Helper dh) {
        this.m_attrs = attrs;
        this.m_lastIndex = this.m_attrs.getLength() - 1;
        this.m_dh = dh;
    }

    @Override // org.xml.sax.Attributes
    public int getLength() {
        return this.m_attrs.getLength();
    }

    @Override // org.xml.sax.Attributes
    public String getURI(int index) {
        String ns = this.m_dh.getNamespaceOfNode((Attr) this.m_attrs.item(index));
        if (ns == null) {
            return "";
        }
        return ns;
    }

    @Override // org.xml.sax.Attributes
    public String getLocalName(int index) {
        return this.m_dh.getLocalNameOfNode((Attr) this.m_attrs.item(index));
    }

    @Override // org.xml.sax.Attributes
    public String getQName(int i) {
        return ((Attr) this.m_attrs.item(i)).getName();
    }

    @Override // org.xml.sax.Attributes
    public String getType(int i) {
        return "CDATA";
    }

    @Override // org.xml.sax.Attributes
    public String getValue(int i) {
        return ((Attr) this.m_attrs.item(i)).getValue();
    }

    @Override // org.xml.sax.Attributes
    public String getType(String name) {
        return "CDATA";
    }

    @Override // org.xml.sax.Attributes
    public String getType(String uri, String localName) {
        return "CDATA";
    }

    @Override // org.xml.sax.Attributes
    public String getValue(String name) {
        Attr attr = (Attr) this.m_attrs.getNamedItem(name);
        if (attr != null) {
            return attr.getValue();
        }
        return null;
    }

    @Override // org.xml.sax.Attributes
    public String getValue(String uri, String localName) {
        Node a = this.m_attrs.getNamedItemNS(uri, localName);
        if (a == null) {
            return null;
        }
        return a.getNodeValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029 A[SYNTHETIC] */
    @Override // org.xml.sax.Attributes
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getIndex(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            org.w3c.dom.NamedNodeMap r0 = r4.m_attrs
            int r0 = r0.getLength()
            int r0 = r0 + (-1)
        L8:
            if (r0 < 0) goto L2d
            org.w3c.dom.NamedNodeMap r1 = r4.m_attrs
            org.w3c.dom.Node r1 = r1.item(r0)
            java.lang.String r2 = r1.getNamespaceURI()
            if (r2 != 0) goto L19
            if (r5 != 0) goto L2a
            goto L1f
        L19:
            boolean r3 = r2.equals(r5)
            if (r3 == 0) goto L2a
        L1f:
            java.lang.String r3 = r1.getLocalName()
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L2a
            return r0
        L2a:
            int r0 = r0 + (-1)
            goto L8
        L2d:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.serializer.utils.AttList.getIndex(java.lang.String, java.lang.String):int");
    }

    @Override // org.xml.sax.Attributes
    public int getIndex(String qName) {
        for (int i = this.m_attrs.getLength() - 1; i >= 0; i--) {
            Node a = this.m_attrs.item(i);
            if (a.getNodeName().equals(qName)) {
                return i;
            }
        }
        return -1;
    }
}

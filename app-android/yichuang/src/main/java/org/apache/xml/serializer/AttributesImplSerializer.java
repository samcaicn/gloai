package org.apache.xml.serializer;

import java.util.Hashtable;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public final class AttributesImplSerializer extends AttributesImpl {
    private static final int MAX = 12;
    private static final int MAXMinus1 = 11;
    private final Hashtable m_indexFromQName = new Hashtable();
    private final StringBuffer m_buff = new StringBuffer();

    @Override // org.xml.sax.helpers.AttributesImpl, org.xml.sax.Attributes
    public final int getIndex(String qname) {
        if (super.getLength() < 12) {
            int index = super.getIndex(qname);
            return index;
        }
        Integer i = (Integer) this.m_indexFromQName.get(qname);
        if (i == null) {
            return -1;
        }
        int index2 = i.intValue();
        return index2;
    }

    @Override // org.xml.sax.helpers.AttributesImpl
    public final void addAttribute(String uri, String local, String qname, String type, String val) {
        int index = super.getLength();
        super.addAttribute(uri, local, qname, type, val);
        if (index < 11) {
            return;
        }
        if (index == 11) {
            switchOverToHash(12);
            return;
        }
        Integer i = new Integer(index);
        this.m_indexFromQName.put(qname, i);
        this.m_buff.setLength(0);
        this.m_buff.append('{').append(uri).append('}').append(local);
        String key = this.m_buff.toString();
        this.m_indexFromQName.put(key, i);
    }

    private void switchOverToHash(int numAtts) {
        for (int index = 0; index < numAtts; index++) {
            String qName = super.getQName(index);
            Integer i = new Integer(index);
            this.m_indexFromQName.put(qName, i);
            String uri = super.getURI(index);
            String local = super.getLocalName(index);
            this.m_buff.setLength(0);
            this.m_buff.append('{').append(uri).append('}').append(local);
            String key = this.m_buff.toString();
            this.m_indexFromQName.put(key, i);
        }
    }

    @Override // org.xml.sax.helpers.AttributesImpl
    public final void clear() {
        int len = super.getLength();
        super.clear();
        if (12 <= len) {
            this.m_indexFromQName.clear();
        }
    }

    @Override // org.xml.sax.helpers.AttributesImpl
    public final void setAttributes(Attributes atts) {
        super.setAttributes(atts);
        int numAtts = atts.getLength();
        if (12 <= numAtts) {
            switchOverToHash(numAtts);
        }
    }

    @Override // org.xml.sax.helpers.AttributesImpl, org.xml.sax.Attributes
    public final int getIndex(String uri, String localName) {
        if (super.getLength() < 12) {
            int index = super.getIndex(uri, localName);
            return index;
        }
        this.m_buff.setLength(0);
        this.m_buff.append('{').append(uri).append('}').append(localName);
        String key = this.m_buff.toString();
        Integer i = (Integer) this.m_indexFromQName.get(key);
        if (i == null) {
            return -1;
        }
        int index2 = i.intValue();
        return index2;
    }
}

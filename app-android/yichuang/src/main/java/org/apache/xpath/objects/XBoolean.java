package org.apache.xpath.objects;

import javax.xml.transform.TransformerException;
import org.apache.xml.utils.WrappedRuntimeException;
import org.apache.xpath.XPath;
import org.apache.xpath.compiler.Keywords;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class XBoolean extends XObject {
    static final long serialVersionUID = -2964933058866100881L;
    private final boolean m_val;
    public static final XBoolean S_TRUE = new XBooleanStatic(true);
    public static final XBoolean S_FALSE = new XBooleanStatic(false);

    public XBoolean(boolean b) {
        this.m_val = b;
    }

    public XBoolean(Boolean b) {
        this.m_val = b.booleanValue();
        setObject(b);
    }

    @Override // org.apache.xpath.objects.XObject
    public int getType() {
        return 1;
    }

    @Override // org.apache.xpath.objects.XObject
    public String getTypeString() {
        return "#BOOLEAN";
    }

    @Override // org.apache.xpath.objects.XObject
    public double num() {
        if (this.m_val) {
            return 1.0d;
        }
        return XPath.MATCH_SCORE_QNAME;
    }

    @Override // org.apache.xpath.objects.XObject
    public boolean bool() {
        return this.m_val;
    }

    @Override // org.apache.xpath.objects.XObject
    public String str() {
        return this.m_val ? Keywords.FUNC_TRUE_STRING : Keywords.FUNC_FALSE_STRING;
    }

    @Override // org.apache.xpath.objects.XObject
    public Object object() {
        if (this.m_obj == null) {
            setObject(new Boolean(this.m_val));
        }
        return this.m_obj;
    }

    @Override // org.apache.xpath.objects.XObject
    public boolean equals(XObject obj2) {
        if (obj2.getType() == 4) {
            return obj2.equals((XObject) this);
        }
        try {
            return this.m_val == obj2.bool();
        } catch (TransformerException te) {
            throw new WrappedRuntimeException(te);
        }
    }
}

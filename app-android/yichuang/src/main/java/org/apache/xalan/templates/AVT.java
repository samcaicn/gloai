package org.apache.xalan.templates;

import java.io.Serializable;
import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xml.utils.FastStringBuffer;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xpath.XPathContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class AVT implements Serializable, XSLTVisitable {
    private static final int INIT_BUFFER_CHUNK_BITS = 8;
    private static final boolean USE_OBJECT_POOL = false;
    static final long serialVersionUID = 5167607155517042691L;
    private String m_name;
    private Vector m_parts;
    private String m_rawName;
    private String m_simpleString;
    private String m_uri;

    public String getRawName() {
        return this.m_rawName;
    }

    public void setRawName(String rawName) {
        this.m_rawName = rawName;
    }

    public String getName() {
        return this.m_name;
    }

    public void setName(String name) {
        this.m_name = name;
    }

    public String getURI() {
        return this.m_uri;
    }

    public void setURI(String uri) {
        this.m_uri = uri;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x006e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:78:0x0115. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01dd A[LOOP:0: B:16:0x004c->B:28:0x01dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AVT(org.apache.xalan.processor.StylesheetHandler r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, org.apache.xalan.templates.ElemTemplateElement r24) throws javax.xml.transform.TransformerException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xalan.templates.AVT.<init>(org.apache.xalan.processor.StylesheetHandler, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.apache.xalan.templates.ElemTemplateElement):void");
    }

    public String getSimpleString() {
        if (this.m_simpleString != null) {
            return this.m_simpleString;
        }
        if (this.m_parts != null) {
            FastStringBuffer buf = getBuffer();
            int n = this.m_parts.size();
            int i = 0;
            while (true) {
                if (i < n) {
                    try {
                        AVTPart part = (AVTPart) this.m_parts.elementAt(i);
                        buf.append(part.getSimpleString());
                        i++;
                    } finally {
                    }
                } else {
                    String out = buf.toString();
                    return out;
                }
                buf.setLength(0);
            }
        }
        return "";
    }

    public String evaluate(XPathContext xctxt, int context, PrefixResolver nsNode) throws TransformerException {
        if (this.m_simpleString != null) {
            return this.m_simpleString;
        }
        if (this.m_parts != null) {
            FastStringBuffer buf = getBuffer();
            int n = this.m_parts.size();
            int i = 0;
            while (true) {
                if (i < n) {
                    try {
                        AVTPart part = (AVTPart) this.m_parts.elementAt(i);
                        part.evaluate(xctxt, buf, context, nsNode);
                        i++;
                    } finally {
                    }
                } else {
                    String out = buf.toString();
                    return out;
                }
                buf.setLength(0);
            }
        }
        return "";
    }

    public boolean isContextInsensitive() {
        return this.m_simpleString != null;
    }

    public boolean canTraverseOutsideSubtree() {
        if (this.m_parts != null) {
            int n = this.m_parts.size();
            for (int i = 0; i < n; i++) {
                AVTPart part = (AVTPart) this.m_parts.elementAt(i);
                if (part.canTraverseOutsideSubtree()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public void fixupVariables(Vector vars, int globalsSize) {
        if (this.m_parts != null) {
            int n = this.m_parts.size();
            for (int i = 0; i < n; i++) {
                AVTPart part = (AVTPart) this.m_parts.elementAt(i);
                part.fixupVariables(vars, globalsSize);
            }
        }
    }

    @Override // org.apache.xalan.templates.XSLTVisitable
    public void callVisitors(XSLTVisitor visitor) {
        if (visitor.visitAVT(this) && this.m_parts != null) {
            int n = this.m_parts.size();
            for (int i = 0; i < n; i++) {
                AVTPart part = (AVTPart) this.m_parts.elementAt(i);
                part.callVisitors(visitor);
            }
        }
    }

    public boolean isSimple() {
        return this.m_simpleString != null;
    }

    private final FastStringBuffer getBuffer() {
        return new FastStringBuffer(8);
    }
}

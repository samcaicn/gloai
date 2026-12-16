package org.apache.xalan.templates;

import java.util.Vector;
import org.apache.xml.utils.FastStringBuffer;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xpath.XPathContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class AVTPartSimple extends AVTPart {
    static final long serialVersionUID = -3744957690598727913L;
    private String m_val;

    public AVTPartSimple(String val) {
        this.m_val = val;
    }

    @Override // org.apache.xalan.templates.AVTPart
    public String getSimpleString() {
        return this.m_val;
    }

    @Override // org.apache.xalan.templates.AVTPart
    public void fixupVariables(Vector vars, int globalsSize) {
    }

    @Override // org.apache.xalan.templates.AVTPart
    public void evaluate(XPathContext xctxt, FastStringBuffer buf, int context, PrefixResolver nsNode) {
        buf.append(this.m_val);
    }

    @Override // org.apache.xalan.templates.XSLTVisitable
    public void callVisitors(XSLTVisitor visitor) {
    }
}

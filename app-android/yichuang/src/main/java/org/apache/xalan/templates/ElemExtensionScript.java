package org.apache.xalan.templates;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemExtensionScript extends ElemTemplateElement {
    static final long serialVersionUID = -6995978265966057744L;
    private String m_lang = null;
    private String m_src = null;

    public void setLang(String v) {
        this.m_lang = v;
    }

    public String getLang() {
        return this.m_lang;
    }

    public void setSrc(String v) {
        this.m_src = v;
    }

    public String getSrc() {
        return this.m_src;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 86;
    }
}

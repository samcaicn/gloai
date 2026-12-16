package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import org.apache.xalan.transformer.TransformerImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemUnknown extends ElemLiteralResult {
    static final long serialVersionUID = -4573981712648730168L;

    @Override // org.apache.xalan.templates.ElemLiteralResult, org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return -1;
    }

    private void executeFallbacks(TransformerImpl transformer) throws TransformerException {
        for (ElemTemplateElement child = this.m_firstChild; child != null; child = child.m_nextSibling) {
            if (child.getXSLToken() == 57) {
                try {
                    transformer.pushElemTemplateElement(child);
                    ((ElemFallback) child).executeFallback(transformer);
                } finally {
                    transformer.popElemTemplateElement();
                }
            }
        }
    }

    private boolean hasFallbackChildren() {
        for (ElemTemplateElement child = this.m_firstChild; child != null; child = child.m_nextSibling) {
            if (child.getXSLToken() == 57) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.xalan.templates.ElemLiteralResult, org.apache.xalan.templates.ElemUse, org.apache.xalan.templates.ElemTemplateElement
    public void execute(TransformerImpl transformer) throws TransformerException {
        try {
            if (hasFallbackChildren()) {
                executeFallbacks(transformer);
            }
        } catch (TransformerException e) {
            transformer.getErrorListener().fatalError(e);
        }
    }
}

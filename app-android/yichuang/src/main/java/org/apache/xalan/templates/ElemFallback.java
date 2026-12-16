package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import org.apache.xalan.transformer.TransformerImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemFallback extends ElemTemplateElement {
    static final long serialVersionUID = 1782962139867340703L;

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 57;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getNodeName() {
        return Constants.ELEMNAME_FALLBACK_STRING;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void execute(TransformerImpl transformer) throws TransformerException {
    }

    public void executeFallback(TransformerImpl transformer) throws TransformerException {
        int parentElemType = this.m_parentNode.getXSLToken();
        if (79 == parentElemType || -1 == parentElemType) {
            transformer.executeChildTemplates((ElemTemplateElement) this, true);
        } else {
            System.out.println("Error!  parent of xsl:fallback must be an extension or unknown element!");
        }
    }
}

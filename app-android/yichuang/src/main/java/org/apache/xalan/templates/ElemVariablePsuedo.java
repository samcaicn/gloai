package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xpath.XPath;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemVariablePsuedo extends ElemVariable {
    static final long serialVersionUID = 692295692732588486L;
    XUnresolvedVariableSimple m_lazyVar;

    @Override // org.apache.xalan.templates.ElemVariable
    public void setSelect(XPath v) {
        super.setSelect(v);
        this.m_lazyVar = new XUnresolvedVariableSimple(this);
    }

    @Override // org.apache.xalan.templates.ElemVariable, org.apache.xalan.templates.ElemTemplateElement
    public void execute(TransformerImpl transformer) throws TransformerException {
        transformer.getXPathContext().getVarStack().setLocalVariable(this.m_index, this.m_lazyVar);
    }
}

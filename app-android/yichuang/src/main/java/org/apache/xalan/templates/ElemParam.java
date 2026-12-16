package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xpath.VariableStack;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemParam extends ElemVariable {
    static final long serialVersionUID = -1131781475589006431L;
    int m_qnameID;

    public ElemParam() {
    }

    @Override // org.apache.xalan.templates.ElemVariable, org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 41;
    }

    @Override // org.apache.xalan.templates.ElemVariable, org.apache.xalan.templates.ElemTemplateElement, org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getNodeName() {
        return Constants.ELEMNAME_PARAMVARIABLE_STRING;
    }

    public ElemParam(ElemParam param) throws TransformerException {
        super(param);
    }

    @Override // org.apache.xalan.templates.ElemVariable, org.apache.xalan.templates.ElemTemplateElement
    public void compose(StylesheetRoot sroot) throws TransformerException {
        super.compose(sroot);
        this.m_qnameID = sroot.getComposeState().getQNameID(this.m_qname);
        int parentToken = this.m_parentNode.getXSLToken();
        if (parentToken == 19 || parentToken == 88) {
            ((ElemTemplate) this.m_parentNode).m_inArgsSize++;
        }
    }

    @Override // org.apache.xalan.templates.ElemVariable, org.apache.xalan.templates.ElemTemplateElement
    public void execute(TransformerImpl transformer) throws TransformerException {
        VariableStack vars = transformer.getXPathContext().getVarStack();
        if (!vars.isLocalSet(this.m_index)) {
            int sourceNode = transformer.getXPathContext().getCurrentNode();
            XObject var = getValue(transformer, sourceNode);
            transformer.getXPathContext().getVarStack().setLocalVariable(this.m_index, var);
        }
    }
}

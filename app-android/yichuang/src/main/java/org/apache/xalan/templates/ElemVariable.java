package org.apache.xalan.templates;

import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.templates.StylesheetRoot;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xml.utils.QName;
import org.apache.xpath.XPath;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XRTreeFrag;
import org.apache.xpath.objects.XRTreeFragSelectWrapper;
import org.apache.xpath.objects.XString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemVariable extends ElemTemplateElement {
    static final long serialVersionUID = 9111131075322790061L;
    int m_frameSize;
    protected int m_index;
    private boolean m_isTopLevel;
    protected QName m_qname;
    private XPath m_selectPattern;

    public ElemVariable() {
        this.m_frameSize = -1;
        this.m_isTopLevel = false;
    }

    public void setIndex(int index) {
        this.m_index = index;
    }

    public int getIndex() {
        return this.m_index;
    }

    public void setSelect(XPath v) {
        this.m_selectPattern = v;
    }

    public XPath getSelect() {
        return this.m_selectPattern;
    }

    public void setName(QName v) {
        this.m_qname = v;
    }

    public QName getName() {
        return this.m_qname;
    }

    public void setIsTopLevel(boolean v) {
        this.m_isTopLevel = v;
    }

    public boolean getIsTopLevel() {
        return this.m_isTopLevel;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 73;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getNodeName() {
        return Constants.ELEMNAME_VARIABLE_STRING;
    }

    public ElemVariable(ElemVariable param) throws TransformerException {
        this.m_frameSize = -1;
        this.m_isTopLevel = false;
        this.m_selectPattern = param.m_selectPattern;
        this.m_qname = param.m_qname;
        this.m_isTopLevel = param.m_isTopLevel;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void execute(TransformerImpl transformer) throws TransformerException {
        int sourceNode = transformer.getXPathContext().getCurrentNode();
        XObject var = getValue(transformer, sourceNode);
        transformer.getXPathContext().getVarStack().setLocalVariable(this.m_index, var);
    }

    public XObject getValue(TransformerImpl transformer, int sourceNode) throws TransformerException {
        int df;
        XObject var;
        XPathContext xctxt = transformer.getXPathContext();
        xctxt.pushCurrentNode(sourceNode);
        try {
            if (this.m_selectPattern != null) {
                var = this.m_selectPattern.execute(xctxt, sourceNode, this);
                var.allowDetachToRelease(false);
            } else if (getFirstChildElem() == null) {
                var = XString.EMPTYSTRING;
            } else {
                if (this.m_parentNode instanceof Stylesheet) {
                    df = transformer.transformToGlobalRTF(this);
                } else {
                    df = transformer.transformToRTF(this);
                }
                var = new XRTreeFrag(df, xctxt, this);
            }
            return var;
        } finally {
            xctxt.popCurrentNode();
        }
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void compose(StylesheetRoot sroot) throws TransformerException {
        XPath newSelect;
        if (this.m_selectPattern == null && sroot.getOptimizer() && (newSelect = rewriteChildToExpression(this)) != null) {
            this.m_selectPattern = newSelect;
        }
        StylesheetRoot.ComposeState cstate = sroot.getComposeState();
        Vector vnames = cstate.getVariableNames();
        if (this.m_selectPattern != null) {
            this.m_selectPattern.fixupVariables(vnames, cstate.getGlobalsSize());
        }
        if (!(this.m_parentNode instanceof Stylesheet) && this.m_qname != null) {
            this.m_index = cstate.addVariableName(this.m_qname) - cstate.getGlobalsSize();
        } else if (this.m_parentNode instanceof Stylesheet) {
            cstate.resetStackFrameSize();
        }
        super.compose(sroot);
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void endCompose(StylesheetRoot sroot) throws TransformerException {
        super.endCompose(sroot);
        if (this.m_parentNode instanceof Stylesheet) {
            StylesheetRoot.ComposeState cstate = sroot.getComposeState();
            this.m_frameSize = cstate.getFrameSize();
            cstate.resetStackFrameSize();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static XPath rewriteChildToExpression(ElemTemplateElement varElem) throws TransformerException {
        ElemTemplateElement t = varElem.getFirstChildElem();
        if (t != null && t.getNextSiblingElem() == null) {
            int etype = t.getXSLToken();
            if (30 == etype) {
                ElemValueOf valueof = (ElemValueOf) t;
                if (!valueof.getDisableOutputEscaping() && valueof.getDOMBackPointer() == null) {
                    varElem.m_firstChild = null;
                    return new XPath(new XRTreeFragSelectWrapper(valueof.getSelect().getExpression()));
                }
            } else if (78 == etype) {
                ElemTextLiteral lit = (ElemTextLiteral) t;
                if (!lit.getDisableOutputEscaping() && lit.getDOMBackPointer() == null) {
                    String str = lit.getNodeValue();
                    XString xstr = new XString(str);
                    varElem.m_firstChild = null;
                    return new XPath(new XRTreeFragSelectWrapper(xstr));
                }
            }
        }
        return null;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void recompose(StylesheetRoot root) {
        root.recomposeVariables(this);
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void setParentElem(ElemTemplateElement p) {
        super.setParentElem(p);
        p.m_hasVariableDecl = true;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    protected boolean accept(XSLTVisitor visitor) {
        return visitor.visitVariableOrParamDecl(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void callChildVisitors(XSLTVisitor visitor, boolean callAttrs) {
        if (this.m_selectPattern != null) {
            this.m_selectPattern.getExpression().callVisitors(this.m_selectPattern, visitor);
        }
        super.callChildVisitors(visitor, callAttrs);
    }

    public boolean isPsuedoVar() {
        String ns = this.m_qname.getNamespaceURI();
        if (ns != null && ns.equals("http://xml.apache.org/xalan/psuedovar") && this.m_qname.getLocalName().startsWith("#")) {
            return true;
        }
        return false;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public ElemTemplateElement appendChild(ElemTemplateElement elem) {
        if (this.m_selectPattern != null) {
            error(XSLTErrorResources.ER_CANT_HAVE_CONTENT_AND_SELECT, new Object[]{"xsl:" + getNodeName()});
            return null;
        }
        return super.appendChild(elem);
    }
}

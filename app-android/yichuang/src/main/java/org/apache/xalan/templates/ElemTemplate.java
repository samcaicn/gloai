package org.apache.xalan.templates;

import java.util.Vector;
import javax.xml.transform.SourceLocator;
import javax.xml.transform.TransformerException;
import org.apache.xalan.templates.StylesheetRoot;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xml.utils.QName;
import org.apache.xpath.XPath;
import org.apache.xpath.XPathContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemTemplate extends ElemTemplateElement {
    static final long serialVersionUID = -5283056789965384058L;
    private int[] m_argsQNameIDs;
    public int m_frameSize;
    int m_inArgsSize;
    private QName m_mode;
    private String m_publicId;
    private Stylesheet m_stylesheet;
    private String m_systemId;
    private XPath m_matchPattern = null;
    private QName m_name = null;
    private double m_priority = Double.NEGATIVE_INFINITY;

    @Override // org.apache.xalan.templates.ElemTemplateElement, javax.xml.transform.SourceLocator
    public String getPublicId() {
        return this.m_publicId;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, javax.xml.transform.SourceLocator
    public String getSystemId() {
        return this.m_systemId;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void setLocaterInfo(SourceLocator locator) {
        this.m_publicId = locator.getPublicId();
        this.m_systemId = locator.getSystemId();
        super.setLocaterInfo(locator);
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public StylesheetComposed getStylesheetComposed() {
        return this.m_stylesheet.getStylesheetComposed();
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public Stylesheet getStylesheet() {
        return this.m_stylesheet;
    }

    public void setStylesheet(Stylesheet sheet) {
        this.m_stylesheet = sheet;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public StylesheetRoot getStylesheetRoot() {
        return this.m_stylesheet.getStylesheetRoot();
    }

    public void setMatch(XPath v) {
        this.m_matchPattern = v;
    }

    public XPath getMatch() {
        return this.m_matchPattern;
    }

    public void setName(QName v) {
        this.m_name = v;
    }

    public QName getName() {
        return this.m_name;
    }

    public void setMode(QName v) {
        this.m_mode = v;
    }

    public QName getMode() {
        return this.m_mode;
    }

    public void setPriority(double v) {
        this.m_priority = v;
    }

    public double getPriority() {
        return this.m_priority;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 19;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getNodeName() {
        return Constants.ELEMNAME_TEMPLATE_STRING;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void compose(StylesheetRoot sroot) throws TransformerException {
        super.compose(sroot);
        StylesheetRoot.ComposeState cstate = sroot.getComposeState();
        Vector vnames = cstate.getVariableNames();
        if (this.m_matchPattern != null) {
            this.m_matchPattern.fixupVariables(vnames, sroot.getComposeState().getGlobalsSize());
        }
        cstate.resetStackFrameSize();
        this.m_inArgsSize = 0;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void endCompose(StylesheetRoot sroot) throws TransformerException {
        StylesheetRoot.ComposeState cstate = sroot.getComposeState();
        super.endCompose(sroot);
        this.m_frameSize = cstate.getFrameSize();
        cstate.resetStackFrameSize();
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void execute(TransformerImpl transformer) throws TransformerException {
        XPathContext xctxt = transformer.getXPathContext();
        xctxt.pushRTFContext();
        transformer.executeChildTemplates((ElemTemplateElement) this, true);
        xctxt.popRTFContext();
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void recompose(StylesheetRoot root) {
        root.recomposeTemplates(this);
    }
}

package org.apache.xalan.templates;

import java.io.Serializable;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Vector;
import javax.xml.transform.ErrorListener;
import javax.xml.transform.Templates;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import org.apache.xalan.extensions.ExtensionNamespacesManager;
import org.apache.xalan.processor.XSLTSchema;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.ref.ExpandedNameTable;
import org.apache.xml.utils.IntStack;
import org.apache.xml.utils.QName;
import org.apache.xpath.XPath;
import org.apache.xpath.XPathContext;
import org.apache.xpath.compiler.PsuedoNames;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class StylesheetRoot extends StylesheetComposed implements Serializable, Templates {
    static final long serialVersionUID = 3875353123529147855L;
    private HashMap m_attrSets;
    private HashMap m_availElems;
    private transient ComposeState m_composeState;
    private Hashtable m_decimalFormatSymbols;
    private ElemTemplate m_defaultRootRule;
    private ElemTemplate m_defaultRule;
    private ElemTemplate m_defaultTextRule;
    private transient ExtensionNamespacesManager m_extNsMgr;
    private String m_extensionHandlerClass;
    private StylesheetComposed[] m_globalImportList;
    private boolean m_incremental;
    private boolean m_isSecureProcessing;
    private Vector m_keyDecls;
    private Hashtable m_namespaceAliasComposed;
    private boolean m_optimizer;
    private boolean m_outputMethodSet;
    private OutputProperties m_outputProperties;
    XPath m_selectDefault;
    private boolean m_source_location;
    private ElemTemplate m_startRule;
    private TemplateList m_templateList;
    private Vector m_variables;
    private TemplateList m_whiteSpaceInfoList;

    public StylesheetRoot(ErrorListener errorListener) throws TransformerConfigurationException {
        super(null);
        this.m_optimizer = true;
        this.m_incremental = false;
        this.m_source_location = false;
        this.m_isSecureProcessing = false;
        this.m_extNsMgr = null;
        this.m_outputMethodSet = false;
        this.m_extensionHandlerClass = "org.apache.xalan.extensions.ExtensionHandlerExsltFunction";
        setStylesheetRoot(this);
        try {
            this.m_selectDefault = new XPath("node()", this, this, 0, errorListener);
            initDefaultRule(errorListener);
        } catch (TransformerException se) {
            throw new TransformerConfigurationException(XSLMessages.createMessage(XSLTErrorResources.ER_CANNOT_INIT_DEFAULT_TEMPLATES, null), se);
        }
    }

    public StylesheetRoot(XSLTSchema schema, ErrorListener listener) throws TransformerConfigurationException {
        this(listener);
        this.m_availElems = schema.getElemsAvailable();
    }

    @Override // org.apache.xalan.templates.Stylesheet
    public boolean isRoot() {
        return true;
    }

    public void setSecureProcessing(boolean flag) {
        this.m_isSecureProcessing = flag;
    }

    public boolean isSecureProcessing() {
        return this.m_isSecureProcessing;
    }

    public HashMap getAvailableElements() {
        return this.m_availElems;
    }

    public ExtensionNamespacesManager getExtensionNamespacesManager() {
        if (this.m_extNsMgr == null) {
            this.m_extNsMgr = new ExtensionNamespacesManager();
        }
        return this.m_extNsMgr;
    }

    public Vector getExtensions() {
        if (this.m_extNsMgr != null) {
            return this.m_extNsMgr.getExtensions();
        }
        return null;
    }

    @Override // javax.xml.transform.Templates
    public Transformer newTransformer() {
        return new TransformerImpl(this);
    }

    public Properties getDefaultOutputProps() {
        return this.m_outputProperties.getProperties();
    }

    @Override // javax.xml.transform.Templates
    public Properties getOutputProperties() {
        return (Properties) getDefaultOutputProps().clone();
    }

    public void recompose() throws TransformerException {
        Vector recomposableElements = new Vector();
        if (this.m_globalImportList == null) {
            Vector importList = new Vector();
            addImports(this, true, importList);
            this.m_globalImportList = new StylesheetComposed[importList.size()];
            int i = 0;
            int j = importList.size() - 1;
            while (i < importList.size()) {
                this.m_globalImportList[j] = (StylesheetComposed) importList.elementAt(i);
                this.m_globalImportList[j].recomposeIncludes(this.m_globalImportList[j]);
                this.m_globalImportList[j].recomposeImports();
                i++;
                j--;
            }
        }
        int n = getGlobalImportCount();
        for (int i2 = 0; i2 < n; i2++) {
            getGlobalImport(i2).recompose(recomposableElements);
        }
        int i3 = recomposableElements.size();
        QuickSort2(recomposableElements, 0, i3 - 1);
        this.m_outputProperties = new OutputProperties("");
        this.m_attrSets = new HashMap();
        this.m_decimalFormatSymbols = new Hashtable();
        this.m_keyDecls = new Vector();
        this.m_namespaceAliasComposed = new Hashtable();
        this.m_templateList = new TemplateList();
        this.m_variables = new Vector();
        for (int i4 = recomposableElements.size() - 1; i4 >= 0; i4--) {
            ((ElemTemplateElement) recomposableElements.elementAt(i4)).recompose(this);
        }
        initComposeState();
        this.m_templateList.compose(this);
        this.m_outputProperties.compose(this);
        this.m_outputProperties.endCompose(this);
        int n2 = getGlobalImportCount();
        for (int i5 = 0; i5 < n2; i5++) {
            StylesheetComposed imported = getGlobalImport(i5);
            int includedCount = imported.getIncludeCountComposed();
            for (int j2 = -1; j2 < includedCount; j2++) {
                Stylesheet included = imported.getIncludeComposed(j2);
                composeTemplates(included);
            }
        }
        if (this.m_extNsMgr != null) {
            this.m_extNsMgr.registerUnregisteredNamespaces();
        }
        clearComposeState();
    }

    void composeTemplates(ElemTemplateElement templ) throws TransformerException {
        templ.compose(this);
        for (ElemTemplateElement child = templ.getFirstChildElem(); child != null; child = child.getNextSiblingElem()) {
            composeTemplates(child);
        }
        templ.endCompose(this);
    }

    protected void addImports(Stylesheet stylesheet, boolean addToList, Vector importList) {
        int n = stylesheet.getImportCount();
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                Stylesheet imported = stylesheet.getImport(i);
                addImports(imported, true, importList);
            }
        }
        int n2 = stylesheet.getIncludeCount();
        if (n2 > 0) {
            for (int i2 = 0; i2 < n2; i2++) {
                Stylesheet included = stylesheet.getInclude(i2);
                addImports(included, false, importList);
            }
        }
        if (addToList) {
            importList.addElement(stylesheet);
        }
    }

    public StylesheetComposed getGlobalImport(int i) {
        return this.m_globalImportList[i];
    }

    public int getGlobalImportCount() {
        if (this.m_globalImportList != null) {
            return this.m_globalImportList.length;
        }
        return 1;
    }

    public int getImportNumber(StylesheetComposed sheet) {
        if (this == sheet) {
            return 0;
        }
        int n = getGlobalImportCount();
        for (int i = 0; i < n; i++) {
            if (sheet == getGlobalImport(i)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recomposeOutput(OutputProperties oprops) throws TransformerException {
        this.m_outputProperties.copyFrom(oprops);
    }

    public OutputProperties getOutputComposed() {
        return this.m_outputProperties;
    }

    public boolean isOutputMethodSet() {
        return this.m_outputMethodSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recomposeAttributeSets(ElemAttributeSet attrSet) {
        ArrayList attrSetList = (ArrayList) this.m_attrSets.get(attrSet.getName());
        if (attrSetList == null) {
            attrSetList = new ArrayList();
            this.m_attrSets.put(attrSet.getName(), attrSetList);
        }
        attrSetList.add(attrSet);
    }

    public ArrayList getAttributeSetComposed(QName name) throws ArrayIndexOutOfBoundsException {
        return (ArrayList) this.m_attrSets.get(name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recomposeDecimalFormats(DecimalFormatProperties dfp) {
        String themsg;
        DecimalFormatSymbols oldDfs = (DecimalFormatSymbols) this.m_decimalFormatSymbols.get(dfp.getName());
        if (oldDfs == null) {
            this.m_decimalFormatSymbols.put(dfp.getName(), dfp.getDecimalFormatSymbols());
        } else if (!dfp.getDecimalFormatSymbols().equals(oldDfs)) {
            if (dfp.getName().equals(new QName(""))) {
                themsg = XSLMessages.createWarning(XSLTErrorResources.WG_ONE_DEFAULT_XSLDECIMALFORMAT_ALLOWED, new Object[0]);
            } else {
                themsg = XSLMessages.createWarning(XSLTErrorResources.WG_XSLDECIMALFORMAT_NAMES_MUST_BE_UNIQUE, new Object[]{dfp.getName()});
            }
            error(themsg);
        }
    }

    public DecimalFormatSymbols getDecimalFormatComposed(QName name) {
        return (DecimalFormatSymbols) this.m_decimalFormatSymbols.get(name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recomposeKeys(KeyDeclaration keyDecl) {
        this.m_keyDecls.addElement(keyDecl);
    }

    public Vector getKeysComposed() {
        return this.m_keyDecls;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recomposeNamespaceAliases(NamespaceAlias nsAlias) {
        this.m_namespaceAliasComposed.put(nsAlias.getStylesheetNamespace(), nsAlias);
    }

    public NamespaceAlias getNamespaceAliasComposed(String uri) {
        return (NamespaceAlias) (this.m_namespaceAliasComposed == null ? null : this.m_namespaceAliasComposed.get(uri));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recomposeTemplates(ElemTemplate template) {
        this.m_templateList.setTemplate(template);
    }

    public final TemplateList getTemplateListComposed() {
        return this.m_templateList;
    }

    public final void setTemplateListComposed(TemplateList templateList) {
        this.m_templateList = templateList;
    }

    public ElemTemplate getTemplateComposed(XPathContext xctxt, int targetNode, QName mode, boolean quietConflictWarnings, DTM dtm) throws TransformerException {
        return this.m_templateList.getTemplate(xctxt, targetNode, mode, quietConflictWarnings, dtm);
    }

    public ElemTemplate getTemplateComposed(XPathContext xctxt, int targetNode, QName mode, int maxImportLevel, int endImportLevel, boolean quietConflictWarnings, DTM dtm) throws TransformerException {
        return this.m_templateList.getTemplate(xctxt, targetNode, mode, maxImportLevel, endImportLevel, quietConflictWarnings, dtm);
    }

    public ElemTemplate getTemplateComposed(QName qname) {
        return this.m_templateList.getTemplate(qname);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recomposeVariables(ElemVariable elemVar) {
        if (getVariableOrParamComposed(elemVar.getName()) == null) {
            elemVar.setIsTopLevel(true);
            elemVar.setIndex(this.m_variables.size());
            this.m_variables.addElement(elemVar);
        }
    }

    public ElemVariable getVariableOrParamComposed(QName qname) {
        if (this.m_variables != null) {
            int n = this.m_variables.size();
            for (int i = 0; i < n; i++) {
                ElemVariable var = (ElemVariable) this.m_variables.elementAt(i);
                if (var.getName().equals(qname)) {
                    return var;
                }
            }
            return null;
        }
        return null;
    }

    public Vector getVariablesAndParamsComposed() {
        return this.m_variables;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recomposeWhiteSpaceInfo(WhiteSpaceInfo wsi) {
        if (this.m_whiteSpaceInfoList == null) {
            this.m_whiteSpaceInfoList = new TemplateList();
        }
        this.m_whiteSpaceInfoList.setTemplate(wsi);
    }

    public boolean shouldCheckWhitespace() {
        return this.m_whiteSpaceInfoList != null;
    }

    public WhiteSpaceInfo getWhiteSpaceInfo(XPathContext support, int targetElement, DTM dtm) throws TransformerException {
        if (this.m_whiteSpaceInfoList != null) {
            return (WhiteSpaceInfo) this.m_whiteSpaceInfoList.getTemplate(support, targetElement, null, false, dtm);
        }
        return null;
    }

    public boolean shouldStripWhiteSpace(XPathContext support, int targetElement) throws TransformerException {
        if (this.m_whiteSpaceInfoList != null) {
            while (-1 != targetElement) {
                DTM dtm = support.getDTM(targetElement);
                WhiteSpaceInfo info = (WhiteSpaceInfo) this.m_whiteSpaceInfoList.getTemplate(support, targetElement, null, false, dtm);
                if (info != null) {
                    return info.getShouldStripSpace();
                }
                int parent = dtm.getParent(targetElement);
                if (-1 != parent && 1 == dtm.getNodeType(parent)) {
                    targetElement = parent;
                } else {
                    targetElement = -1;
                }
            }
            return false;
        }
        return false;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, org.apache.xpath.WhitespaceStrippingElementMatcher
    public boolean canStripWhiteSpace() {
        return this.m_whiteSpaceInfoList != null;
    }

    public final ElemTemplate getDefaultTextRule() {
        return this.m_defaultTextRule;
    }

    public final ElemTemplate getDefaultRule() {
        return this.m_defaultRule;
    }

    public final ElemTemplate getDefaultRootRule() {
        return this.m_defaultRootRule;
    }

    public final ElemTemplate getStartRule() {
        return this.m_startRule;
    }

    private void initDefaultRule(ErrorListener errorListener) throws TransformerException {
        this.m_defaultRule = new ElemTemplate();
        this.m_defaultRule.setStylesheet(this);
        XPath defMatch = new XPath("*", this, this, 1, errorListener);
        this.m_defaultRule.setMatch(defMatch);
        ElemApplyTemplates childrenElement = new ElemApplyTemplates();
        childrenElement.setIsDefaultTemplate(true);
        childrenElement.setSelect(this.m_selectDefault);
        this.m_defaultRule.appendChild((ElemTemplateElement) childrenElement);
        this.m_startRule = this.m_defaultRule;
        this.m_defaultTextRule = new ElemTemplate();
        this.m_defaultTextRule.setStylesheet(this);
        XPath defMatch2 = new XPath("text() | @*", this, this, 1, errorListener);
        this.m_defaultTextRule.setMatch(defMatch2);
        ElemValueOf elemValueOf = new ElemValueOf();
        this.m_defaultTextRule.appendChild((ElemTemplateElement) elemValueOf);
        XPath selectPattern = new XPath(Constants.ATTRVAL_THIS, this, this, 0, errorListener);
        elemValueOf.setSelect(selectPattern);
        this.m_defaultRootRule = new ElemTemplate();
        this.m_defaultRootRule.setStylesheet(this);
        XPath defMatch3 = new XPath(PsuedoNames.PSEUDONAME_ROOT, this, this, 1, errorListener);
        this.m_defaultRootRule.setMatch(defMatch3);
        ElemApplyTemplates childrenElement2 = new ElemApplyTemplates();
        childrenElement2.setIsDefaultTemplate(true);
        this.m_defaultRootRule.appendChild((ElemTemplateElement) childrenElement2);
        childrenElement2.setSelect(this.m_selectDefault);
    }

    private void QuickSort2(Vector v, int lo0, int hi0) {
        int lo = lo0;
        int hi = hi0;
        if (hi0 > lo0) {
            ElemTemplateElement midNode = (ElemTemplateElement) v.elementAt((lo0 + hi0) / 2);
            while (lo <= hi) {
                while (lo < hi0 && ((ElemTemplateElement) v.elementAt(lo)).compareTo(midNode) < 0) {
                    lo++;
                }
                while (hi > lo0 && ((ElemTemplateElement) v.elementAt(hi)).compareTo(midNode) > 0) {
                    hi--;
                }
                if (lo <= hi) {
                    ElemTemplateElement node = (ElemTemplateElement) v.elementAt(lo);
                    v.setElementAt(v.elementAt(hi), lo);
                    v.setElementAt(node, hi);
                    lo++;
                    hi--;
                }
            }
            if (lo0 < hi) {
                QuickSort2(v, lo0, hi);
            }
            if (lo < hi0) {
                QuickSort2(v, lo, hi0);
            }
        }
    }

    void initComposeState() {
        this.m_composeState = new ComposeState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComposeState getComposeState() {
        return this.m_composeState;
    }

    private void clearComposeState() {
        this.m_composeState = null;
    }

    public String setExtensionHandlerClass(String handlerClassName) {
        String oldvalue = this.m_extensionHandlerClass;
        this.m_extensionHandlerClass = handlerClassName;
        return oldvalue;
    }

    public String getExtensionHandlerClass() {
        return this.m_extensionHandlerClass;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class ComposeState {
        private int m_maxStackFrameSize;
        private ExpandedNameTable m_ent = new ExpandedNameTable();
        private Vector m_variableNames = new Vector();
        IntStack m_marks = new IntStack();

        ComposeState() {
            int size = StylesheetRoot.this.m_variables.size();
            for (int i = 0; i < size; i++) {
                ElemVariable ev = (ElemVariable) StylesheetRoot.this.m_variables.elementAt(i);
                this.m_variableNames.addElement(ev.getName());
            }
        }

        public int getQNameID(QName qname) {
            return this.m_ent.getExpandedTypeID(qname.getNamespace(), qname.getLocalName(), 1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int addVariableName(QName qname) {
            int pos = this.m_variableNames.size();
            this.m_variableNames.addElement(qname);
            int frameSize = this.m_variableNames.size() - getGlobalsSize();
            if (frameSize > this.m_maxStackFrameSize) {
                this.m_maxStackFrameSize++;
            }
            return pos;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void resetStackFrameSize() {
            this.m_maxStackFrameSize = 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int getFrameSize() {
            return this.m_maxStackFrameSize;
        }

        int getCurrentStackFrameSize() {
            return this.m_variableNames.size();
        }

        void setCurrentStackFrameSize(int sz) {
            this.m_variableNames.setSize(sz);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int getGlobalsSize() {
            return StylesheetRoot.this.m_variables.size();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void pushStackMark() {
            this.m_marks.push(getCurrentStackFrameSize());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void popStackMark() {
            int mark = this.m_marks.pop();
            setCurrentStackFrameSize(mark);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Vector getVariableNames() {
            return this.m_variableNames;
        }
    }

    public boolean getOptimizer() {
        return this.m_optimizer;
    }

    public void setOptimizer(boolean b) {
        this.m_optimizer = b;
    }

    public boolean getIncremental() {
        return this.m_incremental;
    }

    public boolean getSource_location() {
        return this.m_source_location;
    }

    public void setIncremental(boolean b) {
        this.m_incremental = b;
    }

    public void setSource_location(boolean b) {
        this.m_source_location = b;
    }
}

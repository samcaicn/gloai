package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import org.apache.xalan.extensions.ExtensionNamespaceSupport;
import org.apache.xalan.extensions.ExtensionNamespacesManager;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xml.utils.StringVector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemExtensionDecl extends ElemTemplateElement {
    static final long serialVersionUID = -4692738885172766789L;
    private String m_prefix = null;
    private StringVector m_functions = new StringVector();
    private StringVector m_elements = null;

    @Override // org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public void setPrefix(String v) {
        this.m_prefix = v;
    }

    @Override // org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getPrefix() {
        return this.m_prefix;
    }

    public void setFunctions(StringVector v) {
        this.m_functions = v;
    }

    public StringVector getFunctions() {
        return this.m_functions;
    }

    public String getFunction(int i) throws ArrayIndexOutOfBoundsException {
        if (this.m_functions == null) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.m_functions.elementAt(i);
    }

    public int getFunctionCount() {
        if (this.m_functions != null) {
            return this.m_functions.size();
        }
        return 0;
    }

    public void setElements(StringVector v) {
        this.m_elements = v;
    }

    public StringVector getElements() {
        return this.m_elements;
    }

    public String getElement(int i) throws ArrayIndexOutOfBoundsException {
        if (this.m_elements == null) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.m_elements.elementAt(i);
    }

    public int getElementCount() {
        if (this.m_elements != null) {
            return this.m_elements.size();
        }
        return 0;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 85;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void compose(StylesheetRoot sroot) throws TransformerException {
        String lang;
        super.compose(sroot);
        String prefix = getPrefix();
        String declNamespace = getNamespaceForPrefix(prefix);
        String lang2 = null;
        if (declNamespace == null) {
            throw new TransformerException(XSLMessages.createMessage(XSLTErrorResources.ER_NO_NAMESPACE_DECL, new Object[]{prefix}));
        }
        String scriptSrc = null;
        String scriptSrc2 = null;
        for (ElemTemplateElement child = getFirstChildElem(); child != null; child = child.getNextSiblingElem()) {
            if (86 == child.getXSLToken()) {
                ElemExtensionScript sdecl = (ElemExtensionScript) child;
                lang2 = sdecl.getLang();
                String srcURL = sdecl.getSrc();
                ElemTemplateElement childOfSDecl = sdecl.getFirstChildElem();
                if (childOfSDecl == null || 78 != childOfSDecl.getXSLToken()) {
                    scriptSrc = srcURL;
                } else {
                    ElemTextLiteral tl = (ElemTextLiteral) childOfSDecl;
                    char[] chars = tl.getChars();
                    String scriptSrc3 = new String(chars);
                    if (scriptSrc3.trim().length() != 0) {
                        scriptSrc2 = scriptSrc3;
                        scriptSrc = srcURL;
                    } else {
                        scriptSrc2 = null;
                        scriptSrc = srcURL;
                    }
                }
            }
        }
        if (lang2 != null) {
            lang = lang2;
        } else {
            lang = "javaclass";
        }
        if (lang.equals("javaclass") && scriptSrc2 != null) {
            throw new TransformerException(XSLMessages.createMessage(XSLTErrorResources.ER_ELEM_CONTENT_NOT_ALLOWED, new Object[]{scriptSrc2}));
        }
        ExtensionNamespaceSupport extNsSpt = null;
        ExtensionNamespacesManager extNsMgr = sroot.getExtensionNamespacesManager();
        if (extNsMgr.namespaceIndex(declNamespace, extNsMgr.getExtensions()) == -1) {
            if (lang.equals("javaclass")) {
                if (scriptSrc == null) {
                    extNsSpt = extNsMgr.defineJavaNamespace(declNamespace);
                } else if (extNsMgr.namespaceIndex(scriptSrc, extNsMgr.getExtensions()) == -1) {
                    extNsSpt = extNsMgr.defineJavaNamespace(declNamespace, scriptSrc);
                }
            } else {
                Object[] args = {declNamespace, this.m_elements, this.m_functions, lang, scriptSrc, scriptSrc2, getSystemId()};
                extNsSpt = new ExtensionNamespaceSupport(declNamespace, "org.apache.xalan.extensions.ExtensionHandlerGeneral", args);
            }
        }
        if (extNsSpt != null) {
            extNsMgr.registerExtension(extNsSpt);
        }
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void runtimeInit(TransformerImpl transformer) throws TransformerException {
    }
}

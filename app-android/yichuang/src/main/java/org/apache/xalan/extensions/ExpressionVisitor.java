package org.apache.xalan.extensions;

import org.apache.xalan.templates.StylesheetRoot;
import org.apache.xpath.ExpressionOwner;
import org.apache.xpath.XPathVisitor;
import org.apache.xpath.functions.FuncExtFunction;
import org.apache.xpath.functions.FuncExtFunctionAvailable;
import org.apache.xpath.functions.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ExpressionVisitor extends XPathVisitor {
    private StylesheetRoot m_sroot;

    public ExpressionVisitor(StylesheetRoot sroot) {
        this.m_sroot = sroot;
    }

    @Override // org.apache.xpath.XPathVisitor
    public boolean visitFunction(ExpressionOwner owner, Function func) {
        if (func instanceof FuncExtFunction) {
            String namespace = ((FuncExtFunction) func).getNamespace();
            this.m_sroot.getExtensionNamespacesManager().registerExtension(namespace);
            return true;
        }
        if (func instanceof FuncExtFunctionAvailable) {
            String arg = ((FuncExtFunctionAvailable) func).getArg0().toString();
            if (arg.indexOf(":") > 0) {
                String prefix = arg.substring(0, arg.indexOf(":"));
                String namespace2 = this.m_sroot.getNamespaceForPrefix(prefix);
                this.m_sroot.getExtensionNamespacesManager().registerExtension(namespace2);
                return true;
            }
            return true;
        }
        return true;
    }
}

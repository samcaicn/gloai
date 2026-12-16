package org.apache.xpath.functions;

import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xpath.XPathContext;
import org.apache.xpath.axes.SubContextList;
import org.apache.xpath.compiler.Compiler;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FuncLast extends Function {
    static final long serialVersionUID = 9205812403085432943L;
    private boolean m_isTopLevel;

    @Override // org.apache.xpath.functions.Function
    public void postCompileStep(Compiler compiler) {
        this.m_isTopLevel = compiler.getLocationPathDepth() == -1;
    }

    public int getCountOfContextNodeList(XPathContext xctxt) throws TransformerException {
        SubContextList iter = this.m_isTopLevel ? null : xctxt.getSubContextList();
        if (iter != null) {
            return iter.getLastPos(xctxt);
        }
        DTMIterator cnl = xctxt.getContextNodeList();
        if (cnl != null) {
            int count = cnl.getLength();
            return count;
        }
        return 0;
    }

    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        XNumber xnum = new XNumber(getCountOfContextNodeList(xctxt));
        return xnum;
    }

    @Override // org.apache.xpath.Expression
    public void fixupVariables(Vector vars, int globalsSize) {
    }
}

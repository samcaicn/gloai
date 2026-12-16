package org.apache.xpath.objects;

import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLMessages;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xml.utils.XMLString;
import org.apache.xpath.Expression;
import org.apache.xpath.XPathContext;
import org.apache.xpath.res.XPATHErrorResources;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class XRTreeFragSelectWrapper extends XRTreeFrag implements Cloneable {
    static final long serialVersionUID = -6526177905590461251L;

    public XRTreeFragSelectWrapper(Expression expr) {
        super(expr);
    }

    @Override // org.apache.xpath.objects.XObject, org.apache.xpath.Expression
    public void fixupVariables(Vector vars, int globalsSize) {
        ((Expression) this.m_obj).fixupVariables(vars, globalsSize);
    }

    @Override // org.apache.xpath.objects.XObject, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        XObject m_selected = ((Expression) this.m_obj).execute(xctxt);
        m_selected.allowDetachToRelease(this.m_allowRelease);
        if (m_selected.getType() == 3) {
            return m_selected;
        }
        return new XString(m_selected.str());
    }

    @Override // org.apache.xpath.objects.XRTreeFrag, org.apache.xpath.objects.XObject, org.apache.xml.dtm.DTMIterator
    public void detach() {
        throw new RuntimeException(XSLMessages.createXPATHMessage(XPATHErrorResources.ER_DETACH_NOT_SUPPORTED_XRTREEFRAGSELECTWRAPPER, null));
    }

    @Override // org.apache.xpath.objects.XRTreeFrag, org.apache.xpath.objects.XObject
    public double num() throws TransformerException {
        throw new RuntimeException(XSLMessages.createXPATHMessage(XPATHErrorResources.ER_NUM_NOT_SUPPORTED_XRTREEFRAGSELECTWRAPPER, null));
    }

    @Override // org.apache.xpath.objects.XRTreeFrag, org.apache.xpath.objects.XObject
    public XMLString xstr() {
        throw new RuntimeException(XSLMessages.createXPATHMessage(XPATHErrorResources.ER_XSTR_NOT_SUPPORTED_XRTREEFRAGSELECTWRAPPER, null));
    }

    @Override // org.apache.xpath.objects.XRTreeFrag, org.apache.xpath.objects.XObject
    public String str() {
        throw new RuntimeException(XSLMessages.createXPATHMessage(XPATHErrorResources.ER_STR_NOT_SUPPORTED_XRTREEFRAGSELECTWRAPPER, null));
    }

    @Override // org.apache.xpath.objects.XRTreeFrag, org.apache.xpath.objects.XObject
    public int getType() {
        return 3;
    }

    @Override // org.apache.xpath.objects.XRTreeFrag, org.apache.xpath.objects.XObject
    public int rtf() {
        throw new RuntimeException(XSLMessages.createXPATHMessage(XPATHErrorResources.ER_RTF_NOT_SUPPORTED_XRTREEFRAGSELECTWRAPPER, null));
    }

    @Override // org.apache.xpath.objects.XRTreeFrag
    public DTMIterator asNodeIterator() {
        throw new RuntimeException(XSLMessages.createXPATHMessage(XPATHErrorResources.ER_RTF_NOT_SUPPORTED_XRTREEFRAGSELECTWRAPPER, null));
    }
}

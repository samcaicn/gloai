package org.apache.xalan.transformer;

import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.templates.KeyDeclaration;
import org.apache.xml.utils.QName;
import org.apache.xpath.XPath;
import org.apache.xpath.XPathContext;
import org.apache.xpath.axes.OneStepIteratorForward;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class KeyIterator extends OneStepIteratorForward {
    static final long serialVersionUID = -1349109910100249661L;
    private Vector m_keyDeclarations;
    private QName m_name;

    public QName getName() {
        return this.m_name;
    }

    public Vector getKeyDeclarations() {
        return this.m_keyDeclarations;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public KeyIterator(QName name, Vector keyDeclarations) {
        super(16);
        this.m_keyDeclarations = keyDeclarations;
        this.m_name = name;
    }

    @Override // org.apache.xpath.axes.PredicatedNodeTest
    public short acceptNode(int testNode) {
        boolean foundKey = false;
        KeyIterator ki = (KeyIterator) this.m_lpi;
        XPathContext xctxt = ki.getXPathContext();
        Vector keys = ki.getKeyDeclarations();
        QName name = ki.getName();
        try {
            int nDeclarations = keys.size();
            for (int i = 0; i < nDeclarations; i++) {
                KeyDeclaration kd = (KeyDeclaration) keys.elementAt(i);
                if (kd.getName().equals(name)) {
                    foundKey = true;
                    XPath matchExpr = kd.getMatch();
                    double score = matchExpr.getMatchScore(xctxt, testNode);
                    kd.getMatch();
                    if (score != Double.NEGATIVE_INFINITY) {
                        return (short) 1;
                    }
                }
            }
        } catch (TransformerException e) {
        }
        if (!foundKey) {
            throw new RuntimeException(XSLMessages.createMessage(XSLTErrorResources.ER_NO_XSLKEY_DECLARATION, new Object[]{name.getLocalName()}));
        }
        return (short) 2;
    }
}

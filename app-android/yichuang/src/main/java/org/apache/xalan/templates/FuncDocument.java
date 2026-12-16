package org.apache.xalan.templates;

import javax.xml.transform.ErrorListener;
import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xml.utils.XMLString;
import org.apache.xpath.Expression;
import org.apache.xpath.NodeSetDTM;
import org.apache.xpath.XPathContext;
import org.apache.xpath.functions.Function2Args;
import org.apache.xpath.functions.WrongNumberArgsException;
import org.apache.xpath.objects.XNodeSet;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FuncDocument extends Function2Args {
    static final long serialVersionUID = 2483304325971281424L;

    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        FuncDocument funcDocument = this;
        int context = xctxt.getCurrentNode();
        DTM dtm = xctxt.getDTM(context);
        int docContext = dtm.getDocumentRoot(context);
        XObject arg = getArg0().execute(xctxt);
        String base = "";
        Expression arg1Expr = getArg1();
        Object[] objArr = null;
        int i = -1;
        if (arg1Expr != null) {
            XObject arg2 = arg1Expr.execute(xctxt);
            if (4 == arg2.getType()) {
                int baseNode = arg2.iter().nextNode();
                if (baseNode == -1) {
                    funcDocument.warn(xctxt, XSLTErrorResources.WG_EMPTY_SECOND_ARG, null);
                    return new XNodeSet(xctxt.getDTMManager());
                }
                DTM baseDTM = xctxt.getDTM(baseNode);
                base = baseDTM.getDocumentBaseURI();
            } else {
                arg2.iter();
            }
        } else {
            funcDocument.assertion(xctxt.getNamespaceContext() != null, "Namespace context can not be null!");
            base = xctxt.getNamespaceContext().getBaseIdentifier();
        }
        XNodeSet nodes = new XNodeSet(xctxt.getDTMManager());
        NodeSetDTM mnl = nodes.mutableNodeset();
        DTMIterator iterator = 4 == arg.getType() ? arg.iter() : null;
        int pos = -1;
        while (true) {
            if (iterator != null) {
                int nextNode = iterator.nextNode();
                pos = nextNode;
                if (i == nextNode) {
                    break;
                }
            }
            XMLString ref = iterator != null ? xctxt.getDTM(pos).getStringValue(pos) : arg.xstr();
            if (arg1Expr == null && i != pos) {
                DTM baseDTM2 = xctxt.getDTM(pos);
                base = baseDTM2.getDocumentBaseURI();
            }
            if (ref != null) {
                if (i == docContext) {
                    funcDocument.error(xctxt, XSLTErrorResources.ER_NO_CONTEXT_OWNERDOC, objArr);
                }
                int indexOfColon = ref.indexOf(58);
                int indexOfSlash = ref.indexOf(47);
                if (indexOfColon != i && indexOfSlash != i && indexOfColon < indexOfSlash) {
                    base = null;
                }
                int newDoc = funcDocument.getDoc(xctxt, context, ref.toString(), base);
                if (-1 != newDoc && !mnl.contains(newDoc)) {
                    mnl.addElement(newDoc);
                }
                if (iterator == null || newDoc == -1) {
                    break;
                }
                objArr = null;
                i = -1;
                funcDocument = this;
            }
        }
        return nodes;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int getDoc(org.apache.xpath.XPathContext r20, int r21, java.lang.String r22, java.lang.String r23) throws javax.xml.transform.TransformerException {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xalan.templates.FuncDocument.getDoc(org.apache.xpath.XPathContext, int, java.lang.String, java.lang.String):int");
    }

    @Override // org.apache.xpath.Expression
    public void error(XPathContext xctxt, String msg, Object[] args) throws TransformerException {
        String formattedMsg = XSLMessages.createMessage(msg, args);
        ErrorListener errHandler = xctxt.getErrorListener();
        TransformerException spe = new TransformerException(formattedMsg, xctxt.getSAXLocator());
        if (errHandler != null) {
            errHandler.error(spe);
        } else {
            System.out.println(formattedMsg);
        }
    }

    @Override // org.apache.xpath.Expression
    public void warn(XPathContext xctxt, String msg, Object[] args) throws TransformerException {
        String formattedMsg = XSLMessages.createWarning(msg, args);
        ErrorListener errHandler = xctxt.getErrorListener();
        TransformerException spe = new TransformerException(formattedMsg, xctxt.getSAXLocator());
        if (errHandler != null) {
            errHandler.warning(spe);
        } else {
            System.out.println(formattedMsg);
        }
    }

    @Override // org.apache.xpath.functions.Function2Args, org.apache.xpath.functions.FunctionOneArg, org.apache.xpath.functions.Function
    public void checkNumberArgs(int argNum) throws WrongNumberArgsException {
        if (argNum < 1 || argNum > 2) {
            reportWrongNumberArgs();
        }
    }

    @Override // org.apache.xpath.functions.Function2Args, org.apache.xpath.functions.FunctionOneArg, org.apache.xpath.functions.Function
    protected void reportWrongNumberArgs() throws WrongNumberArgsException {
        throw new WrongNumberArgsException(XSLMessages.createMessage(XSLTErrorResources.ER_ONE_OR_TWO, null));
    }

    @Override // org.apache.xpath.Expression
    public boolean isNodesetExpr() {
        return true;
    }
}

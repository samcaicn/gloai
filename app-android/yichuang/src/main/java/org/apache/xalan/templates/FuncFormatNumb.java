package org.apache.xalan.templates;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javax.xml.transform.ErrorListener;
import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLMessages;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xml.utils.QName;
import org.apache.xml.utils.SAXSourceLocator;
import org.apache.xpath.Expression;
import org.apache.xpath.XPathContext;
import org.apache.xpath.functions.Function3Args;
import org.apache.xpath.functions.WrongNumberArgsException;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FuncFormatNumb extends Function3Args {
    static final long serialVersionUID = -8869935264870858636L;

    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        ElemTemplateElement templElem = (ElemTemplateElement) xctxt.getNamespaceContext();
        StylesheetRoot ss = templElem.getStylesheetRoot();
        DecimalFormat formatter = null;
        double num = getArg0().execute(xctxt).num();
        String patternStr = getArg1().execute(xctxt).str();
        if (patternStr.indexOf(164) > 0) {
            ss.error(XSLTErrorResources.ER_CURRENCY_SIGN_ILLEGAL);
        }
        try {
            Expression arg2Expr = getArg2();
            if (arg2Expr != null) {
                String dfName = arg2Expr.execute(xctxt).str();
                QName qname = new QName(dfName, xctxt.getNamespaceContext());
                DecimalFormatSymbols dfs = ss.getDecimalFormatComposed(qname);
                if (dfs == null) {
                    warn(xctxt, XSLTErrorResources.WG_NO_DECIMALFORMAT_DECLARATION, new Object[]{dfName});
                } else {
                    formatter = new DecimalFormat();
                    formatter.setDecimalFormatSymbols(dfs);
                    formatter.applyLocalizedPattern(patternStr);
                }
            }
            if (formatter == null) {
                DecimalFormatSymbols dfs2 = ss.getDecimalFormatComposed(new QName(""));
                if (dfs2 != null) {
                    formatter = new DecimalFormat();
                    formatter.setDecimalFormatSymbols(dfs2);
                    formatter.applyLocalizedPattern(patternStr);
                } else {
                    DecimalFormatSymbols dfs3 = new DecimalFormatSymbols(Locale.US);
                    dfs3.setInfinity(Constants.ATTRVAL_INFINITY);
                    dfs3.setNaN("NaN");
                    formatter = new DecimalFormat();
                    formatter.setDecimalFormatSymbols(dfs3);
                    if (patternStr != null) {
                        formatter.applyLocalizedPattern(patternStr);
                    }
                }
            }
            return new XString(formatter.format(num));
        } catch (Exception e) {
            templElem.error(XSLTErrorResources.ER_MALFORMED_FORMAT_STRING, new Object[]{patternStr});
            return XString.EMPTYSTRING;
        }
    }

    @Override // org.apache.xpath.Expression
    public void warn(XPathContext xctxt, String msg, Object[] args) throws TransformerException {
        String formattedMsg = XSLMessages.createWarning(msg, args);
        ErrorListener errHandler = xctxt.getErrorListener();
        errHandler.warning(new TransformerException(formattedMsg, (SAXSourceLocator) xctxt.getSAXLocator()));
    }

    @Override // org.apache.xpath.functions.Function3Args, org.apache.xpath.functions.Function2Args, org.apache.xpath.functions.FunctionOneArg, org.apache.xpath.functions.Function
    public void checkNumberArgs(int argNum) throws WrongNumberArgsException {
        if (argNum > 3 || argNum < 2) {
            reportWrongNumberArgs();
        }
    }

    @Override // org.apache.xpath.functions.Function3Args, org.apache.xpath.functions.Function2Args, org.apache.xpath.functions.FunctionOneArg, org.apache.xpath.functions.Function
    protected void reportWrongNumberArgs() throws WrongNumberArgsException {
        throw new WrongNumberArgsException(XSLMessages.createMessage("ER_TWO_OR_THREE", null));
    }
}

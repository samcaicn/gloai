package org.apache.xalan.templates;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLTErrorResources;
import org.apache.xalan.templates.StylesheetRoot;
import org.apache.xalan.transformer.CountersTable;
import org.apache.xalan.transformer.DecimalToRoman;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xml.dtm.DTM;
import org.apache.xml.utils.FastStringBuffer;
import org.apache.xml.utils.NodeVector;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xml.utils.StringBufferPool;
import org.apache.xml.utils.res.CharArrayWrapper;
import org.apache.xml.utils.res.IntArrayWrapper;
import org.apache.xml.utils.res.LongArrayWrapper;
import org.apache.xml.utils.res.StringArrayWrapper;
import org.apache.xml.utils.res.XResourceBundle;
import org.apache.xpath.NodeSetDTM;
import org.apache.xpath.XPath;
import org.apache.xpath.XPathContext;
import org.apache.xpath.compiler.PsuedoNames;
import org.apache.xpath.objects.XObject;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemNumber extends ElemTemplateElement {
    private static final DecimalToRoman[] m_romanConvertTable = {new DecimalToRoman(1000, "M", 900, "CM"), new DecimalToRoman(500, "D", 400, "CD"), new DecimalToRoman(100, "C", 90, "XC"), new DecimalToRoman(50, "L", 40, "XL"), new DecimalToRoman(10, "X", 9, "IX"), new DecimalToRoman(5, "V", 4, "IV"), new DecimalToRoman(1, "I", 1, "I")};
    static final long serialVersionUID = 8118472298274407610L;
    private CharArrayWrapper m_alphaCountTable = null;
    private XPath m_countMatchPattern = null;
    private XPath m_fromMatchPattern = null;
    private int m_level = 1;
    private XPath m_valueExpr = null;
    private AVT m_format_avt = null;
    private AVT m_lang_avt = null;
    private AVT m_lettervalue_avt = null;
    private AVT m_groupingSeparator_avt = null;
    private AVT m_groupingSize_avt = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class MyPrefixResolver implements PrefixResolver {
        DTM dtm;
        int handle;
        boolean handleNullPrefix;

        public MyPrefixResolver(Node xpathExpressionContext, DTM dtm, int handle, boolean handleNullPrefix) {
            this.dtm = dtm;
            this.handle = handle;
            this.handleNullPrefix = handleNullPrefix;
        }

        @Override // org.apache.xml.utils.PrefixResolver
        public String getNamespaceForPrefix(String prefix) {
            return this.dtm.getNamespaceURI(this.handle);
        }

        @Override // org.apache.xml.utils.PrefixResolver
        public String getNamespaceForPrefix(String prefix, Node context) {
            return getNamespaceForPrefix(prefix);
        }

        @Override // org.apache.xml.utils.PrefixResolver
        public String getBaseIdentifier() {
            return ElemNumber.this.getBaseIdentifier();
        }

        @Override // org.apache.xml.utils.PrefixResolver
        public boolean handlesNullPrefixes() {
            return this.handleNullPrefix;
        }
    }

    public void setCount(XPath v) {
        this.m_countMatchPattern = v;
    }

    public XPath getCount() {
        return this.m_countMatchPattern;
    }

    public void setFrom(XPath v) {
        this.m_fromMatchPattern = v;
    }

    public XPath getFrom() {
        return this.m_fromMatchPattern;
    }

    public void setLevel(int v) {
        this.m_level = v;
    }

    public int getLevel() {
        return this.m_level;
    }

    public void setValue(XPath v) {
        this.m_valueExpr = v;
    }

    public XPath getValue() {
        return this.m_valueExpr;
    }

    public void setFormat(AVT v) {
        this.m_format_avt = v;
    }

    public AVT getFormat() {
        return this.m_format_avt;
    }

    public void setLang(AVT v) {
        this.m_lang_avt = v;
    }

    public AVT getLang() {
        return this.m_lang_avt;
    }

    public void setLetterValue(AVT v) {
        this.m_lettervalue_avt = v;
    }

    public AVT getLetterValue() {
        return this.m_lettervalue_avt;
    }

    public void setGroupingSeparator(AVT v) {
        this.m_groupingSeparator_avt = v;
    }

    public AVT getGroupingSeparator() {
        return this.m_groupingSeparator_avt;
    }

    public void setGroupingSize(AVT v) {
        this.m_groupingSize_avt = v;
    }

    public AVT getGroupingSize() {
        return this.m_groupingSize_avt;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void compose(StylesheetRoot sroot) throws TransformerException {
        super.compose(sroot);
        StylesheetRoot.ComposeState cstate = sroot.getComposeState();
        Vector vnames = cstate.getVariableNames();
        if (this.m_countMatchPattern != null) {
            this.m_countMatchPattern.fixupVariables(vnames, cstate.getGlobalsSize());
        }
        if (this.m_format_avt != null) {
            this.m_format_avt.fixupVariables(vnames, cstate.getGlobalsSize());
        }
        if (this.m_fromMatchPattern != null) {
            this.m_fromMatchPattern.fixupVariables(vnames, cstate.getGlobalsSize());
        }
        if (this.m_groupingSeparator_avt != null) {
            this.m_groupingSeparator_avt.fixupVariables(vnames, cstate.getGlobalsSize());
        }
        if (this.m_groupingSize_avt != null) {
            this.m_groupingSize_avt.fixupVariables(vnames, cstate.getGlobalsSize());
        }
        if (this.m_lang_avt != null) {
            this.m_lang_avt.fixupVariables(vnames, cstate.getGlobalsSize());
        }
        if (this.m_lettervalue_avt != null) {
            this.m_lettervalue_avt.fixupVariables(vnames, cstate.getGlobalsSize());
        }
        if (this.m_valueExpr != null) {
            this.m_valueExpr.fixupVariables(vnames, cstate.getGlobalsSize());
        }
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 35;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getNodeName() {
        return "number";
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void execute(TransformerImpl transformer) throws TransformerException {
        int sourceNode = transformer.getXPathContext().getCurrentNode();
        String countString = getCountString(transformer, sourceNode);
        try {
            transformer.getResultTreeHandler().characters(countString.toCharArray(), 0, countString.length());
        } catch (SAXException se) {
            throw new TransformerException(se);
        }
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public ElemTemplateElement appendChild(ElemTemplateElement newChild) {
        error(XSLTErrorResources.ER_CANNOT_ADD, new Object[]{newChild.getNodeName(), getNodeName()});
        return null;
    }

    int findAncestor(XPathContext xctxt, XPath fromMatchPattern, XPath countMatchPattern, int context, ElemNumber namespaceContext) throws TransformerException {
        DTM dtm = xctxt.getDTM(context);
        while (-1 != context && ((fromMatchPattern == null || fromMatchPattern.getMatchScore(xctxt, context) == Double.NEGATIVE_INFINITY) && (countMatchPattern == null || countMatchPattern.getMatchScore(xctxt, context) == Double.NEGATIVE_INFINITY))) {
            context = dtm.getParent(context);
        }
        return context;
    }

    private int findPrecedingOrAncestorOrSelf(XPathContext xctxt, XPath fromMatchPattern, XPath countMatchPattern, int context, ElemNumber namespaceContext) throws TransformerException {
        DTM dtm = xctxt.getDTM(context);
        while (-1 != context) {
            if (fromMatchPattern != null && fromMatchPattern.getMatchScore(xctxt, context) != Double.NEGATIVE_INFINITY) {
                return -1;
            }
            if (countMatchPattern == null || countMatchPattern.getMatchScore(xctxt, context) == Double.NEGATIVE_INFINITY) {
                int prevSibling = dtm.getPreviousSibling(context);
                if (-1 == prevSibling) {
                    context = dtm.getParent(context);
                } else {
                    context = dtm.getLastChild(prevSibling);
                    if (context == -1) {
                        context = prevSibling;
                    }
                }
            } else {
                return context;
            }
        }
        return context;
    }

    XPath getCountMatchPattern(XPathContext support, int contextNode) throws TransformerException {
        MyPrefixResolver resolver;
        XPath countMatchPattern = this.m_countMatchPattern;
        DTM dtm = support.getDTM(contextNode);
        if (countMatchPattern == null) {
            switch (dtm.getNodeType(contextNode)) {
                case 1:
                    if (dtm.getNamespaceURI(contextNode) == null) {
                        resolver = new MyPrefixResolver(dtm.getNode(contextNode), dtm, contextNode, false);
                    } else {
                        resolver = new MyPrefixResolver(dtm.getNode(contextNode), dtm, contextNode, true);
                    }
                    return new XPath(dtm.getNodeName(contextNode), this, resolver, 1, support.getErrorListener());
                case 2:
                    return new XPath("@" + dtm.getNodeName(contextNode), this, this, 1, support.getErrorListener());
                case 3:
                case 4:
                    return new XPath("text()", this, this, 1, support.getErrorListener());
                case 5:
                case 6:
                default:
                    return null;
                case 7:
                    return new XPath("pi(" + dtm.getNodeName(contextNode) + ")", this, this, 1, support.getErrorListener());
                case 8:
                    return new XPath("comment()", this, this, 1, support.getErrorListener());
                case 9:
                    return new XPath(PsuedoNames.PSEUDONAME_ROOT, this, this, 1, support.getErrorListener());
            }
        }
        return countMatchPattern;
    }

    String getCountString(TransformerImpl transformer, int sourceNode) throws TransformerException {
        long[] list = null;
        XPathContext xctxt = transformer.getXPathContext();
        CountersTable ctable = transformer.getCountersTable();
        if (this.m_valueExpr != null) {
            XObject countObj = this.m_valueExpr.execute(xctxt, sourceNode, this);
            double d_count = Math.floor(countObj.num() + 0.5d);
            if (Double.isNaN(d_count)) {
                return "NaN";
            }
            if (d_count < XPath.MATCH_SCORE_QNAME && Double.isInfinite(d_count)) {
                return "-Infinity";
            }
            if (Double.isInfinite(d_count)) {
                return Constants.ATTRVAL_INFINITY;
            }
            if (d_count == XPath.MATCH_SCORE_QNAME) {
                return "0";
            }
            long count = (long) d_count;
            list = new long[]{count};
        } else if (3 == this.m_level) {
            list = new long[]{ctable.countNode(xctxt, this, sourceNode)};
        } else {
            NodeVector ancestors = getMatchingAncestors(xctxt, sourceNode, 1 == this.m_level);
            int lastIndex = ancestors.size() - 1;
            if (lastIndex >= 0) {
                list = new long[lastIndex + 1];
                for (int i = lastIndex; i >= 0; i--) {
                    int target = ancestors.elementAt(i);
                    list[lastIndex - i] = ctable.countNode(xctxt, this, target);
                }
            }
        }
        return list != null ? formatNumberList(transformer, list, sourceNode) : "";
    }

    public int getPreviousNode(XPathContext xctxt, int pos) throws TransformerException {
        XPath countMatchPattern = getCountMatchPattern(xctxt, pos);
        DTM dtm = xctxt.getDTM(pos);
        if (3 == this.m_level) {
            XPath fromMatchPattern = this.m_fromMatchPattern;
            while (-1 != pos) {
                int next = dtm.getPreviousSibling(pos);
                if (-1 == next) {
                    next = dtm.getParent(pos);
                    if (-1 != next && ((fromMatchPattern != null && fromMatchPattern.getMatchScore(xctxt, next) != Double.NEGATIVE_INFINITY) || dtm.getNodeType(next) == 9)) {
                        return -1;
                    }
                } else {
                    int child = next;
                    while (-1 != child) {
                        child = dtm.getLastChild(next);
                        if (-1 != child) {
                            next = child;
                        }
                    }
                }
                pos = next;
                if (-1 != pos && (countMatchPattern == null || countMatchPattern.getMatchScore(xctxt, pos) != Double.NEGATIVE_INFINITY)) {
                    return pos;
                }
            }
            return pos;
        }
        while (-1 != pos) {
            pos = dtm.getPreviousSibling(pos);
            if (-1 != pos && (countMatchPattern == null || countMatchPattern.getMatchScore(xctxt, pos) != Double.NEGATIVE_INFINITY)) {
                return pos;
            }
        }
        return pos;
    }

    public int getTargetNode(XPathContext xctxt, int sourceNode) throws TransformerException {
        XPath countMatchPattern = getCountMatchPattern(xctxt, sourceNode);
        if (3 == this.m_level) {
            int target = findPrecedingOrAncestorOrSelf(xctxt, this.m_fromMatchPattern, countMatchPattern, sourceNode, this);
            return target;
        }
        int target2 = findAncestor(xctxt, this.m_fromMatchPattern, countMatchPattern, sourceNode, this);
        return target2;
    }

    NodeVector getMatchingAncestors(XPathContext xctxt, int node, boolean stopAtFirstFound) throws TransformerException {
        NodeSetDTM ancestors = new NodeSetDTM(xctxt.getDTMManager());
        XPath countMatchPattern = getCountMatchPattern(xctxt, node);
        DTM dtm = xctxt.getDTM(node);
        while (-1 != node && (this.m_fromMatchPattern == null || this.m_fromMatchPattern.getMatchScore(xctxt, node) == Double.NEGATIVE_INFINITY || stopAtFirstFound)) {
            if (countMatchPattern == null) {
                System.out.println("Programmers error! countMatchPattern should never be null!");
            }
            if (countMatchPattern.getMatchScore(xctxt, node) != Double.NEGATIVE_INFINITY) {
                ancestors.addElement(node);
                if (stopAtFirstFound) {
                    break;
                }
            }
            node = dtm.getParent(node);
        }
        return ancestors;
    }

    Locale getLocale(TransformerImpl transformer, int contextNode) throws TransformerException {
        if (this.m_lang_avt != null) {
            XPathContext xctxt = transformer.getXPathContext();
            String langValue = this.m_lang_avt.evaluate(xctxt, contextNode, this);
            if (langValue == null) {
                return null;
            }
            Locale locale = new Locale(langValue.toUpperCase(), "");
            return locale;
        }
        Locale locale2 = Locale.getDefault();
        return locale2;
    }

    private DecimalFormat getNumberFormatter(TransformerImpl transformer, int contextNode) throws TransformerException {
        String digitGroupSepValue;
        Locale locale = (Locale) getLocale(transformer, contextNode).clone();
        DecimalFormat formatter = null;
        if (this.m_groupingSeparator_avt != null) {
            digitGroupSepValue = this.m_groupingSeparator_avt.evaluate(transformer.getXPathContext(), contextNode, this);
        } else {
            digitGroupSepValue = null;
        }
        if (digitGroupSepValue != null && !this.m_groupingSeparator_avt.isSimple() && digitGroupSepValue.length() != 1) {
            transformer.getMsgMgr().warn(this, XSLTErrorResources.WG_ILLEGAL_ATTRIBUTE_VALUE, new Object[]{"name", this.m_groupingSeparator_avt.getName()});
        }
        String nDigitsPerGroupValue = this.m_groupingSize_avt != null ? this.m_groupingSize_avt.evaluate(transformer.getXPathContext(), contextNode, this) : null;
        if (digitGroupSepValue == null || nDigitsPerGroupValue == null || digitGroupSepValue.length() <= 0) {
            return null;
        }
        try {
            formatter = (DecimalFormat) NumberFormat.getNumberInstance(locale);
            formatter.setGroupingSize(Integer.valueOf(nDigitsPerGroupValue).intValue());
            DecimalFormatSymbols symbols = formatter.getDecimalFormatSymbols();
            symbols.setGroupingSeparator(digitGroupSepValue.charAt(0));
            formatter.setDecimalFormatSymbols(symbols);
            formatter.setGroupingUsed(true);
            return formatter;
        } catch (NumberFormatException e) {
            formatter.setGroupingUsed(false);
            return formatter;
        }
    }

    String formatNumberList(TransformerImpl transformer, long[] list, int contextNode) throws TransformerException {
        String formatValue;
        String formatValue2;
        int numberWidth;
        char numberType;
        String lastSepString;
        String formatToken;
        String lastSep;
        FastStringBuffer formattedNumber = StringBufferPool.get();
        try {
            int nNumbers = list.length;
            int numberWidth2 = 1;
            char numberType2 = '1';
            String lastSepString2 = null;
            String formatTokenString = null;
            String lastSep2 = Constants.ATTRVAL_THIS;
            if (this.m_format_avt != null) {
                try {
                    formatValue = this.m_format_avt.evaluate(transformer.getXPathContext(), contextNode, this);
                } catch (Throwable th) {
                    th = th;
                    StringBufferPool.free(formattedNumber);
                    throw th;
                }
            } else {
                formatValue = null;
            }
            if (formatValue != null) {
                formatValue2 = formatValue;
            } else {
                formatValue2 = "1";
            }
            NumberFormatStringTokenizer formatTokenizer = new NumberFormatStringTokenizer(formatValue2);
            boolean isFirstToken = true;
            int i = 0;
            while (i < nNumbers) {
                if (!formatTokenizer.hasMoreTokens()) {
                    numberWidth = numberWidth2;
                    numberType = numberType2;
                    lastSepString = lastSepString2;
                    formatToken = formatTokenString;
                    lastSep = lastSep2;
                } else {
                    String formatToken2 = formatTokenizer.nextToken();
                    if (Character.isLetterOrDigit(formatToken2.charAt(formatToken2.length() - 1))) {
                        int numberWidth3 = formatToken2.length();
                        char numberType3 = formatToken2.charAt(numberWidth3 - 1);
                        numberWidth = numberWidth3;
                        numberType = numberType3;
                        lastSepString = lastSepString2;
                        formatToken = formatTokenString;
                        lastSep = lastSep2;
                    } else if (formatTokenizer.isLetterOrDigitAhead()) {
                        String formatTokenString2 = formatToken2;
                        while (formatTokenizer.nextIsSep()) {
                            String formatToken3 = formatTokenizer.nextToken();
                            formatTokenString2 = formatTokenString2 + formatToken3;
                        }
                        if (!isFirstToken) {
                            lastSep2 = formatTokenString2;
                        }
                        String formatToken4 = formatTokenizer.nextToken();
                        int numberWidth4 = formatToken4.length();
                        char numberType4 = formatToken4.charAt(numberWidth4 - 1);
                        numberWidth = numberWidth4;
                        numberType = numberType4;
                        lastSepString = lastSepString2;
                        formatToken = formatTokenString2;
                        lastSep = lastSep2;
                    } else {
                        String lastSepString3 = formatToken2;
                        while (formatTokenizer.hasMoreTokens()) {
                            String formatToken5 = formatTokenizer.nextToken();
                            lastSepString3 = lastSepString3 + formatToken5;
                        }
                        numberWidth = numberWidth2;
                        numberType = numberType2;
                        lastSepString = lastSepString3;
                        formatToken = formatTokenString;
                        lastSep = lastSep2;
                    }
                }
                if (formatToken != null && isFirstToken) {
                    formattedNumber.append(formatToken);
                } else if (lastSep != null && !isFirstToken) {
                    formattedNumber.append(lastSep);
                }
                String formatTokenString3 = formatToken;
                getFormattedNumber(transformer, contextNode, numberType, numberWidth, list[i], formattedNumber);
                isFirstToken = false;
                i++;
                numberWidth2 = numberWidth;
                numberType2 = numberType;
                lastSepString2 = lastSepString;
                formatTokenString = formatTokenString3;
                lastSep2 = lastSep;
            }
            while (formatTokenizer.isLetterOrDigitAhead()) {
                formatTokenizer.nextToken();
            }
            if (lastSepString2 != null) {
                formattedNumber.append(lastSepString2);
            }
            while (formatTokenizer.hasMoreTokens()) {
                String formatToken6 = formatTokenizer.nextToken();
                formattedNumber.append(formatToken6);
            }
            String numStr = formattedNumber.toString();
            StringBufferPool.free(formattedNumber);
            return numStr;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void getFormattedNumber(TransformerImpl transformer, int contextNode, char numberType, int numberWidth, long listElement, FastStringBuffer formattedNumber) throws TransformerException {
        XResourceBundle thisBundle;
        String letterVal = this.m_lettervalue_avt != null ? this.m_lettervalue_avt.evaluate(transformer.getXPathContext(), contextNode, this) : null;
        switch (numberType) {
            case 'A':
                if (this.m_alphaCountTable == null) {
                    XResourceBundle thisBundle2 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, getLocale(transformer, contextNode));
                    this.m_alphaCountTable = (CharArrayWrapper) thisBundle2.getObject(XResourceBundle.LANG_ALPHABET);
                }
                int2alphaCount(listElement, this.m_alphaCountTable, formattedNumber);
                return;
            case Constants.ELEMNAME_VARIABLE /* 73 */:
                formattedNumber.append(long2roman(listElement, true));
                return;
            case 'a':
                if (this.m_alphaCountTable != null) {
                    thisBundle = null;
                } else {
                    XResourceBundle thisBundle3 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, getLocale(transformer, contextNode));
                    this.m_alphaCountTable = (CharArrayWrapper) thisBundle3.getObject(XResourceBundle.LANG_ALPHABET);
                    thisBundle = thisBundle3;
                }
                FastStringBuffer stringBuf = StringBufferPool.get();
                try {
                    int2alphaCount(listElement, this.m_alphaCountTable, stringBuf);
                    formattedNumber.append(stringBuf.toString().toLowerCase(getLocale(transformer, contextNode)));
                    StringBufferPool.free(stringBuf);
                    return;
                } catch (Throwable th) {
                    StringBufferPool.free(stringBuf);
                    throw th;
                }
            case 'i':
                formattedNumber.append(long2roman(listElement, true).toLowerCase(getLocale(transformer, contextNode)));
                return;
            case 945:
                XResourceBundle thisBundle4 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("el", ""));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle4));
                    return;
                } else {
                    int2alphaCount(listElement, (CharArrayWrapper) thisBundle4.getObject(XResourceBundle.LANG_ALPHABET), formattedNumber);
                    return;
                }
            case 1072:
                XResourceBundle thisBundle5 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("cy", ""));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle5));
                    return;
                } else {
                    int2alphaCount(listElement, (CharArrayWrapper) thisBundle5.getObject(XResourceBundle.LANG_ALPHABET), formattedNumber);
                    return;
                }
            case 1488:
                XResourceBundle thisBundle6 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("he", ""));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle6));
                    return;
                } else {
                    int2alphaCount(listElement, (CharArrayWrapper) thisBundle6.getObject(XResourceBundle.LANG_ALPHABET), formattedNumber);
                    return;
                }
            case 3665:
                XResourceBundle thisBundle7 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("th", ""));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle7));
                    return;
                } else {
                    int2alphaCount(listElement, (CharArrayWrapper) thisBundle7.getObject(XResourceBundle.LANG_ALPHABET), formattedNumber);
                    return;
                }
            case 4304:
                XResourceBundle thisBundle8 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("ka", ""));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle8));
                    return;
                } else {
                    int2alphaCount(listElement, (CharArrayWrapper) thisBundle8.getObject(XResourceBundle.LANG_ALPHABET), formattedNumber);
                    return;
                }
            case 12354:
                XResourceBundle thisBundle9 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("ja", "JP", "HA"));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle9));
                    return;
                } else {
                    formattedNumber.append(int2singlealphaCount(listElement, (CharArrayWrapper) thisBundle9.getObject(XResourceBundle.LANG_ALPHABET)));
                    return;
                }
            case 12356:
                XResourceBundle thisBundle10 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("ja", "JP", "HI"));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle10));
                    return;
                } else {
                    formattedNumber.append(int2singlealphaCount(listElement, (CharArrayWrapper) thisBundle10.getObject(XResourceBundle.LANG_ALPHABET)));
                    return;
                }
            case 12450:
                XResourceBundle thisBundle11 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("ja", "JP", "A"));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle11));
                    return;
                } else {
                    formattedNumber.append(int2singlealphaCount(listElement, (CharArrayWrapper) thisBundle11.getObject(XResourceBundle.LANG_ALPHABET)));
                    return;
                }
            case 12452:
                XResourceBundle thisBundle12 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("ja", "JP", "I"));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle12));
                    return;
                } else {
                    formattedNumber.append(int2singlealphaCount(listElement, (CharArrayWrapper) thisBundle12.getObject(XResourceBundle.LANG_ALPHABET)));
                    return;
                }
            case 19968:
                XResourceBundle thisBundle13 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("zh", "CN"));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle13));
                    return;
                } else {
                    int2alphaCount(listElement, (CharArrayWrapper) thisBundle13.getObject(XResourceBundle.LANG_ALPHABET), formattedNumber);
                    return;
                }
            case 22777:
                XResourceBundle thisBundle14 = XResourceBundle.loadResourceBundle(XResourceBundle.LANG_BUNDLE_NAME, new Locale("zh", "TW"));
                if (letterVal != null && letterVal.equals(Constants.ATTRVAL_TRADITIONAL)) {
                    formattedNumber.append(tradAlphaCount(listElement, thisBundle14));
                    return;
                } else {
                    int2alphaCount(listElement, (CharArrayWrapper) thisBundle14.getObject(XResourceBundle.LANG_ALPHABET), formattedNumber);
                    return;
                }
            default:
                DecimalFormat formatter = getNumberFormatter(transformer, contextNode);
                String padString = formatter == null ? String.valueOf(0) : formatter.format(0L);
                String numString = formatter == null ? String.valueOf(listElement) : formatter.format(listElement);
                int nPadding = numberWidth - numString.length();
                for (int k = 0; k < nPadding; k++) {
                    formattedNumber.append(padString);
                }
                formattedNumber.append(numString);
                return;
        }
    }

    String getZeroString() {
        return "0";
    }

    protected String int2singlealphaCount(long val, CharArrayWrapper table) {
        int radix = table.getLength();
        if (val > radix) {
            return getZeroString();
        }
        return new Character(table.getChar(((int) val) - 1)).toString();
    }

    protected void int2alphaCount(long val, CharArrayWrapper aTable, FastStringBuffer stringBuf) {
        int radix = aTable.getLength();
        char[] table = new char[radix];
        int i = 0;
        while (i < radix - 1) {
            table[i + 1] = aTable.getChar(i);
            i++;
        }
        table[0] = aTable.getChar(i);
        char[] buf = new char[100];
        int charPos = buf.length - 1;
        long correction = 0;
        int charPos2 = charPos;
        int lookupIndex = 1;
        long val2 = val;
        while (true) {
            correction = (lookupIndex == 0 || (correction != 0 && lookupIndex == radix + (-1))) ? radix - 1 : 0L;
            lookupIndex = ((int) (val2 + correction)) % radix;
            val2 /= radix;
            if (lookupIndex == 0 && val2 == 0) {
                break;
            }
            int charPos3 = charPos2 - 1;
            buf[charPos2] = table[lookupIndex];
            if (val2 <= 0) {
                charPos2 = charPos3;
                break;
            }
            charPos2 = charPos3;
        }
        stringBuf.append(buf, charPos2 + 1, (buf.length - charPos2) - 1);
    }

    protected String tradAlphaCount(long val, XResourceBundle thisBundle) {
        long val2;
        String numbering;
        CharArrayWrapper zeroChar;
        long val3;
        if (val > Long.MAX_VALUE) {
            error(XSLTErrorResources.ER_NUMBER_TOO_BIG);
            return "#error";
        }
        char[] table = null;
        int lookupIndex = 1;
        char[] buf = new char[100];
        int charPos = 0;
        IntArrayWrapper groups = (IntArrayWrapper) thisBundle.getObject(XResourceBundle.LANG_NUMBERGROUPS);
        StringArrayWrapper tables = (StringArrayWrapper) thisBundle.getObject(XResourceBundle.LANG_NUM_TABLES);
        String numbering2 = thisBundle.getString(XResourceBundle.LANG_NUMBERING);
        if (numbering2.equals(XResourceBundle.LANG_MULT_ADD)) {
            String mult_order = thisBundle.getString(XResourceBundle.MULT_ORDER);
            LongArrayWrapper multiplier = (LongArrayWrapper) thisBundle.getObject(XResourceBundle.LANG_MULTIPLIER);
            CharArrayWrapper zeroChar2 = (CharArrayWrapper) thisBundle.getObject("zero");
            int i = 0;
            while (i < multiplier.getLength() && val < multiplier.getLong(i)) {
                i++;
            }
            int i2 = i;
            val2 = val;
            while (true) {
                char[] table2 = table;
                if (i2 >= multiplier.getLength()) {
                    break;
                }
                if (val2 < multiplier.getLong(i2)) {
                    if (zeroChar2.getLength() == 0) {
                        i2++;
                        table = table2;
                        numbering = numbering2;
                        zeroChar = zeroChar2;
                    } else {
                        char c = buf[charPos - 1];
                        int lookupIndex2 = lookupIndex;
                        int lookupIndex3 = zeroChar2.getChar(0);
                        if (c != lookupIndex3) {
                            buf[charPos] = zeroChar2.getChar(0);
                            charPos++;
                        }
                        i2++;
                        table = table2;
                        lookupIndex = lookupIndex2;
                        numbering = numbering2;
                        zeroChar = zeroChar2;
                    }
                } else {
                    int lookupIndex4 = lookupIndex;
                    if (val2 < multiplier.getLong(i2)) {
                        numbering = numbering2;
                        zeroChar = zeroChar2;
                        table = table2;
                        lookupIndex = lookupIndex4;
                    } else {
                        long mult = val2 / multiplier.getLong(i2);
                        long val4 = val2 % multiplier.getLong(i2);
                        int k = 0;
                        int lookupIndex5 = lookupIndex4;
                        while (true) {
                            numbering = numbering2;
                            if (k >= groups.getLength()) {
                                val3 = val4;
                                zeroChar = zeroChar2;
                                table = table2;
                                break;
                            }
                            lookupIndex5 = 1;
                            val3 = val4;
                            if (mult / groups.getInt(k) > 0) {
                                CharArrayWrapper THEletters = (CharArrayWrapper) thisBundle.getObject(tables.getString(k));
                                char[] table3 = new char[THEletters.getLength() + 1];
                                int j = 0;
                                while (true) {
                                    zeroChar = zeroChar2;
                                    if (j >= THEletters.getLength()) {
                                        break;
                                    }
                                    table3[j + 1] = THEletters.getChar(j);
                                    j++;
                                    zeroChar2 = zeroChar;
                                }
                                table3[0] = THEletters.getChar(j - 1);
                                int lookupIndex6 = ((int) mult) / groups.getInt(k);
                                if (lookupIndex6 == 0 && mult == 0) {
                                    table = table3;
                                    lookupIndex5 = lookupIndex6;
                                } else {
                                    char multiplierChar = ((CharArrayWrapper) thisBundle.getObject(XResourceBundle.LANG_MULTIPLIER_CHAR)).getChar(i2);
                                    if (lookupIndex6 >= table3.length) {
                                        return "#error";
                                    }
                                    if (mult_order.equals(XResourceBundle.MULT_PRECEDES)) {
                                        int charPos2 = charPos + 1;
                                        buf[charPos] = multiplierChar;
                                        charPos = charPos2 + 1;
                                        buf[charPos2] = table3[lookupIndex6];
                                        table = table3;
                                        lookupIndex5 = lookupIndex6;
                                    } else {
                                        if (lookupIndex6 != 1 || i2 != multiplier.getLength() - 1) {
                                            buf[charPos] = table3[lookupIndex6];
                                            charPos++;
                                        }
                                        buf[charPos] = multiplierChar;
                                        charPos++;
                                        table = table3;
                                        lookupIndex5 = lookupIndex6;
                                    }
                                }
                            } else {
                                k++;
                                numbering2 = numbering;
                                val4 = val3;
                            }
                        }
                        i2++;
                        lookupIndex = lookupIndex5;
                        val2 = val3;
                    }
                }
                if (i2 >= multiplier.getLength()) {
                    break;
                }
                numbering2 = numbering;
                zeroChar2 = zeroChar;
            }
        } else {
            val2 = val;
        }
        int count = 0;
        while (count < groups.getLength()) {
            if (val2 / groups.getInt(count) > 0) {
                CharArrayWrapper theletters = (CharArrayWrapper) thisBundle.getObject(tables.getString(count));
                char[] table4 = new char[theletters.getLength() + 1];
                int j2 = 0;
                while (j2 < theletters.getLength()) {
                    table4[j2 + 1] = theletters.getChar(j2);
                    j2++;
                }
                table4[0] = theletters.getChar(j2 - 1);
                int lookupIndex7 = ((int) val2) / groups.getInt(count);
                val2 %= groups.getInt(count);
                if (lookupIndex7 == 0 && val2 == 0) {
                    break;
                }
                if (lookupIndex7 >= table4.length) {
                    return "#error";
                }
                buf[charPos] = table4[lookupIndex7];
                count++;
                charPos++;
            } else {
                count++;
            }
        }
        return new String(buf, 0, charPos);
    }

    protected String long2roman(long val, boolean prefixesAreOK) {
        if (val <= 0) {
            return getZeroString();
        }
        String roman = "";
        int place = 0;
        if (val > 3999) {
            return "#error";
        }
        while (true) {
            if (val >= m_romanConvertTable[place].m_postValue) {
                roman = roman + m_romanConvertTable[place].m_postLetter;
                val -= m_romanConvertTable[place].m_postValue;
            } else {
                if (prefixesAreOK && val >= m_romanConvertTable[place].m_preValue) {
                    roman = roman + m_romanConvertTable[place].m_preLetter;
                    val -= m_romanConvertTable[place].m_preValue;
                }
                place++;
                if (val <= 0) {
                    return roman;
                }
            }
        }
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public void callChildVisitors(XSLTVisitor visitor, boolean callAttrs) {
        if (callAttrs) {
            if (this.m_countMatchPattern != null) {
                this.m_countMatchPattern.getExpression().callVisitors(this.m_countMatchPattern, visitor);
            }
            if (this.m_fromMatchPattern != null) {
                this.m_fromMatchPattern.getExpression().callVisitors(this.m_fromMatchPattern, visitor);
            }
            if (this.m_valueExpr != null) {
                this.m_valueExpr.getExpression().callVisitors(this.m_valueExpr, visitor);
            }
            if (this.m_format_avt != null) {
                this.m_format_avt.callVisitors(visitor);
            }
            if (this.m_groupingSeparator_avt != null) {
                this.m_groupingSeparator_avt.callVisitors(visitor);
            }
            if (this.m_groupingSize_avt != null) {
                this.m_groupingSize_avt.callVisitors(visitor);
            }
            if (this.m_lang_avt != null) {
                this.m_lang_avt.callVisitors(visitor);
            }
            if (this.m_lettervalue_avt != null) {
                this.m_lettervalue_avt.callVisitors(visitor);
            }
        }
        super.callChildVisitors(visitor, callAttrs);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class NumberFormatStringTokenizer {
        private int currentPosition;
        private int maxPosition;
        private String str;

        public NumberFormatStringTokenizer(String str) {
            this.str = str;
            this.maxPosition = str.length();
        }

        public void reset() {
            this.currentPosition = 0;
        }

        public String nextToken() {
            if (this.currentPosition >= this.maxPosition) {
                throw new NoSuchElementException();
            }
            int start = this.currentPosition;
            while (this.currentPosition < this.maxPosition && Character.isLetterOrDigit(this.str.charAt(this.currentPosition))) {
                this.currentPosition++;
            }
            if (start == this.currentPosition && !Character.isLetterOrDigit(this.str.charAt(this.currentPosition))) {
                this.currentPosition++;
            }
            return this.str.substring(start, this.currentPosition);
        }

        public boolean isLetterOrDigitAhead() {
            for (int pos = this.currentPosition; pos < this.maxPosition; pos++) {
                if (Character.isLetterOrDigit(this.str.charAt(pos))) {
                    return true;
                }
            }
            return false;
        }

        public boolean nextIsSep() {
            if (Character.isLetterOrDigit(this.str.charAt(this.currentPosition))) {
                return false;
            }
            return true;
        }

        public boolean hasMoreTokens() {
            return this.currentPosition < this.maxPosition;
        }

        public int countTokens() {
            int count = 0;
            int currpos = this.currentPosition;
            while (currpos < this.maxPosition) {
                int start = currpos;
                while (currpos < this.maxPosition && Character.isLetterOrDigit(this.str.charAt(currpos))) {
                    currpos++;
                }
                if (start == currpos && !Character.isLetterOrDigit(this.str.charAt(currpos))) {
                    currpos++;
                }
                count++;
            }
            return count;
        }
    }
}

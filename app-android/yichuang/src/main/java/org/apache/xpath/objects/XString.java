package org.apache.xpath.objects;

import java.util.Locale;
import javax.xml.transform.TransformerException;
import org.apache.xml.dtm.DTM;
import org.apache.xml.utils.WrappedRuntimeException;
import org.apache.xml.utils.XMLCharacterRecognizer;
import org.apache.xml.utils.XMLString;
import org.apache.xml.utils.XMLStringFactory;
import org.apache.xpath.ExpressionOwner;
import org.apache.xpath.XPathContext;
import org.apache.xpath.XPathVisitor;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class XString extends XObject implements XMLString {
    public static final XString EMPTYSTRING = new XString("");
    static final long serialVersionUID = 2020470518395094525L;

    /* JADX INFO: Access modifiers changed from: protected */
    public XString(Object val) {
        super(val);
    }

    public XString(String val) {
        super(val);
    }

    @Override // org.apache.xpath.objects.XObject
    public int getType() {
        return 3;
    }

    @Override // org.apache.xpath.objects.XObject
    public String getTypeString() {
        return "#STRING";
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean hasString() {
        return true;
    }

    @Override // org.apache.xpath.objects.XObject
    public double num() {
        return toDouble();
    }

    @Override // org.apache.xml.utils.XMLString
    public double toDouble() {
        XMLString s = trim();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != '-' && c != '.' && (c < '0' || c > '9')) {
                return Double.NaN;
            }
        }
        try {
            double result = Double.parseDouble(s.toString());
            return result;
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    @Override // org.apache.xpath.objects.XObject
    public boolean bool() {
        return str().length() > 0;
    }

    @Override // org.apache.xpath.objects.XObject
    public XMLString xstr() {
        return this;
    }

    @Override // org.apache.xpath.objects.XObject
    public String str() {
        return this.m_obj != null ? (String) this.m_obj : "";
    }

    @Override // org.apache.xpath.objects.XObject
    public int rtf(XPathContext support) {
        DTM frag = support.createDocumentFragment();
        frag.appendTextChild(str());
        return frag.getDocument();
    }

    @Override // org.apache.xpath.objects.XObject
    public void dispatchCharactersEvents(ContentHandler ch) throws SAXException {
        String str = str();
        ch.characters(str.toCharArray(), 0, str.length());
    }

    @Override // org.apache.xml.utils.XMLString
    public void dispatchAsComment(LexicalHandler lh) throws SAXException {
        String str = str();
        lh.comment(str.toCharArray(), 0, str.length());
    }

    @Override // org.apache.xml.utils.XMLString
    public int length() {
        return str().length();
    }

    @Override // org.apache.xml.utils.XMLString
    public char charAt(int index) {
        return str().charAt(index);
    }

    @Override // org.apache.xml.utils.XMLString
    public void getChars(int srcBegin, int srcEnd, char[] dst, int dstBegin) {
        str().getChars(srcBegin, srcEnd, dst, dstBegin);
    }

    @Override // org.apache.xpath.objects.XObject
    public boolean equals(XObject obj2) {
        int t = obj2.getType();
        try {
            if (4 == t) {
                return obj2.equals((XObject) this);
            }
            if (1 == t) {
                return obj2.bool() == bool();
            }
            if (2 == t) {
                return obj2.num() == num();
            }
            return xstr().equals(obj2.xstr());
        } catch (TransformerException te) {
            throw new WrappedRuntimeException(te);
        }
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean equals(String obj2) {
        return str().equals(obj2);
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean equals(XMLString obj2) {
        if (obj2 != null) {
            if (!obj2.hasString()) {
                return obj2.equals(str());
            }
            return str().equals(obj2.toString());
        }
        return false;
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean equals(Object obj2) {
        if (obj2 == null) {
            return false;
        }
        if (obj2 instanceof XNodeSet) {
            return obj2.equals(this);
        }
        if (obj2 instanceof XNumber) {
            return obj2.equals(this);
        }
        return str().equals(obj2.toString());
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean equalsIgnoreCase(String anotherString) {
        return str().equalsIgnoreCase(anotherString);
    }

    @Override // org.apache.xml.utils.XMLString
    public int compareTo(XMLString xstr) {
        int len1 = length();
        int len2 = xstr.length();
        int n = Math.min(len1, len2);
        int i = 0;
        int j = 0;
        while (true) {
            int n2 = n - 1;
            if (n != 0) {
                char c1 = charAt(i);
                char c2 = xstr.charAt(j);
                if (c1 != c2) {
                    return c1 - c2;
                }
                i++;
                j++;
                n = n2;
            } else {
                return len1 - len2;
            }
        }
    }

    @Override // org.apache.xml.utils.XMLString
    public int compareToIgnoreCase(XMLString str) {
        throw new WrappedRuntimeException(new NoSuchMethodException("Java 1.2 method, not yet implemented"));
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean startsWith(String prefix, int toffset) {
        return str().startsWith(prefix, toffset);
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean startsWith(String prefix) {
        return startsWith(prefix, 0);
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean startsWith(XMLString prefix, int toffset) {
        int to = toffset;
        int tlim = length();
        int po = 0;
        int pc = prefix.length();
        if (toffset < 0 || toffset > tlim - pc) {
            return false;
        }
        while (true) {
            pc--;
            if (pc >= 0) {
                if (charAt(to) != prefix.charAt(po)) {
                    return false;
                }
                to++;
                po++;
            } else {
                return true;
            }
        }
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean startsWith(XMLString prefix) {
        return startsWith(prefix, 0);
    }

    @Override // org.apache.xml.utils.XMLString
    public boolean endsWith(String suffix) {
        return str().endsWith(suffix);
    }

    @Override // org.apache.xml.utils.XMLString
    public int hashCode() {
        return str().hashCode();
    }

    @Override // org.apache.xml.utils.XMLString
    public int indexOf(int ch) {
        return str().indexOf(ch);
    }

    @Override // org.apache.xml.utils.XMLString
    public int indexOf(int ch, int fromIndex) {
        return str().indexOf(ch, fromIndex);
    }

    @Override // org.apache.xml.utils.XMLString
    public int lastIndexOf(int ch) {
        return str().lastIndexOf(ch);
    }

    @Override // org.apache.xml.utils.XMLString
    public int lastIndexOf(int ch, int fromIndex) {
        return str().lastIndexOf(ch, fromIndex);
    }

    @Override // org.apache.xml.utils.XMLString
    public int indexOf(String str) {
        return str().indexOf(str);
    }

    @Override // org.apache.xml.utils.XMLString
    public int indexOf(XMLString str) {
        return str().indexOf(str.toString());
    }

    @Override // org.apache.xml.utils.XMLString
    public int indexOf(String str, int fromIndex) {
        return str().indexOf(str, fromIndex);
    }

    @Override // org.apache.xml.utils.XMLString
    public int lastIndexOf(String str) {
        return str().lastIndexOf(str);
    }

    @Override // org.apache.xml.utils.XMLString
    public int lastIndexOf(String str, int fromIndex) {
        return str().lastIndexOf(str, fromIndex);
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString substring(int beginIndex) {
        return new XString(str().substring(beginIndex));
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString substring(int beginIndex, int endIndex) {
        return new XString(str().substring(beginIndex, endIndex));
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString concat(String str) {
        return new XString(str().concat(str));
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString toLowerCase(Locale locale) {
        return new XString(str().toLowerCase(locale));
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString toLowerCase() {
        return new XString(str().toLowerCase());
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString toUpperCase(Locale locale) {
        return new XString(str().toUpperCase(locale));
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString toUpperCase() {
        return new XString(str().toUpperCase());
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString trim() {
        return new XString(str().trim());
    }

    private static boolean isSpace(char ch) {
        return XMLCharacterRecognizer.isWhiteSpace(ch);
    }

    @Override // org.apache.xml.utils.XMLString
    public XMLString fixWhiteSpace(boolean trimHead, boolean trimTail, boolean doublePunctuationSpaces) {
        int len = length();
        char[] buf = new char[len];
        getChars(0, len, buf, 0);
        boolean edit = false;
        int s = 0;
        while (s < len && !isSpace(buf[s])) {
            s++;
        }
        int d = s;
        boolean pres = false;
        while (s < len) {
            char c = buf[s];
            if (isSpace(c)) {
                if (!pres) {
                    if (' ' != c) {
                        edit = true;
                    }
                    int d2 = d + 1;
                    buf[d] = ' ';
                    if (doublePunctuationSpaces && s != 0) {
                        char prevChar = buf[s - 1];
                        if (prevChar != '.' && prevChar != '!' && prevChar != '?') {
                            pres = true;
                        }
                        d = d2;
                    } else {
                        pres = true;
                        d = d2;
                    }
                } else {
                    edit = true;
                    pres = true;
                }
            } else {
                buf[d] = c;
                pres = false;
                d++;
            }
            s++;
        }
        if (trimTail && 1 <= d && ' ' == buf[d - 1]) {
            edit = true;
            d--;
        }
        int start = 0;
        if (trimHead && d > 0 && ' ' == buf[0]) {
            edit = true;
            start = 0 + 1;
        }
        XMLStringFactory xsf = XMLStringFactoryImpl.getFactory();
        return edit ? xsf.newstr(new String(buf, start, d - start)) : this;
    }

    @Override // org.apache.xpath.objects.XObject, org.apache.xpath.XPathVisitable
    public void callVisitors(ExpressionOwner owner, XPathVisitor visitor) {
        visitor.visitStringLiteral(owner, this);
    }
}

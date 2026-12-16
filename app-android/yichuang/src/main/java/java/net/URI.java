package java.net;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.text.Normalizer;
import java.util.SeempLog;
import sun.nio.cs.ThreadLocalCoders;
import sun.util.locale.LanguageTag;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class URI implements Comparable<URI>, Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long H_DIGIT = 0;
    private static final long H_ESCAPED = 0;
    private static final long L_ALPHA = 0;
    private static final long L_LOWALPHA = 0;
    private static final long L_UPALPHA = 0;
    static final long serialVersionUID = -6052424284110960213L;
    private transient String authority;
    private volatile transient String decodedAuthority;
    private volatile transient String decodedFragment;
    private volatile transient String decodedPath;
    private volatile transient String decodedQuery;
    private volatile transient String decodedSchemeSpecificPart;
    private volatile transient String decodedUserInfo;
    private transient String fragment;
    private volatile transient int hash;
    private transient String host;
    private transient String path;
    private transient int port;
    private transient String query;
    private transient String scheme;
    private volatile transient String schemeSpecificPart;
    private volatile String string;
    private transient String userInfo;
    private static final long L_DIGIT = lowMask('0', '9');
    private static final long H_UPALPHA = highMask('A', 'Z');
    private static final long H_LOWALPHA = highMask('a', 'z');
    private static final long H_ALPHA = H_LOWALPHA | H_UPALPHA;
    private static final long L_ALPHANUM = L_DIGIT | 0;
    private static final long H_ALPHANUM = H_ALPHA | 0;
    private static final long L_HEX = L_DIGIT;
    private static final long H_HEX = highMask('A', 'F') | highMask('a', 'f');
    private static final long L_MARK = lowMask("-_.!~*'()");
    private static final long H_MARK = highMask("-_.!~*'()");
    private static final long L_UNRESERVED = L_ALPHANUM | L_MARK;
    private static final long H_UNRESERVED = H_ALPHANUM | H_MARK;
    private static final long L_RESERVED = lowMask(";/?:@&=+$,[]");
    private static final long H_RESERVED = highMask(";/?:@&=+$,[]");
    private static final long L_ESCAPED = 1;
    private static final long L_URIC = (L_RESERVED | L_UNRESERVED) | L_ESCAPED;
    private static final long H_URIC = (H_RESERVED | H_UNRESERVED) | 0;
    private static final long L_PCHAR = (L_UNRESERVED | L_ESCAPED) | lowMask(":@&=+$,");
    private static final long H_PCHAR = (H_UNRESERVED | 0) | highMask(":@&=+$,");
    private static final long L_PATH = L_PCHAR | lowMask(";/");
    private static final long H_PATH = H_PCHAR | highMask(";/");
    private static final long L_DASH = lowMask(LanguageTag.SEP);
    private static final long H_DASH = highMask(LanguageTag.SEP);
    private static final long L_UNDERSCORE = lowMask("_");
    private static final long H_UNDERSCORE = highMask("_");
    private static final long L_DOT = lowMask(".");
    private static final long H_DOT = highMask(".");
    private static final long L_USERINFO = (L_UNRESERVED | L_ESCAPED) | lowMask(";:&=+$,");
    private static final long H_USERINFO = (H_UNRESERVED | 0) | highMask(";:&=+$,");
    private static final long L_REG_NAME = (L_UNRESERVED | L_ESCAPED) | lowMask("$,;:@&=+");
    private static final long H_REG_NAME = (H_UNRESERVED | 0) | highMask("$,;:@&=+");
    private static final long L_SERVER = ((L_USERINFO | L_ALPHANUM) | L_DASH) | lowMask(".:@[]");
    private static final long H_SERVER = ((H_USERINFO | H_ALPHANUM) | H_DASH) | highMask(".:@[]");
    private static final long L_SERVER_PERCENT = L_SERVER | lowMask("%");
    private static final long H_SERVER_PERCENT = H_SERVER | highMask("%");
    private static final long L_LEFT_BRACKET = lowMask("[");
    private static final long H_LEFT_BRACKET = highMask("[");
    private static final long L_SCHEME = (L_DIGIT | 0) | lowMask("+-.");
    private static final long H_SCHEME = (H_ALPHA | 0) | highMask("+-.");
    private static final long L_URIC_NO_SLASH = (L_UNRESERVED | L_ESCAPED) | lowMask(";?:@&=+$,");
    private static final long H_URIC_NO_SLASH = (H_UNRESERVED | 0) | highMask(";?:@&=+$,");
    private static final long L_SCOPE_ID = L_ALPHANUM | lowMask("_.");
    private static final long H_SCOPE_ID = H_ALPHANUM | highMask("_.");
    private static final char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private URI() {
        this.port = -1;
        this.decodedUserInfo = null;
        this.decodedAuthority = null;
        this.decodedPath = null;
        this.decodedQuery = null;
        this.decodedFragment = null;
        this.decodedSchemeSpecificPart = null;
    }

    public URI(String str) throws URISyntaxException {
        this.port = -1;
        this.decodedUserInfo = null;
        this.decodedAuthority = null;
        this.decodedPath = null;
        this.decodedQuery = null;
        this.decodedFragment = null;
        this.decodedSchemeSpecificPart = null;
        SeempLog.record_str(92, "s:" + str);
        new Parser(str).parse($assertionsDisabled);
    }

    public URI(String scheme, String userInfo, String host, int port, String path, String query, String fragment) throws URISyntaxException {
        this.port = -1;
        this.decodedUserInfo = null;
        this.decodedAuthority = null;
        this.decodedPath = null;
        this.decodedQuery = null;
        this.decodedFragment = null;
        this.decodedSchemeSpecificPart = null;
        String s = toString(scheme, null, null, userInfo, host, port, path, query, fragment);
        checkPath(s, scheme, path);
        new Parser(s).parse(true);
    }

    public URI(String scheme, String authority, String path, String query, String fragment) throws URISyntaxException {
        this.port = -1;
        this.decodedUserInfo = null;
        this.decodedAuthority = null;
        this.decodedPath = null;
        this.decodedQuery = null;
        this.decodedFragment = null;
        this.decodedSchemeSpecificPart = null;
        String s = toString(scheme, null, authority, null, null, -1, path, query, fragment);
        checkPath(s, scheme, path);
        new Parser(s).parse($assertionsDisabled);
    }

    public URI(String scheme, String host, String path, String fragment) throws URISyntaxException {
        this(scheme, null, host, -1, path, null, fragment);
    }

    public URI(String scheme, String ssp, String fragment) throws URISyntaxException {
        this.port = -1;
        this.decodedUserInfo = null;
        this.decodedAuthority = null;
        this.decodedPath = null;
        this.decodedQuery = null;
        this.decodedFragment = null;
        this.decodedSchemeSpecificPart = null;
        new Parser(toString(scheme, ssp, null, null, null, -1, null, null, fragment)).parse($assertionsDisabled);
    }

    public static URI create(String str) {
        try {
            return new URI(str);
        } catch (URISyntaxException x) {
            throw new IllegalArgumentException(x.getMessage(), x);
        }
    }

    public URI parseServerAuthority() throws URISyntaxException {
        if (this.host != null || this.authority == null) {
            return this;
        }
        defineString();
        new Parser(this.string).parse(true);
        return this;
    }

    public URI normalize() {
        return normalize(this);
    }

    public URI resolve(URI uri) {
        return resolve(this, uri);
    }

    public URI resolve(String str) {
        return resolve(create(str));
    }

    public URI relativize(URI uri) {
        return relativize(this, uri);
    }

    public URL toURL() throws MalformedURLException {
        if (!isAbsolute()) {
            throw new IllegalArgumentException("URI is not absolute");
        }
        return new URL(toString());
    }

    public String getScheme() {
        return this.scheme;
    }

    public boolean isAbsolute() {
        if (this.scheme != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean isOpaque() {
        if (this.path == null) {
            return true;
        }
        return $assertionsDisabled;
    }

    public String getRawSchemeSpecificPart() {
        defineSchemeSpecificPart();
        return this.schemeSpecificPart;
    }

    public String getSchemeSpecificPart() {
        if (this.decodedSchemeSpecificPart == null) {
            this.decodedSchemeSpecificPart = decode(getRawSchemeSpecificPart());
        }
        return this.decodedSchemeSpecificPart;
    }

    public String getRawAuthority() {
        return this.authority;
    }

    public String getAuthority() {
        if (this.decodedAuthority == null) {
            this.decodedAuthority = decode(this.authority);
        }
        return this.decodedAuthority;
    }

    public String getRawUserInfo() {
        return this.userInfo;
    }

    public String getUserInfo() {
        if (this.decodedUserInfo == null && this.userInfo != null) {
            this.decodedUserInfo = decode(this.userInfo);
        }
        return this.decodedUserInfo;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    public String getRawPath() {
        return this.path;
    }

    public String getPath() {
        if (this.decodedPath == null && this.path != null) {
            this.decodedPath = decode(this.path);
        }
        return this.decodedPath;
    }

    public String getRawQuery() {
        return this.query;
    }

    public String getQuery() {
        if (this.decodedQuery == null && this.query != null) {
            this.decodedQuery = decode(this.query);
        }
        return this.decodedQuery;
    }

    public String getRawFragment() {
        return this.fragment;
    }

    public String getFragment() {
        if (this.decodedFragment == null && this.fragment != null) {
            this.decodedFragment = decode(this.fragment);
        }
        return this.decodedFragment;
    }

    public boolean equals(Object ob) {
        if (ob == this) {
            return true;
        }
        if (!(ob instanceof URI)) {
            return $assertionsDisabled;
        }
        URI that = (URI) ob;
        if (isOpaque() != that.isOpaque() || !equalIgnoringCase(this.scheme, that.scheme) || !equal(this.fragment, that.fragment)) {
            return $assertionsDisabled;
        }
        if (isOpaque()) {
            return equal(this.schemeSpecificPart, that.schemeSpecificPart);
        }
        if (!equal(this.path, that.path) || !equal(this.query, that.query)) {
            return $assertionsDisabled;
        }
        if (this.authority == that.authority) {
            return true;
        }
        if (this.host != null) {
            if (!equal(this.userInfo, that.userInfo) || !equalIgnoringCase(this.host, that.host) || this.port != that.port) {
                return $assertionsDisabled;
            }
        } else if (this.authority != null) {
            if (!equal(this.authority, that.authority)) {
                return $assertionsDisabled;
            }
        } else if (this.authority != that.authority) {
            return $assertionsDisabled;
        }
        return true;
    }

    public int hashCode() {
        int h;
        if (this.hash != 0) {
            return this.hash;
        }
        int h2 = hash(hashIgnoringCase(0, this.scheme), this.fragment);
        if (isOpaque()) {
            h = hash(h2, this.schemeSpecificPart);
        } else {
            int h3 = hash(hash(h2, this.path), this.query);
            if (this.host != null) {
                h = hashIgnoringCase(hash(h3, this.userInfo), this.host) + (this.port * 1949);
            } else {
                h = hash(h3, this.authority);
            }
        }
        this.hash = h;
        return h;
    }

    @Override // java.lang.Comparable
    public int compareTo(URI that) {
        int c = compareIgnoringCase(this.scheme, that.scheme);
        if (c != 0) {
            return c;
        }
        if (isOpaque()) {
            if (that.isOpaque()) {
                int c2 = compare(this.schemeSpecificPart, that.schemeSpecificPart);
                return c2 != 0 ? c2 : compare(this.fragment, that.fragment);
            }
            return 1;
        }
        if (that.isOpaque()) {
            return -1;
        }
        if (this.host != null && that.host != null) {
            int c3 = compare(this.userInfo, that.userInfo);
            if (c3 != 0) {
                return c3;
            }
            int c4 = compareIgnoringCase(this.host, that.host);
            if (c4 != 0) {
                return c4;
            }
            int c5 = this.port - that.port;
            if (c5 != 0) {
                return c5;
            }
        } else {
            int c6 = compare(this.authority, that.authority);
            if (c6 != 0) {
                return c6;
            }
        }
        int c7 = compare(this.path, that.path);
        if (c7 != 0) {
            return c7;
        }
        int c8 = compare(this.query, that.query);
        return c8 != 0 ? c8 : compare(this.fragment, that.fragment);
    }

    public String toString() {
        defineString();
        return this.string;
    }

    public String toASCIIString() {
        defineString();
        return encode(this.string);
    }

    private void writeObject(ObjectOutputStream os) throws IOException {
        defineString();
        os.defaultWriteObject();
    }

    private void readObject(ObjectInputStream is) throws ClassNotFoundException, IOException {
        this.port = -1;
        is.defaultReadObject();
        try {
            new Parser(this.string).parse($assertionsDisabled);
        } catch (URISyntaxException x) {
            IOException y = new InvalidObjectException("Invalid URI");
            y.initCause(x);
            throw y;
        }
    }

    private static int toLower(char c) {
        if (c >= 'A' && c <= 'Z') {
            return c + ' ';
        }
        return c;
    }

    private static int toUpper(char c) {
        if (c >= 'a' && c <= 'z') {
            return c - ' ';
        }
        return c;
    }

    private static boolean equal(String s, String t) {
        if (s == t) {
            return true;
        }
        if (s == null || t == null || s.length() != t.length()) {
            return $assertionsDisabled;
        }
        if (s.indexOf(37) < 0) {
            return s.equals(t);
        }
        int n = s.length();
        int i = 0;
        while (i < n) {
            char c = s.charAt(i);
            char d = t.charAt(i);
            if (c != '%') {
                if (c != d) {
                    return $assertionsDisabled;
                }
                i++;
            } else {
                if (d != '%') {
                    return $assertionsDisabled;
                }
                int i2 = i + 1;
                if (toLower(s.charAt(i2)) != toLower(t.charAt(i2))) {
                    return $assertionsDisabled;
                }
                int i3 = i2 + 1;
                if (toLower(s.charAt(i3)) != toLower(t.charAt(i3))) {
                    return $assertionsDisabled;
                }
                i = i3 + 1;
            }
        }
        return true;
    }

    private static boolean equalIgnoringCase(String s, String t) {
        int n;
        if (s == t) {
            return true;
        }
        if (s == null || t == null || t.length() != (n = s.length())) {
            return $assertionsDisabled;
        }
        for (int i = 0; i < n; i++) {
            if (toLower(s.charAt(i)) != toLower(t.charAt(i))) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    private static int hash(int hash, String s) {
        return s == null ? hash : s.indexOf(37) < 0 ? (hash * 127) + s.hashCode() : normalizedHash(hash, s);
    }

    private static int normalizedHash(int hash, String s) {
        int h = 0;
        int index = 0;
        while (index < s.length()) {
            char ch = s.charAt(index);
            int h2 = (h * 31) + ch;
            if (ch == '%') {
                for (int i = index + 1; i < index + 3; i++) {
                    h2 = (h2 * 31) + toUpper(s.charAt(i));
                }
                index += 2;
            }
            h = h2;
            index++;
        }
        int index2 = hash * 127;
        return index2 + h;
    }

    private static int hashIgnoringCase(int hash, String s) {
        if (s == null) {
            return hash;
        }
        int h = hash;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            h = (h * 31) + toLower(s.charAt(i));
        }
        return h;
    }

    private static int compare(String s, String t) {
        if (s == t) {
            return 0;
        }
        if (s != null) {
            if (t != null) {
                return s.compareTo(t);
            }
            return 1;
        }
        return -1;
    }

    private static int compareIgnoringCase(String s, String t) {
        if (s == t) {
            return 0;
        }
        if (s != null) {
            if (t != null) {
                int sn = s.length();
                int tn = t.length();
                int n = sn < tn ? sn : tn;
                for (int i = 0; i < n; i++) {
                    int c = toLower(s.charAt(i)) - toLower(t.charAt(i));
                    if (c != 0) {
                        return c;
                    }
                }
                int i2 = sn - tn;
                return i2;
            }
            return 1;
        }
        return -1;
    }

    private static void checkPath(String s, String scheme, String path) throws URISyntaxException {
        if (scheme != null && path != null && path.length() > 0 && path.charAt(0) != '/') {
            throw new URISyntaxException(s, "Relative path in absolute URI");
        }
    }

    private void appendAuthority(StringBuffer sb, String authority, String userInfo, String host, int port) {
        boolean needBrackets = $assertionsDisabled;
        if (host != null) {
            sb.append("//");
            if (userInfo != null) {
                sb.append(quote(userInfo, L_USERINFO, H_USERINFO));
                sb.append('@');
            }
            if (host.indexOf(58) >= 0 && !host.startsWith("[") && !host.endsWith("]")) {
                needBrackets = true;
            }
            if (needBrackets) {
                sb.append('[');
            }
            sb.append(host);
            if (needBrackets) {
                sb.append(']');
            }
            if (port != -1) {
                sb.append(':');
                sb.append(port);
                return;
            }
            return;
        }
        if (authority != null) {
            sb.append("//");
            if (authority.startsWith("[")) {
                int end = authority.indexOf("]");
                String doquote = authority;
                String dontquote = String.EMPTY;
                if (end != -1 && authority.indexOf(":") != -1) {
                    if (end != authority.length()) {
                        dontquote = authority.substring(0, end + 1);
                        doquote = authority.substring(end + 1);
                    } else {
                        dontquote = authority;
                        doquote = String.EMPTY;
                    }
                }
                sb.append(dontquote);
                sb.append(quote(doquote, L_REG_NAME | L_SERVER, H_REG_NAME | H_SERVER));
                return;
            }
            sb.append(quote(authority, L_REG_NAME | L_SERVER, H_REG_NAME | H_SERVER));
        }
    }

    private void appendSchemeSpecificPart(StringBuffer sb, String opaquePart, String authority, String userInfo, String host, int port, String path, String query) {
        String dontquote;
        String doquote;
        if (opaquePart != null) {
            if (opaquePart.startsWith("//[")) {
                int end = opaquePart.indexOf("]");
                if (end != -1 && opaquePart.indexOf(":") != -1) {
                    if (end == opaquePart.length()) {
                        dontquote = opaquePart;
                        doquote = String.EMPTY;
                    } else {
                        dontquote = opaquePart.substring(0, end + 1);
                        doquote = opaquePart.substring(end + 1);
                    }
                    sb.append(dontquote);
                    sb.append(quote(doquote, L_URIC, H_URIC));
                    return;
                }
                return;
            }
            sb.append(quote(opaquePart, L_URIC, H_URIC));
            return;
        }
        appendAuthority(sb, authority, userInfo, host, port);
        if (path != null) {
            sb.append(quote(path, L_PATH, H_PATH));
        }
        if (query != null) {
            sb.append('?');
            sb.append(quote(query, L_URIC, H_URIC));
        }
    }

    private void appendFragment(StringBuffer sb, String fragment) {
        if (fragment != null) {
            sb.append('#');
            sb.append(quote(fragment, L_URIC, H_URIC));
        }
    }

    private String toString(String scheme, String opaquePart, String authority, String userInfo, String host, int port, String path, String query, String fragment) {
        StringBuffer sb = new StringBuffer();
        if (scheme != null) {
            sb.append(scheme);
            sb.append(':');
        }
        appendSchemeSpecificPart(sb, opaquePart, authority, userInfo, host, port, path, query);
        appendFragment(sb, fragment);
        return sb.toString();
    }

    private void defineSchemeSpecificPart() {
        if (this.schemeSpecificPart != null) {
            return;
        }
        StringBuffer sb = new StringBuffer();
        appendSchemeSpecificPart(sb, null, getAuthority(), getUserInfo(), this.host, this.port, getPath(), getQuery());
        if (sb.length() == 0) {
            return;
        }
        this.schemeSpecificPart = sb.toString();
    }

    private void defineString() {
        if (this.string != null) {
            return;
        }
        StringBuffer sb = new StringBuffer();
        if (this.scheme != null) {
            sb.append(this.scheme);
            sb.append(':');
        }
        if (isOpaque()) {
            sb.append(this.schemeSpecificPart);
        } else {
            if (this.host != null) {
                sb.append("//");
                if (this.userInfo != null) {
                    sb.append(this.userInfo);
                    sb.append('@');
                }
                boolean needBrackets = (this.host.indexOf(58) < 0 || this.host.startsWith("[") || this.host.endsWith("]")) ? $assertionsDisabled : true;
                if (needBrackets) {
                    sb.append('[');
                }
                sb.append(this.host);
                if (needBrackets) {
                    sb.append(']');
                }
                if (this.port != -1) {
                    sb.append(':');
                    sb.append(this.port);
                }
            } else if (this.authority != null) {
                sb.append("//");
                sb.append(this.authority);
            }
            if (this.path != null) {
                sb.append(this.path);
            }
            if (this.query != null) {
                sb.append('?');
                sb.append(this.query);
            }
        }
        if (this.fragment != null) {
            sb.append('#');
            sb.append(this.fragment);
        }
        this.string = sb.toString();
    }

    private static String resolvePath(String base, String child, boolean absolute) {
        int i = base.lastIndexOf(47);
        int cn = child.length();
        String path = String.EMPTY;
        if (cn == 0) {
            if (i >= 0) {
                path = base.substring(0, i + 1);
            }
        } else {
            StringBuffer sb = new StringBuffer(base.length() + cn);
            if (i >= 0) {
                sb.append(base.substring(0, i + 1));
            }
            sb.append(child);
            path = sb.toString();
        }
        String np = normalize(path, true);
        return np;
    }

    private static URI resolve(URI base, URI child) {
        if (child.isOpaque() || base.isOpaque()) {
            return child;
        }
        if (child.scheme == null && child.authority == null && child.path.equals(String.EMPTY) && child.fragment != null && child.query == null) {
            if (base.fragment != null && child.fragment.equals(base.fragment)) {
                return base;
            }
            URI ru = new URI();
            ru.scheme = base.scheme;
            ru.authority = base.authority;
            ru.userInfo = base.userInfo;
            ru.host = base.host;
            ru.port = base.port;
            ru.path = base.path;
            ru.fragment = child.fragment;
            ru.query = base.query;
            return ru;
        }
        if (child.scheme != null) {
            return child;
        }
        URI ru2 = new URI();
        ru2.scheme = base.scheme;
        ru2.query = child.query;
        ru2.fragment = child.fragment;
        if (child.authority == null) {
            ru2.authority = base.authority;
            ru2.host = base.host;
            ru2.userInfo = base.userInfo;
            ru2.port = base.port;
            if (child.path == null || child.path.isEmpty()) {
                ru2.path = base.path;
                ru2.query = child.query != null ? child.query : base.query;
            } else if (child.path.length() > 0 && child.path.charAt(0) == '/') {
                ru2.path = normalize(child.path, true);
            } else {
                ru2.path = resolvePath(base.path, child.path, base.isAbsolute());
            }
        } else {
            ru2.authority = child.authority;
            ru2.host = child.host;
            ru2.userInfo = child.userInfo;
            ru2.host = child.host;
            ru2.port = child.port;
            ru2.path = child.path;
        }
        return ru2;
    }

    private static URI normalize(URI u) {
        if (u.isOpaque() || u.path == null || u.path.length() == 0) {
            return u;
        }
        String np = normalize(u.path);
        if (np == u.path) {
            return u;
        }
        URI v = new URI();
        v.scheme = u.scheme;
        v.fragment = u.fragment;
        v.authority = u.authority;
        v.userInfo = u.userInfo;
        v.host = u.host;
        v.port = u.port;
        v.path = np;
        v.query = u.query;
        return v;
    }

    private static URI relativize(URI base, URI child) {
        if (child.isOpaque() || base.isOpaque()) {
            return child;
        }
        if (!equalIgnoringCase(base.scheme, child.scheme) || !equal(base.authority, child.authority)) {
            return child;
        }
        String bp = normalize(base.path);
        String cp = normalize(child.path);
        if (!bp.equals(cp)) {
            if (bp.indexOf(47) != -1) {
                bp = bp.substring(0, bp.lastIndexOf(47) + 1);
            }
            if (!cp.startsWith(bp)) {
                return child;
            }
        }
        URI v = new URI();
        v.path = cp.substring(bp.length());
        v.query = child.query;
        v.fragment = child.fragment;
        return v;
    }

    private static int needsNormalization(String path) {
        int ns = 0;
        int end = path.length() - 1;
        int p = 0;
        while (p <= end && path.charAt(p) == '/') {
            p++;
        }
        boolean normal = p > 1 ? $assertionsDisabled : true;
        while (p <= end) {
            if (path.charAt(p) == '.' && (p == end || path.charAt(p + 1) == '/' || (path.charAt(p + 1) == '.' && (p + 1 == end || path.charAt(p + 2) == '/')))) {
                normal = $assertionsDisabled;
            }
            ns++;
            while (true) {
                if (p <= end) {
                    int p2 = p + 1;
                    if (path.charAt(p) == 47) {
                        p = p2;
                        while (p <= end && path.charAt(p) == '/') {
                            normal = $assertionsDisabled;
                            p++;
                        }
                    } else {
                        p = p2;
                    }
                }
            }
        }
        if (normal) {
            return -1;
        }
        return ns;
    }

    private static void split(char[] path, int[] segs) {
        int end = path.length - 1;
        int p = 0;
        int p2 = 0;
        while (p <= end && path[p] == '/') {
            path[p] = 0;
            p++;
        }
        while (p <= end) {
            int i = p2 + 1;
            segs[p2] = p;
            p++;
            while (true) {
                if (p > end) {
                    p2 = i;
                    break;
                }
                int p3 = p + 1;
                if (path[p] == '/') {
                    path[p3 - 1] = 0;
                    p = p3;
                    while (p <= end && path[p] == '/') {
                        path[p] = 0;
                        p++;
                    }
                    p2 = i;
                } else {
                    p = p3;
                }
            }
        }
        if (p2 != segs.length) {
            throw new InternalError();
        }
    }

    private static int join(char[] path, int[] segs) {
        int end = path.length - 1;
        int p = 0;
        if (path[0] == 0) {
            int p2 = 0 + 1;
            path[0] = '/';
            p = p2;
        }
        for (int q : segs) {
            if (q != -1) {
                if (p == q) {
                    while (p <= end && path[p] != 0) {
                        p++;
                    }
                    if (p <= end) {
                        path[p] = '/';
                        p++;
                    }
                } else if (p < q) {
                    while (q <= end && path[q] != 0) {
                        path[p] = path[q];
                        p++;
                        q++;
                    }
                    if (q <= end) {
                        path[p] = '/';
                        p++;
                    }
                } else {
                    throw new InternalError();
                }
            }
        }
        return p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        r4 = 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void removeDots(char[] r10, int[] r11, boolean r12) {
        /*
            int r0 = r11.length
            int r1 = r10.length
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
        L5:
            if (r3 >= r0) goto L6c
            r4 = 0
        L8:
            r5 = r11[r3]
            char r6 = r10[r5]
            r7 = 46
            if (r6 != r7) goto L2e
            if (r5 != r1) goto L14
            r4 = 1
            goto L33
        L14:
            int r6 = r5 + 1
            char r6 = r10[r6]
            if (r6 != 0) goto L1c
            r4 = 1
            goto L33
        L1c:
            int r6 = r5 + 1
            char r6 = r10[r6]
            if (r6 != r7) goto L2e
            int r6 = r5 + 1
            if (r6 == r1) goto L2c
            int r6 = r5 + 2
            char r6 = r10[r6]
            if (r6 != 0) goto L2e
        L2c:
            r4 = 2
            goto L33
        L2e:
            int r3 = r3 + 1
            if (r3 < r0) goto L8
        L33:
            if (r3 > r0) goto L6c
            if (r4 != 0) goto L38
            goto L6c
        L38:
            r5 = -1
            if (r4 != r2) goto L3e
            r11[r3] = r5
            goto L69
        L3e:
            int r6 = r3 + (-1)
        L40:
            if (r6 < 0) goto L4a
            r8 = r11[r6]
            if (r8 == r5) goto L47
            goto L4a
        L47:
            int r6 = r6 + (-1)
            goto L40
        L4a:
            if (r6 < 0) goto L63
            r8 = r11[r6]
            char r9 = r10[r8]
            if (r9 != r7) goto L5e
            int r9 = r8 + 1
            char r9 = r10[r9]
            if (r9 != r7) goto L5e
            int r7 = r8 + 2
            char r7 = r10[r7]
            if (r7 == 0) goto L68
        L5e:
            r11[r3] = r5
            r11[r6] = r5
            goto L68
        L63:
            if (r12 == 0) goto L68
            r11[r3] = r5
            goto L69
        L68:
        L69:
            int r3 = r3 + 1
            goto L5
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: java.net.URI.removeDots(char[], int[], boolean):void");
    }

    private static void maybeAddLeadingDot(char[] path, int[] segs) {
        if (path[0] == 0) {
            return;
        }
        int ns = segs.length;
        int f = 0;
        while (f < ns && segs[f] < 0) {
            f++;
        }
        if (f >= ns || f == 0) {
            return;
        }
        int p = segs[f];
        while (p < path.length && path[p] != ':' && path[p] != 0) {
            p++;
        }
        if (p < path.length && path[p] != 0) {
            path[0] = '.';
            path[1] = 0;
            segs[0] = 0;
        }
    }

    private static String normalize(String ps) {
        return normalize(ps, $assertionsDisabled);
    }

    private static String normalize(String ps, boolean removeLeading) {
        int ns = needsNormalization(ps);
        if (ns < 0) {
            return ps;
        }
        char[] path = ps.toCharArray();
        int[] segs = new int[ns];
        split(path, segs);
        removeDots(path, segs, removeLeading);
        maybeAddLeadingDot(path, segs);
        String s = new String(path, 0, join(path, segs));
        if (s.equals(ps)) {
            return ps;
        }
        return s;
    }

    private static long lowMask(String chars) {
        int n = chars.length();
        long m = 0;
        for (int i = 0; i < n; i++) {
            char c = chars.charAt(i);
            if (c < '@') {
                m |= L_ESCAPED << c;
            }
        }
        return m;
    }

    private static long highMask(String chars) {
        int n = chars.length();
        long m = 0;
        for (int i = 0; i < n; i++) {
            char c = chars.charAt(i);
            if (c >= '@' && c < 128) {
                m |= L_ESCAPED << (c - '@');
            }
        }
        return m;
    }

    private static long lowMask(char first, char last) {
        long m = 0;
        int f = Math.max(Math.min((int) first, 63), 0);
        int l = Math.max(Math.min((int) last, 63), 0);
        for (int i = f; i <= l; i++) {
            m |= L_ESCAPED << i;
        }
        return m;
    }

    private static long highMask(char first, char last) {
        long m = 0;
        int f = Math.max(Math.min((int) first, 127), 64) - 64;
        int l = Math.max(Math.min((int) last, 127), 64) - 64;
        for (int i = f; i <= l; i++) {
            m |= L_ESCAPED << i;
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean match(char c, long lowMask, long highMask) {
        if (c == 0) {
            return $assertionsDisabled;
        }
        if (c < '@') {
            if (((L_ESCAPED << c) & lowMask) == 0) {
                return $assertionsDisabled;
            }
            return true;
        }
        if (c >= 128 || ((L_ESCAPED << (c - 64)) & highMask) == 0) {
            return $assertionsDisabled;
        }
        return true;
    }

    private static void appendEscape(StringBuffer sb, byte b) {
        sb.append('%');
        sb.append(hexDigits[(b >> 4) & 15]);
        sb.append(hexDigits[(b >> 0) & 15]);
    }

    private static void appendEncoded(StringBuffer sb, char c) {
        ByteBuffer bb = null;
        try {
            bb = ThreadLocalCoders.encoderFor("UTF-8").encode(CharBuffer.wrap(String.EMPTY + c));
        } catch (CharacterCodingException e) {
        }
        while (bb.hasRemaining()) {
            int b = bb.get() & Character.DIRECTIONALITY_UNDEFINED;
            if (b >= 128) {
                appendEscape(sb, (byte) b);
            } else {
                sb.append((char) b);
            }
        }
    }

    private static String quote(String s, long lowMask, long highMask) {
        s.length();
        StringBuffer sb = null;
        boolean allowNonASCII = (L_ESCAPED & lowMask) != 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 128) {
                if (!match(c, lowMask, highMask)) {
                    if (sb == null) {
                        sb = new StringBuffer();
                        sb.append(s.substring(0, i));
                    }
                    appendEscape(sb, (byte) c);
                } else if (sb != null) {
                    sb.append(c);
                }
            } else if (allowNonASCII && (Character.isSpaceChar(c) || Character.isISOControl(c))) {
                if (sb == null) {
                    sb = new StringBuffer();
                    sb.append(s.substring(0, i));
                }
                appendEncoded(sb, c);
            } else if (sb != null) {
                sb.append(c);
            }
        }
        return sb == null ? s : sb.toString();
    }

    private static String encode(String s) {
        int n = s.length();
        if (n == 0) {
            return s;
        }
        int i = 0;
        while (s.charAt(i) < 128) {
            i++;
            if (i >= n) {
                return s;
            }
        }
        String ns = Normalizer.normalize(s, Normalizer.Form.NFC);
        ByteBuffer bb = null;
        try {
            bb = ThreadLocalCoders.encoderFor("UTF-8").encode(CharBuffer.wrap(ns));
        } catch (CharacterCodingException e) {
        }
        StringBuffer sb = new StringBuffer();
        while (bb.hasRemaining()) {
            int b = bb.get() & Character.DIRECTIONALITY_UNDEFINED;
            if (b >= 128) {
                appendEscape(sb, (byte) b);
            } else {
                sb.append((char) b);
            }
        }
        return sb.toString();
    }

    private static int decode(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return (c - 'a') + 10;
        }
        if (c >= 'A' && c <= 'F') {
            return (c - 'A') + 10;
        }
        return -1;
    }

    private static byte decode(char c1, char c2) {
        return (byte) (((decode(c1) & 15) << 4) | ((decode(c2) & 15) << 0));
    }

    private static String decode(String s) {
        if (s == null) {
            return s;
        }
        int n = s.length();
        if (n == 0) {
            return s;
        }
        if (s.indexOf(37) < 0) {
            return s;
        }
        StringBuffer sb = new StringBuffer(n);
        ByteBuffer bb = ByteBuffer.allocate(n);
        CharBuffer cb = CharBuffer.allocate(n);
        CharsetDecoder dec = ThreadLocalCoders.decoderFor("UTF-8").onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
        char c = s.charAt(0);
        boolean betweenBrackets = $assertionsDisabled;
        int i = 0;
        while (i < n) {
            if (c == '[') {
                betweenBrackets = true;
            } else if (betweenBrackets && c == ']') {
                betweenBrackets = $assertionsDisabled;
            }
            if (c != '%' || betweenBrackets) {
                sb.append(c);
                i++;
                if (i >= n) {
                    break;
                }
                c = s.charAt(i);
            } else {
                bb.clear();
                do {
                    int i2 = i + 1;
                    char charAt = s.charAt(i2);
                    int i3 = i2 + 1;
                    bb.put(decode(charAt, s.charAt(i3)));
                    i = i3 + 1;
                    if (i >= n) {
                        break;
                    }
                    c = s.charAt(i);
                } while (c == '%');
                bb.flip();
                cb.clear();
                dec.reset();
                dec.decode(bb, cb, true);
                dec.flush(cb);
                sb.append(cb.flip().toString());
            }
        }
        return sb.toString();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class Parser {
        private String input;
        private boolean requireServerAuthority = URI.$assertionsDisabled;
        private int ipv6byteCount = 0;

        Parser(String s) {
            this.input = s;
            URI.this.string = s;
        }

        private void fail(String reason) throws URISyntaxException {
            throw new URISyntaxException(this.input, reason);
        }

        private void fail(String reason, int p) throws URISyntaxException {
            throw new URISyntaxException(this.input, reason, p);
        }

        private void failExpecting(String expected, int p) throws URISyntaxException {
            fail("Expected " + expected, p);
        }

        private void failExpecting(String expected, String prior, int p) throws URISyntaxException {
            fail("Expected " + expected + " following " + prior, p);
        }

        private String substring(int start, int end) {
            return this.input.substring(start, end);
        }

        private char charAt(int p) {
            return this.input.charAt(p);
        }

        private boolean at(int start, int end, char c) {
            if (start >= end || charAt(start) != c) {
                return URI.$assertionsDisabled;
            }
            return true;
        }

        private boolean at(int start, int end, String s) {
            int p = start;
            int sn = s.length();
            if (sn > end - p) {
                return URI.$assertionsDisabled;
            }
            int i = 0;
            while (i < sn) {
                int p2 = p + 1;
                if (charAt(p) != s.charAt(i)) {
                    break;
                }
                i++;
                p = p2;
            }
            if (i == sn) {
                return true;
            }
            return URI.$assertionsDisabled;
        }

        private int scan(int start, int end, char c) {
            if (start < end && charAt(start) == c) {
                return start + 1;
            }
            return start;
        }

        private int scan(int start, int end, String err, String stop) {
            int p = start;
            while (p < end) {
                char c = charAt(p);
                if (err.indexOf(c) >= 0) {
                    return -1;
                }
                if (stop.indexOf(c) >= 0) {
                    break;
                }
                p++;
            }
            return p;
        }

        private int scanEscape(int start, int n, char first) throws URISyntaxException {
            if (first != '%') {
                if (first > 128 && !Character.isSpaceChar(first) && !Character.isISOControl(first)) {
                    return start + 1;
                }
            } else if (start + 3 > n || !URI.match(charAt(start + 1), URI.L_HEX, URI.H_HEX) || !URI.match(charAt(start + 2), URI.L_HEX, URI.H_HEX)) {
                fail("Malformed escape pair", start);
            } else {
                return start + 3;
            }
            return start;
        }

        private int scan(int start, int n, long lowMask, long highMask) throws URISyntaxException {
            int q;
            int p = start;
            while (p < n) {
                char c = charAt(p);
                if (URI.match(c, lowMask, highMask)) {
                    p++;
                } else {
                    if ((URI.L_ESCAPED & lowMask) == 0 || (q = scanEscape(p, n, c)) <= p) {
                        break;
                    }
                    p = q;
                }
            }
            return p;
        }

        private void checkChars(int start, int end, long lowMask, long highMask, String what) throws URISyntaxException {
            int p = scan(start, end, lowMask, highMask);
            if (p < end) {
                fail("Illegal character in " + what, p);
            }
        }

        private void checkChar(int p, long lowMask, long highMask, String what) throws URISyntaxException {
            checkChars(p, p + 1, lowMask, highMask, what);
        }

        void parse(boolean rsa) throws URISyntaxException {
            int p;
            int ssp;
            this.requireServerAuthority = rsa;
            int n = this.input.length();
            int p2 = scan(0, n, "/?#", ":");
            if (p2 >= 0 && at(p2, n, ':')) {
                if (p2 == 0) {
                    failExpecting("scheme name", 0);
                }
                checkChar(0, 0L, URI.H_ALPHA, "scheme name");
                checkChars(1, p2, URI.L_SCHEME, URI.H_SCHEME, "scheme name");
                URI.this.scheme = substring(0, p2);
                int p3 = p2 + 1;
                if (at(p3, n, '/')) {
                    p = parseHierarchical(p3, n);
                    ssp = p3;
                } else {
                    int q = scan(p3, n, String.EMPTY, "#");
                    if (q <= p3) {
                        failExpecting("scheme-specific part", p3);
                    }
                    checkChars(p3, q, URI.L_URIC, URI.H_URIC, "opaque part");
                    p = q;
                    ssp = p3;
                }
            } else {
                p = parseHierarchical(0, n);
                ssp = 0;
            }
            URI.this.schemeSpecificPart = substring(ssp, p);
            if (at(p, n, '#')) {
                checkChars(p + 1, n, URI.L_URIC, URI.H_URIC, "fragment");
                URI.this.fragment = substring(p + 1, n);
                p = n;
            }
            if (p < n) {
                fail("end of URI", p);
            }
        }

        private int parseHierarchical(int start, int n) throws URISyntaxException {
            int p = start;
            if (at(p, n, '/') && at(p + 1, n, '/')) {
                p += 2;
                int q = scan(p, n, String.EMPTY, "/?#");
                if (q > p) {
                    p = parseAuthority(p, q);
                } else if (q >= n) {
                    failExpecting("authority", p);
                }
            }
            int q2 = scan(p, n, String.EMPTY, "?#");
            checkChars(p, q2, URI.L_PATH, URI.H_PATH, "path");
            URI.this.path = substring(p, q2);
            if (!at(q2, n, '?')) {
                return q2;
            }
            int p2 = q2 + 1;
            int q3 = scan(p2, n, String.EMPTY, "#");
            checkChars(p2, q3, URI.L_URIC, URI.H_URIC, "query");
            URI.this.query = substring(p2, q3);
            return q3;
        }

        private int parseAuthority(int start, int n) throws URISyntaxException {
            boolean serverChars;
            int q = start;
            URISyntaxException ex = null;
            if (scan(start, n, String.EMPTY, "]") > start) {
                serverChars = scan(start, n, URI.L_SERVER_PERCENT, URI.H_SERVER_PERCENT) == n;
            } else {
                serverChars = scan(start, n, URI.L_SERVER, URI.H_SERVER) == n;
            }
            boolean regChars = scan(start, n, URI.L_REG_NAME, URI.H_REG_NAME) == n;
            if (regChars && !serverChars) {
                URI.this.authority = substring(start, n);
                return n;
            }
            if (serverChars) {
                try {
                    q = parseServer(start, n);
                    if (q < n) {
                        failExpecting("end of authority", q);
                    }
                    URI.this.authority = substring(start, n);
                } catch (URISyntaxException x) {
                    URI.this.userInfo = null;
                    URI.this.host = null;
                    URI.this.port = -1;
                    if (this.requireServerAuthority) {
                        throw x;
                    }
                    ex = x;
                    q = start;
                }
            }
            if (q < n) {
                if (regChars) {
                    URI.this.authority = substring(start, n);
                } else {
                    if (ex != null) {
                        throw ex;
                    }
                    fail("Illegal character in authority", q);
                }
            }
            return n;
        }

        private int parseServer(int start, int n) throws URISyntaxException {
            int q;
            int p;
            int p2 = start;
            int q2 = scan(p2, n, "/?#", "@");
            if (q2 >= p2 && at(q2, n, '@')) {
                checkChars(p2, q2, URI.L_USERINFO, URI.H_USERINFO, "user info");
                URI.this.userInfo = substring(p2, q2);
                p2 = q2 + 1;
            }
            if (at(p2, n, '[')) {
                p = p2 + 1;
                int q3 = scan(p, n, "/?#", "]");
                if (q3 > p && at(q3, n, ']')) {
                    int r = scan(p, q3, String.EMPTY, "%");
                    if (r > p) {
                        parseIPv6Reference(p, r);
                        if (r + 1 == q3) {
                            fail("scope id expected");
                        }
                        checkChars(r + 1, q3, URI.L_SCOPE_ID, URI.H_SCOPE_ID, "scope id");
                    } else {
                        parseIPv6Reference(p, q3);
                    }
                    URI.this.host = substring(p - 1, q3 + 1);
                    p = q3 + 1;
                } else {
                    failExpecting("closing bracket for IPv6 address", q3);
                }
            } else {
                int q4 = parseIPv4Address(p2, n);
                if (q4 > p2) {
                    q = q4;
                } else {
                    q = parseHostname(p2, n);
                }
                p = q;
            }
            if (at(p, n, ':')) {
                int p3 = p + 1;
                int q5 = scan(p3, n, String.EMPTY, "/");
                if (q5 <= p3) {
                    p = p3;
                } else {
                    checkChars(p3, q5, URI.L_DIGIT, 0L, "port number");
                    try {
                        URI.this.port = Integer.parseInt(substring(p3, q5));
                    } catch (NumberFormatException e) {
                        fail("Malformed port number", p3);
                    }
                    p = q5;
                }
            }
            if (p < n) {
                failExpecting("port number", p);
            }
            return p;
        }

        private int scanByte(int start, int n) throws URISyntaxException {
            int q = scan(start, n, URI.L_DIGIT, 0L);
            if (q <= start) {
                return q;
            }
            if (Integer.parseInt(substring(start, q)) > 255) {
                return start;
            }
            return q;
        }

        private int scanIPv4Address(int start, int n, boolean strict) throws URISyntaxException {
            int m = scan(start, n, URI.L_DIGIT | URI.L_DOT, URI.H_DOT | 0);
            if (m <= start || (strict && m != n)) {
                return -1;
            }
            int scanByte = scanByte(start, m);
            int q = scanByte;
            if (scanByte > start) {
                int scan = scan(q, m, '.');
                q = scan;
                if (scan > q) {
                    int scanByte2 = scanByte(q, m);
                    q = scanByte2;
                    if (scanByte2 > q) {
                        int scan2 = scan(q, m, '.');
                        q = scan2;
                        if (scan2 > q) {
                            int scanByte3 = scanByte(q, m);
                            q = scanByte3;
                            if (scanByte3 > q) {
                                int scan3 = scan(q, m, '.');
                                q = scan3;
                                if (scan3 > q) {
                                    int scanByte4 = scanByte(q, m);
                                    q = scanByte4;
                                    if (scanByte4 > q && q >= m) {
                                        return q;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            fail("Malformed IPv4 address", q);
            return -1;
        }

        private int takeIPv4Address(int start, int n, String expected) throws URISyntaxException {
            int p = scanIPv4Address(start, n, true);
            if (p <= start) {
                failExpecting(expected, start);
            }
            return p;
        }

        private int parseIPv4Address(int start, int n) {
            try {
                int p = scanIPv4Address(start, n, URI.$assertionsDisabled);
                if (p > start && p < n && charAt(p) != ':') {
                    p = -1;
                }
                if (p > start) {
                    URI.this.host = substring(start, p);
                }
                return p;
            } catch (NumberFormatException e) {
                return -1;
            } catch (URISyntaxException e2) {
                return -1;
            }
        }

        private int parseHostname(int start, int n) throws URISyntaxException {
            int p = start;
            int l = -1;
            do {
                int q = scan(p, n, URI.L_ALPHANUM, URI.H_ALPHANUM);
                if (q <= p) {
                    break;
                }
                l = p;
                if (q > p) {
                    p = q;
                    int q2 = scan(p, n, URI.L_ALPHANUM | URI.L_DASH | URI.L_UNDERSCORE, URI.H_UNDERSCORE | URI.H_ALPHANUM | URI.H_DASH);
                    if (q2 > p) {
                        if (charAt(q2 - 1) == '-') {
                            fail("Illegal character in hostname", q2 - 1);
                        }
                        p = q2;
                    }
                }
                int q3 = scan(p, n, '.');
                if (q3 <= p) {
                    break;
                }
                p = q3;
            } while (p < n);
            if (p < n && !at(p, n, ':')) {
                fail("Illegal character in hostname", p);
            }
            if (l < 0) {
                failExpecting("hostname", start);
            }
            if (l > start && !URI.match(charAt(l), 0L, URI.H_ALPHA)) {
                fail("Illegal character in hostname", l);
            }
            URI.this.host = substring(start, p);
            return p;
        }

        private int parseIPv6Reference(int start, int n) throws URISyntaxException {
            int p = start;
            boolean compressedZeros = URI.$assertionsDisabled;
            int q = scanHexSeq(p, n);
            if (q > p) {
                p = q;
                if (at(p, n, "::")) {
                    compressedZeros = true;
                    p = scanHexPost(p + 2, n);
                } else if (at(p, n, ':')) {
                    p = takeIPv4Address(p + 1, n, "IPv4 address");
                    this.ipv6byteCount += 4;
                }
            } else if (at(p, n, "::")) {
                compressedZeros = true;
                p = scanHexPost(p + 2, n);
            }
            if (p < n) {
                fail("Malformed IPv6 address", start);
            }
            if (this.ipv6byteCount > 16) {
                fail("IPv6 address too long", start);
            }
            if (!compressedZeros && this.ipv6byteCount < 16) {
                fail("IPv6 address too short", start);
            }
            if (compressedZeros && this.ipv6byteCount == 16) {
                fail("Malformed IPv6 address", start);
            }
            return p;
        }

        private int scanHexPost(int start, int n) throws URISyntaxException {
            if (start == n) {
                return start;
            }
            int q = scanHexSeq(start, n);
            if (q > start) {
                if (!at(q, n, ':')) {
                    return q;
                }
                int p = q + 1;
                int p2 = takeIPv4Address(p, n, "hex digits or IPv4 address");
                this.ipv6byteCount += 4;
                return p2;
            }
            int p3 = takeIPv4Address(start, n, "hex digits or IPv4 address");
            this.ipv6byteCount += 4;
            return p3;
        }

        private int scanHexSeq(int start, int n) throws URISyntaxException {
            int q = scan(start, n, URI.L_HEX, URI.H_HEX);
            if (q <= start || at(q, n, '.')) {
                return -1;
            }
            if (q > start + 4) {
                fail("IPv6 hexadecimal digit sequence too long", start);
            }
            this.ipv6byteCount += 2;
            int p = q;
            while (p < n && at(p, n, ':') && !at(p + 1, n, ':')) {
                int p2 = p + 1;
                int q2 = scan(p2, n, URI.L_HEX, URI.H_HEX);
                if (q2 <= p2) {
                    failExpecting("digits for an IPv6 address", p2);
                }
                if (at(q2, n, '.')) {
                    return p2 - 1;
                }
                if (q2 > p2 + 4) {
                    fail("IPv6 hexadecimal digit sequence too long", p2);
                }
                this.ipv6byteCount += 2;
                p = q2;
            }
            return p;
        }
    }
}

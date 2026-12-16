package gov.nist.javax.sip.parser;

import gov.nist.core.HostNameParser;
import gov.nist.core.HostPort;
import gov.nist.core.NameValue;
import gov.nist.core.NameValueList;
import gov.nist.core.Separators;
import gov.nist.core.Token;
import gov.nist.javax.sip.address.GenericURI;
import gov.nist.javax.sip.address.SipUri;
import gov.nist.javax.sip.address.TelURLImpl;
import gov.nist.javax.sip.address.TelephoneNumber;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class URLParser extends Parser {
    public URLParser(String url) {
        this.lexer = new Lexer("sip_urlLexer", url);
    }

    public URLParser(Lexer lexer) {
        this.lexer = lexer;
        this.lexer.selectLexer("sip_urlLexer");
    }

    protected static boolean isMark(char next) {
        switch (next) {
            case '!':
            case '\'':
            case '(':
            case ')':
            case '*':
            case '-':
            case '.':
            case '_':
            case '~':
                return true;
            default:
                return false;
        }
    }

    protected static boolean isUnreserved(char next) {
        return Lexer.isAlphaDigit(next) || isMark(next);
    }

    protected static boolean isReservedNoSlash(char next) {
        switch (next) {
            case '$':
            case '&':
            case '+':
            case ',':
            case ':':
            case ';':
            case '?':
            case '@':
                return true;
            default:
                return false;
        }
    }

    protected static boolean isUserUnreserved(char la) {
        switch (la) {
            case '#':
            case '$':
            case '&':
            case '+':
            case ',':
            case '/':
            case ';':
            case '=':
            case '?':
                return true;
            default:
                return false;
        }
    }

    protected String unreserved() throws ParseException {
        char next = this.lexer.lookAhead(0);
        if (isUnreserved(next)) {
            this.lexer.consume(1);
            return String.valueOf(next);
        }
        throw createParseException("unreserved");
    }

    protected String paramNameOrValue() throws ParseException {
        int startIdx = this.lexer.getPtr();
        while (this.lexer.hasMoreChars()) {
            char next = this.lexer.lookAhead(0);
            boolean isValidChar = false;
            switch (next) {
                case '$':
                case '&':
                case '+':
                case '/':
                case ':':
                case '[':
                case ']':
                    isValidChar = true;
                    if (!isValidChar || isUnreserved(next)) {
                        this.lexer.consume(1);
                    } else if (isEscaped()) {
                        this.lexer.consume(3);
                    } else {
                        return this.lexer.getBuffer().substring(startIdx, this.lexer.getPtr());
                    }
                    break;
                default:
                    if (!isValidChar) {
                        break;
                    }
                    this.lexer.consume(1);
            }
        }
        return this.lexer.getBuffer().substring(startIdx, this.lexer.getPtr());
    }

    private NameValue uriParam() throws ParseException {
        if (debug) {
            dbg_enter("uriParam");
        }
        try {
            String pvalue = "";
            String pname = paramNameOrValue();
            char next = this.lexer.lookAhead(0);
            boolean isFlagParam = true;
            if (next == '=') {
                this.lexer.consume(1);
                pvalue = paramNameOrValue();
                isFlagParam = false;
            }
            if (pname.length() == 0 && (pvalue == null || pvalue.length() == 0)) {
            }
            NameValue nameValue = new NameValue(pname, pvalue, isFlagParam);
            if (debug) {
                dbg_leave("uriParam");
            }
            return nameValue;
        } finally {
            if (debug) {
                dbg_leave("uriParam");
            }
        }
    }

    protected static boolean isReserved(char next) {
        switch (next) {
            case '$':
            case '&':
            case '+':
            case ',':
            case '/':
            case ':':
            case ';':
            case '=':
            case '?':
            case '@':
                return true;
            default:
                return false;
        }
    }

    protected String reserved() throws ParseException {
        char next = this.lexer.lookAhead(0);
        if (isReserved(next)) {
            this.lexer.consume(1);
            return new StringBuffer().append(next).toString();
        }
        throw createParseException("reserved");
    }

    protected boolean isEscaped() {
        try {
            if (this.lexer.lookAhead(0) != '%' || !Lexer.isHexDigit(this.lexer.lookAhead(1))) {
                return false;
            }
            if (!Lexer.isHexDigit(this.lexer.lookAhead(2))) {
                return false;
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected String escaped() throws ParseException {
        if (debug) {
            dbg_enter("escaped");
        }
        try {
            StringBuffer retval = new StringBuffer();
            char next = this.lexer.lookAhead(0);
            char next1 = this.lexer.lookAhead(1);
            char next2 = this.lexer.lookAhead(2);
            if (next == '%' && Lexer.isHexDigit(next1) && Lexer.isHexDigit(next2)) {
                this.lexer.consume(3);
                retval.append(next);
                retval.append(next1);
                retval.append(next2);
                return retval.toString();
            }
            throw createParseException("escaped");
        } finally {
            if (debug) {
                dbg_leave("escaped");
            }
        }
    }

    protected String mark() throws ParseException {
        if (debug) {
            dbg_enter("mark");
        }
        try {
            char next = this.lexer.lookAhead(0);
            if (isMark(next)) {
                this.lexer.consume(1);
                return new String(new char[]{next});
            }
            throw createParseException("mark");
        } finally {
            if (debug) {
                dbg_leave("mark");
            }
        }
    }

    protected String uric() {
        if (debug) {
            dbg_enter("uric");
        }
        try {
            char la = this.lexer.lookAhead(0);
            if (isUnreserved(la)) {
                this.lexer.consume(1);
                String charAsString = Lexer.charAsString(la);
                if (debug) {
                    dbg_leave("uric");
                }
                return charAsString;
            }
            if (isReserved(la)) {
                this.lexer.consume(1);
                String charAsString2 = Lexer.charAsString(la);
                if (debug) {
                    dbg_leave("uric");
                }
                return charAsString2;
            }
            if (!isEscaped()) {
                if (debug) {
                    dbg_leave("uric");
                }
                return null;
            }
            String retval = this.lexer.charAsString(3);
            this.lexer.consume(3);
            if (debug) {
                dbg_leave("uric");
            }
            return retval;
        } catch (Exception e) {
            if (debug) {
                dbg_leave("uric");
            }
            return null;
        } catch (Throwable th) {
            if (debug) {
                dbg_leave("uric");
            }
            throw th;
        }
    }

    protected String uricNoSlash() {
        if (debug) {
            dbg_enter("uricNoSlash");
        }
        try {
            char la = this.lexer.lookAhead(0);
            if (isEscaped()) {
                String retval = this.lexer.charAsString(3);
                this.lexer.consume(3);
                if (debug) {
                    dbg_leave("uricNoSlash");
                }
                return retval;
            }
            if (isUnreserved(la)) {
                this.lexer.consume(1);
                String charAsString = Lexer.charAsString(la);
                if (debug) {
                    dbg_leave("uricNoSlash");
                }
                return charAsString;
            }
            if (!isReservedNoSlash(la)) {
                if (debug) {
                    dbg_leave("uricNoSlash");
                }
                return null;
            }
            this.lexer.consume(1);
            String charAsString2 = Lexer.charAsString(la);
            if (debug) {
                dbg_leave("uricNoSlash");
            }
            return charAsString2;
        } catch (ParseException e) {
            if (debug) {
                dbg_leave("uricNoSlash");
            }
            return null;
        } catch (Throwable th) {
            if (debug) {
                dbg_leave("uricNoSlash");
            }
            throw th;
        }
    }

    protected String uricString() throws ParseException {
        StringBuffer retval = new StringBuffer();
        while (true) {
            String next = uric();
            if (next == null) {
                char la = this.lexer.lookAhead(0);
                if (la == '[') {
                    HostNameParser hnp = new HostNameParser(getLexer());
                    HostPort hp = hnp.hostPort(false);
                    retval.append(hp.toString());
                } else {
                    return retval.toString();
                }
            } else {
                retval.append(next);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gov.nist.javax.sip.address.GenericURI uriReference(boolean r10) throws java.text.ParseException {
        /*
            r9 = this;
            boolean r0 = gov.nist.javax.sip.parser.URLParser.debug
            java.lang.String r1 = "uriReference"
            if (r0 == 0) goto L9
            r9.dbg_enter(r1)
        L9:
            r0 = 0
            gov.nist.core.LexerCore r2 = r9.lexer
            r3 = 2
            gov.nist.core.Token[] r2 = r2.peekNextToken(r3)
            r3 = 0
            r3 = r2[r3]
            r4 = 1
            r4 = r2[r4]
            int r5 = r3.getTokenType()     // Catch: java.lang.Throwable -> L72
            r6 = 2051(0x803, float:2.874E-42)
            java.lang.String r7 = "Expecting ':'"
            r8 = 58
            if (r5 == r6) goto L5a
            int r5 = r3.getTokenType()     // Catch: java.lang.Throwable -> L72
            r6 = 2136(0x858, float:2.993E-42)
            if (r5 != r6) goto L2c
            goto L5a
        L2c:
            int r5 = r3.getTokenType()     // Catch: java.lang.Throwable -> L72
            r6 = 2105(0x839, float:2.95E-42)
            if (r5 != r6) goto L45
            int r5 = r4.getTokenType()     // Catch: java.lang.Throwable -> L72
            if (r5 != r8) goto L40
            gov.nist.javax.sip.address.TelURLImpl r5 = r9.telURL(r10)     // Catch: java.lang.Throwable -> L72
            r0 = r5
            goto L65
        L40:
            java.text.ParseException r5 = r9.createParseException(r7)     // Catch: java.lang.Throwable -> L72
            throw r5     // Catch: java.lang.Throwable -> L72
        L45:
            java.lang.String r5 = r9.uricString()     // Catch: java.lang.Throwable -> L72
            gov.nist.javax.sip.address.GenericURI r6 = new gov.nist.javax.sip.address.GenericURI     // Catch: java.text.ParseException -> L50 java.lang.Throwable -> L72
            r6.<init>(r5)     // Catch: java.text.ParseException -> L50 java.lang.Throwable -> L72
            r0 = r6
            goto L65
        L50:
            r6 = move-exception
            java.lang.String r7 = r6.getMessage()     // Catch: java.lang.Throwable -> L72
            java.text.ParseException r7 = r9.createParseException(r7)     // Catch: java.lang.Throwable -> L72
            throw r7     // Catch: java.lang.Throwable -> L72
        L5a:
            int r5 = r4.getTokenType()     // Catch: java.lang.Throwable -> L72
            if (r5 != r8) goto L6d
            gov.nist.javax.sip.address.SipUri r5 = r9.sipURL(r10)     // Catch: java.lang.Throwable -> L72
            r0 = r5
        L65:
            boolean r5 = gov.nist.javax.sip.parser.URLParser.debug
            if (r5 == 0) goto L6c
            r9.dbg_leave(r1)
        L6c:
            return r0
        L6d:
            java.text.ParseException r5 = r9.createParseException(r7)     // Catch: java.lang.Throwable -> L72
            throw r5     // Catch: java.lang.Throwable -> L72
        L72:
            r5 = move-exception
            boolean r6 = gov.nist.javax.sip.parser.URLParser.debug
            if (r6 == 0) goto L7a
            r9.dbg_leave(r1)
        L7a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.javax.sip.parser.URLParser.uriReference(boolean):gov.nist.javax.sip.address.GenericURI");
    }

    private String base_phone_number() throws ParseException {
        StringBuffer s = new StringBuffer();
        if (debug) {
            dbg_enter("base_phone_number");
        }
        int lc = 0;
        while (true) {
            try {
                if (!this.lexer.hasMoreChars()) {
                    break;
                }
                char w = this.lexer.lookAhead(0);
                if (!Lexer.isDigit(w) && w != '-' && w != '.' && w != '(' && w != ')') {
                    if (lc <= 0) {
                        throw createParseException("unexpected " + w);
                    }
                }
                this.lexer.consume(1);
                s.append(w);
                lc++;
            } finally {
                if (debug) {
                    dbg_leave("base_phone_number");
                }
            }
        }
        return s.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        return r0.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String local_number() throws java.text.ParseException {
        /*
            r6 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            boolean r1 = gov.nist.javax.sip.parser.URLParser.debug
            java.lang.String r2 = "local_number"
            if (r1 == 0) goto Le
            r6.dbg_enter(r2)
        Le:
            r1 = 0
        Lf:
            gov.nist.core.LexerCore r3 = r6.lexer     // Catch: java.lang.Throwable -> L70
            boolean r3 = r3.hasMoreChars()     // Catch: java.lang.Throwable -> L70
            if (r3 == 0) goto L64
            gov.nist.core.LexerCore r3 = r6.lexer     // Catch: java.lang.Throwable -> L70
            r4 = 0
            char r3 = r3.lookAhead(r4)     // Catch: java.lang.Throwable -> L70
            r4 = 42
            if (r3 == r4) goto L58
            r4 = 35
            if (r3 == r4) goto L58
            r4 = 45
            if (r3 == r4) goto L58
            r4 = 46
            if (r3 == r4) goto L58
            r4 = 40
            if (r3 == r4) goto L58
            r4 = 41
            if (r3 == r4) goto L58
            boolean r4 = gov.nist.javax.sip.parser.Lexer.isHexDigit(r3)     // Catch: java.lang.Throwable -> L70
            if (r4 == 0) goto L3d
            goto L58
        L3d:
            if (r1 <= 0) goto L40
            goto L64
        L40:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r4.<init>()     // Catch: java.lang.Throwable -> L70
            java.lang.String r5 = "unexepcted "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L70
            java.lang.StringBuilder r4 = r4.append(r3)     // Catch: java.lang.Throwable -> L70
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L70
            java.text.ParseException r4 = r6.createParseException(r4)     // Catch: java.lang.Throwable -> L70
            throw r4     // Catch: java.lang.Throwable -> L70
        L58:
            gov.nist.core.LexerCore r4 = r6.lexer     // Catch: java.lang.Throwable -> L70
            r5 = 1
            r4.consume(r5)     // Catch: java.lang.Throwable -> L70
            r0.append(r3)     // Catch: java.lang.Throwable -> L70
            int r1 = r1 + 1
            goto Lf
        L64:
            java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> L70
            boolean r4 = gov.nist.javax.sip.parser.URLParser.debug
            if (r4 == 0) goto L6f
            r6.dbg_leave(r2)
        L6f:
            return r3
        L70:
            r1 = move-exception
            boolean r3 = gov.nist.javax.sip.parser.URLParser.debug
            if (r3 == 0) goto L78
            r6.dbg_leave(r2)
        L78:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.javax.sip.parser.URLParser.local_number():java.lang.String");
    }

    public final TelephoneNumber parseTelephoneNumber(boolean inBrackets) throws ParseException {
        TelephoneNumber tn;
        if (debug) {
            dbg_enter("telephone_subscriber");
        }
        this.lexer.selectLexer("charLexer");
        try {
            char c = this.lexer.lookAhead(0);
            if (c == '+') {
                tn = global_phone_number(inBrackets);
            } else {
                if (!Lexer.isHexDigit(c) && c != '#' && c != '*' && c != '-' && c != '.' && c != '(' && c != ')') {
                    throw createParseException("unexpected char " + c);
                }
                tn = local_phone_number(inBrackets);
            }
            return tn;
        } finally {
            if (debug) {
                dbg_leave("telephone_subscriber");
            }
        }
    }

    private final TelephoneNumber global_phone_number(boolean inBrackets) throws ParseException {
        if (debug) {
            dbg_enter("global_phone_number");
        }
        try {
            TelephoneNumber tn = new TelephoneNumber();
            tn.setGlobal(true);
            this.lexer.match(43);
            String b = base_phone_number();
            tn.setPhoneNumber(b);
            if (this.lexer.hasMoreChars()) {
                char tok = this.lexer.lookAhead(0);
                if (tok == ';' && inBrackets) {
                    this.lexer.consume(1);
                    NameValueList nv = tel_parameters();
                    tn.setParameters(nv);
                }
            }
            return tn;
        } finally {
            if (debug) {
                dbg_leave("global_phone_number");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f A[FINALLY_INSNS] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private gov.nist.javax.sip.address.TelephoneNumber local_phone_number(boolean r8) throws java.text.ParseException {
        /*
            r7 = this;
            boolean r0 = gov.nist.javax.sip.parser.URLParser.debug
            java.lang.String r1 = "local_phone_number"
            if (r0 == 0) goto L9
            r7.dbg_enter(r1)
        L9:
            gov.nist.javax.sip.address.TelephoneNumber r0 = new gov.nist.javax.sip.address.TelephoneNumber
            r0.<init>()
            r2 = 0
            r0.setGlobal(r2)
            r2 = 0
            r3 = 0
            java.lang.String r4 = r7.local_number()     // Catch: java.lang.Throwable -> L4a
            r3 = r4
            r0.setPhoneNumber(r3)     // Catch: java.lang.Throwable -> L4a
            gov.nist.core.LexerCore r4 = r7.lexer     // Catch: java.lang.Throwable -> L4a
            boolean r4 = r4.hasMoreChars()     // Catch: java.lang.Throwable -> L4a
            if (r4 == 0) goto L42
            gov.nist.core.LexerCore r4 = r7.lexer     // Catch: java.lang.Throwable -> L4a
            gov.nist.core.Token r4 = r4.peekNextToken()     // Catch: java.lang.Throwable -> L4a
            int r5 = r4.getTokenType()     // Catch: java.lang.Throwable -> L4a
            switch(r5) {
                case 59: goto L32;
                default: goto L31;
            }     // Catch: java.lang.Throwable -> L4a
        L31:
            goto L42
        L32:
            if (r8 == 0) goto L42
            gov.nist.core.LexerCore r5 = r7.lexer     // Catch: java.lang.Throwable -> L4a
            r6 = 1
            r5.consume(r6)     // Catch: java.lang.Throwable -> L4a
            gov.nist.core.NameValueList r5 = r7.tel_parameters()     // Catch: java.lang.Throwable -> L4a
            r2 = r5
            r0.setParameters(r2)     // Catch: java.lang.Throwable -> L4a
        L42:
            boolean r4 = gov.nist.javax.sip.parser.URLParser.debug
            if (r4 == 0) goto L49
            r7.dbg_leave(r1)
        L49:
            return r0
        L4a:
            r4 = move-exception
            boolean r5 = gov.nist.javax.sip.parser.URLParser.debug
            if (r5 == 0) goto L52
            r7.dbg_leave(r1)
        L52:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.javax.sip.parser.URLParser.local_phone_number(boolean):gov.nist.javax.sip.address.TelephoneNumber");
    }

    private NameValueList tel_parameters() throws ParseException {
        NameValue nv;
        NameValueList nvList = new NameValueList();
        while (true) {
            String pname = paramNameOrValue();
            if (pname.equalsIgnoreCase("phone-context")) {
                nv = phone_context();
            } else if (this.lexer.lookAhead(0) == '=') {
                this.lexer.consume(1);
                String value = paramNameOrValue();
                nv = new NameValue(pname, value, false);
            } else {
                nv = new NameValue(pname, "", true);
            }
            nvList.set(nv);
            if (this.lexer.lookAhead(0) == ';') {
                this.lexer.consume(1);
            } else {
                return nvList;
            }
        }
    }

    private NameValue phone_context() throws ParseException {
        Object value;
        this.lexer.match(61);
        char la = this.lexer.lookAhead(0);
        if (la == '+') {
            this.lexer.consume(1);
            value = "+" + base_phone_number();
        } else if (Lexer.isAlphaDigit(la)) {
            Token t = this.lexer.match(4095);
            value = t.getTokenValue();
        } else {
            throw new ParseException("Invalid phone-context:" + la, -1);
        }
        return new NameValue("phone-context", value, false);
    }

    public TelURLImpl telURL(boolean inBrackets) throws ParseException {
        this.lexer.match(TokenTypes.TEL);
        this.lexer.match(58);
        TelephoneNumber tn = parseTelephoneNumber(inBrackets);
        TelURLImpl telUrl = new TelURLImpl();
        telUrl.setTelephoneNumber(tn);
        return telUrl;
    }

    public SipUri sipURL(boolean inBrackets) throws ParseException {
        String scheme;
        int sipOrSips;
        if (debug) {
            dbg_enter("sipURL");
        }
        SipUri retval = new SipUri();
        Token nextToken = this.lexer.peekNextToken();
        if (nextToken.getTokenType() != 2136) {
            scheme = "sip";
            sipOrSips = 2051;
        } else {
            scheme = "sips";
            sipOrSips = 2136;
        }
        try {
            try {
                this.lexer.match(sipOrSips);
                this.lexer.match(58);
                retval.setScheme(scheme);
                int startOfUser = this.lexer.markInputPosition();
                String userOrHost = user();
                String passOrPort = null;
                if (this.lexer.lookAhead() == ':') {
                    this.lexer.consume(1);
                    passOrPort = password();
                }
                if (this.lexer.lookAhead() == '@') {
                    this.lexer.consume(1);
                    retval.setUser(userOrHost);
                    if (passOrPort != null) {
                        retval.setUserPassword(passOrPort);
                    }
                } else {
                    this.lexer.rewindInputPosition(startOfUser);
                }
                HostNameParser hnp = new HostNameParser(getLexer());
                HostPort hp = hnp.hostPort(false);
                retval.setHostPort(hp);
                this.lexer.selectLexer("charLexer");
                while (this.lexer.hasMoreChars() && this.lexer.lookAhead(0) == ';' && inBrackets) {
                    this.lexer.consume(1);
                    NameValue parms = uriParam();
                    if (parms != null) {
                        retval.setUriParameter(parms);
                    }
                }
                if (this.lexer.hasMoreChars() && this.lexer.lookAhead(0) == '?') {
                    this.lexer.consume(1);
                    while (this.lexer.hasMoreChars()) {
                        retval.setQHeader(qheader());
                        if (this.lexer.hasMoreChars() && this.lexer.lookAhead(0) != '&') {
                            break;
                        }
                        this.lexer.consume(1);
                    }
                }
                return retval;
            } catch (RuntimeException e) {
                throw new ParseException("Invalid URL: " + this.lexer.getBuffer(), -1);
            }
        } finally {
            if (debug) {
                dbg_leave("sipURL");
            }
        }
    }

    public String peekScheme() throws ParseException {
        Token[] tokens = this.lexer.peekNextToken(1);
        if (tokens.length == 0) {
            return null;
        }
        String scheme = tokens[0].getTokenValue();
        return scheme;
    }

    protected NameValue qheader() throws ParseException {
        String name = this.lexer.getNextToken('=');
        this.lexer.consume(1);
        String value = hvalue();
        return new NameValue(name, value, false);
    }

    protected String hvalue() throws ParseException {
        StringBuffer retval = new StringBuffer();
        while (this.lexer.hasMoreChars()) {
            char la = this.lexer.lookAhead(0);
            boolean isValidChar = false;
            switch (la) {
                case '!':
                case '\"':
                case '$':
                case '(':
                case ')':
                case '*':
                case '+':
                case '-':
                case '.':
                case '/':
                case ':':
                case '?':
                case '[':
                case ']':
                case '_':
                case '~':
                    isValidChar = true;
                    if (!isValidChar || Lexer.isAlphaDigit(la)) {
                        this.lexer.consume(1);
                        retval.append(la);
                    } else if (la == '%') {
                        retval.append(escaped());
                    } else {
                        return retval.toString();
                    }
                    break;
                default:
                    if (!isValidChar) {
                        break;
                    }
                    this.lexer.consume(1);
                    retval.append(la);
            }
        }
        return retval.toString();
    }

    protected String urlString() throws ParseException {
        char la;
        StringBuffer retval = new StringBuffer();
        this.lexer.selectLexer("charLexer");
        while (this.lexer.hasMoreChars() && (la = this.lexer.lookAhead(0)) != ' ' && la != '\t' && la != '\n' && la != '>' && la != '<') {
            this.lexer.consume(0);
            retval.append(la);
        }
        return retval.toString();
    }

    protected String user() throws ParseException {
        if (debug) {
            dbg_enter("user");
        }
        try {
            int startIdx = this.lexer.getPtr();
            while (this.lexer.hasMoreChars()) {
                char la = this.lexer.lookAhead(0);
                if (!isUnreserved(la) && !isUserUnreserved(la)) {
                    if (!isEscaped()) {
                        break;
                    }
                    this.lexer.consume(3);
                }
                this.lexer.consume(1);
            }
            return this.lexer.getBuffer().substring(startIdx, this.lexer.getPtr());
        } finally {
            if (debug) {
                dbg_leave("user");
            }
        }
    }

    protected String password() throws ParseException {
        int startIdx = this.lexer.getPtr();
        while (true) {
            char la = this.lexer.lookAhead(0);
            boolean isValidChar = false;
            switch (la) {
                case '$':
                case '&':
                case '+':
                case ',':
                case '=':
                    isValidChar = true;
                    if (!isValidChar || isUnreserved(la)) {
                        this.lexer.consume(1);
                    } else if (isEscaped()) {
                        this.lexer.consume(3);
                    } else {
                        return this.lexer.getBuffer().substring(startIdx, this.lexer.getPtr());
                    }
                    break;
                default:
                    if (!isValidChar) {
                        break;
                    }
                    this.lexer.consume(1);
            }
        }
    }

    public GenericURI parse() throws ParseException {
        return uriReference(true);
    }

    public static void main(String[] args) throws ParseException {
        String[] test = {"sip:alice@example.com", "sips:alice@examples.com", "sip:3Zqkv5dajqaaas0tCjCxT0xH2ZEuEMsFl0xoasip%3A%2B3519116786244%40siplab.domain.com@213.0.115.163:7070"};
        for (int i = 0; i < test.length; i++) {
            URLParser p = new URLParser(test[i]);
            GenericURI uri = p.parse();
            System.out.println("uri type returned " + uri.getClass().getName());
            System.out.println(test[i] + " is SipUri? " + uri.isSipURI() + Separators.GREATER_THAN + uri.encode());
        }
    }
}

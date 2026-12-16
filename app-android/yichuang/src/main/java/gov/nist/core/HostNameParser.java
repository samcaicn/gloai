package gov.nist.core;

import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class HostNameParser extends ParserCore {
    private static LexerCore Lexer;
    private static final char[] VALID_DOMAIN_LABEL_CHAR = {65533, '-', '.'};
    private boolean stripAddressScopeZones;

    public HostNameParser(String hname) {
        this.stripAddressScopeZones = false;
        this.lexer = new LexerCore("charLexer", hname);
        this.stripAddressScopeZones = Boolean.getBoolean("gov.nist.core.STRIP_ADDR_SCOPES");
    }

    public HostNameParser(LexerCore lexer) {
        this.stripAddressScopeZones = false;
        this.lexer = lexer;
        lexer.selectLexer("charLexer");
        this.stripAddressScopeZones = Boolean.getBoolean("gov.nist.core.STRIP_ADDR_SCOPES");
    }

    protected void consumeDomainLabel() throws ParseException {
        if (debug) {
            dbg_enter("domainLabel");
        }
        try {
            this.lexer.consumeValidChars(VALID_DOMAIN_LABEL_CHAR);
        } finally {
            if (debug) {
                dbg_leave("domainLabel");
            }
        }
    }

    protected String ipv6Reference() throws ParseException {
        int stripLen;
        StringBuffer retval = new StringBuffer();
        if (debug) {
            dbg_enter("ipv6Reference");
        }
        try {
            if (!this.stripAddressScopeZones) {
                while (true) {
                    if (!this.lexer.hasMoreChars()) {
                        break;
                    }
                    char la = this.lexer.lookAhead(0);
                    if (!LexerCore.isHexDigit(la) && la != '.' && la != ':' && la != '[') {
                        if (la == ']') {
                            this.lexer.consume(1);
                            retval.append(la);
                            String stringBuffer = retval.toString();
                            if (debug) {
                                dbg_leave("ipv6Reference");
                            }
                            return stringBuffer;
                        }
                    }
                    this.lexer.consume(1);
                    retval.append(la);
                }
            } else {
                while (true) {
                    if (!this.lexer.hasMoreChars()) {
                        break;
                    }
                    char la2 = this.lexer.lookAhead(0);
                    if (!LexerCore.isHexDigit(la2) && la2 != '.' && la2 != ':' && la2 != '[') {
                        if (la2 == ']') {
                            this.lexer.consume(1);
                            retval.append(la2);
                            return retval.toString();
                        }
                        if (la2 == '%') {
                            this.lexer.consume(1);
                            String rest = this.lexer.getRest();
                            if (rest != null && rest.length() != 0 && (stripLen = rest.indexOf(93)) != -1) {
                                this.lexer.consume(stripLen + 1);
                                retval.append("]");
                                String stringBuffer2 = retval.toString();
                                if (debug) {
                                    dbg_leave("ipv6Reference");
                                }
                                return stringBuffer2;
                            }
                        }
                    }
                    this.lexer.consume(1);
                    retval.append(la2);
                }
            }
            throw new ParseException(this.lexer.getBuffer() + ": Illegal Host name ", this.lexer.getPtr());
        } finally {
            if (debug) {
                dbg_leave("ipv6Reference");
            }
        }
    }

    public Host host() throws ParseException {
        String hostname;
        if (debug) {
            dbg_enter("host");
        }
        try {
            if (this.lexer.lookAhead(0) == '[') {
                hostname = ipv6Reference();
            } else if (isIPv6Address(this.lexer.getRest())) {
                int startPtr = this.lexer.getPtr();
                this.lexer.consumeValidChars(new char[]{65533, ':'});
                hostname = new StringBuffer("[").append(this.lexer.getBuffer().substring(startPtr, this.lexer.getPtr())).append("]").toString();
            } else {
                int startPtr2 = this.lexer.getPtr();
                consumeDomainLabel();
                hostname = this.lexer.getBuffer().substring(startPtr2, this.lexer.getPtr());
            }
            if (hostname.length() == 0) {
                throw new ParseException(this.lexer.getBuffer() + ": Missing host name", this.lexer.getPtr());
            }
            return new Host(hostname);
        } finally {
            if (debug) {
                dbg_leave("host");
            }
        }
    }

    private boolean isIPv6Address(String uriHeader) {
        int hostEnd = uriHeader.indexOf(63);
        int semiColonIndex = uriHeader.indexOf(59);
        if (hostEnd == -1 || (semiColonIndex != -1 && hostEnd > semiColonIndex)) {
            hostEnd = semiColonIndex;
        }
        if (hostEnd == -1) {
            hostEnd = uriHeader.length();
        }
        String host = uriHeader.substring(0, hostEnd);
        int firstColonIndex = host.indexOf(58);
        if (firstColonIndex == -1) {
            return false;
        }
        int secondColonIndex = host.indexOf(58, firstColonIndex + 1);
        if (secondColonIndex == -1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x002b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079 A[Catch: all -> 0x00b1, TryCatch #0 {all -> 0x00b1, blocks: (B:5:0x0009, B:7:0x0017, B:8:0x001c, B:10:0x0024, B:11:0x002b, B:15:0x0079, B:16:0x00a7, B:18:0x002f, B:20:0x0037, B:22:0x003c, B:25:0x004b, B:26:0x006f, B:27:0x0070), top: B:4:0x0009, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gov.nist.core.HostPort hostPort(boolean r9) throws java.text.ParseException {
        /*
            r8 = this;
            boolean r0 = gov.nist.core.HostNameParser.debug
            java.lang.String r1 = "hostPort"
            if (r0 == 0) goto L9
            r8.dbg_enter(r1)
        L9:
            gov.nist.core.Host r0 = r8.host()     // Catch: java.lang.Throwable -> Lb1
            gov.nist.core.HostPort r2 = new gov.nist.core.HostPort     // Catch: java.lang.Throwable -> Lb1
            r2.<init>()     // Catch: java.lang.Throwable -> Lb1
            r2.setHost(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r9 == 0) goto L1c
            gov.nist.core.LexerCore r3 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            r3.SPorHT()     // Catch: java.lang.Throwable -> Lb1
        L1c:
            gov.nist.core.LexerCore r3 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            boolean r3 = r3.hasMoreChars()     // Catch: java.lang.Throwable -> Lb1
            if (r3 == 0) goto La8
            gov.nist.core.LexerCore r3 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            r4 = 0
            char r3 = r3.lookAhead(r4)     // Catch: java.lang.Throwable -> Lb1
            switch(r3) {
                case 9: goto L75;
                case 10: goto L75;
                case 13: goto L75;
                case 32: goto L75;
                case 37: goto L70;
                case 44: goto L75;
                case 47: goto L75;
                case 58: goto L2f;
                case 59: goto L75;
                case 62: goto L75;
                case 63: goto L75;
                default: goto L2e;
            }     // Catch: java.lang.Throwable -> Lb1
        L2e:
            goto L76
        L2f:
            gov.nist.core.LexerCore r4 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            r5 = 1
            r4.consume(r5)     // Catch: java.lang.Throwable -> Lb1
            if (r9 == 0) goto L3c
            gov.nist.core.LexerCore r4 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            r4.SPorHT()     // Catch: java.lang.Throwable -> Lb1
        L3c:
            gov.nist.core.LexerCore r4 = r8.lexer     // Catch: java.lang.NumberFormatException -> L4a java.lang.Throwable -> Lb1
            java.lang.String r4 = r4.number()     // Catch: java.lang.NumberFormatException -> L4a java.lang.Throwable -> Lb1
            int r5 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L4a java.lang.Throwable -> Lb1
            r2.setPort(r5)     // Catch: java.lang.NumberFormatException -> L4a java.lang.Throwable -> Lb1
            goto La8
        L4a:
            r4 = move-exception
            java.text.ParseException r5 = new java.text.ParseException     // Catch: java.lang.Throwable -> Lb1
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb1
            r6.<init>()     // Catch: java.lang.Throwable -> Lb1
            gov.nist.core.LexerCore r7 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r7 = r7.getBuffer()     // Catch: java.lang.Throwable -> Lb1
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r7 = " :Error parsing port "
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> Lb1
            gov.nist.core.LexerCore r7 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            int r7 = r7.getPtr()     // Catch: java.lang.Throwable -> Lb1
            r5.<init>(r6, r7)     // Catch: java.lang.Throwable -> Lb1
            throw r5     // Catch: java.lang.Throwable -> Lb1
        L70:
            boolean r5 = r8.stripAddressScopeZones     // Catch: java.lang.Throwable -> Lb1
            if (r5 == 0) goto L76
            goto La8
        L75:
            goto La8
        L76:
            if (r9 == 0) goto L79
            goto La8
        L79:
            java.text.ParseException r5 = new java.text.ParseException     // Catch: java.lang.Throwable -> Lb1
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb1
            r6.<init>()     // Catch: java.lang.Throwable -> Lb1
            gov.nist.core.LexerCore r7 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r7 = r7.getBuffer()     // Catch: java.lang.Throwable -> Lb1
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r7 = " Illegal character in hostname:"
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> Lb1
            gov.nist.core.LexerCore r7 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            char r4 = r7.lookAhead(r4)     // Catch: java.lang.Throwable -> Lb1
            java.lang.StringBuilder r4 = r6.append(r4)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lb1
            gov.nist.core.LexerCore r6 = r8.lexer     // Catch: java.lang.Throwable -> Lb1
            int r6 = r6.getPtr()     // Catch: java.lang.Throwable -> Lb1
            r5.<init>(r4, r6)     // Catch: java.lang.Throwable -> Lb1
            throw r5     // Catch: java.lang.Throwable -> Lb1
        La8:
            boolean r3 = gov.nist.core.HostNameParser.debug
            if (r3 == 0) goto Lb0
            r8.dbg_leave(r1)
        Lb0:
            return r2
        Lb1:
            r0 = move-exception
            boolean r2 = gov.nist.core.HostNameParser.debug
            if (r2 == 0) goto Lb9
            r8.dbg_leave(r1)
        Lb9:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.core.HostNameParser.hostPort(boolean):gov.nist.core.HostPort");
    }

    public static void main(String[] args) throws ParseException {
        String[] hostNames = {"foo.bar.com:1234", "proxima.chaplin.bt.co.uk", "129.6.55.181:2345", ":1234", "foo.bar.com:         1234", "foo.bar.com     :      1234   ", "MIK_S:1234"};
        for (String str : hostNames) {
            try {
                HostNameParser hnp = new HostNameParser(str);
                HostPort hp = hnp.hostPort(true);
                System.out.println("[" + hp.encode() + "]");
            } catch (ParseException ex) {
                System.out.println("exception text = " + ex.getMessage());
            }
        }
    }
}

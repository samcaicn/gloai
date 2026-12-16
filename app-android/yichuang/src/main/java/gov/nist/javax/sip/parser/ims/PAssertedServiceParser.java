package gov.nist.javax.sip.parser.ims;

import gov.nist.javax.sip.parser.HeaderParser;
import gov.nist.javax.sip.parser.Lexer;
import gov.nist.javax.sip.parser.TokenTypes;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class PAssertedServiceParser extends HeaderParser implements TokenTypes {
    protected PAssertedServiceParser(Lexer lexer) {
        super(lexer);
    }

    public PAssertedServiceParser(String pas) {
        super(pas);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8 A[FINALLY_INSNS] */
    @Override // gov.nist.javax.sip.parser.HeaderParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gov.nist.javax.sip.header.SIPHeader parse() throws java.text.ParseException {
        /*
            r8 = this;
            java.lang.String r0 = "3gpp-application"
            java.lang.String r1 = "3gpp-service"
            boolean r2 = gov.nist.javax.sip.parser.ims.PAssertedServiceParser.debug
            java.lang.String r3 = "PAssertedServiceParser.parse"
            if (r2 == 0) goto Ld
            r8.dbg_enter(r3)
        Ld:
            gov.nist.core.LexerCore r2 = r8.lexer     // Catch: java.lang.Throwable -> Lb3
            r4 = 2145(0x861, float:3.006E-42)
            r2.match(r4)     // Catch: java.lang.Throwable -> Lb3
            gov.nist.core.LexerCore r2 = r8.lexer     // Catch: java.lang.Throwable -> Lb3
            r2.SPorHT()     // Catch: java.lang.Throwable -> Lb3
            gov.nist.core.LexerCore r2 = r8.lexer     // Catch: java.lang.Throwable -> Lb3
            r4 = 58
            r2.match(r4)     // Catch: java.lang.Throwable -> Lb3
            gov.nist.core.LexerCore r2 = r8.lexer     // Catch: java.lang.Throwable -> Lb3
            r2.SPorHT()     // Catch: java.lang.Throwable -> Lb3
            gov.nist.javax.sip.header.ims.PAssertedService r2 = new gov.nist.javax.sip.header.ims.PAssertedService     // Catch: java.lang.Throwable -> Lb3
            r2.<init>()     // Catch: java.lang.Throwable -> Lb3
            gov.nist.core.LexerCore r4 = r8.lexer     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r4 = r4.getBuffer()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r5 = "urn:urn-7:"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Throwable -> Lb3
            if (r5 == 0) goto La7
            boolean r5 = r4.contains(r1)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r6 = ""
            r7 = 1
            if (r5 == 0) goto L6b
            java.lang.String r0 = "3gpp-service."
            java.lang.String[] r0 = r4.split(r0)     // Catch: java.lang.Throwable -> Lb3
            r0 = r0[r7]     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r5 = r0.trim()     // Catch: java.lang.Throwable -> Lb3
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> Lb3
            if (r5 != 0) goto L5d
            java.lang.String[] r1 = r4.split(r1)     // Catch: java.lang.Throwable -> Lb3
            r1 = r1[r7]     // Catch: java.lang.Throwable -> Lb3
            r2.setSubserviceIdentifiers(r1)     // Catch: java.lang.Throwable -> Lb3
            goto L6a
        L5d:
            javax.sip.InvalidArgumentException r1 = new javax.sip.InvalidArgumentException     // Catch: javax.sip.InvalidArgumentException -> L65 java.lang.Throwable -> Lb3
            java.lang.String r5 = "URN should atleast have one sub-service"
            r1.<init>(r5)     // Catch: javax.sip.InvalidArgumentException -> L65 java.lang.Throwable -> Lb3
            throw r1     // Catch: javax.sip.InvalidArgumentException -> L65 java.lang.Throwable -> Lb3
        L65:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> Lb3
        L6a:
            goto La7
        L6b:
            boolean r1 = r4.contains(r0)     // Catch: java.lang.Throwable -> Lb3
            if (r1 == 0) goto L9b
            java.lang.String r1 = "3gpp-application."
            java.lang.String[] r1 = r4.split(r1)     // Catch: java.lang.Throwable -> Lb3
            r1 = r1[r7]     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r5 = r1.trim()     // Catch: java.lang.Throwable -> Lb3
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> Lb3
            if (r5 != 0) goto L8d
            java.lang.String[] r0 = r4.split(r0)     // Catch: java.lang.Throwable -> Lb3
            r0 = r0[r7]     // Catch: java.lang.Throwable -> Lb3
            r2.setApplicationIdentifiers(r0)     // Catch: java.lang.Throwable -> Lb3
            goto L9a
        L8d:
            javax.sip.InvalidArgumentException r0 = new javax.sip.InvalidArgumentException     // Catch: javax.sip.InvalidArgumentException -> L95 java.lang.Throwable -> Lb3
            java.lang.String r5 = "URN should atleast have one sub-application"
            r0.<init>(r5)     // Catch: javax.sip.InvalidArgumentException -> L95 java.lang.Throwable -> Lb3
            throw r0     // Catch: javax.sip.InvalidArgumentException -> L95 java.lang.Throwable -> Lb3
        L95:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Lb3
        L9a:
            goto La7
        L9b:
            javax.sip.InvalidArgumentException r0 = new javax.sip.InvalidArgumentException     // Catch: javax.sip.InvalidArgumentException -> La3 java.lang.Throwable -> Lb3
            java.lang.String r1 = "URN is not well formed"
            r0.<init>(r1)     // Catch: javax.sip.InvalidArgumentException -> La3 java.lang.Throwable -> Lb3
            throw r0     // Catch: javax.sip.InvalidArgumentException -> La3 java.lang.Throwable -> Lb3
        La3:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Lb3
        La7:
            super.parse()     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = gov.nist.javax.sip.parser.ims.PAssertedServiceParser.debug
            if (r0 == 0) goto Lb2
            r8.dbg_enter(r3)
        Lb2:
            return r2
        Lb3:
            r0 = move-exception
            boolean r1 = gov.nist.javax.sip.parser.ims.PAssertedServiceParser.debug
            if (r1 == 0) goto Lbb
            r8.dbg_enter(r3)
        Lbb:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.javax.sip.parser.ims.PAssertedServiceParser.parse():gov.nist.javax.sip.header.SIPHeader");
    }
}

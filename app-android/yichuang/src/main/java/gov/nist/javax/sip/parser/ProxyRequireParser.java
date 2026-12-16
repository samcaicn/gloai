package gov.nist.javax.sip.parser;

import gov.nist.javax.sip.header.ProxyRequire;
import gov.nist.javax.sip.header.ProxyRequireList;
import gov.nist.javax.sip.header.SIPHeader;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class ProxyRequireParser extends HeaderParser {
    protected ProxyRequireParser(Lexer lexer) {
        super(lexer);
    }

    public ProxyRequireParser(String str) {
        super(str);
    }

    @Override // gov.nist.javax.sip.parser.HeaderParser
    public SIPHeader parse() throws ParseException {
        ProxyRequireList proxyRequireList = new ProxyRequireList();
        if (debug) {
            dbg_enter("ProxyRequireParser.parse");
        }
        try {
            headerName(2074);
            while (this.lexer.lookAhead(0) != '\n') {
                ProxyRequire proxyRequire = new ProxyRequire();
                proxyRequire.setHeaderName("Proxy-Require");
                this.lexer.match(4095);
                proxyRequire.setOptionTag(this.lexer.getNextToken().getTokenValue());
                this.lexer.SPorHT();
                proxyRequireList.add((ProxyRequireList) proxyRequire);
                while (this.lexer.lookAhead(0) == ',') {
                    this.lexer.match(44);
                    this.lexer.SPorHT();
                    ProxyRequire proxyRequire2 = new ProxyRequire();
                    this.lexer.match(4095);
                    proxyRequire2.setOptionTag(this.lexer.getNextToken().getTokenValue());
                    this.lexer.SPorHT();
                    proxyRequireList.add((ProxyRequireList) proxyRequire2);
                }
            }
            return proxyRequireList;
        } finally {
            if (debug) {
                dbg_leave("ProxyRequireParser.parse");
            }
        }
    }
}

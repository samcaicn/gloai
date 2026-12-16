package gov.nist.javax.sip.parser;

import gov.nist.javax.sip.header.Authorization;
import gov.nist.javax.sip.header.SIPHeader;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class AuthorizationParser extends ChallengeParser {
    protected AuthorizationParser(Lexer lexer) {
        super(lexer);
    }

    public AuthorizationParser(String str) {
        super(str);
    }

    @Override // gov.nist.javax.sip.parser.HeaderParser
    public SIPHeader parse() throws ParseException {
        dbg_enter("parse");
        try {
            headerName(2071);
            Authorization authorization = new Authorization();
            super.parse(authorization);
            return authorization;
        } finally {
            dbg_leave("parse");
        }
    }
}

package gov.nist.javax.sip.parser;

import gov.nist.core.Token;
import gov.nist.javax.sip.header.AuthenticationHeader;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class ChallengeParser extends HeaderParser {
    /* JADX INFO: Access modifiers changed from: protected */
    public ChallengeParser(Lexer lexer) {
        super(lexer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ChallengeParser(String str) {
        super(str);
    }

    public void parse(AuthenticationHeader authenticationHeader) throws ParseException {
        this.lexer.SPorHT();
        this.lexer.match(4095);
        Token nextToken = this.lexer.getNextToken();
        this.lexer.SPorHT();
        authenticationHeader.setScheme(nextToken.getTokenValue());
        while (this.lexer.lookAhead(0) != '\n') {
            try {
                parseParameter(authenticationHeader);
                this.lexer.SPorHT();
                char lookAhead = this.lexer.lookAhead(0);
                if (lookAhead != '\n' && lookAhead != 0) {
                    this.lexer.match(44);
                    this.lexer.SPorHT();
                }
                return;
            } catch (ParseException e2) {
                throw e2;
            }
        }
    }

    protected void parseParameter(AuthenticationHeader authenticationHeader) throws ParseException {
        if (debug) {
            dbg_enter("parseParameter");
        }
        try {
            authenticationHeader.setParameter(nameValue('='));
        } finally {
            if (debug) {
                dbg_leave("parseParameter");
            }
        }
    }
}

package gov.nist.javax.sip.parser;

import gov.nist.core.Debug;
import gov.nist.core.LexerCore;
import gov.nist.core.ParserCore;
import gov.nist.core.Token;
import gov.nist.javax.sip.SIPConstants;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class Parser extends ParserCore implements TokenTypes {
    public static final void checkToken(String str) throws ParseException {
        if (str == null || str.length() == 0) {
            throw new ParseException("null or empty token", -1);
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (!LexerCore.isTokenChar(str.charAt(i2))) {
                throw new ParseException("Invalid character(s) in string (not allowed in 'token')", i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ParseException createParseException(String str) {
        return new ParseException(this.lexer.getBuffer() + ":" + str, this.lexer.getPtr());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Lexer getLexer() {
        return (Lexer) this.lexer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String method() throws ParseException {
        try {
            if (debug) {
                dbg_enter("method");
            }
            Token token = this.lexer.peekNextToken(1)[0];
            if (token.getTokenType() != 2053 && token.getTokenType() != 2054 && token.getTokenType() != 2056 && token.getTokenType() != 2055 && token.getTokenType() != 2052 && token.getTokenType() != 2057 && token.getTokenType() != 2101 && token.getTokenType() != 2102 && token.getTokenType() != 2115 && token.getTokenType() != 2118 && token.getTokenType() != 4095) {
                throw createParseException("Invalid Method");
            }
            this.lexer.consume();
            return token.getTokenValue();
        } finally {
            if (Debug.debug) {
                dbg_leave("method");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String sipVersion() throws ParseException {
        if (debug) {
            dbg_enter("sipVersion");
        }
        try {
            if (!this.lexer.match(2051).getTokenValue().equalsIgnoreCase("SIP")) {
                createParseException("Expecting SIP");
            }
            this.lexer.match(47);
            if (!this.lexer.match(4095).getTokenValue().equals("2.0")) {
                createParseException("Expecting SIP/2.0");
            }
            return SIPConstants.SIP_VERSION_STRING;
        } finally {
            if (debug) {
                dbg_leave("sipVersion");
            }
        }
    }
}

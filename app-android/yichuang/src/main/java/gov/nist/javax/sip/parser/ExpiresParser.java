package gov.nist.javax.sip.parser;

import gov.nist.javax.sip.header.Expires;
import gov.nist.javax.sip.header.SIPHeader;
import java.text.ParseException;
import javax.sip.InvalidArgumentException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class ExpiresParser extends HeaderParser {
    public ExpiresParser(String text) {
        super(text);
    }

    protected ExpiresParser(Lexer lexer) {
        super(lexer);
    }

    @Override // gov.nist.javax.sip.parser.HeaderParser
    public SIPHeader parse() throws ParseException {
        Expires expires = new Expires();
        if (debug) {
            dbg_enter("parse");
        }
        try {
            this.lexer.match(TokenTypes.EXPIRES);
            this.lexer.SPorHT();
            this.lexer.match(58);
            this.lexer.SPorHT();
            String nextId = this.lexer.getNextId();
            this.lexer.match(10);
            try {
                try {
                    int delta = Integer.parseInt(nextId);
                    expires.setExpires(delta);
                    return expires;
                } catch (NumberFormatException e) {
                    throw createParseException("bad integer format");
                }
            } catch (InvalidArgumentException ex) {
                throw createParseException(ex.getMessage());
            }
        } finally {
            if (debug) {
                dbg_leave("parse");
            }
        }
    }
}

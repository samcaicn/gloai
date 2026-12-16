package gov.nist.javax.sip.parser;

import gov.nist.javax.sip.header.AddressParametersHeader;
import gov.nist.javax.sip.header.ReplyTo;
import gov.nist.javax.sip.header.SIPHeader;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class ReplyToParser extends AddressParametersParser {
    protected ReplyToParser(Lexer lexer) {
        super(lexer);
    }

    public ReplyToParser(String str) {
        super(str);
    }

    @Override // gov.nist.javax.sip.parser.HeaderParser
    public SIPHeader parse() throws ParseException {
        ReplyTo replyTo = new ReplyTo();
        if (debug) {
            dbg_enter("ReplyTo.parse");
        }
        try {
            headerName(2106);
            replyTo.setHeaderName("Reply-To");
            super.parse((AddressParametersHeader) replyTo);
            return replyTo;
        } finally {
            if (debug) {
                dbg_leave("ReplyTo.parse");
            }
        }
    }
}

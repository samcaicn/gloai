package gov.nist.javax.sip.parser.ims;

import gov.nist.javax.sip.header.SIPHeader;
import gov.nist.javax.sip.header.ims.SecurityClient;
import gov.nist.javax.sip.header.ims.SecurityClientList;
import gov.nist.javax.sip.parser.Lexer;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class SecurityClientParser extends SecurityAgreeParser {
    protected SecurityClientParser(Lexer lexer) {
        super(lexer);
    }

    public SecurityClientParser(String str) {
        super(str);
    }

    @Override // gov.nist.javax.sip.parser.HeaderParser
    public SIPHeader parse() throws ParseException {
        dbg_enter("SecuriryClient parse");
        try {
            headerName(2138);
            return (SecurityClientList) super.parse(new SecurityClient());
        } finally {
            dbg_leave("SecuriryClient parse");
        }
    }
}

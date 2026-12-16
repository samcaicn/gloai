package gov.nist.javax.sip.parser;

import gov.nist.javax.sip.address.GenericURI;
import gov.nist.javax.sip.header.ErrorInfo;
import gov.nist.javax.sip.header.ErrorInfoList;
import gov.nist.javax.sip.header.SIPHeader;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class ErrorInfoParser extends ParametersParser {
    public ErrorInfoParser(String errorInfo) {
        super(errorInfo);
    }

    protected ErrorInfoParser(Lexer lexer) {
        super(lexer);
    }

    @Override // gov.nist.javax.sip.parser.HeaderParser
    public SIPHeader parse() throws ParseException {
        if (debug) {
            dbg_enter("ErrorInfoParser.parse");
        }
        ErrorInfoList list = new ErrorInfoList();
        try {
            headerName(TokenTypes.ERROR_INFO);
            while (this.lexer.lookAhead(0) != '\n') {
                while (true) {
                    ErrorInfo errorInfo = new ErrorInfo();
                    errorInfo.setHeaderName("Error-Info");
                    this.lexer.SPorHT();
                    this.lexer.match(60);
                    URLParser urlParser = new URLParser((Lexer) this.lexer);
                    GenericURI uri = urlParser.uriReference(true);
                    errorInfo.setErrorInfo(uri);
                    this.lexer.match(62);
                    this.lexer.SPorHT();
                    super.parse(errorInfo);
                    list.add((ErrorInfoList) errorInfo);
                    if (this.lexer.lookAhead(0) == ',') {
                        this.lexer.match(44);
                    }
                }
            }
            return list;
        } finally {
            if (debug) {
                dbg_leave("ErrorInfoParser.parse");
            }
        }
    }
}

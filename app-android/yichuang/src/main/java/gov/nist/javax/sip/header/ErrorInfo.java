package gov.nist.javax.sip.header;

import gov.nist.core.Separators;
import gov.nist.javax.sip.address.GenericURI;
import java.text.ParseException;
import javax.sip.address.URI;
import javax.sip.header.ErrorInfoHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public final class ErrorInfo extends ParametersHeader implements ErrorInfoHeader {
    private static final long serialVersionUID = -6347702901964436362L;
    protected GenericURI errorInfo;

    public ErrorInfo() {
        super("Error-Info");
    }

    public ErrorInfo(GenericURI genericURI) {
        this();
        this.errorInfo = genericURI;
    }

    @Override // gov.nist.javax.sip.header.ParametersHeader, gov.nist.core.GenericObject
    public Object clone() {
        ErrorInfo errorInfo = (ErrorInfo) super.clone();
        if (this.errorInfo != null) {
            errorInfo.errorInfo = (GenericURI) this.errorInfo.clone();
        }
        return errorInfo;
    }

    @Override // gov.nist.javax.sip.header.ParametersHeader, gov.nist.javax.sip.header.SIPHeader
    public String encodeBody() {
        StringBuffer append = new StringBuffer(Separators.LESS_THAN).append(this.errorInfo.toString()).append(Separators.GREATER_THAN);
        if (!this.parameters.isEmpty()) {
            append.append(";").append(this.parameters.encode());
        }
        return append.toString();
    }

    @Override // javax.sip.header.ErrorInfoHeader
    public URI getErrorInfo() {
        return this.errorInfo;
    }

    @Override // javax.sip.header.ErrorInfoHeader
    public String getErrorMessage() {
        return getParameter("message");
    }

    @Override // javax.sip.header.ErrorInfoHeader
    public void setErrorInfo(URI uri) {
        this.errorInfo = (GenericURI) uri;
    }

    @Override // javax.sip.header.ErrorInfoHeader
    public void setErrorMessage(String str) throws ParseException {
        if (str == null) {
            throw new NullPointerException("JAIN-SIP Exception , ErrorInfoHeader, setErrorMessage(), the message parameter is null");
        }
        setParameter("message", str);
    }
}

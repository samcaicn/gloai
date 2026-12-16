package gov.nist.javax.sip.header;

import gov.nist.javax.sip.Utils;
import java.text.ParseException;
import javax.sip.InvalidArgumentException;
import javax.sip.header.ReasonHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class Reason extends ParametersHeader implements ReasonHeader {
    private static final long serialVersionUID = -8903376965568297388L;
    public final String CAUSE;
    public final String TEXT;
    protected String protocol;

    public Reason() {
        super("Reason");
        this.TEXT = "text";
        this.CAUSE = ParameterNames.CAUSE;
    }

    @Override // gov.nist.javax.sip.header.ParametersHeader, gov.nist.javax.sip.header.SIPHeader
    protected String encodeBody() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.protocol);
        if (this.parameters != null && !this.parameters.isEmpty()) {
            stringBuffer.append(";").append(this.parameters.encode());
        }
        return stringBuffer.toString();
    }

    @Override // javax.sip.header.ReasonHeader
    public int getCause() {
        return getParameterAsInt(ParameterNames.CAUSE);
    }

    @Override // gov.nist.javax.sip.header.SIPHeader, javax.sip.header.Header
    public String getName() {
        return "Reason";
    }

    @Override // javax.sip.header.ReasonHeader
    public String getProtocol() {
        return this.protocol;
    }

    @Override // javax.sip.header.ReasonHeader
    public String getText() {
        return this.parameters.getParameter("text");
    }

    @Override // javax.sip.header.ReasonHeader
    public void setCause(int i2) throws InvalidArgumentException {
        this.parameters.set(ParameterNames.CAUSE, Integer.valueOf(i2));
    }

    @Override // javax.sip.header.ReasonHeader
    public void setProtocol(String str) throws ParseException {
        this.protocol = str;
    }

    @Override // javax.sip.header.ReasonHeader
    public void setText(String str) throws ParseException {
        if (str.charAt(0) != '\"') {
            str = Utils.getQuotedString(str);
        }
        this.parameters.set("text", str);
    }
}

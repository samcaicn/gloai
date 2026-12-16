package gov.nist.javax.sip.header;

import gov.nist.core.Separators;
import java.text.ParseException;
import javax.sip.InvalidArgumentException;
import javax.sip.header.WarningHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class Warning extends SIPHeader implements WarningHeader {
    private static final long serialVersionUID = -3433328864230783899L;
    protected String agent;
    protected int code;
    protected String text;

    public Warning() {
        super("Warning");
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    public String encodeBody() {
        return this.text != null ? Integer.toString(this.code) + " " + this.agent + " " + Separators.DOUBLE_QUOTE + this.text + Separators.DOUBLE_QUOTE : Integer.toString(this.code) + " " + this.agent;
    }

    @Override // javax.sip.header.WarningHeader
    public String getAgent() {
        return this.agent;
    }

    @Override // javax.sip.header.WarningHeader
    public int getCode() {
        return this.code;
    }

    @Override // javax.sip.header.WarningHeader
    public String getText() {
        return this.text;
    }

    @Override // javax.sip.header.WarningHeader
    public void setAgent(String str) throws ParseException {
        if (str == null) {
            throw new NullPointerException("the host parameter in the Warning header is null");
        }
        this.agent = str;
    }

    @Override // javax.sip.header.WarningHeader
    public void setCode(int i2) throws InvalidArgumentException {
        if (i2 <= 99 || i2 >= 1000) {
            throw new InvalidArgumentException("Code parameter in the Warning header is invalid: code=" + i2);
        }
        this.code = i2;
    }

    @Override // javax.sip.header.WarningHeader
    public void setText(String str) throws ParseException {
        if (str == null) {
            throw new ParseException("The text parameter in the Warning header is null", 0);
        }
        this.text = str;
    }
}

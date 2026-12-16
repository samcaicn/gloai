package gov.nist.javax.sip.header;

import java.text.ParseException;
import javax.sip.InvalidArgumentException;
import javax.sip.header.RetryAfterHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class RetryAfter extends ParametersHeader implements RetryAfterHeader {
    public static final String DURATION = "duration";
    private static final long serialVersionUID = -1029458515616146140L;
    protected String comment;
    protected Integer retryAfter;

    public RetryAfter() {
        super("Retry-After");
        this.retryAfter = new Integer(0);
    }

    @Override // gov.nist.javax.sip.header.ParametersHeader, gov.nist.javax.sip.header.SIPHeader
    public String encodeBody() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.retryAfter != null) {
            stringBuffer.append((Object) this.retryAfter);
        }
        if (this.comment != null) {
            stringBuffer.append(" (" + this.comment + ")");
        }
        if (!this.parameters.isEmpty()) {
            stringBuffer.append(";" + this.parameters.encode());
        }
        return stringBuffer.toString();
    }

    @Override // javax.sip.header.RetryAfterHeader
    public String getComment() {
        return this.comment;
    }

    @Override // javax.sip.header.RetryAfterHeader
    public int getDuration() {
        if (getParameter("duration") == null) {
            return -1;
        }
        return super.getParameterAsInt("duration");
    }

    @Override // javax.sip.header.RetryAfterHeader
    public int getRetryAfter() {
        return this.retryAfter.intValue();
    }

    @Override // javax.sip.header.RetryAfterHeader
    public boolean hasComment() {
        return this.comment != null;
    }

    @Override // javax.sip.header.RetryAfterHeader
    public void removeComment() {
        this.comment = null;
    }

    @Override // javax.sip.header.RetryAfterHeader
    public void removeDuration() {
        super.removeParameter("duration");
    }

    @Override // javax.sip.header.RetryAfterHeader
    public void setComment(String str) throws ParseException {
        if (str == null) {
            throw new NullPointerException("the comment parameter is null");
        }
        this.comment = str;
    }

    @Override // javax.sip.header.RetryAfterHeader
    public void setDuration(int i2) throws InvalidArgumentException {
        if (i2 < 0) {
            throw new InvalidArgumentException("the duration parameter is <0");
        }
        setParameter("duration", i2);
    }

    @Override // javax.sip.header.RetryAfterHeader
    public void setRetryAfter(int i2) throws InvalidArgumentException {
        if (i2 < 0) {
            throw new InvalidArgumentException("invalid parameter " + i2);
        }
        this.retryAfter = Integer.valueOf(i2);
    }
}

package gov.nist.javax.sip.header;

import javax.sip.InvalidArgumentException;
import javax.sip.header.TimeStampHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class TimeStamp extends SIPHeader implements TimeStampHeader {
    private static final long serialVersionUID = -3711322366481232720L;
    protected int delay;
    protected float delayFloat;
    protected long timeStamp;
    private float timeStampFloat;

    public TimeStamp() {
        super("Timestamp");
        this.timeStamp = -1L;
        this.delay = -1;
        this.delayFloat = -1.0f;
        this.timeStampFloat = -1.0f;
        this.delay = -1;
    }

    private String getDelayAsString() {
        return (this.delay == -1 && this.delayFloat == -1.0f) ? "" : this.delay != -1 ? Integer.toString(this.delay) : Float.toString(this.delayFloat);
    }

    private String getTimeStampAsString() {
        return (this.timeStamp == -1 && this.timeStampFloat == -1.0f) ? "" : this.timeStamp != -1 ? Long.toString(this.timeStamp) : Float.toString(this.timeStampFloat);
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    public String encodeBody() {
        StringBuffer stringBuffer = new StringBuffer();
        String timeStampAsString = getTimeStampAsString();
        String delayAsString = getDelayAsString();
        if (timeStampAsString.equals("") && delayAsString.equals("")) {
            return "";
        }
        if (!timeStampAsString.equals("")) {
            stringBuffer.append(timeStampAsString);
        }
        if (!delayAsString.equals("")) {
            stringBuffer.append(" ").append(delayAsString);
        }
        return stringBuffer.toString();
    }

    @Override // javax.sip.header.TimeStampHeader
    public float getDelay() {
        return this.delayFloat == -1.0f ? Float.valueOf(this.delay).floatValue() : this.delayFloat;
    }

    @Override // javax.sip.header.TimeStampHeader
    public long getTime() {
        return this.timeStamp == -1 ? this.timeStampFloat : this.timeStamp;
    }

    @Override // javax.sip.header.TimeStampHeader
    public int getTimeDelay() {
        return this.delay == -1 ? (int) this.delayFloat : this.delay;
    }

    @Override // javax.sip.header.TimeStampHeader
    public float getTimeStamp() {
        return this.timeStampFloat == -1.0f ? Float.valueOf((float) this.timeStamp).floatValue() : this.timeStampFloat;
    }

    @Override // javax.sip.header.TimeStampHeader
    public boolean hasDelay() {
        return this.delay != -1;
    }

    @Override // javax.sip.header.TimeStampHeader
    public void removeDelay() {
        this.delay = -1;
    }

    @Override // javax.sip.header.TimeStampHeader
    public void setDelay(float f2) throws InvalidArgumentException {
        if (f2 < 0.0f && f2 != -1.0f) {
            throw new InvalidArgumentException("JAIN-SIP Exception, TimeStamp, setDelay(), the delay parameter is <0");
        }
        this.delayFloat = f2;
        this.delay = -1;
    }

    @Override // javax.sip.header.TimeStampHeader
    public void setTime(long j2) throws InvalidArgumentException {
        if (j2 < -1) {
            throw new InvalidArgumentException("Illegal timestamp");
        }
        this.timeStamp = j2;
        this.timeStampFloat = -1.0f;
    }

    @Override // javax.sip.header.TimeStampHeader
    public void setTimeDelay(int i2) throws InvalidArgumentException {
        if (i2 < -1) {
            throw new InvalidArgumentException("Value out of range " + i2);
        }
        this.delay = i2;
        this.delayFloat = -1.0f;
    }

    @Override // javax.sip.header.TimeStampHeader
    public void setTimeStamp(float f2) throws InvalidArgumentException {
        if (f2 < 0.0f) {
            throw new InvalidArgumentException("JAIN-SIP Exception, TimeStamp, setTimeStamp(), the timeStamp parameter is <0");
        }
        this.timeStamp = -1L;
        this.timeStampFloat = f2;
    }
}

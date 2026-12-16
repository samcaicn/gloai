package gov.nist.javax.sip.header;

import javax.sip.InvalidArgumentException;
import javax.sip.header.MaxForwardsHeader;
import javax.sip.header.TooManyHopsException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class MaxForwards extends SIPHeader implements MaxForwardsHeader {
    private static final long serialVersionUID = -3096874323347175943L;
    protected int maxForwards;

    public MaxForwards() {
        super("Max-Forwards");
    }

    public MaxForwards(int i2) throws InvalidArgumentException {
        super("Max-Forwards");
        setMaxForwards(i2);
    }

    @Override // javax.sip.header.MaxForwardsHeader
    public void decrementMaxForwards() throws TooManyHopsException {
        if (this.maxForwards <= 0) {
            throw new TooManyHopsException("has already reached 0!");
        }
        this.maxForwards--;
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    public String encodeBody() {
        return encodeBody(new StringBuffer()).toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gov.nist.javax.sip.header.SIPHeader
    public StringBuffer encodeBody(StringBuffer stringBuffer) {
        return stringBuffer.append(this.maxForwards);
    }

    @Override // gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MaxForwardsHeader) && getMaxForwards() == ((MaxForwardsHeader) obj).getMaxForwards();
    }

    @Override // javax.sip.header.MaxForwardsHeader
    public int getMaxForwards() {
        return this.maxForwards;
    }

    @Override // javax.sip.header.MaxForwardsHeader
    public boolean hasReachedZero() {
        return this.maxForwards == 0;
    }

    @Override // javax.sip.header.MaxForwardsHeader
    public void setMaxForwards(int i2) throws InvalidArgumentException {
        if (i2 < 0 || i2 > 255) {
            throw new InvalidArgumentException("bad max forwards value " + i2);
        }
        this.maxForwards = i2;
    }
}

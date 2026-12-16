package gov.nist.javax.sip.header;

import java.text.ParseException;
import javax.sip.InvalidArgumentException;
import javax.sip.header.RAckHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class RAck extends SIPHeader implements RAckHeader {
    private static final long serialVersionUID = 743999286077404118L;
    protected long cSeqNumber;
    protected String method;
    protected long rSeqNumber;

    public RAck() {
        super("RAck");
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    protected String encodeBody() {
        return new StringBuffer().append(this.rSeqNumber).append(" ").append(this.cSeqNumber).append(" ").append(this.method).toString();
    }

    @Override // javax.sip.header.RAckHeader
    public int getCSeqNumber() {
        return (int) this.cSeqNumber;
    }

    public long getCSeqNumberLong() {
        return this.cSeqNumber;
    }

    @Override // javax.sip.header.RAckHeader
    public long getCSequenceNumber() {
        return this.cSeqNumber;
    }

    @Override // javax.sip.header.RAckHeader
    public String getMethod() {
        return this.method;
    }

    @Override // javax.sip.header.RAckHeader
    public int getRSeqNumber() {
        return (int) this.rSeqNumber;
    }

    @Override // javax.sip.header.RAckHeader
    public long getRSequenceNumber() {
        return this.rSeqNumber;
    }

    @Override // javax.sip.header.RAckHeader
    public void setCSeqNumber(int i2) throws InvalidArgumentException {
        setCSequenceNumber(i2);
    }

    @Override // javax.sip.header.RAckHeader
    public void setCSequenceNumber(long j2) throws InvalidArgumentException {
        if (j2 <= 0 || j2 > 2147483648L) {
            throw new InvalidArgumentException("Bad CSeq # " + j2);
        }
        this.cSeqNumber = j2;
    }

    @Override // javax.sip.header.RAckHeader
    public void setMethod(String str) throws ParseException {
        this.method = str;
    }

    @Override // javax.sip.header.RAckHeader
    public void setRSeqNumber(int i2) throws InvalidArgumentException {
        setRSequenceNumber(i2);
    }

    @Override // javax.sip.header.RAckHeader
    public void setRSequenceNumber(long j2) throws InvalidArgumentException {
        if (j2 <= 0 || this.cSeqNumber > 2147483648L) {
            throw new InvalidArgumentException("Bad rSeq # " + j2);
        }
        this.rSeqNumber = j2;
    }
}

package gov.nist.javax.sip.header;

import javax.sip.InvalidArgumentException;
import javax.sip.header.RSeqHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class RSeq extends SIPHeader implements RSeqHeader {
    private static final long serialVersionUID = 8765762413224043394L;
    protected long sequenceNumber;

    public RSeq() {
        super("RSeq");
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    protected String encodeBody() {
        return Long.toString(this.sequenceNumber);
    }

    @Override // javax.sip.header.RSeqHeader
    public long getSeqNumber() {
        return this.sequenceNumber;
    }

    @Override // javax.sip.header.RSeqHeader
    public int getSequenceNumber() {
        return (int) this.sequenceNumber;
    }

    @Override // javax.sip.header.RSeqHeader
    public void setSeqNumber(long j2) throws InvalidArgumentException {
        if (j2 <= 0 || j2 > 2147483648L) {
            throw new InvalidArgumentException("Bad seq number " + j2);
        }
        this.sequenceNumber = j2;
    }

    @Override // javax.sip.header.RSeqHeader
    public void setSequenceNumber(int i2) throws InvalidArgumentException {
        setSeqNumber(i2);
    }
}

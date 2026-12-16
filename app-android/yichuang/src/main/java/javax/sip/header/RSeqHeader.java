package javax.sip.header;

import javax.sip.InvalidArgumentException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface RSeqHeader extends Header {
    public static final String NAME = "RSeq";

    long getSeqNumber();

    int getSequenceNumber();

    void setSeqNumber(long j) throws InvalidArgumentException;

    void setSequenceNumber(int i) throws InvalidArgumentException;
}

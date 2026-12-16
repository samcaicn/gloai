package javax.sip.header;

import java.text.ParseException;
import javax.sip.InvalidArgumentException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface RAckHeader extends Header {
    public static final String NAME = "RAck";

    int getCSeqNumber();

    long getCSequenceNumber();

    String getMethod();

    int getRSeqNumber();

    long getRSequenceNumber();

    void setCSeqNumber(int i) throws InvalidArgumentException;

    void setCSequenceNumber(long j) throws InvalidArgumentException;

    void setMethod(String str) throws ParseException;

    void setRSeqNumber(int i) throws InvalidArgumentException;

    void setRSequenceNumber(long j) throws InvalidArgumentException;
}

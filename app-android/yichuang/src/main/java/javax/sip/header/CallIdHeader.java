package javax.sip.header;

import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface CallIdHeader extends Header {
    public static final String NAME = "Call-ID";

    String getCallId();

    void setCallId(String str) throws ParseException;
}

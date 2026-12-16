package javax.sip.header;

import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface EventHeader extends Header, Parameters {
    public static final String NAME = "Event";

    String getEventId();

    String getEventType();

    void setEventId(String str) throws ParseException;

    void setEventType(String str) throws ParseException;
}

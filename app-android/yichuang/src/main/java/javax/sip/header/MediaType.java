package javax.sip.header;

import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface MediaType {
    String getContentSubType();

    String getContentType();

    void setContentSubType(String str) throws ParseException;

    void setContentType(String str) throws ParseException;
}

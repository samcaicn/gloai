package javax.sip.header;

import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface ContentLanguageHeader extends Header {
    public static final String NAME = "Content-Language";

    Locale getContentLanguage();

    String getLanguageTag();

    void setContentLanguage(Locale locale);

    void setLanguageTag(String str);
}

package javax.sip.header;

import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface ContentTypeHeader extends Header, MediaType, Parameters {
    public static final String NAME = "Content-Type";

    String getCharset();

    void setContentType(String str, String str2) throws ParseException;
}

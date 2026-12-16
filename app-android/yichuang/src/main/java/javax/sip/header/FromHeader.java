package javax.sip.header;

import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface FromHeader extends HeaderAddress, Header, Parameters {
    public static final String NAME = "From";

    String getDisplayName();

    String getTag();

    String getUserAtHostPort();

    boolean hasTag();

    void removeTag();

    void setTag(String str) throws ParseException;
}

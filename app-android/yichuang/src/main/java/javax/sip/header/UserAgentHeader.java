package javax.sip.header;

import java.text.ParseException;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface UserAgentHeader extends Header {
    public static final String NAME = "User-Agent";

    void addProductToken(String str);

    ListIterator getProduct();

    void setProduct(List list) throws ParseException;
}

package gov.nist.javax.sip.header.ims;

import javax.sip.header.Header;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface PPreferredServiceHeader extends Header {
    public static final String NAME = "P-Preferred-Service";

    String getApplicationIdentifiers();

    String getSubserviceIdentifiers();

    void setApplicationIdentifiers(String str);

    void setSubserviceIdentifiers(String str);
}

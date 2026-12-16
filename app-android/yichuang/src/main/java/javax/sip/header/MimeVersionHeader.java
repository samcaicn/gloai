package javax.sip.header;

import javax.sip.InvalidArgumentException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface MimeVersionHeader extends Header {
    public static final String NAME = "MIME-Version";

    int getMajorVersion();

    int getMinorVersion();

    void setMajorVersion(int i) throws InvalidArgumentException;

    void setMinorVersion(int i) throws InvalidArgumentException;
}

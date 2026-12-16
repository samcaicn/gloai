package javax.sip.address;

import java.io.Serializable;
import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface Address extends Cloneable, Serializable {
    Object clone();

    boolean equals(Object obj);

    String getDisplayName();

    String getHost();

    int getPort();

    URI getURI();

    String getUserAtHostPort();

    boolean hasDisplayName();

    int hashCode();

    boolean isSIPAddress();

    boolean isWildcard();

    void setDisplayName(String str) throws ParseException;

    void setURI(URI uri);

    void setWildCardFlag();
}

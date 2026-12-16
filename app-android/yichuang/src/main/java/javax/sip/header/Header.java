package javax.sip.header;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface Header extends Cloneable, Serializable {
    Object clone();

    boolean equals(Object obj);

    String getName();

    int hashCode();

    String toString();
}

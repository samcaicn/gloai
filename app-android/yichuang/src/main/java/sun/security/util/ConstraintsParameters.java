package sun.security.util;

import java.security.Key;
import java.util.Date;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface ConstraintsParameters {
    boolean anchorIsJdkCA();

    String extendedExceptionMsg();

    Date getDate();

    Set<Key> getKeys();

    String getVariant();
}

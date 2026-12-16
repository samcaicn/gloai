package android.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface TrustedTime {
    @Deprecated
    long currentTimeMillis();

    @Deprecated
    boolean forceRefresh();

    @Deprecated
    long getCacheAge();

    @Deprecated
    boolean hasCache();
}

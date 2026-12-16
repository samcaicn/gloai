package com.android.server;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface AppStateTracker {
    public static final String TAG = "AppStateTracker";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public interface BackgroundRestrictedAppListener {
        void updateBackgroundRestrictedForUidPackage(int i, String str, boolean z);
    }

    void addBackgroundRestrictedAppListener(BackgroundRestrictedAppListener backgroundRestrictedAppListener);

    boolean isAppBackgroundRestricted(int i, String str);
}

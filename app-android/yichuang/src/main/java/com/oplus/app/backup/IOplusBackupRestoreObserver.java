package com.oplus.app.backup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusBackupRestoreObserver {
    void onEnd();

    void onError(String str, int i, String str2);

    void onLaunchIntercept(String str);

    void onPackage(String str);

    void onStart(String str);

    void onSucceed(String str);

    void onUpdate(String str, long j, long j2);
}

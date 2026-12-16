package android.app.backup;

import android.annotation.SystemApi;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class BackupObserver {
    public void onUpdate(String currentBackupPackage, BackupProgress backupProgress) {
    }

    public void onResult(String currentBackupPackage, int status) {
    }

    public void backupFinished(int status) {
    }
}

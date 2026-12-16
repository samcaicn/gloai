package android.app.backup;

import android.app.backup.IBackupManagerMonitor;
import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class BackupManagerMonitorWrapper extends IBackupManagerMonitor.Stub {
    private final BackupManagerMonitor mMonitor;

    public BackupManagerMonitorWrapper(BackupManagerMonitor monitor) {
        this.mMonitor = monitor;
    }

    @Override // android.app.backup.IBackupManagerMonitor
    public void onEvent(Bundle event) throws RemoteException {
        if (this.mMonitor == null) {
            return;
        }
        this.mMonitor.onEvent(event);
    }
}

package com.oplus.app.backup;

import android.app.backup.IInstallObserver;
import android.content.Intent;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InstallObserverImpl extends IInstallObserver.Stub {
    private final IOplusBackupInstallObserver mObserver;

    public InstallObserverImpl(IOplusBackupInstallObserver observer) {
        this.mObserver = observer;
    }

    @Override // android.app.backup.IInstallObserver
    public void onInstallComplete(Intent result) throws RemoteException {
        if (this.mObserver != null) {
            this.mObserver.onInstallComplete(result);
        }
    }
}

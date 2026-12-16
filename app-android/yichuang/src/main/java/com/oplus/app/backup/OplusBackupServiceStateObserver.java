package com.oplus.app.backup;

import android.app.backup.IBackupServiceStateObserver;
import android.os.RemoteException;
import android.util.Singleton;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBackupServiceStateObserver extends IBackupServiceStateObserver.Stub {
    private static final Singleton<OplusBackupServiceStateObserver> INSTANCE = new Singleton<OplusBackupServiceStateObserver>() { // from class: com.oplus.app.backup.OplusBackupServiceStateObserver.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public OplusBackupServiceStateObserver m752create() {
            return new OplusBackupServiceStateObserver();
        }
    };
    private static final String TAG = "ServiceStateObserver";
    private IOplusBackupServiceStateObserver mObserver;

    private OplusBackupServiceStateObserver() {
    }

    public static OplusBackupServiceStateObserver getInstance() {
        return (OplusBackupServiceStateObserver) INSTANCE.get();
    }

    public void setObserver(IOplusBackupServiceStateObserver observer) {
        this.mObserver = observer;
    }

    @Override // android.app.backup.IBackupServiceStateObserver
    public void onServiceStateIdle() throws RemoteException {
        if (this.mObserver != null) {
            this.mObserver.onServiceStateIdle();
        }
    }
}

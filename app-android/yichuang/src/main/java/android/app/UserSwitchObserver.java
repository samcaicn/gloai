package android.app;

import android.app.IUserSwitchObserver;
import android.os.Bundle;
import android.os.IRemoteCallback;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class UserSwitchObserver extends IUserSwitchObserver.Stub {
    @Override // android.app.IUserSwitchObserver
    public void onBeforeUserSwitching(int newUserId, IRemoteCallback reply) throws RemoteException {
        if (reply != null) {
            reply.sendResult((Bundle) null);
        }
    }

    public void onUserSwitching(int newUserId, IRemoteCallback reply) throws RemoteException {
        if (reply != null) {
            reply.sendResult((Bundle) null);
        }
    }

    @Override // android.app.IUserSwitchObserver
    public void onUserSwitchComplete(int newUserId) throws RemoteException {
    }

    @Override // android.app.IUserSwitchObserver
    public void onForegroundProfileSwitch(int newProfileId) throws RemoteException {
    }

    @Override // android.app.IUserSwitchObserver
    public void onLockedBootComplete(int newUserId) throws RemoteException {
    }
}

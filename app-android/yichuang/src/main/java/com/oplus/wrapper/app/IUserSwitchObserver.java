package com.oplus.wrapper.app;

import android.app.IUserSwitchObserver;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IRemoteCallback;
import android.os.RemoteException;
import com.oplus.wrapper.os.IRemoteCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IUserSwitchObserver {
    @Deprecated
    void onBeforeUserSwitching(int i) throws RemoteException;

    void onBeforeUserSwitching(int i, IRemoteCallback iRemoteCallback) throws RemoteException;

    void onForegroundProfileSwitch(int i) throws RemoteException;

    void onLockedBootComplete(int i) throws RemoteException;

    void onUserSwitchComplete(int i) throws RemoteException;

    void onUserSwitching(int i, IRemoteCallback iRemoteCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IUserSwitchObserver {
        private final android.app.IUserSwitchObserver mTarget = new IUserSwitchObserver.Stub() { // from class: com.oplus.wrapper.app.IUserSwitchObserver.Stub.1
            public void onBeforeUserSwitching(int i, final android.os.IRemoteCallback iRemoteCallback) throws RemoteException {
                IRemoteCallback.Stub stub = new IRemoteCallback.Stub() { // from class: com.oplus.wrapper.app.IUserSwitchObserver.Stub.1.1
                    @Override // com.oplus.wrapper.os.IRemoteCallback
                    public void sendResult(Bundle data) throws RemoteException {
                        iRemoteCallback.sendResult(data);
                    }
                };
                Stub.this.onBeforeUserSwitching(i, stub);
            }

            public void onUserSwitching(int i, final android.os.IRemoteCallback iRemoteCallback) throws RemoteException {
                IRemoteCallback.Stub stub = new IRemoteCallback.Stub() { // from class: com.oplus.wrapper.app.IUserSwitchObserver.Stub.1.2
                    @Override // com.oplus.wrapper.os.IRemoteCallback
                    public void sendResult(Bundle data) throws RemoteException {
                        iRemoteCallback.sendResult(data);
                    }
                };
                Stub.this.onUserSwitching(i, stub);
            }

            public void onUserSwitchComplete(int i) throws RemoteException {
                Stub.this.onUserSwitchComplete(i);
            }

            public void onForegroundProfileSwitch(int i) throws RemoteException {
                Stub.this.onForegroundProfileSwitch(i);
            }

            public void onLockedBootComplete(int i) throws RemoteException {
                Stub.this.onLockedBootComplete(i);
            }
        };

        public static IUserSwitchObserver asInterface(IBinder obj) {
            return new Proxy(IUserSwitchObserver.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IUserSwitchObserver {
            private final android.app.IUserSwitchObserver mTarget;

            Proxy(android.app.IUserSwitchObserver target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.app.IUserSwitchObserver
            public void onBeforeUserSwitching(int newUserId) throws RemoteException {
            }

            @Override // com.oplus.wrapper.app.IUserSwitchObserver
            public void onBeforeUserSwitching(int newUserId, final IRemoteCallback reply) throws RemoteException {
                this.mTarget.onBeforeUserSwitching(newUserId, new IRemoteCallback.Stub() { // from class: com.oplus.wrapper.app.IUserSwitchObserver.Stub.Proxy.1
                    public void sendResult(Bundle data) throws RemoteException {
                        reply.sendResult(data);
                    }
                });
            }

            @Override // com.oplus.wrapper.app.IUserSwitchObserver
            public void onUserSwitching(int newUserId, final com.oplus.wrapper.os.IRemoteCallback reply) throws RemoteException {
                this.mTarget.onUserSwitching(newUserId, new IRemoteCallback.Stub() { // from class: com.oplus.wrapper.app.IUserSwitchObserver.Stub.Proxy.2
                    public void sendResult(Bundle data) throws RemoteException {
                        reply.sendResult(data);
                    }
                });
            }

            @Override // com.oplus.wrapper.app.IUserSwitchObserver
            public void onUserSwitchComplete(int newUserId) throws RemoteException {
                this.mTarget.onUserSwitchComplete(newUserId);
            }

            @Override // com.oplus.wrapper.app.IUserSwitchObserver
            public void onForegroundProfileSwitch(int newProfileId) throws RemoteException {
                this.mTarget.onForegroundProfileSwitch(newProfileId);
            }

            @Override // com.oplus.wrapper.app.IUserSwitchObserver
            public void onLockedBootComplete(int newUserId) throws RemoteException {
                this.mTarget.onLockedBootComplete(newUserId);
            }
        }
    }
}

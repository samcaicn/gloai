package com.oplus.wrapper.service.attention;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.service.attention.IAttentionCallback;
import android.service.attention.IAttentionService;
import android.service.attention.IProximityUpdateCallback;
import com.oplus.wrapper.service.attention.IAttentionCallback;
import com.oplus.wrapper.service.attention.IProximityUpdateCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IAttentionService {
    void cancelAttentionCheck(IAttentionCallback iAttentionCallback) throws RemoteException;

    void checkAttention(IAttentionCallback iAttentionCallback) throws RemoteException;

    void onStartProximityUpdates(IProximityUpdateCallback iProximityUpdateCallback) throws RemoteException;

    void onStopProximityUpdates() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IAttentionService {
        private final android.service.attention.IAttentionService mTarget = new IAttentionService.Stub() { // from class: com.oplus.wrapper.service.attention.IAttentionService.Stub.1
            public void checkAttention(final android.service.attention.IAttentionCallback callback) throws RemoteException {
                IAttentionCallback attentionCallback = new IAttentionCallback.Stub() { // from class: com.oplus.wrapper.service.attention.IAttentionService.Stub.1.1
                    @Override // com.oplus.wrapper.service.attention.IAttentionCallback
                    public void onSuccess(int result, long timestamp) throws RemoteException {
                        if (callback != null) {
                            callback.onSuccess(result, timestamp);
                        }
                    }

                    @Override // com.oplus.wrapper.service.attention.IAttentionCallback
                    public void onFailure(int error) throws RemoteException {
                        if (callback != null) {
                            callback.onFailure(error);
                        }
                    }
                };
                Stub.this.checkAttention(attentionCallback);
            }

            public void cancelAttentionCheck(final android.service.attention.IAttentionCallback callback) throws RemoteException {
                IAttentionCallback attentionCallback = new IAttentionCallback.Stub() { // from class: com.oplus.wrapper.service.attention.IAttentionService.Stub.1.2
                    @Override // com.oplus.wrapper.service.attention.IAttentionCallback
                    public void onSuccess(int result, long timestamp) throws RemoteException {
                        if (callback != null) {
                            callback.onSuccess(result, timestamp);
                        }
                    }

                    @Override // com.oplus.wrapper.service.attention.IAttentionCallback
                    public void onFailure(int error) throws RemoteException {
                        if (callback != null) {
                            callback.onFailure(error);
                        }
                    }
                };
                Stub.this.cancelAttentionCheck(attentionCallback);
            }

            public void onStartProximityUpdates(final android.service.attention.IProximityUpdateCallback callback) throws RemoteException {
                IProximityUpdateCallback proximityUpdateCallback = new IProximityUpdateCallback.Stub() { // from class: com.oplus.wrapper.service.attention.IAttentionService.Stub.1.3
                    @Override // com.oplus.wrapper.service.attention.IProximityUpdateCallback
                    public void onProximityUpdate(double distance) throws RemoteException {
                        if (callback != null) {
                            callback.onProximityUpdate(distance);
                        }
                    }
                };
                Stub.this.onStartProximityUpdates(proximityUpdateCallback);
            }

            public void onStopProximityUpdates() throws RemoteException {
                Stub.this.onStopProximityUpdates();
            }
        };

        public static IAttentionService asInterface(IBinder obj) {
            return new Proxy(IAttentionService.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IAttentionService {
            private final android.service.attention.IAttentionService mTarget;

            Proxy(android.service.attention.IAttentionService target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.service.attention.IAttentionService
            public void checkAttention(final IAttentionCallback callback) throws RemoteException {
                this.mTarget.checkAttention(new IAttentionCallback.Stub() { // from class: com.oplus.wrapper.service.attention.IAttentionService.Stub.Proxy.1
                    public void onSuccess(int result, long timestamp) throws RemoteException {
                        if (callback != null) {
                            callback.onSuccess(result, timestamp);
                        }
                    }

                    public void onFailure(int error) throws RemoteException {
                        if (callback != null) {
                            callback.onFailure(error);
                        }
                    }
                });
            }

            @Override // com.oplus.wrapper.service.attention.IAttentionService
            public void cancelAttentionCheck(final IAttentionCallback callback) throws RemoteException {
                this.mTarget.cancelAttentionCheck(new IAttentionCallback.Stub() { // from class: com.oplus.wrapper.service.attention.IAttentionService.Stub.Proxy.2
                    public void onSuccess(int result, long timestamp) throws RemoteException {
                        if (callback != null) {
                            callback.onSuccess(result, timestamp);
                        }
                    }

                    public void onFailure(int error) throws RemoteException {
                        if (callback != null) {
                            callback.onFailure(error);
                        }
                    }
                });
            }

            @Override // com.oplus.wrapper.service.attention.IAttentionService
            public void onStartProximityUpdates(final IProximityUpdateCallback callback) throws RemoteException {
                this.mTarget.onStartProximityUpdates(new IProximityUpdateCallback.Stub() { // from class: com.oplus.wrapper.service.attention.IAttentionService.Stub.Proxy.3
                    public void onProximityUpdate(double distance) throws RemoteException {
                        if (callback != null) {
                            callback.onProximityUpdate(distance);
                        }
                    }
                });
            }

            @Override // com.oplus.wrapper.service.attention.IAttentionService
            public void onStopProximityUpdates() throws RemoteException {
                this.mTarget.onStopProximityUpdates();
            }
        }
    }
}

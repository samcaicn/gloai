package android.net.connectivity.android.net;

import android.net.ConnectivityManager;
import android.net.QosCallback;
import android.net.QosCallbackException;
import android.net.QosSession;
import android.net.connectivity.android.net.IQosCallback;
import android.telephony.data.EpsBearerQosSessionAttributes;
import android.telephony.data.NrQosSessionAttributes;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class QosCallbackConnection extends IQosCallback.Stub {
    private volatile QosCallback mCallback;
    private final ConnectivityManager mConnectivityManager;
    private final Executor mExecutor;

    public QosCallback getCallback() {
        return this.mCallback;
    }

    public QosCallbackConnection(ConnectivityManager connectivityManager, QosCallback callback, Executor executor) {
        this.mConnectivityManager = (ConnectivityManager) Objects.requireNonNull(connectivityManager, "connectivityManager must be non-null");
        this.mCallback = (QosCallback) Objects.requireNonNull(callback, "callback must be non-null");
        this.mExecutor = (Executor) Objects.requireNonNull(executor, "executor must be non-null");
    }

    @Override // android.net.connectivity.android.net.IQosCallback
    public void onQosEpsBearerSessionAvailable(final QosSession session, final EpsBearerQosSessionAttributes attributes) {
        this.mExecutor.execute(new Runnable() { // from class: android.net.connectivity.android.net.QosCallbackConnection$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                QosCallbackConnection.this.lambda$onQosEpsBearerSessionAvailable$0(session, attributes);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onQosEpsBearerSessionAvailable$0(QosSession session, EpsBearerQosSessionAttributes attributes) {
        QosCallback callback = this.mCallback;
        if (callback != null) {
            callback.onQosSessionAvailable(session, attributes);
        }
    }

    @Override // android.net.connectivity.android.net.IQosCallback
    public void onNrQosSessionAvailable(final QosSession session, final NrQosSessionAttributes attributes) {
        this.mExecutor.execute(new Runnable() { // from class: android.net.connectivity.android.net.QosCallbackConnection$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                QosCallbackConnection.this.lambda$onNrQosSessionAvailable$1(session, attributes);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNrQosSessionAvailable$1(QosSession session, NrQosSessionAttributes attributes) {
        QosCallback callback = this.mCallback;
        if (callback != null) {
            callback.onQosSessionAvailable(session, attributes);
        }
    }

    @Override // android.net.connectivity.android.net.IQosCallback
    public void onQosSessionLost(final QosSession session) {
        this.mExecutor.execute(new Runnable() { // from class: android.net.connectivity.android.net.QosCallbackConnection$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                QosCallbackConnection.this.lambda$onQosSessionLost$2(session);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onQosSessionLost$2(QosSession session) {
        QosCallback callback = this.mCallback;
        if (callback != null) {
            callback.onQosSessionLost(session);
        }
    }

    @Override // android.net.connectivity.android.net.IQosCallback
    public void onError(final int errorType) {
        this.mExecutor.execute(new Runnable() { // from class: android.net.connectivity.android.net.QosCallbackConnection$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                QosCallbackConnection.this.lambda$onError$3(errorType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onError$3(int errorType) {
        QosCallback callback = this.mCallback;
        if (callback != null) {
            stopReceivingMessages();
            this.mConnectivityManager.unregisterQosCallback(callback);
            callback.onError(QosCallbackException.createException(errorType));
        }
    }

    public void stopReceivingMessages() {
        this.mCallback = null;
    }
}

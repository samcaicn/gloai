package android.net.wifi;

import android.net.wifi.IOplusWifiOlkEventCallback;
import android.os.Bundle;
import com.oplus.wifi.OplusWifiOlkEventCallback;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusWifiOlkEventCallbackProxy extends IOplusWifiOlkEventCallback.Stub {
    private OplusWifiOlkEventCallback mCallback;
    private Executor mExecutor;

    public OplusWifiOlkEventCallbackProxy(Executor executor, OplusWifiOlkEventCallback callback) {
        this.mExecutor = executor;
        this.mCallback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRoamingEvent$0(int status, Bundle extras) {
        this.mCallback.onRoamingEvent(status, extras);
    }

    @Override // android.net.wifi.IOplusWifiOlkEventCallback
    public void onRoamingEvent(final int status, final Bundle extras) {
        this.mExecutor.execute(new Runnable() { // from class: android.net.wifi.OplusWifiOlkEventCallbackProxy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OplusWifiOlkEventCallbackProxy.this.lambda$onRoamingEvent$0(status, extras);
            }
        });
    }
}

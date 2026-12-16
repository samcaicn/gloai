package android.net.wifi;

import android.net.wifi.IOplusWifiBwCallback;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusWifiBwCallbackProxy extends IOplusWifiBwCallback.Stub {
    private OplusWifiBwCallback mCallback;
    private Executor mExector;

    public OplusWifiBwCallbackProxy(Executor executor, OplusWifiBwCallback callback) {
        this.mCallback = callback;
        this.mExector = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBwLevelChange$0(int bw) {
        this.mCallback.onBwLevelChange(bw);
    }

    @Override // android.net.wifi.IOplusWifiBwCallback
    public void onBwLevelChange(final int bw) {
        this.mExector.execute(new Runnable() { // from class: android.net.wifi.OplusWifiBwCallbackProxy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OplusWifiBwCallbackProxy.this.lambda$onBwLevelChange$0(bw);
            }
        });
    }
}

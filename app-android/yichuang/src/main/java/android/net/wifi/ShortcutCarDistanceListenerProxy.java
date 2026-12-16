package android.net.wifi;

import android.net.wifi.IShortcutCarDistanceListener;
import android.os.Handler;
import android.os.Looper;
import com.oplus.app.ShortcutCarDistanceListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ShortcutCarDistanceListenerProxy extends IShortcutCarDistanceListener.Stub {
    private ShortcutCarDistanceListener mCallback;
    private final Handler mHandler;

    public ShortcutCarDistanceListenerProxy(Looper looper, ShortcutCarDistanceListener callback) {
        this.mCallback = callback;
        this.mHandler = new Handler(looper);
    }

    @Override // android.net.wifi.IShortcutCarDistanceListener
    public void showCarDistanceDetectionState(final int state, final String address) {
        this.mHandler.post(new Runnable() { // from class: android.net.wifi.ShortcutCarDistanceListenerProxy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ShortcutCarDistanceListenerProxy.this.lambda$showCarDistanceDetectionState$0(state, address);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCarDistanceDetectionState$0(int state, String address) {
        this.mCallback.showCarDistanceDetectionState(state, address);
    }
}

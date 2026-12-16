package android.net.wifi;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusWifiBwCallbackImpl implements OplusWifiBwCallback {
    private static final String TAG = "callback impl";

    public OplusWifiBwCallbackImpl() {
        Log.d(TAG, "get bw callback impl");
    }

    @Override // android.net.wifi.OplusWifiBwCallback
    public void onBwLevelChange(int bw) {
        Log.d(TAG, "on bw level change");
    }
}

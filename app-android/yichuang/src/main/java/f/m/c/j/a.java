package f.m.c.j;

import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;

/* compiled from: AutoFocusCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a implements Camera.AutoFocusCallback {
    public static final String c = a.class.getSimpleName();
    public Handler a;
    public int b;

    public void a(Handler handler, int i) {
        this.a = handler;
        this.b = i;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        Handler handler = this.a;
        if (handler != null) {
            this.a.sendMessageDelayed(handler.obtainMessage(this.b, Boolean.valueOf(z)), 1500L);
            this.a = null;
            return;
        }
        Log.d(c, "Got auto-focus callback, but no handler for it");
    }
}

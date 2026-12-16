package WV;

import android.os.Looper;
import java.util.WeakHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1247iq extends ThreadLocal {
    public final /* synthetic */ int a;

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, WV.GU] */
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                Thread.currentThread();
                if (KU.b == null) {
                    KU.b = Looper.getMainLooper().getThread();
                }
                ?? obj = new Object();
                obj.a = false;
                obj.b = null;
                Thread currentThread = Thread.currentThread();
                WeakHashMap weakHashMap = AbstractC1375kq.b;
                synchronized (weakHashMap) {
                    weakHashMap.put(currentThread, obj);
                }
                return obj;
            default:
                return (GU) AbstractC1375kq.c.get();
        }
    }
}

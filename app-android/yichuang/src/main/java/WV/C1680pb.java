package WV;

import android.content.IntentFilter;
import android.os.BatteryManager;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1680pb {
    public static final InterfaceC1025fO f = PostTask.a(1);
    public final C0780bb a;
    public final IntentFilter b;
    public final C1488mb c;
    public final C1616ob d;
    public volatile boolean e;

    public C1680pb(C0780bb c0780bb) {
        C1616ob c1616ob = new C1616ob((BatteryManager) AbstractC0721ah.a.getSystemService("batterymanager"));
        this.b = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        this.c = new C1488mb(this);
        this.a = c0780bb;
        this.d = c1616ob;
    }
}

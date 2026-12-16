package WV;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1374kp extends AbstractC1630op implements OY, InterfaceC0517Ty, InterfaceC0830cN, InterfaceC0404Pp {
    public final MainActivity a;
    public final MainActivity b;
    public final Handler c;
    public final C0301Lp d;
    public final /* synthetic */ MainActivity e;

    public C1374kp(MainActivity mainActivity) {
        this.e = mainActivity;
        Handler handler = new Handler();
        this.a = mainActivity;
        this.b = mainActivity;
        this.c = handler;
        this.d = new C0301Lp();
    }

    @Override // WV.InterfaceC0830cN
    public final XM b() {
        return this.e.d.b;
    }

    @Override // WV.OY
    public final NY c() {
        return this.e.c();
    }

    @Override // WV.InterfaceC0517Ty
    public final C0569Vy d() {
        return this.e.s;
    }

    @Override // WV.AbstractC1630op
    public final View e(int i) {
        return this.e.findViewById(i);
    }

    @Override // WV.AbstractC1630op
    public final boolean f() {
        Window window = this.e.getWindow();
        if (window != null && window.peekDecorView() != null) {
            return true;
        }
        return false;
    }

    @Override // WV.InterfaceC0404Pp
    public final void a() {
    }
}

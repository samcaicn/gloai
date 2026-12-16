package WV;

import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0576Wf extends AbstractC2214xy implements InterfaceC1759qq {
    public final /* synthetic */ int b;
    public final /* synthetic */ MainActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0576Wf(MainActivity mainActivity, int i) {
        super(0);
        this.b = i;
        this.c = mainActivity;
    }

    @Override // WV.InterfaceC1759qq
    public final Object a() {
        Bundle bundle;
        switch (this.b) {
            case 0:
                MainActivity mainActivity = this.c;
                Application application = mainActivity.getApplication();
                if (mainActivity.getIntent() != null) {
                    bundle = mainActivity.getIntent().getExtras();
                } else {
                    bundle = null;
                }
                return new C0895dN(application, mainActivity, bundle);
            case 1:
                this.c.reportFullyDrawn();
                return MW.a;
            case 2:
                MainActivity mainActivity2 = this.c;
                return new C1695pq(mainActivity2.f, new C0576Wf(mainActivity2, 1));
            default:
                final MainActivity mainActivity3 = this.c;
                final C2042vG c2042vG = new C2042vG(new RunnableC0316Mf(1, mainActivity3));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (!AbstractC1190hx.a(Looper.myLooper(), Looper.getMainLooper())) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: WV.Xf
                            @Override // java.lang.Runnable
                            public final void run() {
                                MainActivity mainActivity4 = mainActivity3;
                                C2042vG c2042vG2 = c2042vG;
                                int i = MainActivity.D;
                                mainActivity4.a.a(new C0420Qf(c2042vG2, mainActivity4));
                            }
                        });
                    } else {
                        mainActivity3.a.a(new C0420Qf(c2042vG, mainActivity3));
                    }
                }
                return c2042vG;
        }
    }
}

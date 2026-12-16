package WV;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0638Yp implements InterfaceC0303Ls, InterfaceC0830cN, OY {
    public final AbstractComponentCallbacksC1117gp a;
    public final NY b;
    public final RunnableC0729ap c;
    public C0569Vy d = null;
    public ZM e = null;

    public C0638Yp(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp, NY ny, RunnableC0729ap runnableC0729ap) {
        this.a = abstractComponentCallbacksC1117gp;
        this.b = ny;
        this.c = runnableC0729ap;
    }

    @Override // WV.InterfaceC0303Ls
    public final C1080gE a() {
        Application application;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.a;
        Context applicationContext = abstractComponentCallbacksC1117gp.J().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        C1080gE c1080gE = new C1080gE(0);
        if (application != null) {
            c1080gE.a(JY.d, application);
        }
        c1080gE.a(RM.a, abstractComponentCallbacksC1117gp);
        c1080gE.a(RM.b, this);
        Bundle bundle = abstractComponentCallbacksC1117gp.f;
        if (bundle != null) {
            c1080gE.a(RM.c, bundle);
        }
        return c1080gE;
    }

    @Override // WV.InterfaceC0830cN
    public final XM b() {
        f();
        return this.e.b;
    }

    @Override // WV.OY
    public final NY c() {
        f();
        return this.b;
    }

    @Override // WV.InterfaceC0517Ty
    public final C0569Vy d() {
        f();
        return this.d;
    }

    public final void e(EnumC0413Py enumC0413Py) {
        this.d.d(enumC0413Py);
    }

    public final void f() {
        if (this.d == null) {
            this.d = new C0569Vy(this);
            ZM zm = new ZM(new C0766bN(this, new YM(this)));
            this.e = zm;
            zm.a();
            this.c.run();
        }
    }
}

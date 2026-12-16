package WV;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DialogC0785bg extends Dialog implements InterfaceC0517Ty, InterfaceC0830cN {
    public C0569Vy a;
    public final ZM b;
    public final C2042vG c;

    public DialogC0785bg(Context context, int i) {
        super(context, i);
        this.b = new ZM(new C0766bN(this, new YM(this)));
        this.c = new C2042vG(new Runnable() { // from class: WV.ag
            @Override // java.lang.Runnable
            public final void run() {
                DialogC0785bg.a(DialogC0785bg.this);
            }
        });
    }

    public static void a(DialogC0785bg dialogC0785bg) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addContentView(view, layoutParams);
    }

    @Override // WV.InterfaceC0830cN
    public final XM b() {
        return this.b.b;
    }

    public final void c() {
        getWindow().getDecorView().setTag(WJ.C1, this);
        getWindow().getDecorView().setTag(WJ.D1, this);
        getWindow().getDecorView().setTag(WJ.E1, this);
    }

    @Override // WV.InterfaceC0517Ty
    public final C0569Vy d() {
        C0569Vy c0569Vy = this.a;
        if (c0569Vy == null) {
            C0569Vy c0569Vy2 = new C0569Vy(this);
            this.a = c0569Vy2;
            return c0569Vy2;
        }
        return c0569Vy;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.c.b();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            C2042vG c2042vG = this.c;
            c2042vG.e = onBackInvokedDispatcher;
            c2042vG.c(c2042vG.g);
        }
        this.b.b(bundle);
        C0569Vy c0569Vy = this.a;
        if (c0569Vy == null) {
            c0569Vy = new C0569Vy(this);
            this.a = c0569Vy;
        }
        c0569Vy.d(EnumC0413Py.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        this.b.c(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        C0569Vy c0569Vy = this.a;
        if (c0569Vy == null) {
            c0569Vy = new C0569Vy(this);
            this.a = c0569Vy;
        }
        c0569Vy.d(EnumC0413Py.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        C0569Vy c0569Vy = this.a;
        if (c0569Vy == null) {
            c0569Vy = new C0569Vy(this);
            this.a = c0569Vy;
        }
        c0569Vy.d(EnumC0413Py.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        c();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.setContentView(view, layoutParams);
    }
}

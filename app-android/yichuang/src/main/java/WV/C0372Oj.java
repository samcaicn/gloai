package WV;

import android.content.Context;
import android.graphics.Rect;
import android.os.DeadObjectException;
import android.util.Log;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Oj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0372Oj {
    public InterfaceC2145wt a;
    public String b;
    public final ServiceConnectionC0346Nj c = new ServiceConnectionC0346Nj(this);
    public C0554Vj d;
    public Context e;

    public final boolean a() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final void b() {
        if (a()) {
            BinderC0424Qj binderC0424Qj = this.d.a.i;
            try {
                ((C2017ut) this.a).O(binderC0424Qj, this.b + "|webview");
            } catch (DeadObjectException e) {
                Log.e("cr_DWServiceBinder", "registerCallback failed due to DeadObjectException.", e);
                c();
            } catch (Exception e2) {
                Log.e("cr_DWServiceBinder", "registerCallback failed.", e2);
            }
        }
    }

    public final void c() {
        this.a = null;
        this.b = "";
    }

    public final void d(Context context) {
        if (!a()) {
            return;
        }
        if (a()) {
            try {
                ((C2017ut) this.a).P(this.d.a.i);
            } catch (DeadObjectException e) {
                Log.e("cr_DWServiceBinder", "unregisterCallback failed due to DeadObjectException.", e);
                c();
            } catch (Exception e2) {
                Log.e("cr_DWServiceBinder", "unregisterCallback failed.", e2);
            }
        }
        try {
            context.unbindService(this.c);
        } catch (IllegalArgumentException e3) {
            Log.e("cr_DWServiceBinder", "unbindService failed : ".concat(String.valueOf(e3)));
        }
        c();
    }

    public final void e(View view, Rect rect, boolean z) {
        if (a()) {
            try {
                ((C2017ut) this.a).t(AbstractC0320Mj.b(view, rect, z));
            } catch (DeadObjectException e) {
                Log.e("cr_DWServiceBinder", "updateEditableBounds failed due to DeadObjectException.", e);
                c();
            } catch (Exception e2) {
                Log.e("cr_DWServiceBinder", "updateEditableBounds failed.", e2);
            }
        }
    }
}

package WV;

import android.content.Context;
import android.view.View;
import android.widget.ListAdapter;
import java.util.ArrayList;
import org.chromium.content.browser.GestureListenerManagerImpl;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NN implements DN {
    public final CN a;
    public final C0114Ek b;
    public boolean c;

    public NN(Context context, CN cn, View view, ArrayList arrayList, int[] iArr, boolean z, WebContents webContents) {
        int i;
        this.a = cn;
        C0114Ek c0114Ek = new C0114Ek(context, view);
        this.b = c0114Ek;
        c0114Ek.a.i.setOnItemClickListener(new KN(this));
        if (iArr.length > 0) {
            i = iArr[0];
        } else {
            i = -1;
        }
        c0114Ek.a.d = i;
        C0036Bk c0036Bk = new C0036Bk(context, arrayList);
        C0192Hk c0192Hk = c0114Ek.a;
        c0192Hk.h = c0036Bk;
        c0192Hk.i.setAdapter((ListAdapter) c0036Bk);
        c0192Hk.g.e();
        C0192Hk c0192Hk2 = c0114Ek.a;
        c0192Hk2.c = z;
        c0192Hk2.g.i.b(new LN(this));
        GestureListenerManagerImpl.c(webContents).a(new MN(this), 0);
    }

    @Override // WV.DN
    public final void a() {
        this.b.a.g.c();
    }

    @Override // WV.DN
    public final void b(boolean z) {
        C0114Ek c0114Ek = this.b;
        if (z) {
            c0114Ek.a.g.f.dismiss();
            c(null);
        } else {
            this.c = true;
            c0114Ek.a.g.f.dismiss();
        }
    }

    public final void c(int[] iArr) {
        if (this.c) {
            return;
        }
        this.a.a(iArr);
        this.c = true;
    }
}

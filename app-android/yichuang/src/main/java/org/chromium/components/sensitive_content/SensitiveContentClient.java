package org.chromium.components.sensitive_content;

import WV.C0896dO;
import WV.C1339kG;
import WV.C1403lG;
import WV.InterfaceC2124wY;
import WV.Q6;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Optional;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.ViewAndroidDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class SensitiveContentClient implements InterfaceC2124wY {
    public boolean a;
    public final WebContents b;
    public WeakReference c;
    public final C0896dO d;
    public final C1403lG e;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.dO] */
    public SensitiveContentClient(WebContents webContents) {
        ?? obj = new Object();
        Optional.empty();
        this.b = webContents;
        WeakReference weakReference = new WeakReference(webContents.H());
        this.c = weakReference;
        if (weakReference.get() != null) {
            ((ViewAndroidDelegate) this.c.get()).d.b(this);
        }
        this.d = obj;
        this.e = new C1403lG();
    }

    private void destroy() {
        if (this.c.get() != null) {
            ((ViewAndroidDelegate) this.c.get()).d.c(this);
        }
        this.e.clear();
    }

    @Override // WV.InterfaceC2124wY
    public final void a(ViewGroup viewGroup) {
        setContentSensitivity(this.a);
    }

    public final void onViewAndroidDelegateSet() {
        if (this.c.get() != null) {
            ((ViewAndroidDelegate) this.c.get()).d.c(this);
        }
        WeakReference weakReference = new WeakReference(this.b.H());
        this.c = weakReference;
        if (weakReference.get() != null) {
            ((ViewAndroidDelegate) this.c.get()).d.b(this);
        }
        setContentSensitivity(this.a);
    }

    public final void setContentSensitivity(boolean z) {
        ViewGroup viewGroup;
        int i;
        if (this.b.H() != null && (viewGroup = ((ViewAndroidDelegate) this.c.get()).b) != null) {
            getClass();
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            viewGroup.setContentSensitivity(i);
            if (this.a != z) {
                this.a = z;
                C1403lG c1403lG = this.e;
                C1339kG a = Q6.a(c1403lG, c1403lG);
                if (a.hasNext()) {
                    a.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }
}

package WV;

import android.content.ComponentName;
import android.os.Build;
import android.provider.Settings;
import android.view.PointerIcon;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import java.util.Iterator;
import java.util.List;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DR {
    public final C1299je a;
    public WebContents b;
    public PointerIcon c;
    public InterfaceC1989uR d;
    public boolean e = false;
    public final boolean f;
    public boolean g;
    public boolean h;
    public C1645p2 i;
    public C0580Wj j;
    public C0632Yj k;

    public DR(C1299je c1299je, boolean z) {
        this.a = c1299je;
        this.f = z;
        if (!z && b().g() != 0) {
            this.c = PointerIcon.getSystemIcon(c1299je, b().g());
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.Yj, java.lang.Object] */
    public final InterfaceC1989uR a() {
        int i;
        String string;
        C1299je c1299je = this.a;
        if (AbstractC0476Sj.a(c1299je)) {
            if (this.j == null) {
                this.j = new C0580Wj();
            }
            return this.j;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            boolean z = false;
            if (i2 >= 33) {
                if (C2245yR.c()) {
                    i = HR.e.c;
                } else if (i2 >= 34) {
                    i = Settings.Secure.getInt(c1299je.getContentResolver(), "stylus_handwriting_enabled", 1);
                } else {
                    i = Settings.Global.getInt(c1299je.getContentResolver(), "stylus_handwriting_enabled", -1);
                }
                if (i == 1) {
                    List<InputMethodInfo> inputMethodList = ((InputMethodManager) c1299je.getSystemService(InputMethodManager.class)).getInputMethodList();
                    if (C2245yR.c()) {
                        string = HR.e.a;
                    } else {
                        string = Settings.Secure.getString(c1299je.getContentResolver(), "default_input_method");
                    }
                    if (string != null) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(string);
                        Iterator<InputMethodInfo> it = inputMethodList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            InputMethodInfo next = it.next();
                            if (next.getComponent().equals(unflattenFromString)) {
                                z = next.supportsStylusHandwriting();
                                break;
                            }
                        }
                    }
                }
            }
            if (z) {
                if (this.i == null) {
                    this.i = new C1645p2(c1299je);
                }
                return this.i;
            }
        }
        if (this.k == null) {
            this.k = new Object();
        }
        return this.k;
    }

    public final InterfaceC1989uR b() {
        if (C2245yR.c()) {
            if (this.d == null) {
                this.d = a();
            }
            return this.d;
        }
        return a();
    }

    public final void c() {
        InterfaceC1989uR b = b();
        boolean z = this.h;
        C1299je c1299je = this.a;
        b.c(c1299je, z);
        WebContents webContents = this.b;
        if (webContents != null) {
            b.d(c1299je, webContents);
            if (this.b.H() == null) {
                return;
            }
            this.b.H().f = new CR(this);
        }
    }
}

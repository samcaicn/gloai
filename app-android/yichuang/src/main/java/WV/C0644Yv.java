package WV;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0644Yv {
    public final Context a;
    public WindowAndroid b;
    public final ImeAdapterImpl c;
    public RunnableC0618Xv d;

    public C0644Yv(Context context, WindowAndroid windowAndroid, ImeAdapterImpl imeAdapterImpl) {
        this.a = context;
        this.b = windowAndroid;
        this.c = imeAdapterImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InputMethodManager a() {
        Context context;
        C0255Jv a;
        WindowAndroid windowAndroid = this.b;
        if (windowAndroid == null || (a = windowAndroid.a()) == null) {
            context = null;
        } else {
            context = (Activity) a.get();
        }
        if (context == null) {
            context = this.a;
        }
        return (InputMethodManager) context.getSystemService("input_method");
    }

    public final boolean b(View view) {
        InputMethodManager a = a();
        if (a != null && a.isActive(view)) {
            return true;
        }
        return false;
    }
}

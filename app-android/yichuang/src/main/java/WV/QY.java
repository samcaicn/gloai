package WV;

import android.os.SystemClock;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.chromium.android_webview.PopupTouchHandleDrawable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class QY {
    public final ViewGroup a;
    public final int[] b = new int[2];
    public final ArrayList c = new ArrayList();
    public final PY d;

    public QY(ViewGroup viewGroup) {
        this.a = viewGroup;
        b();
        this.d = new PY(this);
    }

    public final void a(AI ai) {
        ArrayList arrayList = this.c;
        if (arrayList.contains(ai)) {
            return;
        }
        if (arrayList.isEmpty()) {
            this.a.getViewTreeObserver().addOnPreDrawListener(this.d);
            b();
        }
        arrayList.add(ai);
    }

    public final void b() {
        int[] iArr = this.b;
        int i = iArr[0];
        int i2 = iArr[1];
        this.a.getLocationInWindow(iArr);
        if (iArr[0] != i || iArr[1] != i2) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i3 < arrayList.size()) {
                    AI ai = (AI) arrayList.get(i3);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ai.getClass();
                    int i6 = PopupTouchHandleDrawable.G;
                    PopupTouchHandleDrawable popupTouchHandleDrawable = ai.a;
                    if (popupTouchHandleDrawable.j != i4 || popupTouchHandleDrawable.k != i5) {
                        popupTouchHandleDrawable.j = i4;
                        popupTouchHandleDrawable.k = i5;
                        if (popupTouchHandleDrawable.a.isShowing()) {
                            popupTouchHandleDrawable.u = SystemClock.uptimeMillis() + 300;
                            popupTouchHandleDrawable.i(true);
                        }
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }
}

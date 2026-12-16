package WV;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public interface FR {
    boolean b();

    boolean h(MotionEvent motionEvent, ViewGroup viewGroup);

    boolean j();

    void m(Rect rect, Point point, int i, View view);

    default void i() {
    }

    default void a(boolean z) {
    }

    default void e(Context context) {
    }

    default void f(EditorInfo editorInfo) {
    }

    default void l(MotionEvent motionEvent, ViewGroup viewGroup) {
    }

    default void n(int i, int i2, String str) {
    }

    default void k(Rect rect, boolean z, View view, float f, int i) {
    }
}

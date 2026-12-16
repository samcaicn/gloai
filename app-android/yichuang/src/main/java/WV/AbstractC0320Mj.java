package WV;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Mj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0320Mj {
    public static Bundle a(MotionEvent motionEvent, Rect rect, View view) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("event", motionEvent);
        bundle.putParcelable("editRect", rect);
        bundle.putParcelable("rootViewRect", c(view));
        bundle.putString("hostSource", "webview");
        return bundle;
    }

    public static Bundle b(View view, Rect rect, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("editRect", rect);
        bundle.putParcelable("rootViewRect", c(view));
        bundle.putBoolean("onlyRectChanged", z);
        bundle.putString("hostSource", "webview");
        return bundle;
    }

    public static Rect c(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }
}

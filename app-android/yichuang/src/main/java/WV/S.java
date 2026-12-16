package WV;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class S {
    public static final S A;
    public static final S B;
    public static final S C;
    public static final S D;
    public static final S E;
    public static final S F;
    public static final S G;
    public static final S c = new S(null, 1, null);
    public static final S d = new S(null, 2, null);
    public static final S e;
    public static final S f;
    public static final S g;
    public static final S h;
    public static final S i;
    public static final S j;
    public static final S k;
    public static final S l;
    public static final S m;
    public static final S n;
    public static final S o;
    public static final S p;
    public static final S q;
    public static final S r;
    public static final S s;
    public static final S t;
    public static final S u;
    public static final S v;
    public static final S w;
    public static final S x;
    public static final S y;
    public static final S z;
    public final Object a;
    public final int b;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
        new S(null, 4, null);
        new S(null, 8, null);
        e = new S(null, 16, null);
        f = new S(null, 32, null);
        g = new S(null, 64, null);
        h = new S(null, 128, null);
        i = new S(null, 256, AbstractC0999f0.class);
        j = new S(null, 512, AbstractC0999f0.class);
        k = new S(null, 1024, AbstractC1064g0.class);
        l = new S(null, 2048, AbstractC1064g0.class);
        m = new S(null, 4096, null);
        n = new S(null, 8192, null);
        o = new S(null, 16384, null);
        p = new S(null, 32768, null);
        q = new S(null, 65536, null);
        r = new S(null, 131072, AbstractC1322k0.class);
        s = new S(null, 262144, null);
        t = new S(null, 524288, null);
        new S(null, 1048576, null);
        u = new S(null, 2097152, AbstractC1386l0.class);
        int i2 = Build.VERSION.SDK_INT;
        v = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null);
        new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, AbstractC1194i0.class);
        w = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null);
        x = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null);
        y = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null);
        z = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null);
        A = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null);
        B = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null);
        C = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null);
        D = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null);
        E = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null);
        F = new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, AbstractC1257j0.class);
        new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, AbstractC1129h0.class);
        new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null);
        new S(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null);
        if (i2 >= 30) {
            accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
        } else {
            accessibilityAction = null;
        }
        new S(accessibilityAction, R.id.accessibilityActionPressAndHold, null);
        if (i2 >= 30) {
            accessibilityAction2 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
        } else {
            accessibilityAction2 = null;
        }
        G = new S(accessibilityAction2, R.id.accessibilityActionImeEnter, null);
        if (i2 >= 32) {
            accessibilityAction3 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
        } else {
            accessibilityAction3 = null;
        }
        new S(accessibilityAction3, R.id.ALT, null);
        if (i2 >= 32) {
            accessibilityAction4 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
        } else {
            accessibilityAction4 = null;
        }
        new S(accessibilityAction4, R.id.CTRL, null);
        if (i2 >= 32) {
            accessibilityAction5 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
        } else {
            accessibilityAction5 = null;
        }
        new S(accessibilityAction5, R.id.FUNCTION, null);
        if (i2 >= 33) {
            accessibilityAction6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
        } else {
            accessibilityAction6 = null;
        }
        new S(accessibilityAction6, R.id.KEYCODE_0, null);
        if (i2 >= 34) {
            accessibilityAction7 = V.a();
        } else {
            accessibilityAction7 = null;
        }
        new S(accessibilityAction7, R.id.KEYCODE_3D_MODE, null);
    }

    public S(Object obj, int i2, Class cls) {
        this.b = i2;
        if (obj == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(i2, null);
        } else {
            this.a = obj;
        }
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof S)) {
            return false;
        }
        Object obj2 = ((S) obj).a;
        Object obj3 = this.a;
        if (obj3 == null) {
            if (obj2 != null) {
                return false;
            }
            return true;
        }
        if (!obj3.equals(obj2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String d2 = AccessibilityNodeInfoCompat.d(this.b);
        if (d2.equals("ACTION_UNKNOWN")) {
            Object obj = this.a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                d2 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(d2);
        return sb.toString();
    }
}

package org.chromium.ui.base;

import WV.AbstractC2335zr;
import WV.C1339kG;
import WV.C1403lG;
import WV.Q6;
import WV.ViewOnDragListenerC1816rk;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import org.chromium.base.Callback;
import org.chromium.content.browser.GestureListenerManagerImpl;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ViewAndroidDelegate {
    public ViewGroup b;
    public Callback f;
    public final int[] c = new int[2];
    public final C1403lG d = new C1403lG();
    public final C1403lG e = new C1403lG();
    public final ViewOnDragListenerC1816rk a = new Object();

    /* JADX WARN: Type inference failed for: r2v1, types: [WV.rk, java.lang.Object] */
    public ViewAndroidDelegate(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    public View acquireView() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null && viewGroup.getParent() != null) {
            View view = new View(viewGroup.getContext());
            viewGroup.addView(view);
            return view;
        }
        return null;
    }

    public final View getContainerView() {
        return this.b;
    }

    public final int getViewportInsetBottom() {
        return 0;
    }

    public final int getXLocationOfContainerViewInWindow() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        int[] iArr = this.c;
        viewGroup.getLocationInWindow(iArr);
        return iArr[0];
    }

    public final int getXLocationOnScreen() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        int[] iArr = this.c;
        viewGroup.getLocationOnScreen(iArr);
        return iArr[0];
    }

    public final int getYLocationOfContainerViewInWindow() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        int[] iArr = this.c;
        viewGroup.getLocationInWindow(iArr);
        return iArr[1];
    }

    public final int getYLocationOnScreen() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        int[] iArr = this.c;
        viewGroup.getLocationOnScreen(iArr);
        return iArr[1];
    }

    public final boolean hasFocus() {
        boolean isFocusable;
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return false;
        }
        if (viewGroup.isInTouchMode()) {
            isFocusable = viewGroup.isFocusableInTouchMode();
        } else {
            isFocusable = viewGroup.isFocusable();
        }
        if (!isFocusable) {
            return true;
        }
        return viewGroup.hasFocus();
    }

    public final void notifyHoverActionStylusWritable(boolean z) {
        Callback callback = this.f;
        if (callback != null) {
            callback.a(Boolean.valueOf(z));
        }
    }

    public final void onCursorChanged(int i) {
        int i2 = 1000;
        if (i != 45) {
            switch (i) {
                case 1:
                    i2 = 1007;
                    break;
                case 2:
                    i2 = 1002;
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    i2 = 1008;
                    break;
                case 4:
                case 34:
                    i2 = 1004;
                    break;
                case 5:
                    i2 = 1003;
                    break;
                case 6:
                case 13:
                case 15:
                case 18:
                    i2 = 1014;
                    break;
                case 7:
                case 10:
                case 14:
                case 19:
                    i2 = 1015;
                    break;
                case 8:
                case 12:
                case 16:
                    i2 = 1016;
                    break;
                case 9:
                case 11:
                case 17:
                    i2 = 1017;
                    break;
                case 20:
                case 29:
                    i2 = 1013;
                    break;
                case 30:
                    i2 = 1009;
                    break;
                case 31:
                    i2 = 1006;
                    break;
                case 32:
                    i2 = 1001;
                    break;
                case 33:
                    i2 = 1010;
                    break;
                case 35:
                case 38:
                    i2 = 1012;
                    break;
                case 36:
                    i2 = 1011;
                    break;
                case 37:
                    i2 = 0;
                    break;
                case 39:
                    i2 = 1018;
                    break;
                case 40:
                    i2 = 1019;
                    break;
                case 41:
                    i2 = 1020;
                    break;
                case 42:
                    i2 = 1021;
                    break;
            }
        }
        ViewGroup viewGroup = this.b;
        viewGroup.setPointerIcon(PointerIcon.getSystemIcon(viewGroup.getContext(), i2));
    }

    public final void onCursorChangedToCustom(Bitmap bitmap, int i, int i2) {
        this.b.setPointerIcon(PointerIcon.create(bitmap, i, i2));
    }

    public final void onVerticalScrollDirectionChanged(boolean z, float f) {
        C1403lG c1403lG = this.e;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            C1339kG c1339kG = ((GestureListenerManagerImpl) a.next()).c;
            c1339kG.b();
            while (c1339kG.hasNext()) {
                ((AbstractC2335zr) c1339kG.next()).getClass();
            }
        }
    }

    public void removeView(View view) {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    public final void requestDisallowInterceptTouchEvent() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.requestDisallowInterceptTouchEvent(true);
        }
    }

    public final void requestFocus() {
        boolean isFocusable;
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            if (viewGroup.isInTouchMode()) {
                isFocusable = viewGroup.isFocusableInTouchMode();
            } else {
                isFocusable = viewGroup.isFocusable();
            }
            if (isFocusable && !viewGroup.isFocused()) {
                viewGroup.requestFocus();
            }
        }
    }

    public final void requestUnbufferedDispatch(MotionEvent motionEvent) {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                if (motionEvent.getToolType(i) == 2) {
                    return;
                }
            }
            viewGroup.requestUnbufferedDispatch(motionEvent);
        }
    }

    public void setViewPosition(View view, float f, float f2, float f3, float f4, int i, int i2) {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        int round = Math.round(f3);
        int round2 = Math.round(f4);
        if (viewGroup.getLayoutDirection() == 1) {
            i = viewGroup.getMeasuredWidth() - Math.round(f3 + f);
        }
        if (round + i > viewGroup.getWidth()) {
            round = viewGroup.getWidth() - i;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.width = round;
        marginLayoutParams.height = round2;
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.topMargin = i2;
        view.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x032b  */
    /* JADX WARN: Type inference failed for: r8v10, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean startDragAndDrop(android.graphics.Bitmap r20, org.chromium.ui.dragdrop.DropDataAndroid r21, org.chromium.ui.base.WindowAndroid r22, int r23, int r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.ui.base.ViewAndroidDelegate.startDragAndDrop(android.graphics.Bitmap, org.chromium.ui.dragdrop.DropDataAndroid, org.chromium.ui.base.WindowAndroid, int, int, int, int):boolean");
    }

    public void onBackgroundColorChanged(int i) {
    }

    public final void onControlsChanged(int i, int i2, int i3, int i4, int i5) {
    }
}

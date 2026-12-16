package org.chromium.content.browser;

import WV.C0692aE;
import android.view.MotionEvent;
import android.view.View;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SyntheticGestureTarget {
    public final C0692aE a;

    public SyntheticGestureTarget(View view) {
        this.a = new C0692aE(view);
    }

    public static SyntheticGestureTarget create(View view) {
        return new SyntheticGestureTarget(view);
    }

    public final void inject(int i, int i2, int i3, long j) {
        int i4;
        int i5;
        int i6;
        int i7;
        C0692aE c0692aE = this.a;
        View view = c0692aE.c;
        switch (i) {
            case 0:
                if (i3 == 0) {
                    i4 = 0;
                } else {
                    i4 = 261;
                }
                int i8 = i4;
                c0692aE.d = j;
                MotionEvent obtain = MotionEvent.obtain(j, j, i8, i3 + 1, c0692aE.a, c0692aE.b, 0, 0, 1.0f, 1.0f, 0, 0, 0, 0);
                view.dispatchTouchEvent(obtain);
                obtain.recycle();
                return;
            case 1:
                MotionEvent obtain2 = MotionEvent.obtain(c0692aE.d, j, 2, i2, c0692aE.a, c0692aE.b, 0, 0, 1.0f, 1.0f, 0, 0, 0, 0);
                view.dispatchTouchEvent(obtain2);
                obtain2.recycle();
                return;
            case 2:
                MotionEvent obtain3 = MotionEvent.obtain(c0692aE.d, j, 3, 1, c0692aE.a, c0692aE.b, 0, 0, 1.0f, 1.0f, 0, 0, 0, 0);
                view.dispatchTouchEvent(obtain3);
                obtain3.recycle();
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                if (i3 == 0) {
                    i5 = 1;
                } else {
                    i5 = 262;
                }
                MotionEvent obtain4 = MotionEvent.obtain(c0692aE.d, j, i5, i3 + 1, c0692aE.a, c0692aE.b, 0, 0, 1.0f, 1.0f, 0, 0, 0, 0);
                view.dispatchTouchEvent(obtain4);
                obtain4.recycle();
                return;
            case 4:
                MotionEvent obtain5 = MotionEvent.obtain(c0692aE.d, j, 8, i2, c0692aE.a, c0692aE.b, 0, 0, 1.0f, 1.0f, 0, 0, 2, 0);
                view.dispatchGenericMotionEvent(obtain5);
                obtain5.recycle();
                return;
            case 5:
            case 6:
            case 7:
                if (6 == i) {
                    i6 = 10;
                } else {
                    i6 = 9;
                }
                if (7 == i) {
                    i7 = 7;
                } else {
                    i7 = i6;
                }
                MotionEvent obtain6 = MotionEvent.obtain(c0692aE.d, j, i7, i2, c0692aE.a, c0692aE.b, 0, 0, 1.0f, 1.0f, 0, 0, 2, 0);
                view.dispatchGenericMotionEvent(obtain6);
                obtain6.recycle();
                return;
            default:
                return;
        }
    }

    public final void setPointer(int i, float f, float f2, int i2) {
        this.a.a(i, f, f2, i2);
    }

    public final void setScrollDeltas(float f, float f2, float f3, float f4) {
        C0692aE c0692aE = this.a;
        c0692aE.a(0, f, f2, 0);
        MotionEvent.PointerCoords[] pointerCoordsArr = c0692aE.b;
        pointerCoordsArr[0].setAxisValue(10, f3);
        pointerCoordsArr[0].setAxisValue(9, f4);
    }
}

package org.chromium.ui.base;

import J.N;
import WV.AW;
import WV.AbstractC0821cE;
import WV.C1422lZ;
import WV.TL;
import android.os.Build;
import android.view.MotionEvent;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EventForwarder {
    public final boolean a;
    public final boolean b;
    public long c;
    public int d;
    public int e;
    public C1422lZ f;

    public EventForwarder(long j, boolean z, boolean z2) {
        this.c = j;
        this.a = z;
        this.b = z2;
    }

    public static boolean a(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(8194) || motionEvent.getToolType(0) != 1 || (motionEvent.getAction() != 12 && motionEvent.getButtonState() == 0 && motionEvent.getAction() != 7)) {
            return false;
        }
        return true;
    }

    public static EventForwarder create(long j, boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 34 && AW.b.b("ConvertTrackpadEventsToMouse")) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new EventForwarder(j, z, z2);
    }

    public final boolean b(MotionEvent motionEvent) {
        boolean z;
        int toolType;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9 || actionMasked == 10) {
            return false;
        }
        if (actionMasked == 0 || actionMasked == 1) {
            return true;
        }
        if (this.b && a(motionEvent)) {
            z = true;
        } else {
            z = false;
        }
        long j = this.c;
        long a = AbstractC0821cE.a(motionEvent);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int pointerId = motionEvent.getPointerId(0);
        float pressure = motionEvent.getPressure(0);
        boolean z2 = z;
        float orientation = motionEvent.getOrientation(0);
        float axisValue = motionEvent.getAxisValue(25, 0);
        int actionButton = motionEvent.getActionButton();
        int buttonState = motionEvent.getButtonState();
        int metaState = motionEvent.getMetaState();
        if (z2) {
            toolType = 3;
        } else {
            toolType = motionEvent.getToolType(0);
        }
        N.VFFFFFIIIIIIJJO(1, x, y, pressure, orientation, axisValue, actionMasked, pointerId, actionButton, buttonState, metaState, toolType, j, a, this);
        return true;
    }

    public final boolean c(MotionEvent motionEvent, boolean z) {
        long b;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        TraceEvent.a("sendTouchEvent", null);
        try {
            int historySize = motionEvent.getHistorySize();
            long a = AbstractC0821cE.a(motionEvent);
            if (historySize == 0) {
                b = a;
            } else {
                b = AbstractC0821cE.b(motionEvent);
            }
            int a2 = TL.a(motionEvent.getActionMasked());
            int i2 = 0;
            if (a2 != 0 && a2 != 1 && a2 != 3 && a2 != 2 && a2 != 5 && a2 != 6) {
                TraceEvent.b("sendTouchEvent");
                return false;
            }
            int pointerCount = motionEvent.getPointerCount();
            float[] fArr = new float[2];
            fArr[0] = motionEvent.getTouchMajor();
            if (pointerCount > 1) {
                f = motionEvent.getTouchMajor(1);
            } else {
                f = 0.0f;
            }
            fArr[1] = f;
            float[] fArr2 = new float[2];
            fArr2[0] = motionEvent.getTouchMinor();
            if (pointerCount > 1) {
                f2 = motionEvent.getTouchMinor(1);
            } else {
                f2 = 0.0f;
            }
            fArr2[1] = f2;
            for (int i3 = 0; i3 < 2; i3++) {
                float f7 = fArr[i3];
                float f8 = fArr2[i3];
                if (f7 < f8) {
                    fArr[i3] = f8;
                    fArr2[i3] = f7;
                }
            }
            if (pointerCount > 1) {
                f3 = motionEvent.getX(1);
            } else {
                f3 = 0.0f;
            }
            if (pointerCount > 1) {
                f4 = motionEvent.getY(1);
            } else {
                f4 = 0.0f;
            }
            int classification = motionEvent.getClassification();
            long j = this.c;
            long downTime = motionEvent.getDownTime();
            int actionIndex = motionEvent.getActionIndex();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            if (pointerCount > 1) {
                i = motionEvent.getPointerId(1);
            } else {
                i = -1;
            }
            int i4 = i;
            float f9 = fArr[0];
            float f10 = fArr[1];
            float f11 = fArr2[0];
            float f12 = fArr2[1];
            float orientation = motionEvent.getOrientation();
            if (pointerCount > 1) {
                f5 = motionEvent.getOrientation(1);
            } else {
                f5 = 0.0f;
            }
            float axisValue = motionEvent.getAxisValue(25);
            if (pointerCount > 1) {
                f6 = motionEvent.getAxisValue(25, 1);
            } else {
                f6 = 0.0f;
            }
            float rawX = motionEvent.getRawX();
            float f13 = f6;
            float rawY = motionEvent.getRawY();
            int toolType = motionEvent.getToolType(0);
            if (pointerCount > 1) {
                i2 = motionEvent.getToolType(1);
            }
            float f14 = f4;
            boolean ZFFFFFFFFFFFFFFIIIIIIIIIIIJJJJOOZ = N.ZFFFFFFFFFFFFFFIIIIIIIIIIIJJJJOOZ(0, x, y, f3, f14, f9, f10, f11, f12, orientation, f5, axisValue, f13, rawX, rawY, a2, pointerCount, historySize, actionIndex, pointerId, i4, toolType, i2, classification, motionEvent.getButtonState(), motionEvent.getMetaState(), j, b, a, downTime, this, motionEvent, z);
            TraceEvent.b("sendTouchEvent");
            return ZFFFFFFFFFFFFFFIIIIIIIIIIIJJJJOOZ;
        } catch (Throwable th) {
            TraceEvent.b("sendTouchEvent");
            throw th;
        }
    }

    public final void destroy() {
        this.c = 0L;
    }
}

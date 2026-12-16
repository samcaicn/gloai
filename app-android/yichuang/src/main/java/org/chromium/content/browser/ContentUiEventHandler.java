package org.chromium.content.browser;

import J.N;
import WV.AbstractC0821cE;
import WV.AbstractC2083vv;
import WV.C0639Yq;
import WV.DY;
import WV.InterfaceC1803rX;
import WV.SU;
import WV.WK;
import WV.WU;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.device.gamepad.GamepadList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ContentUiEventHandler implements InterfaceC1803rX {
    public final WebContentsImpl a;
    public DY b;
    public final long c;

    public ContentUiEventHandler(WebContents webContents) {
        this.a = (WebContentsImpl) webContents;
        this.c = N.JOO(5, this, webContents);
    }

    private boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean m;
        WebContentsImpl webContentsImpl = this.a;
        C0639Yq.a(webContentsImpl).getClass();
        if (!GamepadList.a(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 82 && keyCode != 3 && keyCode != 4 && keyCode != 5 && keyCode != 6 && keyCode != 26 && keyCode != 79 && keyCode != 27 && keyCode != 80 && keyCode != 25 && keyCode != 164 && keyCode != 24 && keyCode != 120) {
                ImeAdapterImpl a = ImeAdapterImpl.a(webContentsImpl);
                WU wu = a.c;
                if (wu != null) {
                    AbstractC2083vv.a();
                    wu.e.post(new SU(wu, keyEvent, 1));
                    m = true;
                } else {
                    m = a.m(keyEvent);
                }
                if (!m) {
                    return this.b.b(keyEvent);
                }
            } else {
                return this.b.b(keyEvent);
            }
        }
        return true;
    }

    private boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.b.g(i, keyEvent);
    }

    public final void a(MotionEvent motionEvent, boolean z) {
        int toolType;
        this.a.I().getClass();
        long a = AbstractC0821cE.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int pointerId = motionEvent.getPointerId(0);
        float pressure = motionEvent.getPressure(0);
        float orientation = motionEvent.getOrientation(0);
        float axisValue = motionEvent.getAxisValue(25, 0);
        int actionButton = motionEvent.getActionButton();
        int buttonState = motionEvent.getButtonState();
        int metaState = motionEvent.getMetaState();
        if (z) {
            toolType = 3;
        } else {
            toolType = motionEvent.getToolType(0);
        }
        N.VFFFFFIIIIIIJJO(0, x, y, pressure, orientation, axisValue, actionMasked, pointerId, actionButton, buttonState, metaState, toolType, this.c, a, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.content.browser.ContentUiEventHandler.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    public final void scrollBy(float f, float f2) {
        ContentUiEventHandler contentUiEventHandler;
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (GestureListenerManagerImpl.c(this.a).l) {
            contentUiEventHandler = this;
            N.VJJO(8, this.c, uptimeMillis, contentUiEventHandler);
        } else {
            contentUiEventHandler = this;
        }
        ContentUiEventHandler contentUiEventHandler2 = contentUiEventHandler;
        N.VFFJJO(0, f, f2, contentUiEventHandler2.c, uptimeMillis, contentUiEventHandler2);
    }

    public final void scrollTo(float f, float f2) {
        WebContentsImpl webContentsImpl = this.a;
        WK wk = webContentsImpl.h;
        float a = wk.a(wk.a);
        WK wk2 = webContentsImpl.h;
        scrollBy(f - a, f2 - wk2.a(wk2.b));
    }
}

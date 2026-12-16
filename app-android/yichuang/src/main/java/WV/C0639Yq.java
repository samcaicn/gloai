package WV;

import android.content.Context;
import android.hardware.input.InputManager;
import android.view.InputDevice;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.device.gamepad.GamepadList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0639Yq implements P00, InterfaceC1803rX {
    public final Context a;

    public C0639Yq(WebContents webContents) {
        this.a = ((WebContentsImpl) webContents).v();
        Q00.c(webContents).a(this);
    }

    public static C0639Yq a(WebContents webContents) {
        C1550nZ a;
        C1867sX c1867sX;
        WebContentsImpl webContentsImpl = (WebContentsImpl) webContents;
        InterfaceC1803rX interfaceC1803rX = null;
        if (webContentsImpl.k) {
            H6 h6 = webContentsImpl.i;
            if (h6 == null || (a = h6.a()) == null) {
                c1867sX = null;
            } else {
                c1867sX = a.a;
            }
            if (c1867sX != null) {
                InterfaceC1803rX b = c1867sX.b(C0639Yq.class);
                if (b == null) {
                    C0639Yq c0639Yq = new C0639Yq(webContentsImpl);
                    c1867sX.a();
                    c1867sX.a.put(C0639Yq.class, c0639Yq);
                    b = c1867sX.b(C0639Yq.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) C0639Yq.class.cast(b);
            }
        }
        return (C0639Yq) interfaceC1803rX;
    }

    @Override // WV.P00
    public final void onAttachedToWindow() {
        Context context = this.a;
        GamepadList gamepadList = AbstractC0860cr.a;
        int i = gamepadList.d;
        gamepadList.d = i + 1;
        if (i == 0) {
            gamepadList.c = (InputManager) context.getApplicationContext().getSystemService("input");
            synchronized (gamepadList.a) {
                for (int i2 : gamepadList.c.getInputDeviceIds()) {
                    InputDevice b = GamepadList.b(i2);
                    if (b != null) {
                        gamepadList.d(b);
                    }
                }
            }
            gamepadList.c.registerInputDeviceListener(gamepadList.f, null);
        }
    }

    @Override // WV.P00
    public final void onDetachedFromWindow() {
        GamepadList gamepadList = AbstractC0860cr.a;
        int i = gamepadList.d - 1;
        gamepadList.d = i;
        if (i == 0) {
            synchronized (gamepadList.a) {
                for (int i2 = 0; i2 < 4; i2++) {
                    try {
                        gamepadList.b[i2] = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            gamepadList.c.unregisterInputDeviceListener(gamepadList.f);
            gamepadList.c = null;
        }
    }
}

package WV;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import org.chromium.device.gamepad.GamepadList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.br, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0796br implements InputManager.InputDeviceListener {
    public final /* synthetic */ GamepadList a;

    public C0796br(GamepadList gamepadList) {
        this.a = gamepadList;
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        GamepadList gamepadList = this.a;
        gamepadList.getClass();
        InputDevice b = GamepadList.b(i);
        if (b == null) {
            return;
        }
        synchronized (gamepadList.a) {
            gamepadList.d(b);
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
        C0731ar[] c0731arArr;
        C0731ar c0731ar;
        GamepadList gamepadList = this.a;
        gamepadList.getClass();
        InputDevice b = GamepadList.b(i);
        if (b == null) {
            return;
        }
        synchronized (gamepadList.a) {
            int id = b.getId();
            int i2 = 0;
            while (true) {
                c0731arArr = gamepadList.b;
                if (i2 < 4) {
                    c0731ar = c0731arArr[i2];
                    if (c0731ar != null && c0731ar.a == id) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    c0731ar = null;
                    break;
                }
            }
            if (c0731ar != null) {
                c0731arArr[c0731ar.b] = null;
            }
            gamepadList.d(b);
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        C0731ar[] c0731arArr;
        C0731ar c0731ar;
        GamepadList gamepadList = this.a;
        synchronized (gamepadList.a) {
            int i2 = 0;
            while (true) {
                c0731arArr = gamepadList.b;
                if (i2 < 4) {
                    c0731ar = c0731arArr[i2];
                    if (c0731ar != null && c0731ar.a == i) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    c0731ar = null;
                    break;
                }
            }
            if (c0731ar != null) {
                c0731arArr[c0731ar.b] = null;
            }
        }
    }
}

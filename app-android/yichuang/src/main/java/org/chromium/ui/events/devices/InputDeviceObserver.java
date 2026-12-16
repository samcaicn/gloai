package org.chromium.ui.events.devices;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1663pK;
import android.hardware.input.InputManager;
import android.util.ArrayMap;
import android.view.InputDevice;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class InputDeviceObserver implements InputManager.InputDeviceListener {
    public static final InputDeviceObserver d = new InputDeviceObserver();
    public final ArrayMap a = new ArrayMap();
    public InputManager b;
    public int c;

    public static void addObserver() {
        InputDeviceObserver inputDeviceObserver = d;
        int i = inputDeviceObserver.c;
        inputDeviceObserver.c = i + 1;
        if (i == 0) {
            InputManager inputManager = (InputManager) AbstractC0721ah.a.getSystemService("input");
            inputDeviceObserver.b = inputManager;
            inputManager.registerInputDeviceListener(inputDeviceObserver, null);
        }
    }

    public static void removeObserver() {
        InputDeviceObserver inputDeviceObserver = d;
        int i = inputDeviceObserver.c - 1;
        inputDeviceObserver.c = i;
        if (i == 0) {
            inputDeviceObserver.b.unregisterInputDeviceListener(inputDeviceObserver);
            inputDeviceObserver.b = null;
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        N.VO(15, this);
        InputDevice device = InputDevice.getDevice(i);
        if (device != null) {
            int sources = device.getSources() & 257;
            ArrayMap arrayMap = this.a;
            if (sources == 257) {
                arrayMap.put(Integer.valueOf(i), 257);
                AbstractC1663pK.c("Android.InputDevice.Keyboard.Active", true);
            } else if ((device.getSources() & 8194) == 8194) {
                arrayMap.put(Integer.valueOf(i), 8194);
                AbstractC1663pK.c("Android.InputDevice.Mouse.Active", true);
            }
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
        N.VO(15, this);
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        N.VO(15, this);
        Integer valueOf = Integer.valueOf(i);
        ArrayMap arrayMap = this.a;
        if (!arrayMap.containsKey(valueOf)) {
            return;
        }
        if (((Integer) arrayMap.get(Integer.valueOf(i))).intValue() == 257) {
            AbstractC1663pK.c("Android.InputDevice.Keyboard.Active", false);
        } else if (((Integer) arrayMap.get(Integer.valueOf(i))).intValue() == 8194) {
            AbstractC1663pK.c("Android.InputDevice.Mouse.Active", false);
        }
        arrayMap.remove(Integer.valueOf(i));
    }
}

package org.chromium.device.gamepad;

import J.N;
import WV.AbstractC0665Zq;
import WV.AbstractC0860cr;
import WV.AbstractC1184hr;
import WV.C0731ar;
import WV.C0796br;
import WV.C1054fr;
import android.hardware.input.InputManager;
import android.os.CombinedVibration;
import android.os.VibrationEffect;
import android.os.VibratorManager;
import android.view.InputDevice;
import android.view.KeyEvent;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GamepadList {
    public InputManager c;
    public int d;
    public boolean e;
    public final Object a = new Object();
    public final C0731ar[] b = new C0731ar[4];
    public final C0796br f = new C0796br(this);

    public static boolean a(KeyEvent keyEvent) {
        C0731ar c0731ar;
        boolean z = false;
        if (!c(keyEvent)) {
            return false;
        }
        GamepadList gamepadList = AbstractC0860cr.a;
        synchronized (gamepadList.a) {
            try {
                if (!gamepadList.e) {
                    return false;
                }
                int deviceId = keyEvent.getDeviceId();
                int i = 0;
                while (true) {
                    if (i < 4) {
                        c0731ar = gamepadList.b[i];
                        if (c0731ar == null || c0731ar.a != deviceId) {
                            i++;
                        }
                    } else {
                        c0731ar = null;
                        break;
                    }
                }
                if (c0731ar == null) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                int scanCode = keyEvent.getScanCode();
                if (keyCode == 0 && scanCode >= 704 && scanCode <= 719) {
                    keyCode = scanCode - 516;
                }
                if (c(keyEvent)) {
                    int action = keyEvent.getAction();
                    float[] fArr = c0731ar.h;
                    if (action == 0) {
                        fArr[keyCode] = 1.0f;
                    } else if (keyEvent.getAction() == 1) {
                        fArr[keyCode] = 0.0f;
                    }
                    c0731ar.e = keyEvent.getEventTime();
                    z = true;
                }
                return z;
            } finally {
            }
        }
    }

    public static InputDevice b(int i) {
        InputDevice device = InputDevice.getDevice(i);
        if (device != null && !"uinput-fpc".equals(device.getName()) && (device.getSources() & 16777232) == 16777232) {
            return device;
        }
        return null;
    }

    public static boolean c(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 130) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    break;
                default:
                    int scanCode = keyEvent.getScanCode();
                    if (keyCode == 0 && scanCode >= 704 && scanCode <= 719) {
                        return true;
                    }
                    return KeyEvent.isGamepadButton(keyCode);
            }
        }
        return true;
    }

    public static void setGamepadAPIActive(boolean z) {
        GamepadList gamepadList = AbstractC0860cr.a;
        synchronized (gamepadList.a) {
            gamepadList.e = z;
            if (z) {
                for (int i = 0; i < 4; i++) {
                    C0731ar c0731ar = gamepadList.b[i];
                    if (c0731ar != null) {
                        Arrays.fill(c0731ar.f, 0.0f);
                        Arrays.fill(c0731ar.i, 0.0f);
                        Arrays.fill(c0731ar.g, 0.0f);
                        Arrays.fill(c0731ar.h, 0.0f);
                    }
                }
            }
        }
    }

    public static void setVibration(int i, double d, double d2) {
        C0731ar c0731ar;
        CombinedVibration.ParallelCombination startParallel;
        CombinedVibration combine;
        GamepadList gamepadList = AbstractC0860cr.a;
        synchronized (gamepadList.a) {
            c0731ar = gamepadList.b[i];
        }
        c0731ar.getClass();
        int round = (int) Math.round(Math.max(0.0d, Math.min(1.0d, d)) * 255.0d);
        int round2 = (int) Math.round(Math.max(0.0d, Math.min(1.0d, d2)) * 255.0d);
        if (round != 0 || round2 != 0) {
            startParallel = CombinedVibration.startParallel();
            if (round > 0) {
                startParallel.addVibrator(0, VibrationEffect.createOneShot(5000L, round));
            }
            if (round2 > 0) {
                startParallel.addVibrator(1, VibrationEffect.createOneShot(5000L, round2));
            }
            VibratorManager e = AbstractC0665Zq.e(c0731ar.n);
            combine = startParallel.combine();
            e.vibrate(combine);
            return;
        }
        AbstractC0665Zq.e(c0731ar.n).cancel();
    }

    public static void setZeroVibration(int i) {
        C0731ar c0731ar;
        GamepadList gamepadList = AbstractC0860cr.a;
        synchronized (gamepadList.a) {
            c0731ar = gamepadList.b[i];
        }
        AbstractC0665Zq.e(c0731ar.n).cancel();
    }

    public static void updateGamepadData(long j) {
        Object obj;
        int i;
        GamepadList gamepadList = AbstractC0860cr.a;
        Object obj2 = gamepadList.a;
        synchronized (obj2) {
            int i2 = 0;
            while (i2 < 4) {
                try {
                    C0731ar c0731ar = gamepadList.b[i2];
                    if (c0731ar != null) {
                        c0731ar.l.l(c0731ar.f, c0731ar.g, c0731ar.i, c0731ar.h);
                        AbstractC1184hr abstractC1184hr = c0731ar.l;
                        abstractC1184hr.getClass();
                        boolean z = !(abstractC1184hr instanceof C1054fr);
                        String str = c0731ar.j;
                        int i3 = c0731ar.c;
                        int i4 = c0731ar.d;
                        long j2 = c0731ar.e;
                        float[] fArr = c0731ar.f;
                        float[] fArr2 = c0731ar.g;
                        int k = c0731ar.l.k();
                        boolean z2 = c0731ar.m;
                        Object obj3 = obj2;
                        i = i2;
                        obj = obj3;
                        try {
                            N.VIIIIJJOOOOZZZ(0, i, i3, i4, k, j, j2, gamepadList, str, fArr, fArr2, z, true, z2);
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } else {
                        obj = obj2;
                        i = i2;
                        N.VIIIIJJOOOOZZZ(0, i, 0, 0, 0, j, 0L, gamepadList, null, null, null, false, false, false);
                    }
                    i2 = i + 1;
                    obj2 = obj;
                } catch (Throwable th2) {
                    th = th2;
                    obj = obj2;
                }
            }
        }
    }

    public final void d(InputDevice inputDevice) {
        C0731ar[] c0731arArr;
        int i = 0;
        while (true) {
            c0731arArr = this.b;
            if (i < 4) {
                if (c0731arArr[i] == null) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        c0731arArr[i] = new C0731ar(i, inputDevice);
    }
}

package WV;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Process;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class B4 extends AbstractC2286z4 {
    public boolean d;

    @Override // WV.AbstractC2286z4
    public final void a() {
        this.b.b();
    }

    @Override // WV.AbstractC2286z4
    public final boolean[] b() {
        List availableCommunicationDevices;
        availableCommunicationDevices = this.c.getAvailableCommunicationDevices();
        boolean[] zArr = new boolean[5];
        Iterator it = availableCommunicationDevices.iterator();
        while (it.hasNext()) {
            int type = ((AudioDeviceInfo) it.next()).getType();
            if (type != 1) {
                if (type != 2) {
                    if (type != 3 && type != 4) {
                        if (type != 7 && type != 8) {
                            if (type != 11 && type != 22) {
                                if (type != 26 && type != 27) {
                                }
                            } else {
                                zArr[4] = true;
                            }
                        }
                        zArr[3] = true;
                    } else {
                        zArr[1] = true;
                    }
                } else {
                    zArr[0] = true;
                }
            } else {
                zArr[2] = true;
            }
        }
        return zArr;
    }

    @Override // WV.AbstractC2286z4
    public final void c() {
        boolean z;
        if (K2.a(AbstractC0721ah.a, "android.permission.BLUETOOTH_CONNECT", Process.myPid(), Process.myUid()) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (!z) {
            Log.w("cr_media", "BLUETOOTH_CONNECT permission is missing.");
        }
        this.b.e(this.d);
    }

    @Override // WV.AbstractC2286z4
    public final boolean d() {
        AudioDeviceInfo communicationDevice;
        communicationDevice = this.c.getCommunicationDevice();
        if (communicationDevice != null && communicationDevice.getType() == 7) {
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC2286z4
    public final boolean e() {
        AudioDeviceInfo communicationDevice;
        communicationDevice = this.c.getCommunicationDevice();
        if (communicationDevice != null && communicationDevice.getType() == 2) {
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC2286z4
    public final void g(int i) {
        List availableCommunicationDevices;
        AudioDeviceInfo audioDeviceInfo;
        String str;
        boolean communicationDevice;
        if (i >= 0 && i <= 4) {
            ArrayList arrayList = new ArrayList();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                arrayList.add(22);
                                arrayList.add(11);
                            }
                        } else {
                            arrayList.add(26);
                            arrayList.add(27);
                            arrayList.add(7);
                            arrayList.add(8);
                        }
                    } else {
                        arrayList.add(1);
                    }
                } else {
                    arrayList.add(3);
                    arrayList.add(4);
                }
            } else {
                arrayList.add(2);
            }
            AudioManager audioManager = this.c;
            availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
            Iterator it = availableCommunicationDevices.iterator();
            while (true) {
                if (it.hasNext()) {
                    audioDeviceInfo = (AudioDeviceInfo) it.next();
                    if (arrayList.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                        break;
                    }
                } else {
                    audioDeviceInfo = null;
                    break;
                }
            }
            if (audioDeviceInfo != null) {
                communicationDevice = audioManager.setCommunicationDevice(audioDeviceInfo);
                if (!communicationDevice) {
                    Log.e("cr_media", "Error setting communication device");
                    return;
                }
                return;
            }
            if (i == -1) {
                str = "invalid-ID";
            } else if (i == -2) {
                str = "default-device";
            } else {
                str = AbstractC2158x4.a[i];
            }
            Log.e("cr_media", "Couldn't find available device for: " + str);
        }
    }

    @Override // WV.AbstractC2286z4
    public final void h(boolean z) {
        if (z) {
            return;
        }
        C2222y4 c2222y4 = this.a;
        synchronized (c2222y4.a) {
            c2222y4.b = -1;
        }
        this.c.clearCommunicationDevice();
    }

    @Override // WV.AbstractC2286z4
    public final void j(boolean z) {
        if (e() == z) {
            return;
        }
        if (!z) {
            this.c.clearCommunicationDevice();
            f();
        } else {
            g(0);
        }
    }
}

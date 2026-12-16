package ms.bd.c;

import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.Display;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class q3 implements DisplayManager.DisplayListener {
    private DisplayManager a;

    public q3(DisplayManager displayManager) {
        this.a = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
        try {
            Display[] displays = this.a.getDisplays();
            int length = displays.length;
            if (length > 0) {
                r3 a = r3.a();
                String a2 = a.a(displays);
                a.a(length);
                if (!TextUtils.isEmpty(a2)) {
                    a.a(a2);
                }
                a.a(System.currentTimeMillis() / 1000);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
        try {
            Display[] displays = this.a.getDisplays();
            int length = displays.length;
            if (length > 0) {
                r3 a = r3.a();
                String a2 = a.a(displays);
                a.a(length);
                if (!TextUtils.isEmpty(a2)) {
                    a.a(a2);
                }
                a.b(System.currentTimeMillis() / 1000);
            }
        } catch (Exception unused) {
        }
    }
}

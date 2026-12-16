package org.chromium.ui.display;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1047fk;
import WV.C1177hk;
import WV.ZH;
import android.graphics.Insets;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DisplayAndroidManager {
    public static DisplayAndroidManager e;
    public static boolean f;
    public long a;
    public int b;
    public final SparseArray c = new SparseArray();
    public final C1177hk d = new C1177hk(this);

    public static DisplayAndroidManager a() {
        if (e == null) {
            DisplayAndroidManager displayAndroidManager = new DisplayAndroidManager();
            e = displayAndroidManager;
            Display display = ((DisplayManager) AbstractC0721ah.a.getSystemService("display")).getDisplay(0);
            if (display == null) {
                display = ((WindowManager) AbstractC0721ah.a.getSystemService("window")).getDefaultDisplay();
            }
            displayAndroidManager.b = display.getDisplayId();
            int displayId = display.getDisplayId();
            ZH zh = new ZH(display, f);
            displayAndroidManager.c.put(displayId, zh);
            zh.f(display);
            C1177hk c1177hk = displayAndroidManager.d;
            c1177hk.getClass();
            ((DisplayManager) AbstractC0721ah.a.getSystemService("display")).registerDisplayListener(c1177hk, null);
        }
        return e;
    }

    public static void onNativeSideCreated(long j) {
        DisplayAndroidManager a = a();
        a.a = j;
        N.VIJO(30, a.b, j, a);
        int i = 0;
        while (true) {
            SparseArray sparseArray = a.c;
            if (i < sparseArray.size()) {
                a.b((AbstractC1047fk) sparseArray.valueAt(i));
                i++;
            } else {
                return;
            }
        }
    }

    public final void b(AbstractC1047fk abstractC1047fk) {
        int i;
        long j = this.a;
        if (j == 0) {
            return;
        }
        int[] iArr = {0, 0, 0, 0};
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets = abstractC1047fk.e;
            iArr = new int[]{insets.left, insets.top, insets.right, insets.bottom};
        }
        int[] iArr2 = iArr;
        int i2 = abstractC1047fk.b;
        String str = abstractC1047fk.c;
        Rect rect = abstractC1047fk.d;
        int[] iArr3 = {rect.left, rect.top, rect.right, rect.bottom};
        float f2 = abstractC1047fk.f;
        int i3 = abstractC1047fk.k;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        i = 270;
                    }
                } else {
                    i = 180;
                }
            } else {
                i = 90;
            }
            int i4 = abstractC1047fk.i;
            boolean z = true;
            int i5 = abstractC1047fk.j;
            if (abstractC1047fk.r || !abstractC1047fk.s) {
                z = false;
            }
            N.VFFIIIIJOOOOZZZ(0, f2, abstractC1047fk.p, i2, i, i4, i5, j, this, str, iArr3, iArr2, z, abstractC1047fk.o, abstractC1047fk.q);
        }
        i = 0;
        int i42 = abstractC1047fk.i;
        boolean z2 = true;
        int i52 = abstractC1047fk.j;
        if (abstractC1047fk.r) {
        }
        z2 = false;
        N.VFFIIIIJOOOOZZZ(0, f2, abstractC1047fk.p, i2, i, i42, i52, j, this, str, iArr3, iArr2, z2, abstractC1047fk.o, abstractC1047fk.q);
    }
}

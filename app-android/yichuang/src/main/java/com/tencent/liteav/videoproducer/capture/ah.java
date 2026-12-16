package com.tencent.liteav.videoproducer.capture;

import android.annotation.SuppressLint;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.utils.Rotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class ah {
    private Boolean d;
    public a a = a.CAMERA_1;
    private int e = Integer.MAX_VALUE;
    public boolean b = false;
    public boolean c = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum a {
        MOCK,
        CAMERA_1,
        CAMERA_2
    }

    public static com.tencent.liteav.base.util.n a(List<com.tencent.liteav.base.util.n> list, Rotation rotation, int i, int i2) {
        double d;
        com.tencent.liteav.base.util.n nVar = new com.tencent.liteav.base.util.n(i, i2);
        LiteavLog.i("CameraSupervisor", "preview wanted: " + nVar + " cameraRotation:" + rotation);
        if (list == null) {
            LiteavLog.e("CameraSupervisor", "findBestMatchedPreviewSize getPreviewSizes null");
            return nVar;
        }
        if (rotation == Rotation.ROTATION_90 || rotation == Rotation.ROTATION_270) {
            nVar.a();
        }
        double c = nVar.c();
        com.tencent.liteav.base.util.n nVar2 = new com.tencent.liteav.base.util.n(640, 640);
        int i3 = nVar.a;
        int i4 = nVar2.a;
        if (i3 <= i4 && nVar.b <= nVar2.b) {
            nVar2.a(nVar);
        } else {
            int i5 = nVar.b;
            if (i3 > i5) {
                nVar2.b = (i4 * i5) / i3;
            } else {
                nVar2.a = (nVar2.b * i3) / i5;
            }
        }
        ArrayList<com.tencent.liteav.base.util.n> arrayList = new ArrayList();
        long j = Long.MAX_VALUE;
        for (com.tencent.liteav.base.util.n nVar3 : list) {
            LiteavLog.d("CameraSupervisor", "support preview size ".concat(String.valueOf(nVar3)));
            long round = (nVar3.a < nVar2.a || nVar3.b < nVar2.b) ? Long.MAX_VALUE : Math.round(Math.abs(nVar3.c() - c) * 10.0d);
            if (round < j) {
                arrayList.clear();
                arrayList.add(nVar3);
                j = round;
            } else if (round == j) {
                arrayList.add(nVar3);
            }
        }
        Collections.sort(arrayList, ai.a());
        com.tencent.liteav.base.util.n nVar4 = (com.tencent.liteav.base.util.n) arrayList.get(0);
        int b = nVar.b();
        double d2 = Double.MAX_VALUE;
        for (com.tencent.liteav.base.util.n nVar5 : arrayList) {
            LiteavLog.i("CameraSupervisor", "size in same buck ".concat(String.valueOf(nVar5)));
            if (c > nVar5.c()) {
                int i6 = nVar5.a;
                d = (i6 * i6) / c;
            } else {
                int i7 = nVar5.b;
                d = i7 * i7 * c;
            }
            double d3 = b;
            if (d / d3 >= 0.9d) {
                double d4 = d - d3;
                if (Math.abs(d4) < d2) {
                    d2 = Math.abs(d4);
                    nVar4 = nVar5;
                }
            }
        }
        LiteavLog.i("CameraSupervisor", "best match preview size ".concat(String.valueOf(nVar4)));
        return new com.tencent.liteav.base.util.n(nVar4.a, nVar4.b);
    }

    @SuppressLint({"NewApi"})
    private boolean b() {
        if (this.d == null) {
            this.d = Boolean.valueOf(c());
        }
        return this.d.booleanValue();
    }

    private boolean c() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21) {
            LiteavLog.w("CameraSupervisor", "isApiLevelSupportCamera2 false, current:" + LiteavSystemInfo.getSystemOSVersionInt() + " is low to:21");
            return false;
        }
        if (this.e < 21) {
            LiteavLog.w("CameraSupervisor", "isApiLevelSupportCamera2 false, apiLevel:" + this.e + " is too low.");
            return false;
        }
        if (LiteavSystemInfo.getSystemOSVersionInt() < this.e) {
            LiteavLog.w("CameraSupervisor", "isApiLevelSupportCamera2 false, current:" + LiteavSystemInfo.getSystemOSVersionInt() + " is low to config api level:" + this.e);
            return false;
        }
        int a2 = com.tencent.liteav.videoproducer.capture.a.a();
        boolean z = a2 == 1 || a2 == 3;
        LiteavLog.i("CameraSupervisor", "isApiLevelSupportCamera2 apiLevel:" + this.e + " supportLevel:" + a2 + " result:" + z);
        return z;
    }

    public final void a(int i) {
        this.e = i;
        LiteavLog.i("CameraSupervisor", "setCamera2SupportMinApiLevel apiLevel:".concat(String.valueOf(i)));
    }

    public final a a() {
        if (this.c) {
            this.a = a.MOCK;
        } else if (b() && !this.b) {
            this.a = a.CAMERA_2;
        } else {
            this.a = a.CAMERA_1;
        }
        return this.a;
    }
}

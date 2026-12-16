package com.lynx.tasm.image;

import android.os.Handler;
import android.os.Looper;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.j;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AutoSizeImage extends ShadowNode implements com.lynx.tasm.behavior.shadow.h {
    private int b;

    /* renamed from: g, reason: collision with root package name */
    private int f6g;
    private Handler i;
    private Runnable j;
    private boolean a = false;
    private boolean h = true;
    private final Object k = new Object();

    public AutoSizeImage() {
        a(this);
    }

    public long a(LayoutNode layoutNode, float f2, com.lynx.tasm.behavior.shadow.i iVar, float f3, com.lynx.tasm.behavior.shadow.i iVar2) {
        float f4;
        synchronized (this.k) {
            if (this.i == null) {
                Handler handler = new Handler(Looper.myLooper());
                this.i = handler;
                Runnable runnable = this.j;
                if (runnable != null) {
                    handler.post(runnable);
                    this.j = null;
                }
            }
        }
        boolean z = true;
        boolean z2 = iVar == com.lynx.tasm.behavior.shadow.i.b && iVar2 == com.lynx.tasm.behavior.shadow.i.b;
        this.h = z2;
        if (z2) {
            return j.a(f2, f3);
        }
        int i = this.b;
        int i2 = this.f6g;
        if ((f2 != 0.0f || iVar == com.lynx.tasm.behavior.shadow.i.a) && (f3 != 0.0f || iVar2 == com.lynx.tasm.behavior.shadow.i.a)) {
            z = false;
        }
        this.h = z;
        if (!this.a || i <= 0 || i2 <= 0 || z) {
            if (iVar != com.lynx.tasm.behavior.shadow.i.b) {
                f2 = 0.0f;
            }
            if (iVar2 != com.lynx.tasm.behavior.shadow.i.b) {
                f3 = 0.0f;
            }
            return j.a(f2, f3);
        }
        if (iVar == com.lynx.tasm.behavior.shadow.i.b) {
            f4 = (i2 / i) * f2;
            if (iVar2 != com.lynx.tasm.behavior.shadow.i.c) {
            }
        } else {
            if (iVar == com.lynx.tasm.behavior.shadow.i.a) {
                f2 = 65535;
            }
            if (iVar2 == com.lynx.tasm.behavior.shadow.i.a) {
                f3 = 65535;
            }
            if (iVar2 == com.lynx.tasm.behavior.shadow.i.b) {
                float f5 = (i / i2) * f3;
                if (f2 > f5) {
                    f2 = f5;
                }
            } else {
                float f6 = i;
                if (f6 <= f2) {
                    f4 = i2;
                    if (f4 <= f3) {
                        f2 = f6;
                        f3 = f4;
                    }
                }
                float f7 = i2 / f6;
                if (f3 / f2 < f7) {
                    f2 = f3 / f7;
                } else {
                    f3 = f7 * f2;
                }
            }
        }
        return j.a(f2, f3);
    }

    public void a(final boolean z, final int i, final int i2, final int i3, final int i4) {
        synchronized (this.k) {
            Handler handler = this.i;
            if (handler == null) {
                this.j = new Runnable() { // from class: com.lynx.tasm.image.AutoSizeImage.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AutoSizeImage.this.b(z, i, i2, i3, i4);
                    }
                };
            } else {
                handler.post(new Runnable() { // from class: com.lynx.tasm.image.AutoSizeImage.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AutoSizeImage.this.b(z, i, i2, i3, i4);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.a;
        this.a = z;
        this.b = i;
        this.f6g = i2;
        if (z2 != z) {
            g();
            return;
        }
        if (!this.h && z && i > 0 && i2 > 0) {
            if (i3 == 0 || i4 == 0 || Math.abs((i3 / i4) - (i / i2)) > 0.05d) {
                g();
            }
        }
    }
}

package com.lynx.tasm.animation;

import android.util.SparseArray;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InterpolatorFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static final SparseArray<BaseInterpolator> a = new SparseArray<BaseInterpolator>() { // from class: com.lynx.tasm.animation.b_.1
        {
            put(0, new LinearInterpolator());
            put(1, new AccelerateInterpolator());
            put(2, new DecelerateInterpolator());
            put(3, new AccelerateDecelerateInterpolator());
        }
    };

    public static Interpolator a(com.lynx.tasm.animation.a aVar) {
        int e = aVar.e();
        switch (e) {
            case 0:
            case 1:
            case 2:
            case 3:
                return (Interpolator) ZeusTransformUtils.preCheckCast(a.get(e), Interpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            case 4:
                return PathInterpolatorCompat.create(aVar.f(), aVar.g());
            case 5:
                return PathInterpolatorCompat.create(aVar.f(), aVar.g(), aVar.h(), aVar.i());
            case 6:
                return new a(aVar.o(), aVar.j());
            default:
                LLog.a(new RuntimeException("layout animation don't support interpolator:" + e));
                return (Interpolator) ZeusTransformUtils.preCheckCast(a.get(0), Interpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InterpolatorFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements Interpolator {
        private int a;
        private int b;

        a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i;
            int i2;
            float f2;
            int i3 = this.b;
            if (i3 == 1) {
                i = this.a;
                i2 = ((int) (f * i)) + 1;
                if (i2 > i) {
                    i2 = i;
                }
            } else {
                if (i3 != 2) {
                    if (i3 == 3) {
                        int i4 = this.a;
                        int i5 = (int) (f * i4);
                        if (i5 == i4) {
                            i5--;
                        }
                        f2 = i5;
                        i = i4 - 1;
                    } else {
                        if (i3 != 4) {
                            return 0.0f;
                        }
                        int i6 = this.a;
                        int i7 = ((int) (f * i6)) + 1;
                        if (i7 > i6) {
                            i7 = i6;
                        }
                        f2 = i7;
                        i = i6 + 1;
                    }
                    return f2 / i;
                }
                i = this.a;
                i2 = (int) (f * i);
                if (i2 == i) {
                    i2--;
                }
            }
            f2 = i2;
            return f2 / i;
        }
    }
}

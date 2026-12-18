package com.lynx.tasm.behavior.ui.a_;

import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplateKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BackgroundRadialGradientLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h extends a {
    private int h;
    private int i;
    private int j;
    private int k;
    private float l;
    private float m;
    private PointF n;

    private float a(int i, float f, float f2) {
        if (i == 11) {
            return (f2 * f) / 100.0f;
        }
        switch (i) {
            case 32:
            case 35:
                return 0.0f;
            case 33:
            case 34:
                return f2;
            case IconTemplateKt.STI_ICON_SIZE_DP /* 36 */:
                return f2 * 0.5f;
            default:
                return f;
        }
    }

    public h(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = 0;
        this.i = 0;
        this.j = 36;
        this.k = 36;
        this.l = 0.5f;
        this.m = 0.5f;
        this.n = new PointF(0.5f, 0.5f);
        if (readableArray2 == null) {
            LLog.e("RadialGradient", "native parser error, array is null");
            return;
        }
        if (readableArray2.size() != 3) {
            LLog.e("RadialGradient", "native parser error, array.size must be 3");
        }
        ReadableArray array = readableArray2.getArray(0);
        this.i = array.getInt(1);
        this.j = array.getInt(2);
        this.l = (float) array.getDouble(3);
        this.k = array.getInt(4);
        this.m = (float) array.getDouble(5);
        a(readableArray2.getArray(1), readableArray2.getArray(2));
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        double sqrt;
        float max;
        this.b = rect.width();
        this.c = rect.height();
        h();
        float f = this.n.x;
        float f2 = this.n.y;
        int i = this.i;
        if (i != 0) {
            if (i == 1) {
                max = Math.max(Math.max(f, this.b - f), Math.max(f2, this.c - f2));
            } else if (i == 2) {
                float min = Math.min(f, this.b - f);
                float min2 = Math.min(f2, this.c - f2);
                sqrt = Math.sqrt((min * min) + (min2 * min2));
            } else if (i != 3) {
                sqrt = 0.0d;
            } else {
                max = Math.min(Math.min(f, this.b - f), Math.min(f2, this.c - f2));
            }
            sqrt = max;
        } else {
            float max2 = Math.max(f, this.b - f);
            float max3 = Math.max(f2, this.c - f2);
            sqrt = Math.sqrt((max2 * max2) + (max3 * max3));
        }
        if (this.e == null || this.e.length < 2) {
            this.a = null;
        } else if (this.f != null && this.f.length != this.e.length) {
            this.a = null;
        } else {
            try {
                this.a = new RadialGradient(f, f2, (float) sqrt, this.e, this.f, Shader.TileMode.CLAMP);
            } catch (Exception e) {
                this.a = null;
                e.printStackTrace();
                LLog.d("BackgroundRadialGradientLayer", "exception:\n" + e.toString());
            }
        }
        super.setBounds(rect);
    }

    private void h() {
        this.n.x = a(this.j, this.l, this.b);
        this.n.y = a(this.k, this.m, this.c);
    }
}

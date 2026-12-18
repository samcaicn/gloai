package com.lynx.tasm.behavior.ui.a_;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BackgroundGradientLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a extends c {
    protected static float g = -2.0f;
    protected Shader a;
    protected int b = 0;
    protected int c = 0;
    protected final Paint d = new Paint(1);
    protected int[] e = null;
    protected float[] f = null;

    @Override // com.lynx.tasm.behavior.ui.a_.c
    public void a(int i, int i2) {
    }

    @Override // com.lynx.tasm.behavior.ui.a_.c
    public boolean a() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.a_.c
    public void d() {
    }

    @Override // com.lynx.tasm.behavior.ui.a_.c
    public void e() {
    }

    @Override // com.lynx.tasm.behavior.ui.a_.c
    public int b() {
        return this.b;
    }

    @Override // com.lynx.tasm.behavior.ui.a_.c
    public int c() {
        return this.c;
    }

    public Shader f() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.a == null) {
            LLog.e("gradient", "BackgroundGradientLayer.draw() must be called after setBounds()");
        }
        this.d.setShader(this.a);
        if (g() != null) {
            canvas.drawPath(g(), this.d);
        } else {
            canvas.drawRect(getBounds(), this.d);
        }
    }

    public void a(ReadableArray readableArray, ReadableArray readableArray2) {
        ReadableArray readableArray3 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableArray readableArray4 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray2, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray4.size() != 0 && readableArray3.size() != readableArray4.size()) {
            LLog.e("Gradient", "native parser error, color and stop must have same size");
            return;
        }
        this.e = new int[readableArray3.size()];
        if (readableArray4.size() == readableArray3.size()) {
            this.f = new float[readableArray4.size()];
        }
        int i = 0;
        while (true) {
            int[] iArr = this.e;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = readableArray3.getInt(i);
            float[] fArr = this.f;
            if (fArr != null) {
                fArr[i] = ((float) readableArray4.getDouble(i)) / 100.0f;
            }
            i++;
        }
    }
}

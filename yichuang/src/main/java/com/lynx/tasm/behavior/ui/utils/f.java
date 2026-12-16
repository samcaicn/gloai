package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.utils.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LynxBackground.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    protected final com.lynx.tasm.behavior.j a;
    protected float b;
    private BackgroundDrawable c;
    private Drawable.Callback d;
    private int e;

    public f(com.lynx.tasm.behavior.j jVar) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = null;
        this.a = jVar2;
        this.e = 0;
    }

    public void a(Drawable.Callback callback) {
        this.d = (Drawable.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Drawable.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private BackgroundDrawable b() {
        if (this.c == null) {
            BackgroundDrawable a = a();
            this.c = a;
            a.setCallback(this.d);
        }
        return this.c;
    }

    public BackgroundDrawable a() {
        return new BackgroundDrawable(this.a, this.b);
    }

    public BackgroundDrawable c() {
        return this.c;
    }

    public void a(int i) {
        this.e = i;
        if (i == 0 && this.c == null) {
            return;
        }
        b().setColor(i);
    }

    public void a(Bitmap.Config config) {
        b().a(config);
    }

    public void a(ReadableArray readableArray) {
        b().a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(ReadableArray readableArray, float[] fArr, float[] fArr2, int[] iArr, int[] iArr2, int[] iArr3) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((readableArray2 == null || readableArray2.size() == 0) && this.c == null) {
            return;
        }
        b().a(readableArray2, fArr, fArr2, iArr, iArr2, iArr3);
    }

    public void b(ReadableArray readableArray) {
        b().b((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void c(ReadableArray readableArray) {
        b().c((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void d(ReadableArray readableArray) {
        b().d((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void e(ReadableArray readableArray) {
        b().e((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(int i, float f) {
        b().a(i, f);
    }

    public void a(int i, float f, float f2) {
        b().a(i, f, f2);
    }

    public void a(int i, b.a aVar) {
        b().a(i, aVar);
    }

    public void a(int i, int i2) {
        b().a(i, i2);
    }

    public void f(ReadableArray readableArray) {
        b().f((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(float f, float f2, float f3, float f4) {
        BackgroundDrawable backgroundDrawable = this.c;
        if (backgroundDrawable != null) {
            backgroundDrawable.b(1, f);
            backgroundDrawable.b(2, f2);
            backgroundDrawable.b(3, f3);
            backgroundDrawable.b(0, f4);
        }
    }

    public int d() {
        return this.e;
    }

    public b e() {
        BackgroundDrawable backgroundDrawable = this.c;
        if (backgroundDrawable == null) {
            return null;
        }
        return backgroundDrawable.a();
    }

    public void f() {
        BackgroundDrawable backgroundDrawable = this.c;
        if (backgroundDrawable == null) {
            return;
        }
        backgroundDrawable.d();
    }

    public void g() {
        BackgroundDrawable backgroundDrawable = this.c;
        if (backgroundDrawable == null) {
            return;
        }
        backgroundDrawable.e();
    }

    public void a(float f) {
        this.b = f;
    }

    public void b(boolean z) {
        b().a(z);
    }

    public void a(UIShadowProxy.a aVar) {
        b().a(aVar);
    }

    public UIShadowProxy.a h() {
        BackgroundDrawable backgroundDrawable = this.c;
        if (backgroundDrawable != null) {
            return backgroundDrawable.g();
        }
        return null;
    }
}

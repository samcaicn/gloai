package com.lynx.tasm.animation.b_;

import android.graphics.Rect;
import android.view.animation.Animation;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AbstractLayoutAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a {
    protected com.lynx.tasm.animation.a a = new com.lynx.tasm.animation.a();

    abstract Animation a(LynxUI lynxUI, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect, float f);

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        com.lynx.tasm.animation.a aVar = this.a;
        return aVar != null && aVar.b() > 0;
    }

    public final Animation b(LynxUI lynxUI, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect, float f) {
        if (!a()) {
            return null;
        }
        Animation a = a(lynxUI, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect, f);
        if (a != null) {
            a.setDuration(this.a.b());
            a.setStartOffset(this.a.c());
            a.setInterpolator(com.lynx.tasm.animation.b_.a(this.a));
        }
        return a;
    }

    public void a(ReadableArray readableArray) {
        this.a.a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    public void a(int i, float f, float f2, float f3, float f4, int i2) {
        this.a.a(i, f, f2, f3, f4, i2);
    }

    public void a(int i) {
        this.a.a(i);
    }

    public void a(long j) {
        this.a.b(j);
    }

    public void b(long j) {
        this.a.a(j);
    }
}

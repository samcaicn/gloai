package com.lynx.tasm.behavior.ui.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TransformOrigin.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    public static final h a = new h();
    private final float b;
    private final int c;
    private final float d;
    private final int e;

    public static h a(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray2 == null || readableArray2.size() < 2) {
            return null;
        }
        return new h(readableArray2);
    }

    public static h a(float f, float f2) {
        return new h(f, f2);
    }

    private h() {
        this.b = 0.5f;
        this.c = 1;
        this.d = 0.5f;
        this.e = 1;
    }

    private h(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (float) readableArray2.getDouble(0);
        this.c = readableArray2.getInt(1);
        if (readableArray2.size() >= 4) {
            this.d = (float) readableArray2.getDouble(2);
            this.e = readableArray2.getInt(3);
        } else {
            this.d = 0.5f;
            this.e = 1;
        }
    }

    private h(float f, float f2) {
        this.b = f;
        this.d = f2;
        this.c = 0;
        this.e = 0;
    }

    public boolean a() {
        return b() || c();
    }

    public boolean b() {
        return (this.b == 0.5f && this.c == 1) ? false : true;
    }

    public boolean c() {
        return (this.d == 0.5f && this.e == 1) ? false : true;
    }

    public boolean d() {
        return this.c == 1;
    }

    public boolean e() {
        return this.e == 1;
    }

    public boolean f() {
        return d() || e();
    }

    public float g() {
        return this.b;
    }

    public float h() {
        return this.d;
    }

    public static boolean a(h hVar) {
        return hVar != null && hVar.a() && hVar.f();
    }
}

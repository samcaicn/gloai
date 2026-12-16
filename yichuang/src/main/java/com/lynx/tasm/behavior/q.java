package com.lynx.tasm.behavior;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: StylesDiffMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q {
    public final ReadableMap a;

    public q(ReadableMap readableMap) {
        this.a = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean a(String str) {
        return this.a.hasKey(str);
    }

    public boolean b(String str) {
        return this.a.isNull(str);
    }

    public boolean a(String str, boolean z) {
        return this.a.isNull(str) ? z : this.a.getBoolean(str);
    }

    public double a(String str, double d) {
        return this.a.isNull(str) ? d : this.a.getDouble(str);
    }

    public float a(String str, float f) {
        return this.a.isNull(str) ? f : (float) this.a.getDouble(str);
    }

    public int a(String str, int i) {
        return this.a.isNull(str) ? i : this.a.getInt(str);
    }

    @Nullable
    public String c(String str) {
        return this.a.getString(str);
    }

    @Nullable
    public ReadableArray d(String str) {
        return this.a.getArray(str);
    }

    @Nullable
    public ReadableMap e(String str) {
        return this.a.getMap(str);
    }

    @Nullable
    public com.lynx.react.bridge.a f(String str) {
        return this.a.getDynamic(str);
    }

    public String toString() {
        return "{ " + getClass().getSimpleName() + ": " + this.a.toString() + " }";
    }
}

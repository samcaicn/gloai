package com.lynx.react.bridge;

import androidx.core.util.Pools;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DynamicFromArray.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements a {
    private static final Pools.SimplePool<b> a = new Pools.SimplePool<>(10);
    private ReadableArray b;
    private int c = -1;

    private b() {
    }

    public static b a(ReadableArray readableArray, int i) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b bVar = (b) ZeusTransformUtils.preCheckCast(a.acquire(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar == null) {
            bVar = new b();
        }
        bVar.b = readableArray2;
        bVar.c = i;
        return bVar;
    }

    @Override // com.lynx.react.bridge.a
    public boolean a() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.isNull(this.c);
    }

    @Override // com.lynx.react.bridge.a
    public boolean b() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.getBoolean(this.c);
    }

    @Override // com.lynx.react.bridge.a
    public double c() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.getDouble(this.c);
    }

    @Override // com.lynx.react.bridge.a
    public int d() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.getInt(this.c);
    }

    @Override // com.lynx.react.bridge.a
    public long e() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.getLong(this.c);
    }

    @Override // com.lynx.react.bridge.a
    public String f() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.getString(this.c);
    }

    @Override // com.lynx.react.bridge.a
    public ReadableArray g() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.getArray(this.c);
    }

    @Override // com.lynx.react.bridge.a
    public ReadableType getType() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.getType(this.c);
    }
}

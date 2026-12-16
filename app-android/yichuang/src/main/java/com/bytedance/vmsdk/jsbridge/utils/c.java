package com.bytedance.vmsdk.jsbridge.utils;

import androidx.core.util.Pools;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DynamicFromArray.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements b {
    private static final Pools.SimplePool<c> a = new Pools.SimplePool<>(10);
    private ReadableArray b;
    private int c = -1;

    private c() {
    }

    public static c a(ReadableArray readableArray, int i) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar = (c) ZeusTransformUtils.preCheckCast(a.acquire(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar == null) {
            cVar = new c();
        }
        cVar.b = readableArray2;
        cVar.c = i;
        return cVar;
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.b
    public ReadableType getType() {
        ReadableArray readableArray = this.b;
        if (readableArray == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableArray.getType(this.c);
    }
}

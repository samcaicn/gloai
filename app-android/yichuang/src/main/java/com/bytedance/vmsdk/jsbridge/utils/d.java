package com.bytedance.vmsdk.jsbridge.utils;

import androidx.core.util.Pools;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DynamicFromMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements b {
    private static final Pools.SimplePool<d> a = new Pools.SimplePool<>(10);
    private ReadableMap b;
    private String c;

    private d() {
    }

    public static d a(ReadableMap readableMap, String str) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d dVar = (d) ZeusTransformUtils.preCheckCast(a.acquire(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar == null) {
            dVar = new d();
        }
        dVar.b = readableMap2;
        dVar.c = str;
        return dVar;
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.b
    public ReadableType getType() {
        String str;
        ReadableMap readableMap = this.b;
        if (readableMap == null || (str = this.c) == null) {
            throw new IllegalStateException("This dynamic value has been recycled");
        }
        return readableMap.getType(str);
    }
}

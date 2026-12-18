package com.bytedance.vmsdk.a_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: VmSdkServiceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private final Map<String, Object> a;

    /* compiled from: VmSdkServiceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class a {
        static final c a = new c();
    }

    private c() {
        this.a = new ConcurrentHashMap();
    }

    public static c a() {
        return a.a;
    }

    public <T extends com.bytedance.vmsdk.a_.a> T a(Class<T> cls) {
        Object obj = this.a.get(cls.getName());
        if (obj != null) {
            return (T) ZeusTransformUtils.preCheckCast(obj, com.bytedance.vmsdk.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }
}

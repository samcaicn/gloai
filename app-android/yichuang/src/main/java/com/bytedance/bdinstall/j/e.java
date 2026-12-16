package com.bytedance.bdinstall.j;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ServiceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    public static final ConcurrentHashMap<String, e> a = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Class, Object> b = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Class, Object> c = new ConcurrentHashMap<>();

    public static <T> T a(Class<T> cls, String str) {
        e eVar = (e) ZeusTransformUtils.preCheckCast(a.get(str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar != null) {
            return (T) eVar.b.get(cls);
        }
        return null;
    }

    public static <T> void a(Class<T> cls, T t, String str) {
        ConcurrentHashMap<String, e> concurrentHashMap = a;
        e eVar = (e) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar == null) {
            eVar = new e();
            concurrentHashMap.put(str, eVar);
        }
        eVar.b.put(cls, t);
    }
}

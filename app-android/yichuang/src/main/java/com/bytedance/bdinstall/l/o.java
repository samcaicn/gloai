package com.bytedance.bdinstall.l;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.UUID;

/* compiled from: RequestIdGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o {
    private static r<String> a = c();

    private static r<String> c() {
        return new r<String>() { // from class: com.bytedance.bdinstall.l.o.1
            @Override // com.bytedance.bdinstall.l.r
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String create(Object... objArr) {
                return UUID.randomUUID().toString();
            }
        };
    }

    public static String a() {
        return (String) ZeusTransformUtils.preCheckCast(a.get(new Object[0]), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void b() {
        a = c();
    }
}

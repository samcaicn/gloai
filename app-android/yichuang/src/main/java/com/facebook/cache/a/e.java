package com.facebook.cache.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CacheKeyUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class e {
    public static List<String> a(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (ZeusTransformUtils.instanceOf(dVar2, f.class)) {
                List<d> b = ((f) ZeusTransformUtils.preCheckCast(dVar2, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
                ArrayList arrayList = new ArrayList(b.size());
                for (int i = 0; i < b.size(); i++) {
                    arrayList.add(c((d) ZeusTransformUtils.preCheckCast(b.get(i), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
                return arrayList;
            }
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(c(dVar2));
            return arrayList2;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static String b(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (ZeusTransformUtils.instanceOf(dVar2, f.class)) {
                return c((d) ZeusTransformUtils.preCheckCast(((f) ZeusTransformUtils.preCheckCast(dVar2, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b().get(0), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return c(dVar2);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private static String c(d dVar) throws UnsupportedEncodingException {
        return com.facebook.common.j.c.a(((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().getBytes("UTF-8"));
    }
}

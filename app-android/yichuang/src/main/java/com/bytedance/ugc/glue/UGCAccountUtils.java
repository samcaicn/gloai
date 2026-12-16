package com.bytedance.ugc.glue;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.ugcwidget.UGCServiceManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCAccountUtils {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public void a(a aVar) {
        }

        public boolean a() {
            return false;
        }

        public long b() {
            return 0L;
        }

        public void b(a aVar) {
        }
    }

    public static boolean isLogin() {
        return ((b) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }

    public static long getUserId() {
        return ((b) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
    }

    public static void register(a aVar) {
        ((b) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aVar);
    }

    public static void unregister(a aVar) {
        ((b) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(aVar);
    }
}

package com.bytedance.ugc.glue.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.ugcwidget.UGCServiceManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UgcCellRefUtils {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public boolean a(Object obj) {
            return false;
        }

        public long b(Object obj) {
            return 0L;
        }

        public long c(Object obj) {
            return 0L;
        }
    }

    public static boolean isInUgcStory(Object obj) {
        return ((a) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(a.class), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(obj);
    }

    public static long getUserId(Object obj) {
        return ((a) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(a.class), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(obj);
    }

    public static long getId(Object obj) {
        return ((a) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(a.class), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(obj);
    }
}

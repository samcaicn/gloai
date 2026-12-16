package com.bytedance.ugc.glue.app;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.ugcwidget.UGCSafeList;
import com.bytedance.ugc.ugcwidget.UGCServiceManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class UGCRouter {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Manager {
        public boolean openUrl(String str, Bundle bundle) {
            return false;
        }
    }

    public abstract boolean openUri(Uri uri, Bundle bundle);

    public static boolean handleUrl(String str, Bundle bundle) {
        return ((Manager) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(Manager.class), Manager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openUrl(str, bundle);
    }

    public static boolean handleUri(Uri uri, Bundle bundle) {
        return ((Manager) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(Manager.class), Manager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openUrl(uri.toString(), bundle);
    }

    public static void register(UGCRouter uGCRouter) {
        ((UGCRoutersHolder) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(UGCRoutersHolder.class), UGCRoutersHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).routers.add(uGCRouter);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class UGCRoutersHolder {
        protected final UGCSafeList<UGCRouter> routers = new UGCSafeList<>();

        public UGCSafeList<UGCRouter> getRouters() {
            return this.routers;
        }
    }
}

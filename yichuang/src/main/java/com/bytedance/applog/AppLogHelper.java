package com.bytedance.applog;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.store.BaseData;
import com.bytedance.applog.util.Utils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AppLogHelper {
    public static AppLogInstanceMatcher isHandleLifecycleMatcher = new AppLogInstanceMatcher() { // from class: com.bytedance.applog.AppLogHelper.1
        @Override // com.bytedance.applog.AppLogHelper.AppLogInstanceMatcher
        public boolean match(AppLogInstance appLogInstance) {
            return appLogInstance.getInitConfig() != null && appLogInstance.getInitConfig().isHandleLifeCycle();
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface AppLogInstanceHandler {
        void handle(AppLogInstance appLogInstance);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface AppLogInstanceMatcher {
        boolean match(AppLogInstance appLogInstance);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface BaseDataLoader {
        BaseData load();
    }

    public static boolean hasInstanceByAppId(final String str) {
        return !TextUtils.isEmpty(str) && matchInstance(new AppLogInstanceMatcher() { // from class: com.bytedance.applog.AppLogHelper.2
            @Override // com.bytedance.applog.AppLogHelper.AppLogInstanceMatcher
            public boolean match(AppLogInstance appLogInstance) {
                return str.equals(appLogInstance.getAppId());
            }
        });
    }

    public static AppLogInstance getInstanceByAppId(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<AppLogInstance> it = AppLogInstance.getAllInstances().iterator();
        while (it.hasNext()) {
            AppLogInstance appLogInstance = (AppLogInstance) ZeusTransformUtils.preCheckCast(it.next(), AppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str.equals(appLogInstance.getAppId())) {
                return appLogInstance;
            }
        }
        return null;
    }

    public static IAppLogInstance getInstanceByAppIdOrGlobalDefault(String str) {
        AppLogInstance instanceByAppId = getInstanceByAppId(str);
        return instanceByAppId != null ? instanceByAppId : AppLog.getInstance();
    }

    public static void receive(BaseData baseData) {
        Iterator<AppLogInstance> it = AppLogInstance.getAllInstances().iterator();
        while (it.hasNext()) {
            AppLogInstance appLogInstance = (AppLogInstance) ZeusTransformUtils.preCheckCast(it.next(), AppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!Utils.isNotEmpty(baseData.getAppId()) || !Utils.isNotEmpty(appLogInstance.getAppId()) || Utils.equal(appLogInstance.getAppId(), baseData.getAppId())) {
                appLogInstance.receive(baseData.m62clone());
            }
        }
    }

    public static void receive(String[] strArr) {
        Iterator<AppLogInstance> it = AppLogInstance.getAllInstances().iterator();
        while (it.hasNext()) {
            ((AppLogInstance) ZeusTransformUtils.preCheckCast(it.next(), AppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).receive((String[]) strArr.clone());
        }
    }

    public static void receiveIf(BaseData baseData, AppLogInstanceMatcher appLogInstanceMatcher) {
        AppLogInstanceMatcher appLogInstanceMatcher2 = (AppLogInstanceMatcher) ZeusTransformUtils.wrapperContextForParams(appLogInstanceMatcher, AppLogInstanceMatcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<AppLogInstance> it = AppLogInstance.getAllInstances().iterator();
        while (it.hasNext()) {
            AppLogInstance appLogInstance = (AppLogInstance) ZeusTransformUtils.preCheckCast(it.next(), AppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (appLogInstanceMatcher2.match(appLogInstance)) {
                appLogInstance.receive(baseData.m62clone());
            }
        }
    }

    public static void receiveIf(BaseDataLoader baseDataLoader, AppLogInstanceMatcher appLogInstanceMatcher) {
        BaseDataLoader baseDataLoader2 = (BaseDataLoader) ZeusTransformUtils.wrapperContextForParams(baseDataLoader, BaseDataLoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AppLogInstanceMatcher appLogInstanceMatcher2 = (AppLogInstanceMatcher) ZeusTransformUtils.wrapperContextForParams(appLogInstanceMatcher, AppLogInstanceMatcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<AppLogInstance> it = AppLogInstance.getAllInstances().iterator();
        BaseData baseData = null;
        while (it.hasNext()) {
            AppLogInstance appLogInstance = (AppLogInstance) ZeusTransformUtils.preCheckCast(it.next(), AppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (appLogInstanceMatcher2.match(appLogInstance)) {
                if (baseData == null) {
                    baseData = baseDataLoader2.load();
                }
                appLogInstance.receive(baseData.m62clone());
            }
        }
    }

    public static List<AppLogInstance> filterInstances(AppLogInstanceMatcher appLogInstanceMatcher) {
        AppLogInstanceMatcher appLogInstanceMatcher2 = (AppLogInstanceMatcher) ZeusTransformUtils.wrapperContextForParams(appLogInstanceMatcher, AppLogInstanceMatcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        Iterator<AppLogInstance> it = AppLogInstance.getAllInstances().iterator();
        while (it.hasNext()) {
            AppLogInstance appLogInstance = (AppLogInstance) ZeusTransformUtils.preCheckCast(it.next(), AppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (appLogInstanceMatcher2.match(appLogInstance)) {
                arrayList.add(appLogInstance);
            }
        }
        return arrayList;
    }

    public static boolean matchInstance(AppLogInstanceMatcher appLogInstanceMatcher) {
        AppLogInstanceMatcher appLogInstanceMatcher2 = (AppLogInstanceMatcher) ZeusTransformUtils.wrapperContextForParams(appLogInstanceMatcher, AppLogInstanceMatcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<AppLogInstance> it = AppLogInstance.getAllInstances().iterator();
        while (it.hasNext()) {
            if (appLogInstanceMatcher2.match((AppLogInstance) ZeusTransformUtils.preCheckCast(it.next(), AppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return true;
            }
        }
        return false;
    }

    public static void handleAll(AppLogInstanceHandler appLogInstanceHandler) {
        AppLogInstanceHandler appLogInstanceHandler2 = (AppLogInstanceHandler) ZeusTransformUtils.wrapperContextForParams(appLogInstanceHandler, AppLogInstanceHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<AppLogInstance> it = AppLogInstance.getAllInstances().iterator();
        while (it.hasNext()) {
            appLogInstanceHandler2.handle((AppLogInstance) ZeusTransformUtils.preCheckCast(it.next(), AppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public static boolean isGlobalInstance(IAppLogInstance iAppLogInstance) {
        return AppLog.getInstance() == ((IAppLogInstance) ZeusTransformUtils.wrapperContextForParams(iAppLogInstance, IAppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static boolean isGlobalInstanceInitialized() {
        return !TextUtils.isEmpty(AppLog.getInstance().getAppId());
    }

    public static String getInstanceSpName(IAppLogInstance iAppLogInstance, String str) {
        IAppLogInstance iAppLogInstance2 = (IAppLogInstance) ZeusTransformUtils.wrapperContextForParams(iAppLogInstance, IAppLogInstance.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (isGlobalInstance(iAppLogInstance2)) {
            return str;
        }
        return str + "_" + iAppLogInstance2.getAppId();
    }
}

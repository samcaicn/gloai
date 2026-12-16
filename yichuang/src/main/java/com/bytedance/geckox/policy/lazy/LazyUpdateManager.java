package com.bytedance.geckox.policy.lazy;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.GeckoPipeline;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.gson.GsonUtil;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.pipeline.Chain;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.s;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LazyUpdateManager {
    private static Map<String, UpdatePackage> lazyChannelPackages;
    private static Map<String, UpdatePackage> lazyGroupPackages;
    private GeckoConfig mConfig;

    public void init(GeckoConfig geckoConfig) {
        this.mConfig = geckoConfig;
    }

    public static void addOnDemandChannelPackages(String str, UpdatePackage updatePackage) {
        if (lazyChannelPackages == null) {
            lazyChannelPackages = new ConcurrentHashMap();
        }
        lazyChannelPackages.put(str, updatePackage);
    }

    public static void addOnDemandGroupPackages(String str, UpdatePackage updatePackage) {
        if (lazyGroupPackages == null) {
            lazyGroupPackages = new ConcurrentHashMap();
        }
        lazyGroupPackages.put(str, updatePackage);
    }

    public static Map<String, UpdatePackage> getOnDemandChannelPackages() {
        return lazyChannelPackages;
    }

    public static Map<String, UpdatePackage> getOnDemandGroupPackages() {
        return lazyGroupPackages;
    }

    public static s<Boolean, Long, Long> getLazyUpdateStoreGeckoInfo(String str, String str2) {
        Map<String, UpdatePackage> map = lazyChannelPackages;
        if (map != null) {
            if (map.containsKey(str + Constants.KEY_SEPARATOR + str2)) {
                Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(new File((String) ZeusTransformUtils.preCheckCast(GeckoGlobalManager.inst().getAccessKeyDirs().get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), str, str2);
                long longValue = latestChannelVersion == null ? 0L : latestChannelVersion.longValue();
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(lazyChannelPackages.get(str + Constants.KEY_SEPARATOR + str2), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (updatePackage != null && longValue != updatePackage.getVersion()) {
                    return new s<>(true, Long.valueOf(updatePackage.getFullPackage().getLength()), Long.valueOf(updatePackage.getVersion()));
                }
                return new s<>(false, (Object) null, (Object) null);
            }
        }
        return new s<>(false, (Object) null, (Object) null);
    }

    public static Set<String> getLazyAccessKeys() {
        GlobalConfigSettings globalSettings = GeckoGlobalManager.inst().getGlobalSettings();
        if (globalSettings == null || globalSettings.getReqMeta() == null || globalSettings.getReqMeta().getLazy() == null) {
            return null;
        }
        return globalSettings.getReqMeta().getLazy().keySet();
    }

    public void lazyUpdate(String str, Map<String, List<CheckRequestBodyModel.TargetChannel>> map, OptionCheckUpdateParams optionCheckUpdateParams) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GlobalConfigSettings globalSettings = GeckoGlobalManager.inst().getGlobalSettings();
        if (globalSettings == null || globalSettings.getReqMeta() == null || globalSettings.getReqMeta().getLazy() == null) {
            return;
        }
        this.mConfig.getCheckUpdateExecutor().execute(new Runnable(this, optionCheckUpdateParams, map2, str) { // from class: com.bytedance.geckox.policy.lazy.LazyUpdateManager.1
            final /* synthetic */ LazyUpdateManager this$0;
            final /* synthetic */ String val$groupType;
            final /* synthetic */ OptionCheckUpdateParams val$optionParams;
            final /* synthetic */ Map val$targetChannels;

            {
                Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$targetChannels = map3;
                this.val$groupType = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str2;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                GeckoUpdateListener listener = this.val$optionParams.getListener();
                Map map3 = this.val$targetChannels;
                if (map3 != null) {
                    Iterator it = map3.entrySet().iterator();
                    str2 = null;
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Iterator it2 = ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                        while (it2.hasNext()) {
                            CheckRequestBodyModel.TargetChannel targetChannel = (CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it2.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            String str4 = str3 + Constants.KEY_SEPARATOR + targetChannel.channelName;
                            if (LazyUpdateManager.lazyChannelPackages == null || !LazyUpdateManager.lazyChannelPackages.containsKey(str4)) {
                                Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(this.this$0.mConfig.getResRootDir(), str3, targetChannel.channelName);
                                long longValue = latestChannelVersion != null ? latestChannelVersion.longValue() : 0L;
                                UpdatePackage updatePackage = new UpdatePackage();
                                updatePackage.setAccessKey(str3);
                                updatePackage.setChannel(targetChannel.channelName);
                                updatePackage.setLocalVersion(longValue);
                                updatePackage.setVersion(longValue);
                                if (latestChannelVersion == null) {
                                    arrayList3.add(updatePackage.getChannel());
                                } else {
                                    arrayList2.add(updatePackage);
                                }
                            } else {
                                Long latestChannelVersion2 = ResLoadUtils.getLatestChannelVersion(this.this$0.mConfig.getResRootDir(), str3, targetChannel.channelName);
                                long longValue2 = latestChannelVersion2 != null ? latestChannelVersion2.longValue() : 0L;
                                UpdatePackage updatePackage2 = (UpdatePackage) ZeusTransformUtils.preCheckCast(LazyUpdateManager.lazyChannelPackages.get(str4), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (updatePackage2 == null || longValue2 != updatePackage2.getVersion()) {
                                    arrayList.add(LazyUpdateManager.lazyChannelPackages.get(str4));
                                } else {
                                    arrayList2.add(updatePackage2);
                                }
                            }
                        }
                        str2 = str3;
                    }
                } else if (TextUtils.isEmpty(this.val$groupType)) {
                    str2 = null;
                } else {
                    if (LazyUpdateManager.lazyGroupPackages == null) {
                        return;
                    }
                    Iterator it3 = LazyUpdateManager.lazyGroupPackages.entrySet().iterator();
                    str2 = null;
                    while (it3.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String str5 = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String accessKey = this.this$0.mConfig.getAccessKey();
                        if ((accessKey + Constants.KEY_SEPARATOR + this.val$groupType).equals(str5)) {
                            arrayList.add(entry2.getValue());
                        }
                        str2 = accessKey;
                    }
                }
                if (listener != null) {
                    if (!arrayList.isEmpty()) {
                        listener.onCheckServerVersionSuccess(null, new HashMap<String, List<UpdatePackage>>(this, str2, arrayList) { // from class: com.bytedance.geckox.policy.lazy.LazyUpdateManager.1.1
                            final /* synthetic */ AnonymousClass1 this$1;
                            final /* synthetic */ String val$accessKey;
                            final /* synthetic */ List val$downloadUpdatePackages;

                            {
                                List list = (List) ZeusTransformUtils.wrapperContextForParams(arrayList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                this.this$1 = this;
                                this.val$accessKey = str2;
                                this.val$downloadUpdatePackages = list;
                                put(str2, list);
                            }
                        });
                    } else if (!arrayList2.isEmpty()) {
                        listener.onCheckServerVersionSuccess(null, null);
                    }
                }
                if (!arrayList3.isEmpty() && listener != null) {
                    listener.onCheckServerVersionFail(null, new Exception("request channels" + GsonUtil.inst().gson().toJson(arrayList3, new TypeToken<List<String>>() { // from class: com.bytedance.geckox.policy.lazy.LazyUpdateManager.1.2
                    }.getType()) + "is not lazy update"));
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                GeckoLogger.d(GeckoClient.TAG, "lazy update start...");
                try {
                    try {
                        Chain<List<UpdatePackage>> newDownloadPipeline = GeckoPipeline.newDownloadPipeline(this.this$0.mConfig, this.val$optionParams);
                        newDownloadPipeline.setPipelineData(Constants.PipelineBundleKey.REQ_TYPE, 5);
                        newDownloadPipeline.proceed(arrayList);
                        if (listener != null) {
                            listener.onUpdateFinish();
                        }
                        GeckoLogger.d(GeckoClient.TAG, "lazy update finished");
                    } catch (Exception e) {
                        GeckoLogger.w(GeckoClient.TAG, "lazy update failed:", e);
                        if (listener != null) {
                            listener.onUpdateFinish();
                        }
                        GeckoLogger.d(GeckoClient.TAG, "lazy update finished");
                    }
                } catch (Throwable th) {
                    if (listener != null) {
                        listener.onUpdateFinish();
                    }
                    GeckoLogger.d(GeckoClient.TAG, "lazy update finished");
                    throw th;
                }
            }
        });
    }
}

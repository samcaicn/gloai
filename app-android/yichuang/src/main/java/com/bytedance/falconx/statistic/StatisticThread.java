package com.bytedance.falconx.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.WebOfflineConfig;
import com.bytedance.falconx.statistic.sql.FalconXStatisticDBHelper;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.Api;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ab;
import glide.ac;
import glide.e_;
import glide.f_;
import glide.v_;
import glide.x_;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StatisticThread {
    private static volatile StatisticThread sInstance;
    private WebOfflineConfig mConfig;
    private Executor mExecutor;
    private FalconXStatisticDBHelper mHelper;

    static /* synthetic */ void access$200(StatisticThread statisticThread, String str, String str2, String str3, List list) {
        statisticThread.report(str, str2, str3, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private StatisticThread(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ExecutorService newSingleThreadExecutor = PThreadExecutorsUtils.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bytedance.falconx.statistic.StatisticThread.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                thread.setName("falconx-io-thread");
                thread.setPriority(3);
                return thread;
            }
        });
        this.mExecutor = newSingleThreadExecutor;
        newSingleThreadExecutor.execute(new Runnable(this, context2) { // from class: com.bytedance.falconx.statistic.StatisticThread.2
            final /* synthetic */ StatisticThread this$0;
            final /* synthetic */ Context val$context;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$context = ZeusTransformUtils.wrapperContext(context3, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // java.lang.Runnable
            public void run() {
                this.this$0.mHelper = FalconXStatisticDBHelper.getInstance(this.val$context);
            }
        });
    }

    public static StatisticThread getInstance(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (sInstance == null) {
            synchronized (StatisticThread.class) {
                if (sInstance == null) {
                    sInstance = new StatisticThread(context2);
                }
            }
        }
        return sInstance;
    }

    public void setWebOfflineConfig(WebOfflineConfig webOfflineConfig) {
        this.mConfig = webOfflineConfig;
    }

    public void save(final InterceptorModel interceptorModel) {
        this.mExecutor.execute(new Runnable() { // from class: com.bytedance.falconx.statistic.StatisticThread.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    GeckoLogger.d(GeckoClient.TAG, "falconx intercept data:", interceptorModel);
                    if (StatisticThread.this.mHelper.getCount() + 1 >= 20) {
                        List<InterceptorModel> all = StatisticThread.this.mHelper.getAll();
                        all.add(interceptorModel);
                        StatisticThread statisticThread = StatisticThread.this;
                        StatisticThread.access$200(statisticThread, statisticThread.mConfig.getAppVersion(), StatisticThread.this.mConfig.getDeviceId(), StatisticThread.this.mConfig.getRegion(), all);
                        StatisticThread.this.mHelper.clean();
                        return;
                    }
                    StatisticThread.this.mHelper.save(interceptorModel);
                } catch (Exception e) {
                    GeckoLogger.w(GeckoClient.TAG, "falconx intercept error:", e);
                }
            }
        });
    }

    private void report(String str, String str2, String str3, List<InterceptorModel> list) {
        List<InterceptorModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            String host = this.mConfig.getHost();
            if (!TextUtils.isEmpty(host) && list2 != null && !list2.isEmpty()) {
                String str4 = Api.SCHEMA_HTTPS + host + "/gecko/server/falcon/stats";
                StatisticData statisticData = new StatisticData();
                statisticData.offline = list2;
                statisticData.mCommon = new Common();
                statisticData.mCommon.appVersion = str;
                statisticData.mCommon.deviceId = str2;
                statisticData.mCommon.region = str3;
                String uuid = UUID.randomUUID().toString();
                Iterator<InterceptorModel> it = list2.iterator();
                while (it.hasNext()) {
                    InterceptorModel interceptorModel = (InterceptorModel) ZeusTransformUtils.preCheckCast(it.next(), InterceptorModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    interceptorModel.startTime = null;
                    interceptorModel.logId = uuid;
                }
                IStatisticMonitor statisticMonitor = this.mConfig.getStatisticMonitor();
                if (statisticMonitor != null) {
                    try {
                        Iterator<InterceptorModel> it2 = statisticData.offline.iterator();
                        while (it2.hasNext()) {
                            JSONObject assembleData = assembleData((InterceptorModel) ZeusTransformUtils.preCheckCast(it2.next(), InterceptorModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), statisticData.mCommon);
                            GeckoLogger.d(GeckoClient.TAG, "geckosdk_falcon_update_stats", assembleData);
                            statisticMonitor.upload("geckosdk_falcon_update_stats", assembleData);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (this.mConfig.isNeedServerMonitor()) {
                    e a = new x.a().a().a(new aa.a().a(str4).a(ab.create(v.a("application/json; charset=utf-8"), new Gson().toJson(statisticData))).c());
                    GeckoLogger.d(GeckoClient.TAG, "falconx-report, url:" + str4);
                    a.a(new f() { // from class: com.bytedance.falconx.statistic.StatisticThread.4
                        public void onFailure(e eVar, IOException iOException) {
                            GeckoLogger.d(GeckoClient.TAG, "falconx-report, onFailure", iOException);
                        }

                        public void onResponse(e eVar, ac acVar) throws IOException {
                            GeckoLogger.d(GeckoClient.TAG, "falconx-report, onResponse" + acVar.c());
                            acVar.c();
                        }
                    });
                }
            }
        } catch (Throwable th2) {
            GeckoLogger.w(GeckoClient.TAG, "falconx-report:", th2);
        }
    }

    private static JSONObject assembleData(InterceptorModel interceptorModel, Common common) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "gecko");
        jSONObject.put("page_url", interceptorModel.pageUrl == null ? "" : interceptorModel.pageUrl);
        jSONObject.put("res_root_dir", interceptorModel.resRootDir == null ? "" : interceptorModel.resRootDir);
        jSONObject.put("resource_url", interceptorModel.url == null ? "" : interceptorModel.url);
        jSONObject.put("offline_rule", interceptorModel.offlineRule != null ? interceptorModel.offlineRule : "");
        jSONObject.put("mime_type", interceptorModel.mimeType);
        jSONObject.put("offline_status", interceptorModel.offlineStatus);
        jSONObject.put("offline_duration", interceptorModel.offlineDuration == null ? 0L : interceptorModel.offlineDuration.longValue());
        jSONObject.put("online_duration", interceptorModel.onlineDuration == null ? 0L : interceptorModel.onlineDuration.longValue());
        jSONObject.put(com.bytedance.applog.server.Api.KEY_APP_VERSION, common.appVersion);
        jSONObject.put(com.bytedance.applog.server.Api.KEY_SDK_VERSION, common.sdkVersion);
        jSONObject.put("pkg_version", interceptorModel.pkgVersion != null ? interceptorModel.pkgVersion.longValue() : 0L);
        jSONObject.put("access_key", interceptorModel.accessKey);
        jSONObject.put(com.bytedance.applog.server.Api.KEY_CHANNEL, interceptorModel.channel);
        jSONObject.put("os", common.os);
        jSONObject.put(com.bytedance.applog.server.Api.KEY_DEVICE_ID, common.deviceId);
        jSONObject.put("device_model", common.deviceModel);
        jSONObject.put("region", common.region);
        jSONObject.put("ac", interceptorModel.ac);
        jSONObject.put("err_code", interceptorModel.errCode);
        jSONObject.put("err_msg", interceptorModel.errMsg);
        jSONObject.put("log_id", interceptorModel.logId);
        return jSONObject;
    }

    public void post(Runnable runnable) {
        this.mExecutor.execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}

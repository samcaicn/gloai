package com.bytedance.android.dy.sdk;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.dy.sdk.api.InitializeListener;
import com.bytedance.android.dy.sdk.api.SdkInitConfig;
import com.bytedance.android.dy.sdk.api.base.CommonErrorInfo;
import com.bytedance.android.dy.sdk.api.base.VideoCommonCallback;
import com.bytedance.android.dy.sdk.api.c2card.C2CardActivityConfig;
import com.bytedance.android.dy.sdk.api.c2card.C2CardLayoutConfig;
import com.bytedance.android.dy.sdk.api.c2card.IC2CardLayout;
import com.bytedance.android.dy.sdk.api.card.ICardView;
import com.bytedance.android.dy.sdk.api.card.IVideoHozScrollCard;
import com.bytedance.android.dy.sdk.api.card.IVideoStdCard;
import com.bytedance.android.dy.sdk.api.feed.FeedActivityConfig;
import com.bytedance.android.dy.sdk.api.feed.FeedLayoutConfig;
import com.bytedance.android.dy.sdk.api.feed.IFeedLayout;
import com.bytedance.android.dy.sdk.api.feed.IGetMassTokenCallback;
import com.bytedance.android.dy.sdk.api.log.DYLogger;
import com.bytedance.android.dy.sdk.api.material.IVideoMaterialGet;
import com.bytedance.android.dy.sdk.api.privacy.DYPrivacyConfig;
import com.bytedance.android.dy.sdk.api.series.ISeriesFeedLayout;
import com.bytedance.android.dy.sdk.api.series.ISeriesHomeLayout;
import com.bytedance.android.dy.sdk.api.series.SeriesFeedLayoutConfig;
import com.bytedance.android.dy.sdk.api.series.SeriesHomeActivityConfig;
import com.bytedance.android.dy.sdk.api.series.SeriesHomeLayoutConfig;
import com.bytedance.android.dy.sdk.api.series.SeriesVideoActivityConfig;
import com.bytedance.android.dy.sdk.api.series.light.ISeriesLightLayout;
import com.bytedance.android.dy.sdk.api.series.light.ISeriesLightManager;
import com.bytedance.android.dy.sdk.api.series.model.OpenSeriesDetail;
import com.bytedance.android.dy.sdk.api.series.model.SeriesLightManagerConfig;
import com.bytedance.android.dy.sdk.api.series.model.SeriesLightViewConfig;
import com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper;
import com.bytedance.android.dy.sdk.internal.awemeopen.IMaterialListener;
import com.bytedance.android.dy.sdk.internal.awemeopen.VideoInitConfig;
import com.bytedance.android.dy.sdk.internal.awemeopen.series.SeriesInitConfig;
import com.bytedance.android.dy.sdk.internal.process.DYProcessUtils;
import com.bytedance.android.dy.sdk.internal.zeus.ZeusVideoPluginHelper;
import com.bytedance.android.dy.sdk.platform.PluginInitCallback;
import com.bytedance.android.dy.sdk.platform.PluginStateListener;
import com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils;
import com.bytedance.android.openliveplugin.stub.logger.TTLogger;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class DouYinVideoSDK {
    public InitializeListener initializeListener;
    private final AwemeOpenSdkWrapper mAwemeOpenSdkWrapper;
    private volatile boolean mIsInitialized;
    private Handler mainHandler;
    private SdkInitConfig sdkInitConfig;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class Holder {
        private static final DouYinVideoSDK INSTANCE = new DouYinVideoSDK();

        private Holder() {
        }
    }

    private DouYinVideoSDK() {
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.mIsInitialized = false;
        this.initializeListener = new InitializeListener() { // from class: com.bytedance.android.dy.sdk.DouYinVideoSDK.1
            @Override // com.bytedance.android.dy.sdk.api.InitializeListener
            public void onInitializeFail(int i) {
                DouYinVideoSDK.this.mIsInitialized = false;
            }

            @Override // com.bytedance.android.dy.sdk.api.InitializeListener
            public void onInitializeSuccess() {
                DouYinVideoSDK.this.mIsInitialized = true;
            }
        };
        this.mAwemeOpenSdkWrapper = new AwemeOpenSdkWrapper();
    }

    private void checkAppName(String str) {
        Objects.requireNonNull(str, "appName == null");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("appName is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                throw new IllegalArgumentException("检测到appName包含中文, 由于部分功能使用okhttp实现，请使用全英文AppName");
            }
        }
    }

    private void checkMainThread(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        throw new IllegalStateException("You should call `" + str + "` on the main thread.");
    }

    private void checkParamsNonNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalArgumentException(str + " must not be null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchInitMaterial(SdkInitConfig sdkInitConfig, final IMaterialListener iMaterialListener) {
        this.mAwemeOpenSdkWrapper.getMaterials(sdkInitConfig.application, sdkInitConfig.appId, new IVideoMaterialGet() { // from class: com.bytedance.android.dy.sdk.DouYinVideoSDK.3
            @Override // com.bytedance.android.dy.sdk.api.material.IVideoMaterialGet
            public void getMaterialFailed(String str) {
                DYLogger.d("getMaterialFailed errorMsg :" + str);
                iMaterialListener.onMaterialGetFail(str);
            }

            @Override // com.bytedance.android.dy.sdk.api.material.IVideoMaterialGet
            public void getMaterialSuccess() {
                DYLogger.d("getMaterialSuccess");
                iMaterialListener.onMaterialGetSuccess();
            }
        });
    }

    public static DouYinVideoSDK getInstance() {
        return Holder.INSTANCE;
    }

    public IC2CardLayout createC2CardLayout(Activity activity, C2CardLayoutConfig c2CardLayoutConfig) {
        checkMainThread("DouyinSdk.createC2CardLayout(...)");
        checkParamsNonNull(activity, "Activity");
        if (c2CardLayoutConfig == null) {
            c2CardLayoutConfig = new C2CardLayoutConfig.Builder().build();
        }
        return this.mAwemeOpenSdkWrapper.createC2CardLayout(activity, c2CardLayoutConfig);
    }

    public IFeedLayout createFeedLayout(Activity activity) {
        return createFeedLayout(activity, null);
    }

    public IFeedLayout createFeedLayout(Activity activity, FeedLayoutConfig feedLayoutConfig) {
        checkMainThread("DouyinSdk.createFeedLayout(...)");
        checkParamsNonNull(activity, "Activity");
        if (feedLayoutConfig == null) {
            feedLayoutConfig = new FeedLayoutConfig.Builder().build();
        }
        return this.mAwemeOpenSdkWrapper.createFeedLayout(activity, feedLayoutConfig);
    }

    public ISeriesFeedLayout createSeriesFeedLayout(Activity activity) {
        return createSeriesFeedLayout(activity, null);
    }

    public ISeriesFeedLayout createSeriesFeedLayout(Activity activity, SeriesFeedLayoutConfig seriesFeedLayoutConfig) {
        checkMainThread("DouyinSdk.createSeriesFeedLayout(...)");
        checkParamsNonNull(activity, "Activity");
        if (seriesFeedLayoutConfig == null) {
            seriesFeedLayoutConfig = new SeriesFeedLayoutConfig.Builder().build();
        }
        if (seriesFeedLayoutConfig.seriesId.longValue() != 0) {
            return this.mAwemeOpenSdkWrapper.createSeriesFeedLayout(activity, seriesFeedLayoutConfig);
        }
        DYLogger.d("has not set series id before!");
        return null;
    }

    public ISeriesHomeLayout createSeriesHomeLayout(Activity activity, SeriesHomeLayoutConfig seriesHomeLayoutConfig) {
        checkMainThread("DouyinSdk.createSeriesHomeLayout(...)");
        checkParamsNonNull(activity, "Activity");
        if (seriesHomeLayoutConfig == null) {
            seriesHomeLayoutConfig = new SeriesHomeLayoutConfig.Builder().build();
        }
        return this.mAwemeOpenSdkWrapper.createSeriesHomeLayout(activity, seriesHomeLayoutConfig);
    }

    public ISeriesLightLayout createSeriesLightView(SeriesLightViewConfig seriesLightViewConfig) {
        return this.mAwemeOpenSdkWrapper.createSeriesLightView(seriesLightViewConfig);
    }

    public ICardView createVideoHozScrollCard(IVideoHozScrollCard iVideoHozScrollCard) {
        return this.mAwemeOpenSdkWrapper.createVideoHozScrollCard(iVideoHozScrollCard);
    }

    public ICardView createVideoStdCard(int i, IVideoStdCard iVideoStdCard) {
        return this.mAwemeOpenSdkWrapper.createVideoStdCard(i, iVideoStdCard);
    }

    public String getDeviceId() {
        return this.mAwemeOpenSdkWrapper.getDeviceId();
    }

    public int getLivePluginFlag() {
        return this.mAwemeOpenSdkWrapper.getLivePluginFlag();
    }

    public void getMaaSToken(String str, IGetMassTokenCallback iGetMassTokenCallback) {
        this.mAwemeOpenSdkWrapper.getMaaSToken(str, iGetMassTokenCallback);
    }

    public boolean getNeedPersonalRecommend() {
        return this.mAwemeOpenSdkWrapper.getNeedPersonalRecommend();
    }

    public DYPrivacyConfig getPrivacyConfig() {
        SdkInitConfig sdkInitConfig = this.sdkInitConfig;
        if (sdkInitConfig != null) {
            return sdkInitConfig.privacyConfig;
        }
        return null;
    }

    @Deprecated
    public void getSeriesDetail(Long l, int i, int i2, int i3, String str, VideoCommonCallback<OpenSeriesDetail, String> videoCommonCallback) {
        this.mAwemeOpenSdkWrapper.getSeriesDetail(l, i, i2, i3, str, videoCommonCallback);
    }

    public void getSeriesDetail(Long l, int i, int i2, String str, VideoCommonCallback<OpenSeriesDetail, CommonErrorInfo> videoCommonCallback) {
        this.mAwemeOpenSdkWrapper.getSeriesDetail(l, i, i2, str, videoCommonCallback);
    }

    public ISeriesLightManager initSeriesLight(SeriesLightManagerConfig seriesLightManagerConfig) {
        return this.mAwemeOpenSdkWrapper.initSeriesLight(seriesLightManagerConfig);
    }

    public void initialize(final SdkInitConfig sdkInitConfig, final VideoInitConfig videoInitConfig, final SeriesInitConfig seriesInitConfig, final IMaterialListener iMaterialListener) {
        DYLogger.d("DouyinSdk.initialize(...)");
        checkParamsNonNull(sdkInitConfig, "SdkInitConfig");
        checkParamsNonNull(sdkInitConfig.application, "SdkInitConfig.application");
        checkParamsNonNull(sdkInitConfig.appId, "SdkInitConfig.appId");
        checkAppName(sdkInitConfig.appName);
        checkParamsNonNull(sdkInitConfig.versionName, "SdkInitConfig.versionName");
        checkParamsNonNull(Long.valueOf(sdkInitConfig.versionCode), "SdkInitConfig.versionCode");
        checkParamsNonNull(sdkInitConfig.channel, "SdkInitConfig.channel");
        this.sdkInitConfig = sdkInitConfig;
        if (DYProcessUtils.isMainProcess(sdkInitConfig.application)) {
            registerInitializeListener(this.initializeListener);
            ZeusPlatformUtils.fetchPlugin("com.byted.ttm.player");
            ZeusPlatformUtils.checkPluginState("com.byted.ttm.player");
            DYLogger.d("fetch video plugin");
            ZeusVideoPluginHelper.initZeusVideo(sdkInitConfig.application, true, new PluginInitCallback() { // from class: com.bytedance.android.dy.sdk.DouYinVideoSDK.2
                @Override // com.bytedance.android.dy.sdk.platform.PluginInitCallback
                public void onPluginInitFailed(String str) {
                }

                @Override // com.bytedance.android.dy.sdk.platform.PluginInitCallback
                public void onPluginInitSuccess() {
                    DYLogger.d("video plugin init success");
                    DouYinVideoSDK.this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.dy.sdk.DouYinVideoSDK.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AwemeOpenSdkWrapper awemeOpenSdkWrapper = DouYinVideoSDK.this.mAwemeOpenSdkWrapper;
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            awemeOpenSdkWrapper.init(sdkInitConfig, videoInitConfig, seriesInitConfig);
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            DouYinVideoSDK.this.fetchInitMaterial(sdkInitConfig, iMaterialListener);
                        }
                    });
                }
            });
        }
    }

    public boolean isAwemeInitialized() {
        return this.mAwemeOpenSdkWrapper.awemeInitialize;
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void notifyLiveInitSuccess() {
        this.mAwemeOpenSdkWrapper.onLiveInitSuccess();
    }

    public void notifyTTAdLoadFinished() {
        checkMainThread("DouyinSdk.notifyTTAdLoadFinished(...)");
        this.mAwemeOpenSdkWrapper.onTTAdLoadFinished();
    }

    public void openC2CardActivity(Context context, C2CardActivityConfig c2CardActivityConfig) {
        checkMainThread("DouyinSdk.openC2CardActivity(...)");
        checkParamsNonNull(context, "Context");
        if (c2CardActivityConfig == null) {
            c2CardActivityConfig = new C2CardActivityConfig.Builder().build();
        }
        this.mAwemeOpenSdkWrapper.openC2CardActivity(context, c2CardActivityConfig);
    }

    public void openFeedActivity(Context context) {
        openFeedActivity(context, null);
    }

    public void openFeedActivity(Context context, FeedActivityConfig feedActivityConfig) {
        checkMainThread("DouyinSdk.openFeedActivity(...)");
        checkParamsNonNull(context, "Context");
        if (feedActivityConfig == null) {
            feedActivityConfig = new FeedActivityConfig.Builder().build();
        }
        this.mAwemeOpenSdkWrapper.openFeedActivity(context, feedActivityConfig);
    }

    public void openSeriesHomeActivity(Context context, SeriesHomeActivityConfig seriesHomeActivityConfig) {
        checkMainThread("DouyinSdk.openSeriesHomeActivity(...)");
        checkParamsNonNull(context, "Context");
        if (seriesHomeActivityConfig == null) {
            seriesHomeActivityConfig = new SeriesHomeActivityConfig.Builder().build();
        }
        this.mAwemeOpenSdkWrapper.openSeriesHomeActivity(context, seriesHomeActivityConfig);
    }

    public void openSeriesVideoActivity(Context context, SeriesVideoActivityConfig seriesVideoActivityConfig) {
        checkMainThread("DouyinSdk.openSeriesVideoActivity(...)");
        checkParamsNonNull(context, "Context");
        if (seriesVideoActivityConfig == null || seriesVideoActivityConfig.seriesId == null) {
            TTLogger.d("SeriesVideoActivityConfig or seriesId is null");
        } else {
            this.mAwemeOpenSdkWrapper.openSeriesVideoActivity(context, seriesVideoActivityConfig);
        }
    }

    public void registerInitializeListener(InitializeListener initializeListener) {
        this.mAwemeOpenSdkWrapper.registerInitListener(initializeListener);
    }

    public void registerPlayerPluginLoadListenenr(PluginStateListener pluginStateListener) {
        this.mAwemeOpenSdkWrapper.registerZeusLoadPluginListener("com.byted.ttm.player", pluginStateListener);
    }

    public void registerPluginLoadListener(PluginStateListener pluginStateListener) {
        this.mAwemeOpenSdkWrapper.registerZeusLoadPluginListener(pluginStateListener);
    }

    public void resetAdLoadFinished() {
        this.mAwemeOpenSdkWrapper.resetAdLoadFinished();
    }

    public void setNeedPersonalRecommend(boolean z) {
        this.mAwemeOpenSdkWrapper.setNeedPersonalRecommend(z);
    }

    public void unregisterInitializeListener(InitializeListener initializeListener) {
        this.mAwemeOpenSdkWrapper.unregisterInitListener(initializeListener);
    }
}

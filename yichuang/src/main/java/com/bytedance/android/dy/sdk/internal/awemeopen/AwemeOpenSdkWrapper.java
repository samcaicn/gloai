package com.bytedance.android.dy.sdk.internal.awemeopen;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import com.bytedance.android.dy.sdk.api.IOpenEESdkInitCenter;
import com.bytedance.android.dy.sdk.api.InitializeListener;
import com.bytedance.android.dy.sdk.api.SdkInitConfig;
import com.bytedance.android.dy.sdk.api.ad.AoCsjAdEventListener;
import com.bytedance.android.dy.sdk.api.auth.IAuthInjection;
import com.bytedance.android.dy.sdk.api.base.CommonErrorInfo;
import com.bytedance.android.dy.sdk.api.base.VideoCommonCallback;
import com.bytedance.android.dy.sdk.api.c2card.C2CardActivityConfig;
import com.bytedance.android.dy.sdk.api.c2card.C2CardLayoutConfig;
import com.bytedance.android.dy.sdk.api.c2card.IC2CardLayout;
import com.bytedance.android.dy.sdk.api.c2card.ad.C2CardAdConfig;
import com.bytedance.android.dy.sdk.api.c2card.ad.IHostC2CardInsertAdProvider;
import com.bytedance.android.dy.sdk.api.card.ICardView;
import com.bytedance.android.dy.sdk.api.card.IVideoHozScrollCard;
import com.bytedance.android.dy.sdk.api.card.IVideoStdCard;
import com.bytedance.android.dy.sdk.api.event.PrivacyConfig;
import com.bytedance.android.dy.sdk.api.feed.EEFeedsHomePageConfig;
import com.bytedance.android.dy.sdk.api.feed.FeedActivityConfig;
import com.bytedance.android.dy.sdk.api.feed.FeedLayoutConfig;
import com.bytedance.android.dy.sdk.api.feed.IFeedLayout;
import com.bytedance.android.dy.sdk.api.feed.IGetMassTokenCallback;
import com.bytedance.android.dy.sdk.api.feed.ad.FeedDrawAdConfig;
import com.bytedance.android.dy.sdk.api.feed.ad.IHostFeedInsertAdProvider;
import com.bytedance.android.dy.sdk.api.initialize.InitBaseInfo;
import com.bytedance.android.dy.sdk.api.initialize.InitListener;
import com.bytedance.android.dy.sdk.api.live.AoLiveInjection;
import com.bytedance.android.dy.sdk.api.live.Callback;
import com.bytedance.android.dy.sdk.api.live.EEDetectLiveStatusCallback;
import com.bytedance.android.dy.sdk.api.live.EEDetectLiveStatusRequestItem;
import com.bytedance.android.dy.sdk.api.live.EELiveFollowListView;
import com.bytedance.android.dy.sdk.api.live.EELivePreviewCoverView;
import com.bytedance.android.dy.sdk.api.live.EELiveStatus;
import com.bytedance.android.dy.sdk.api.log.DYLogger;
import com.bytedance.android.dy.sdk.api.material.IVideoMaterialGet;
import com.bytedance.android.dy.sdk.api.privacy.DYPrivacyConfig;
import com.bytedance.android.dy.sdk.api.series.AoSeriesAdListener;
import com.bytedance.android.dy.sdk.api.series.AoSeriesPayResultCallback;
import com.bytedance.android.dy.sdk.api.series.AoSeriesPlayConfig;
import com.bytedance.android.dy.sdk.api.series.ISeriesFeedLayout;
import com.bytedance.android.dy.sdk.api.series.ISeriesHomeLayout;
import com.bytedance.android.dy.sdk.api.series.SeriesFeedLayoutConfig;
import com.bytedance.android.dy.sdk.api.series.SeriesHomeActivityConfig;
import com.bytedance.android.dy.sdk.api.series.SeriesHomeLayoutConfig;
import com.bytedance.android.dy.sdk.api.series.SeriesVideoActivityConfig;
import com.bytedance.android.dy.sdk.api.series.ad.IHostSeriesInsertAdProvider;
import com.bytedance.android.dy.sdk.api.series.ad.SeriesDrawAdConfig;
import com.bytedance.android.dy.sdk.api.series.light.ISeriesLight;
import com.bytedance.android.dy.sdk.api.series.light.ISeriesLightLayout;
import com.bytedance.android.dy.sdk.api.series.light.ISeriesLightManager;
import com.bytedance.android.dy.sdk.api.series.model.OpenSeriesDetail;
import com.bytedance.android.dy.sdk.api.series.model.SeriesLightManagerConfig;
import com.bytedance.android.dy.sdk.api.series.model.SeriesLightViewConfig;
import com.bytedance.android.dy.sdk.internal.awemeopen.series.SeriesInitConfig;
import com.bytedance.android.dy.sdk.internal.live.AwemeLiveEntrance;
import com.bytedance.android.dy.sdk.internal.live.ISmallVideoMethodInvoker;
import com.bytedance.android.dy.sdk.internal.zeus.ZeusVideoPluginHelper;
import com.bytedance.android.dy.sdk.platform.PluginStateListener;
import com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils;
import com.bytedance.android.live.base.api.IBaseHorizontalLiveListView;
import com.bytedance.android.live.base.api.ILiveOuterPreviewCoverView;
import com.bytedance.android.live.base.api.IOuterLiveService;
import com.bytedance.android.live.base.api.callback_.CommonCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class AwemeOpenSdkWrapper {
    private IOuterLiveService liveService = null;
    private final long distributionScene = 3;
    public IOpenEESdkInitCenter openEESdkInitCenter = null;
    public ArrayList<InitializeListener> initializeListenersList = new ArrayList<>();
    public boolean awemeInitialize = false;
    public boolean adLoadFinished = false;
    public ISeriesLight seriesLight = null;

    /* JADX INFO: Access modifiers changed from: private */
    public EELiveStatus toLiveStatus(JSONObject jSONObject) {
        String string = jSONObject.getString("open_user_id");
        return jSONObject.getInt("open_live_status") == 1 ? new EELiveStatus(string, Long.valueOf(jSONObject.getLong("room_id"))) : new EELiveStatus(string, 0L);
    }

    public IC2CardLayout createC2CardLayout(Activity activity, C2CardLayoutConfig c2CardLayoutConfig) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return null;
        }
        return iOpenEESdkInitCenter.createC2CardLayout(activity, c2CardLayoutConfig);
    }

    public IFeedLayout createFeedLayout(Activity activity, FeedLayoutConfig feedLayoutConfig) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return null;
        }
        return iOpenEESdkInitCenter.createFeedLayout(activity, feedLayoutConfig);
    }

    public ISeriesFeedLayout createSeriesFeedLayout(Activity activity, SeriesFeedLayoutConfig seriesFeedLayoutConfig) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return null;
        }
        return iOpenEESdkInitCenter.createSeriesFeedLayout(activity, seriesFeedLayoutConfig);
    }

    public ISeriesHomeLayout createSeriesHomeLayout(Activity activity, SeriesHomeLayoutConfig seriesHomeLayoutConfig) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return null;
        }
        return iOpenEESdkInitCenter.createSeriesHomeLayout(activity, seriesHomeLayoutConfig);
    }

    public ISeriesLightLayout createSeriesLightView(SeriesLightViewConfig seriesLightViewConfig) {
        if (!this.awemeInitialize || this.openEESdkInitCenter == null) {
            return null;
        }
        return getSeriesLightReuse().createSeriesLightView(seriesLightViewConfig);
    }

    public ICardView createVideoHozScrollCard(IVideoHozScrollCard iVideoHozScrollCard) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter;
        if (!this.awemeInitialize || (iOpenEESdkInitCenter = this.openEESdkInitCenter) == null) {
            return null;
        }
        return iOpenEESdkInitCenter.createVideoHozScrollCard(iVideoHozScrollCard);
    }

    public ICardView createVideoStdCard(int i, IVideoStdCard iVideoStdCard) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter;
        if (!this.awemeInitialize || (iOpenEESdkInitCenter = this.openEESdkInitCenter) == null) {
            return null;
        }
        return iOpenEESdkInitCenter.createVideoStdCard(i, iVideoStdCard);
    }

    public String getDeviceId() {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        return (iOpenEESdkInitCenter == null || iOpenEESdkInitCenter.getDidInDebug() == null) ? "" : this.openEESdkInitCenter.getDidInDebug();
    }

    public void getInitCenter() {
        this.openEESdkInitCenter = AwemeReflectFacade.getOpenEESdkClass();
    }

    public int getLivePluginFlag() {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter != null) {
            return iOpenEESdkInitCenter.getLivePluginFlag();
        }
        return 1;
    }

    public void getMaaSToken(String str, IGetMassTokenCallback iGetMassTokenCallback) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter != null) {
            iOpenEESdkInitCenter.getMaaSToken(str, iGetMassTokenCallback);
        }
    }

    public void getMaterials(Application application, String str, IVideoMaterialGet iVideoMaterialGet) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return;
        }
        iOpenEESdkInitCenter.getMaterials(application, str, iVideoMaterialGet);
    }

    public boolean getNeedPersonalRecommend() {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return false;
        }
        return iOpenEESdkInitCenter.getNeedPersonalRecommend();
    }

    @Deprecated
    public void getSeriesDetail(Long l, int i, int i2, int i3, String str, VideoCommonCallback<OpenSeriesDetail, String> videoCommonCallback) {
        if (!this.awemeInitialize || this.openEESdkInitCenter == null) {
            return;
        }
        getSeriesLightReuse().getSeriesDetail(l, i, i2, i3, str, videoCommonCallback);
    }

    public void getSeriesDetail(Long l, int i, int i2, String str, VideoCommonCallback<OpenSeriesDetail, CommonErrorInfo> videoCommonCallback) {
        if (!this.awemeInitialize || this.openEESdkInitCenter == null) {
            return;
        }
        getSeriesLightReuse().getSeriesDetail(l, i, i2, str, videoCommonCallback);
    }

    public ISeriesLight getSeriesLightReuse() {
        if (this.seriesLight == null) {
            this.seriesLight = this.openEESdkInitCenter.getSeriesLight();
        }
        return this.seriesLight;
    }

    public void init(final SdkInitConfig sdkInitConfig, VideoInitConfig videoInitConfig, final SeriesInitConfig seriesInitConfig) {
        IHostSeriesInsertAdProvider iHostSeriesInsertAdProvider;
        SeriesDrawAdConfig seriesDrawAdConfig;
        IHostC2CardInsertAdProvider iHostC2CardInsertAdProvider;
        C2CardAdConfig c2CardAdConfig;
        IHostFeedInsertAdProvider iHostFeedInsertAdProvider;
        FeedDrawAdConfig feedDrawAdConfig;
        DYLogger.d("AwemeOpenSdkWrapper.init(...)");
        getInitCenter();
        if (this.openEESdkInitCenter == null) {
            DYLogger.d("openEESdkInitCenter = null, errorCode = -1");
            sdkInitConfig.initializeListener.onInitializeFail(-1);
            Iterator<InitializeListener> it = this.initializeListenersList.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onInitializeFail(-1);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            return;
        }
        InitListener initListener = new InitListener() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.1
            @Override // com.bytedance.android.dy.sdk.api.initialize.InitListener
            public void onInitFail(int i) {
                DYLogger.d("Video onInitFail, code = " + i);
                sdkInitConfig.initializeListener.onInitializeFail(i);
                Iterator<InitializeListener> it2 = AwemeOpenSdkWrapper.this.initializeListenersList.iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().onInitializeFail(i);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }

            @Override // com.bytedance.android.dy.sdk.api.initialize.InitListener
            public void onInitSuccess() {
                DYLogger.d("Video onInitSuccess");
                AwemeOpenSdkWrapper.this.awemeInitialize = true;
                sdkInitConfig.initializeListener.onInitializeSuccess();
                Iterator<InitializeListener> it2 = AwemeOpenSdkWrapper.this.initializeListenersList.iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().onInitializeSuccess();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }
        };
        AoCsjAdEventListener aoCsjAdEventListener = sdkInitConfig.adEventListener != null ? new AoCsjAdEventListener() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.2
            @Override // com.bytedance.android.dy.sdk.api.ad.AoCsjAdEventListener
            public void onAdEvent(String str, Map<String, Object> map) {
                sdkInitConfig.adEventListener.onAdEvent(str, map);
            }
        } : null;
        IAuthInjection iAuthInjection = sdkInitConfig.authInjection;
        if (iAuthInjection != null) {
            this.openEESdkInitCenter.setAoAuthInjection(new HostAuthInjection(iAuthInjection));
        }
        this.openEESdkInitCenter.setSeriesPlayInjection(new AoSeriesPlayConfig() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.3
            @Override // com.bytedance.android.dy.sdk.api.series.AoSeriesPlayConfig
            public int getAdUnLockNum(Long l, int i, int i2, int i3, int i4) {
                AoSeriesPlayConfig aoSeriesPlayConfig;
                SeriesInitConfig seriesInitConfig2 = seriesInitConfig;
                if (seriesInitConfig2 == null || (aoSeriesPlayConfig = seriesInitConfig2.seriesPlayConfig) == null) {
                    return 0;
                }
                return aoSeriesPlayConfig.getAdUnLockNum(l, i, i2, i3, i4);
            }

            @Override // com.bytedance.android.dy.sdk.api.series.AoSeriesPlayConfig
            public int getDefaultLockIndex(Long l, int i) {
                AoSeriesPlayConfig aoSeriesPlayConfig;
                SeriesInitConfig seriesInitConfig2 = seriesInitConfig;
                if (seriesInitConfig2 == null || (aoSeriesPlayConfig = seriesInitConfig2.seriesPlayConfig) == null) {
                    return 0;
                }
                return aoSeriesPlayConfig.getDefaultLockIndex(l, i);
            }

            @Override // com.bytedance.android.dy.sdk.api.series.AoSeriesPlayConfig
            public String getHostUid() {
                AoSeriesPlayConfig aoSeriesPlayConfig;
                SeriesInitConfig seriesInitConfig2 = seriesInitConfig;
                return (seriesInitConfig2 == null || (aoSeriesPlayConfig = seriesInitConfig2.seriesPlayConfig) == null) ? "" : aoSeriesPlayConfig.getHostUid();
            }

            @Override // com.bytedance.android.dy.sdk.api.series.AoSeriesPlayConfig
            public Pair<Integer, Integer> getLockIndexAndUnLockNum(Long l) {
                AoSeriesPlayConfig aoSeriesPlayConfig;
                SeriesInitConfig seriesInitConfig2 = seriesInitConfig;
                return (seriesInitConfig2 == null || (aoSeriesPlayConfig = seriesInitConfig2.seriesPlayConfig) == null) ? new Pair<>(-1, -1) : aoSeriesPlayConfig.getLockIndexAndUnLockNum(l);
            }

            @Override // com.bytedance.android.dy.sdk.api.series.AoSeriesPlayConfig
            public View getPayDialogView(JSONObject jSONObject, AoSeriesPayResultCallback aoSeriesPayResultCallback) {
                AoSeriesPlayConfig aoSeriesPlayConfig;
                SeriesInitConfig seriesInitConfig2 = seriesInitConfig;
                if (seriesInitConfig2 == null || (aoSeriesPlayConfig = seriesInitConfig2.seriesPlayConfig) == null) {
                    return null;
                }
                return aoSeriesPlayConfig.getPayDialogView(jSONObject, aoSeriesPayResultCallback);
            }

            @Override // com.bytedance.android.dy.sdk.api.series.AoSeriesPlayConfig
            public boolean isAutoShowSeriesPayDialog() {
                AoSeriesPlayConfig aoSeriesPlayConfig;
                SeriesInitConfig seriesInitConfig2 = seriesInitConfig;
                if (seriesInitConfig2 == null || (aoSeriesPlayConfig = seriesInitConfig2.seriesPlayConfig) == null) {
                    return true;
                }
                return aoSeriesPlayConfig.isAutoShowSeriesPayDialog();
            }

            @Override // com.bytedance.android.dy.sdk.api.series.AoSeriesPlayConfig
            public void showAd(Activity activity, AoSeriesAdListener aoSeriesAdListener) {
                AoSeriesPlayConfig aoSeriesPlayConfig;
                SeriesInitConfig seriesInitConfig2 = seriesInitConfig;
                if (seriesInitConfig2 == null || (aoSeriesPlayConfig = seriesInitConfig2.seriesPlayConfig) == null) {
                    return;
                }
                aoSeriesPlayConfig.showAd(activity, aoSeriesAdListener);
            }
        });
        if (videoInitConfig != null && (feedDrawAdConfig = videoInitConfig.feedDrawAdConfig) != null) {
            this.openEESdkInitCenter.setFeedDrawAdConfigInjection(feedDrawAdConfig);
        }
        if (videoInitConfig != null && (iHostFeedInsertAdProvider = videoInitConfig.hostFeedInsertAdProvider) != null) {
            this.openEESdkInitCenter.setHostFeedInsertAdProviderInjection(iHostFeedInsertAdProvider);
        }
        if (videoInitConfig != null && (c2CardAdConfig = videoInitConfig.c2CardAdConfig) != null) {
            this.openEESdkInitCenter.setC2CardAdConfigInjection(c2CardAdConfig);
        }
        if (videoInitConfig != null && (iHostC2CardInsertAdProvider = videoInitConfig.hostC2CardInsertAdProvider) != null) {
            this.openEESdkInitCenter.setHostC2CardInsertAdProviderInjection(iHostC2CardInsertAdProvider);
        }
        PrivacyConfig privacyConfig = new PrivacyConfig();
        DYPrivacyConfig dYPrivacyConfig = sdkInitConfig.privacyConfig;
        privacyConfig.isCanUseMac = dYPrivacyConfig.isCanUseMac;
        privacyConfig.isCanUseImei = dYPrivacyConfig.isCanUseImei;
        privacyConfig.isCanUseOaId = dYPrivacyConfig.isCanUseOaId;
        privacyConfig.isCanUseIccId = dYPrivacyConfig.isCanUseIccId;
        privacyConfig.isCanUseAndroidId = dYPrivacyConfig.isCanUseAndroidId;
        privacyConfig.isCanUseOperatorInfo = dYPrivacyConfig.isCanUseOperatorInfo;
        DYLogger.d("call video init(...)");
        this.openEESdkInitCenter.init(new InitBaseInfo(sdkInitConfig.application, sdkInitConfig.appId, sdkInitConfig.appName, sdkInitConfig.versionName, Long.valueOf(sdkInitConfig.versionCode), sdkInitConfig.channel, seriesInitConfig != null && seriesInitConfig.onlySeries, videoInitConfig != null && videoInitConfig.collectJumpDY, sdkInitConfig.isNightMode, sdkInitConfig.initExtra), privacyConfig, Boolean.valueOf(sdkInitConfig.isDebug), initListener, aoCsjAdEventListener);
        if (this.adLoadFinished) {
            this.openEESdkInitCenter.notifyTTAdLoadFinished();
        }
        this.openEESdkInitCenter.setAoLiveInjection(new AoLiveInjection() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.4
            @Override // com.bytedance.android.dy.sdk.api.live.AoLiveInjection
            public void detectLiveStatusAsync(List<EEDetectLiveStatusRequestItem> list, final EEDetectLiveStatusCallback eEDetectLiveStatusCallback) {
                JSONArray jSONArray = new JSONArray();
                Iterator<EEDetectLiveStatusRequestItem> it2 = list.iterator();
                while (true) {
                    int i = 1;
                    if (!it2.hasNext()) {
                        try {
                            AwemeOpenSdkWrapper.this.liveService.callExpandMethod("asyncCheckRoomAlive", jSONArray, new CommonCallback<JSONArray, String>() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.4.3
                                @Override // com.bytedance.android.live.base.api.callback_.CommonCallback
                                public void onFail(String str) {
                                    if (str == null) {
                                        str = "回调失败但是msg为null";
                                    }
                                    eEDetectLiveStatusCallback.onFail(str);
                                }

                                @Override // com.bytedance.android.live.base.api.callback_.CommonCallback
                                public void onSuccess(JSONArray jSONArray2) {
                                    if (jSONArray2 == null) {
                                        eEDetectLiveStatusCallback.onFail("回调结果为null");
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                                        try {
                                            arrayList.add(AwemeOpenSdkWrapper.this.toLiveStatus(jSONArray2.getJSONObject(i2)));
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            eEDetectLiveStatusCallback.onFail(e.toString());
                                            return;
                                        }
                                    }
                                    eEDetectLiveStatusCallback.onSuccess(arrayList);
                                }
                            });
                            return;
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            return;
                        }
                    }
                    EEDetectLiveStatusRequestItem next = it2.next();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("open_user_id", next.openId);
                        jSONObject.put("distribution_scene", 3L);
                        jSONObject.put("relative_log_id", next.imprId);
                        if (!next.isLiving) {
                            i = 0;
                        }
                        jSONObject.put("is_living", i);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jSONArray.put(jSONObject);
                }
            }

            @Override // com.bytedance.android.dy.sdk.api.live.AoLiveInjection
            public void enterLiveRoom(Context context, Long l, Bundle bundle) {
                AwemeOpenSdkWrapper.this.liveService.enterLiveRoom(context, l.longValue(), bundle);
            }

            @Override // com.bytedance.android.dy.sdk.api.live.AoLiveInjection
            public EELiveStatus getLiveStatusCache(String str) {
                Object obj;
                try {
                    obj = AwemeOpenSdkWrapper.this.liveService.callExpandMethod("getRoomStatusFromCache", 3L, str);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    obj = null;
                }
                if (obj != null && (obj instanceof JSONObject)) {
                    try {
                        return AwemeOpenSdkWrapper.this.toLiveStatus((JSONObject) obj);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return null;
            }

            @Override // com.bytedance.android.dy.sdk.api.live.AoLiveInjection
            public boolean isLiveSupport() {
                return AwemeOpenSdkWrapper.this.liveService != null;
            }

            @Override // com.bytedance.android.dy.sdk.api.live.AoLiveInjection
            public EELiveFollowListView makeFollowListView(Context context, Bundle bundle) {
                final IBaseHorizontalLiveListView makeFollowListView = AwemeOpenSdkWrapper.this.liveService.makeFollowListView(context, bundle, null);
                return new EELiveFollowListView() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.4.2
                    @Override // com.bytedance.android.dy.sdk.api.live.EELiveFollowListView
                    public View getView() {
                        IBaseHorizontalLiveListView iBaseHorizontalLiveListView = makeFollowListView;
                        if (iBaseHorizontalLiveListView != null) {
                            return iBaseHorizontalLiveListView.self();
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.dy.sdk.api.live.EELiveFollowListView
                    public void refresh() {
                        IBaseHorizontalLiveListView iBaseHorizontalLiveListView = makeFollowListView;
                        if (iBaseHorizontalLiveListView != null) {
                            iBaseHorizontalLiveListView.refresh();
                        }
                    }

                    @Override // com.bytedance.android.dy.sdk.api.live.EELiveFollowListView
                    public void setRoomCountListener(final Callback<Integer> callback) {
                        if (callback != null) {
                            makeFollowListView.setRoomCountListener(new com.bytedance.android.live.base.api.callback_.Callback<Integer>() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.4.2.1
                                @Override // com.bytedance.android.live.base.api.callback_.Callback
                                public void invoke(Integer num) {
                                    callback.invoke(num);
                                }
                            });
                        }
                    }
                };
            }

            @Override // com.bytedance.android.dy.sdk.api.live.AoLiveInjection
            public EELivePreviewCoverView makePreviewCoverView(Context context, Bundle bundle) {
                final ILiveOuterPreviewCoverView makePreviewCoverView = AwemeOpenSdkWrapper.this.liveService.makePreviewCoverView(context, bundle);
                return new EELivePreviewCoverView() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.4.1
                    @Override // com.bytedance.android.dy.sdk.api.live.EELivePreviewCoverView
                    public View getView() {
                        try {
                            return makePreviewCoverView.getView();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            return (View) makePreviewCoverView;
                        }
                    }

                    @Override // com.bytedance.android.dy.sdk.api.live.EELivePreviewCoverView
                    public void play(String str) {
                        makePreviewCoverView.stream(str);
                        makePreviewCoverView.onShow();
                    }

                    @Override // com.bytedance.android.dy.sdk.api.live.EELivePreviewCoverView
                    public void release() {
                        makePreviewCoverView.release();
                    }
                };
            }

            @Override // com.bytedance.android.dy.sdk.api.live.AoLiveInjection
            public void sendLiveEvent(String str, Map<String, String> map) {
                try {
                    AwemeOpenSdkWrapper.this.liveService.callExpandMethod("sendLiveAppLog", str, map);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }

            @Override // com.bytedance.android.dy.sdk.api.live.AoLiveInjection
            public void setLiveStatusCachePeriod(Long l) {
                try {
                    AwemeOpenSdkWrapper.this.liveService.callExpandMethod("setRoomStatusCachePeriod", 3L, l);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        if (seriesInitConfig != null && (seriesDrawAdConfig = seriesInitConfig.seriesDrawAdConfig) != null) {
            this.openEESdkInitCenter.setSeriesDrawAdConfigInjection(seriesDrawAdConfig);
        }
        if (seriesInitConfig == null || (iHostSeriesInsertAdProvider = seriesInitConfig.hostSeriesInsertAdProvider) == null) {
            return;
        }
        this.openEESdkInitCenter.setHostSeriesInsertAdProviderInjection(iHostSeriesInsertAdProvider);
    }

    public ISeriesLightManager initSeriesLight(SeriesLightManagerConfig seriesLightManagerConfig) {
        if (!this.awemeInitialize || this.openEESdkInitCenter == null) {
            return null;
        }
        return getSeriesLightReuse().initSeriesLight(seriesLightManagerConfig);
    }

    public void onLiveInitSuccess() {
        try {
            IOuterLiveService iOuterLiveService = (IOuterLiveService) new AwemeLiveEntrance().getLiveOuterRoomService();
            this.liveService = iOuterLiveService;
            iOuterLiveService.callExpandMethod("add_small_video_method_obj", new ISmallVideoMethodInvoker() { // from class: com.bytedance.android.dy.sdk.internal.awemeopen.AwemeOpenSdkWrapper.5
                @Override // com.bytedance.android.dy.sdk.internal.live.ISmallVideoMethodInvoker
                public boolean isCanOpenHostProfilePage() {
                    return true;
                }

                @Override // com.bytedance.android.dy.sdk.internal.live.ISmallVideoMethodInvoker
                public void openUserProfilePage(String str, Map<String, String> map) {
                    IOpenEESdkInitCenter iOpenEESdkInitCenter = AwemeOpenSdkWrapper.this.openEESdkInitCenter;
                    if (iOpenEESdkInitCenter != null) {
                        iOpenEESdkInitCenter.openUserProfilePage(str, map);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onTTAdLoadFinished() {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            this.adLoadFinished = true;
        } else {
            iOpenEESdkInitCenter.notifyTTAdLoadFinished();
        }
    }

    public void openC2CardActivity(Context context, C2CardActivityConfig c2CardActivityConfig) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return;
        }
        iOpenEESdkInitCenter.openC2CardActivity(context, c2CardActivityConfig);
    }

    public void openFeedActivity(Context context, FeedActivityConfig feedActivityConfig) {
        if (this.openEESdkInitCenter == null) {
            return;
        }
        EEFeedsHomePageConfig eEFeedsHomePageConfig = new EEFeedsHomePageConfig();
        eEFeedsHomePageConfig.showBackButton = feedActivityConfig.showBackButton;
        eEFeedsHomePageConfig.isTeenagerModel = feedActivityConfig.isTeenagerModel;
        eEFeedsHomePageConfig.uselessFollowChannel = feedActivityConfig.uselessFollowChannel;
        eEFeedsHomePageConfig.showSeriesChannel = feedActivityConfig.showSeriesChannel;
        eEFeedsHomePageConfig.series = feedActivityConfig.series;
        eEFeedsHomePageConfig.enterAid = feedActivityConfig.enterAid;
        eEFeedsHomePageConfig.enterOpenAid = feedActivityConfig.enterOpenAid;
        eEFeedsHomePageConfig.enterOpenAids = feedActivityConfig.enterOpenAids;
        eEFeedsHomePageConfig.enterFrom = feedActivityConfig.enterFrom;
        eEFeedsHomePageConfig.liveRoomId = feedActivityConfig.liveRoomId;
        eEFeedsHomePageConfig.contentScene = feedActivityConfig.contentScene;
        eEFeedsHomePageConfig.showComment = feedActivityConfig.showComment;
        eEFeedsHomePageConfig.showCollect = feedActivityConfig.showCollect;
        eEFeedsHomePageConfig.needRefresh = feedActivityConfig.needRefresh;
        eEFeedsHomePageConfig.needLoadMore = feedActivityConfig.needLoadMore;
        eEFeedsHomePageConfig.needCustomLoadMore = feedActivityConfig.needCustomLoadMore;
        this.openEESdkInitCenter.openFeedActivity(context, eEFeedsHomePageConfig);
    }

    public void openSeriesHomeActivity(Context context, SeriesHomeActivityConfig seriesHomeActivityConfig) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return;
        }
        iOpenEESdkInitCenter.openSeriesHomeActivity(context, seriesHomeActivityConfig);
    }

    public void openSeriesVideoActivity(Context context, SeriesVideoActivityConfig seriesVideoActivityConfig) {
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter == null) {
            return;
        }
        iOpenEESdkInitCenter.openSeriesVideoActivity(context, seriesVideoActivityConfig);
    }

    public void registerInitListener(InitializeListener initializeListener) {
        if (this.initializeListenersList.contains(initializeListener)) {
            return;
        }
        this.initializeListenersList.add(initializeListener);
    }

    public void registerZeusLoadPluginListener(PluginStateListener pluginStateListener) {
        ZeusPlatformUtils.registerZeusPluginLoadStateListener(ZeusVideoPluginHelper.VIDEO_PLUGIN_PACKAGE_NAME, pluginStateListener);
    }

    public void registerZeusLoadPluginListener(String str, PluginStateListener pluginStateListener) {
        ZeusPlatformUtils.registerZeusPluginLoadStateListener(str, pluginStateListener);
    }

    public void resetAdLoadFinished() {
        this.adLoadFinished = false;
    }

    public void setNeedPersonalRecommend(boolean z) {
        IOuterLiveService iOuterLiveService = this.liveService;
        if (iOuterLiveService != null) {
            iOuterLiveService.setNeedPersonalRecommend(z);
        }
        IOpenEESdkInitCenter iOpenEESdkInitCenter = this.openEESdkInitCenter;
        if (iOpenEESdkInitCenter != null) {
            iOpenEESdkInitCenter.setNeedPersonalRecommend(z);
        }
    }

    public void unregisterInitListener(InitializeListener initializeListener) {
        this.initializeListenersList.remove(initializeListener);
    }
}

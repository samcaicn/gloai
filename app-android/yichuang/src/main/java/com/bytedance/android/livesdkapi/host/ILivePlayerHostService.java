package com.bytedance.android.livesdkapi.host;

import android.content.Context;
import com.bytedance.android.livesdk.effect.model.LiveEffectInfo;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerBusiness;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.applog.server.Api;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ILivePlayerHostService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0007H&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000e\u001a\u00020\u0007H&J\b\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0015H&J:\u0010\u0016\u001a*\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190\u0018\u0012\u0004\u0012\u0002H\u00190\u0017j\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190\u0018\u0012\u0004\u0012\u0002H\u0019`\u001a\"\b\b\u0000\u0010\u0019*\u00020\u001bH&J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH&J#\u0010\u001e\u001a\u0004\u0018\u0001H\u0019\"\u0004\b\u0000\u0010\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0018H&¢\u0006\u0002\u0010 J(\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u0015H&J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020)H&J(\u0010*\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\"2\u0006\u0010+\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015H&J)\u0010,\u001a\u0004\u0018\u0001H\u0019\"\b\b\u0000\u0010\u0019*\u00020\u00012\u0006\u0010(\u001a\u00020\u00072\u0006\u0010-\u001a\u0002H\u0019H&¢\u0006\u0002\u0010.J\b\u0010/\u001a\u000200H&J\b\u00101\u001a\u00020\u0015H&J\b\u00102\u001a\u00020\u0015H&J\b\u00103\u001a\u00020\u0015H&J\b\u00104\u001a\u00020\u0015H&J\n\u00105\u001a\u0004\u0018\u000106H&J\u0010\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0007H&J\u0014\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\"H&J\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0001H&J\u0010\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020?H&J\u0018\u0010@\u001a\u00020;2\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020?H&J$\u0010C\u001a\u00020;2\u0006\u0010D\u001a\u00020\u00072\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\"H&J\b\u0010F\u001a\u00020\u0007H&J\b\u0010G\u001a\u00020;H&J\b\u0010H\u001a\u00020\u0005H&¨\u0006I"}, d2 = {"Lcom/bytedance/android/livesdkapi/host/ILivePlayerHostService;", "", "alog", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerALogger;", "appId", "", "appLogServerDeviceID", "", "appName", "appRegion", "audienceCount", Api.KEY_CHANNEL, "context", "Landroid/content/Context;", "currentUserId", "deviceScore", "", "dnsDelayLoadTime", "", "apiName", "enableLiveIO", "", "getBusiness", "Ljava/util/HashMap;", "Ljava/lang/Class;", "T", "Lkotlin/collections/HashMap;", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;", "getColorWeakModelEffectInfo", "Lcom/bytedance/android/livesdk/effect/model/LiveEffectInfo;", "getConfig", "type", "(Ljava/lang/Class;)Ljava/lang/Object;", "getCpuRateAndSpeed", "", "", "appContext", "isImmediately", "getDalvikPss", "getHostData", Api.KEY_ENCRYPT_RESP_KEY, "Lcom/bytedance/android/livesdkapi/host/HostDataKey;", "getPssInfo", "isFirst", "getSettingsValueForKey", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "hostFlavor", "Lcom/bytedance/android/livesdkapi/model/LivePlayerHostFlavor;", "isFoldScreen", "isFreeFlow", "isLocalTest", "isPad", "livePlayerNetwork", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerNetwork;", "loadLibrary", "shortName", "nqeParams", "postRxBusEvent", "", "any", "reportDataToDiagnoseDataManager", "data", "Lorg/json/JSONObject;", "slardarLog", "tag", PlayerMonitorEvent.LEVEL_INFO, "teaLog", "eventName", Api.COL_PARAM, "tobLicenseDir", "updateSetting", "updateVersionCode", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerHostService {
    ILivePlayerALogger alog();

    int appId();

    String appLogServerDeviceID();

    String appName();

    String appRegion();

    int audienceCount();

    String channel();

    Context context();

    String currentUserId();

    float deviceScore();

    long dnsDelayLoadTime(String apiName);

    boolean enableLiveIO();

    <T extends IPlayerBusiness> HashMap<Class<T>, T> getBusiness();

    LiveEffectInfo getColorWeakModelEffectInfo();

    <T> T getConfig(Class<T> type);

    Map<String, Double> getCpuRateAndSpeed(Context appContext, boolean isImmediately);

    int getDalvikPss(Context context);

    Object getHostData(HostDataKey key);

    Map<String, Long> getPssInfo(boolean isFirst, boolean isImmediately);

    <T> T getSettingsValueForKey(String key, T defaultValue);

    LivePlayerHostFlavor hostFlavor();

    boolean isFoldScreen();

    boolean isFreeFlow();

    boolean isLocalTest();

    boolean isPad();

    ILivePlayerNetwork livePlayerNetwork();

    int loadLibrary(String shortName);

    Map<String, String> nqeParams();

    void postRxBusEvent(Object any);

    void reportDataToDiagnoseDataManager(JSONObject data);

    void slardarLog(String tag, JSONObject info);

    void teaLog(String eventName, Map<String, String> params);

    String tobLicenseDir();

    void updateSetting();

    int updateVersionCode();
}

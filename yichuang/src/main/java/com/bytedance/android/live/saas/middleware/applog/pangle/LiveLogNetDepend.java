package com.bytedance.android.live.saas.middleware.applog.pangle;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.Display;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.sdk.component.log.impl.c_.a_;
import com.bytedance.sdk.component.log.impl.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: LiveLogNetDepend.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u0004H\u0016J\b\u0010\u001e\u001a\u00020\u0004H\u0016J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0004H\u0002J\u000e\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010&\u001a\u00020\u0004H\u0016J\u0010\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0004H\u0016J\u0010\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0004H\u0016J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0017J\b\u0010+\u001a\u00020\u0004H\u0016J\b\u0010,\u001a\u00020\u0004H\u0016J\b\u0010-\u001a\u00020\u0004H\u0016J\b\u0010.\u001a\u00020\u0004H\u0016J\b\u0010/\u001a\u00020\u0004H\u0016J\u0010\u00100\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u00101\u001a\u00020\u0004H\u0016J\b\u00102\u001a\u00020\u0004H\u0003J\b\u00103\u001a\u00020\u0004H\u0016J\b\u00104\u001a\u00020\u0004H\u0016J\b\u00105\u001a\u00020\u0004H\u0016J\b\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u00109\u001a\u00020!H\u0016J\u0010\u0010:\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J,\u0010;\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010<j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`=2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u0004H\u0016J\u0010\u0010?\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010@\u001a\u00020\u0004H\u0016J\b\u0010A\u001a\u00020\u0004H\u0016J\b\u0010B\u001a\u000207H\u0002J\b\u0010C\u001a\u00020DH\u0016J\b\u0010E\u001a\u00020DH\u0016J\b\u0010F\u001a\u00020DH\u0002J\b\u0010G\u001a\u00020DH\u0016J\u0010\u0010H\u001a\u00020D2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010I\u001a\u00020D2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u001e\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00102\f\u0010L\u001a\b\u0012\u0004\u0012\u00020N0MH\u0016J\b\u0010O\u001a\u00020PH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/applog/pangle/LiveLogNetDepend;", "Lcom/bytedance/sdk/component/log/impl/ILogNetDepend;", "()V", "appChannel", "", "argsCache", "", "", "configuration", "Landroid/content/res/Configuration;", "kotlin.jvm.PlatformType", "openUDID", "encrypt", "", "inputData", "length", "", "encryptBodyWithCBC", "Lorg/json/JSONObject;", "data", "fillArgsFromBody", "", "event", "getAdSDKVersionName", "getAid", "getAndroidId", "context", "Landroid/content/Context;", "getAppChannel", "getAppLogUrl", "getAppVersion", "getBuildSerial", "getCachedLongArg", "", "key", "getCachedStringArg", "getDensityDpi", "getDid", "getETAppLogUrl", "getExtraUserId", "logExtra", "getExtraUt", "getImei", "getInnerAppName", "getLocalLanguage", "getMCC", "getMNC", "getMacAddress", "getNetworkTypeString", "getOAID", "getOpenUdid", "getPackageName", "getPluginVersionName", "getRom", "getScreenBright", "", "getScreenHeight", "getScreenShotTime", "getScreenWidth", "getSignInfo", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "type", "getSimOp", "getStatsLogUrl", "getVersionCode", "getWindowBrightness", "isPlugin", "", "isReportEt", "isScreenDisplayOn", "isScreenOn", "isTablet", "isTv", "processResult", "code", "list", "", "Lcom/bytedance/sdk/component/log/impl/event/AdLogEventFace;", "providerPostExecutor", "Lcom/bytedance/sdk/component/log/impl/net/IPostExecutor;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveLogNetDepend implements h {
    private String appChannel;
    private final Map<String, Object> argsCache;
    private final Configuration configuration;
    private String openUDID;

    public byte[] encrypt(byte[] inputData, int length) {
        l.d(inputData, "inputData");
        return new byte[0];
    }

    public String getAppLogUrl() {
        return "https://log-api.pangolin-sdk-toutiao.com/service/2/app_log/";
    }

    public String getETAppLogUrl() {
        return "https://log.snssdk.com/service/2/app_log_test/";
    }

    public int getExtraUt(String logExtra) {
        l.d(logExtra, "logExtra");
        return 0;
    }

    public String getPluginVersionName() {
        return "0.0.0.0";
    }

    public long getScreenShotTime() {
        return 0L;
    }

    public ArrayList<String> getSignInfo(Context context, String type) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(type, "type");
        return null;
    }

    public String getSimOp(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        return "";
    }

    public String getStatsLogUrl() {
        return "https://api-access.pangolin-sdk-toutiao.com/api/ad/union/sdk/stats/batch/";
    }

    public boolean isPlugin() {
        return false;
    }

    public boolean isTablet(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        return false;
    }

    public boolean isTv(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        return false;
    }

    public void processResult(int code, List<? extends a> list) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), "list");
    }

    public LiveLogNetDepend() {
        Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        l.b(resources, "BDLiveSdk.context.resources");
        this.configuration = resources.getConfiguration();
        this.argsCache = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    }

    public String getNetworkTypeString(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        String networkAccessType = NetworkUtils.getNetworkAccessType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        l.b(networkAccessType, "NetworkUtils.getNetworkA…ssType(BDLiveSdk.context)");
        return networkAccessType;
    }

    public JSONObject encryptBodyWithCBC(JSONObject data) {
        l.d(data, "data");
        JSONObject encryptBodyWithCBC = AESUtils.encryptBodyWithCBC(data);
        l.b(encryptBodyWithCBC, "AESUtils.encryptBodyWithCBC(data)");
        return encryptBodyWithCBC;
    }

    public com.bytedance.sdk.component.log.impl.d_.h providerPostExecutor() {
        return (com.bytedance.sdk.component.log.impl.d_.h) ZeusTransformUtils.preCheckCast(new PostExecutorWrapper(), com.bytedance.sdk.component.log.impl.d_.h.class, "com.byted.broadcast.lite");
    }

    public String getOAID() {
        return getCachedStringArg("oaid");
    }

    public String getDid(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        return getCachedStringArg("device_id");
    }

    public boolean isReportEt() {
        return BDLiveSdk.getAppInfo().isDebug();
    }

    public String getAndroidId(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        return getOpenUdid();
    }

    public String getAdSDKVersionName() {
        return getCachedStringArg("version");
    }

    public int getScreenHeight(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        l.b(resources, "context.resources");
        return resources.getDisplayMetrics().heightPixels;
    }

    public int getScreenWidth(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        l.b(resources, "context.resources");
        return resources.getDisplayMetrics().widthPixels;
    }

    public int getDensityDpi(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        l.b(resources, "context.resources");
        return resources.getDisplayMetrics().densityDpi;
    }

    public String getAid() {
        return String.valueOf(BDLiveSdk.getAppInfo().appId());
    }

    public String getRom() {
        String str = Build.DISPLAY;
        l.b(str, "Build.DISPLAY");
        return str;
    }

    public String getBuildSerial(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
            return "";
        }
        String serial = SystemHookUtils.getSerial("com.byted.broadcast.lite");
        l.b(serial, "Build.getSerial()");
        return serial;
    }

    public String getLocalLanguage() {
        Locale locale;
        if (Build.VERSION.SDK_INT >= 24) {
            Configuration configuration = this.configuration;
            l.b(configuration, "configuration");
            locale = configuration.getLocales().get(0);
        } else {
            locale = this.configuration.locale;
        }
        if (Build.VERSION.SDK_INT < 21) {
            return "zh-Hans-CN";
        }
        String languageTag = locale.toLanguageTag();
        l.b(languageTag, "locale.toLanguageTag()");
        return languageTag;
    }

    public float getScreenBright() {
        return getWindowBrightness();
    }

    public boolean isScreenOn() {
        return isScreenDisplayOn();
    }

    public String getAppChannel(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        if (this.appChannel == null) {
            try {
                ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo(context2.getPackageName(), 128);
                JSONObject jSONObject = new JSONObject();
                Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
                if ((bundle != null ? bundle.keySet() : null) != null) {
                    Iterator<String> it = bundle.keySet().iterator();
                    while (it.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                        if (str != null) {
                            String lowerCase = str.toLowerCase();
                            l.c(lowerCase, "(this as java.lang.String).toLowerCase()");
                            if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(lowerCase, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("channel", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                                jSONObject.putOpt(str, bundle.getString(str));
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                }
                this.appChannel = jSONObject.toString();
            } catch (Throwable th) {
                Logger.i("LiveLogNetDepend", th.getMessage());
            }
        }
        String str2 = this.appChannel;
        return str2 != null ? str2 : "";
    }

    public String getInnerAppName() {
        return BDLiveSdk.getAppInfo().appName();
    }

    public String getAppVersion() {
        return BDLiveSdk.getAppInfo().versionName();
    }

    public String getPackageName() {
        String packageName = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageName();
        l.b(packageName, "BDLiveSdk.context.packageName");
        return packageName;
    }

    public String getVersionCode() {
        return String.valueOf(BDLiveSdk.getAppInfo().versionCode());
    }

    public String getImei(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        try {
            Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("phone");
            if (!ZeusTransformUtils.instanceOf(systemService, TelephonyManager.class)) {
                systemService = null;
            }
            TelephonyManager telephonyManager = (TelephonyManager) ZeusTransformUtils.preCheckCast(systemService, TelephonyManager.class, "com.byted.broadcast.lite");
            if (telephonyManager == null) {
                return "";
            }
            String deviceID = SystemHookUtils.getDeviceID(telephonyManager, "com.byted.broadcast.lite");
            return deviceID != null ? deviceID : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public long getExtraUserId(String logExtra) {
        l.d(logExtra, "logExtra");
        try {
            return new JSONObject(logExtra).optLong("uid", getCachedLongArg("uid"));
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public String getMNC() {
        return String.valueOf(this.configuration.mnc);
    }

    public String getMCC() {
        return String.valueOf(this.configuration.mcc);
    }

    public String getMacAddress() {
        return getCachedStringArg("mac");
    }

    public final void fillArgsFromBody(JSONObject event) {
        Object f;
        if (event != null) {
            try {
                o.a aVar = o.a;
                f = o.f(new JSONObject(event.optString("log_extra")));
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            if (o.b(f)) {
                f = null;
            }
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f, JSONObject.class, "com.byted.broadcast.lite");
            if (jSONObject != null) {
                Map<String, Object> map = this.argsCache;
                String optString = event.optString("ua");
                l.b(optString, "event.optString(\"ua\")");
                map.put("ua", optString);
                Map<String, Object> map2 = this.argsCache;
                String optString2 = jSONObject.optString("oaid");
                l.b(optString2, "logExtra.optString(\"oaid\")");
                map2.put("oaid", optString2);
                this.argsCache.put("uid", Long.valueOf(jSONObject.optLong("uid")));
                this.argsCache.put("device_id", Long.valueOf(jSONObject.optLong("device_id")));
                Map<String, Object> map3 = this.argsCache;
                String optString3 = jSONObject.optString("version_code");
                l.b(optString3, "logExtra.optString(\"version_code\")");
                map3.put("version", optString3);
                Map<String, Object> map4 = this.argsCache;
                String optString4 = jSONObject.optString("mac");
                l.b(optString4, "logExtra.optString(\"mac\")");
                map4.put("mac", optString4);
                JSONObject jSONObject2 = new JSONObject();
                JSONObject put = new JSONObject().put("device", jSONObject2);
                jSONObject2.put("android_id", getOpenUdid()).put("device_model", Build.MODEL).put("device_manufacturer", Build.MANUFACTURER).put("openudid", getOpenUdid()).put("rom_version", Build.DISPLAY).put("device_id", getCachedLongArg("device_id")).put("wifi_mac", getCachedStringArg("mac"));
                if (event.opt("position") != null) {
                    put.put("position", event.opt("position"));
                    event.remove("position");
                }
                event.put("ad_extra_data", put.toString());
                double optDouble = jSONObject.optDouble("pack_time");
                double currentTimeMillis = (System.currentTimeMillis() / 1000.0d) - optDouble;
                double d = 0;
                if (optDouble <= d || currentTimeMillis <= d) {
                    return;
                }
                event.put("show_time", currentTimeMillis);
            }
        }
    }

    public final String getCachedStringArg(String key) {
        l.d(key, "key");
        return String.valueOf(this.argsCache.get(key));
    }

    private final long getCachedLongArg(String key) {
        Object obj = this.argsCache.get(key);
        if (!ZeusTransformUtils.instanceOf(obj, Number.class)) {
            obj = null;
        }
        Number number = (Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite");
        if (number != null) {
            return number.longValue();
        }
        return 0L;
    }

    private final float getWindowBrightness() {
        int i = -1;
        try {
            i = Settings.System.getInt(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getContentResolver(), "screen_brightness", -1);
        } catch (Throwable unused) {
        }
        if (i < 0) {
            return -1.0f;
        }
        return ((float) Math.rint((i / 255.0f) * 10)) / 10.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
    
        if (r1 != null) goto L16;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x003a -> B:12:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getOpenUdid() {
        /*
            r6 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = r6.openUDID
            if (r1 == 0) goto L7
            return r1
        L7:
            android.content.Context r1 = com.bytedance.android.live.saas.middleware.BDLiveSdk.getContext()
            java.lang.String r2 = "com.byted.broadcast.lite"
            android.content.Context r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r1, r2)
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
            android.content.Context r1 = (android.content.Context) r1
            com.bytedance.android.live.base.api.IHostPermissionWrapper r3 = com.bytedance.android.live.saas.middleware.BDLiveSdk.getHostPermission()     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L31
            boolean r4 = r3.isCanGetAndUseAndroidID()     // Catch: java.lang.Throwable -> L3a
            r5 = 1
            if (r4 != r5) goto L31
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r3 = "android_id"
            java.lang.String r1 = com.bytedance.android.openbroadcast.plugin.SystemHookUtils.getSettingsSecureString(r1, r3, r2)     // Catch: java.lang.Throwable -> L3a
            goto L3b
        L31:
            if (r3 == 0) goto L3a
            java.lang.String r1 = r3.getAndroidID()     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L3a
            goto L3b
        L3a:
            r1 = r0
        L3b:
            r6.openUDID = r1
            if (r1 == 0) goto L40
            r0 = r1
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.saas.middleware.applog.pangle.LiveLogNetDepend.getOpenUdid():java.lang.String");
    }

    private final boolean isScreenDisplayOn() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 21) {
            Object systemService = context.getSystemService("display");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.hardware.display.DisplayManager");
            }
            Display[] displays = ((DisplayManager) ZeusTransformUtils.preCheckCast(systemService, DisplayManager.class, "com.byted.broadcast.lite")).getDisplays();
            l.b(displays, "dm.displays");
            for (Display display : displays) {
                l.b(display, "it");
                if (display.getState() == 2) {
                    return true;
                }
            }
            return false;
        }
        Object systemService2 = context.getSystemService("power");
        if (systemService2 == null) {
            throw new u("null cannot be cast to non-null type android.os.PowerManager");
        }
        return ((PowerManager) ZeusTransformUtils.preCheckCast(systemService2, PowerManager.class, "com.byted.broadcast.lite")).isScreenOn();
    }
}

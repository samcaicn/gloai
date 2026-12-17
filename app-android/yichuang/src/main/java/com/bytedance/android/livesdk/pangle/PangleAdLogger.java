package com.bytedance.android.livesdk.pangle;

import android.content.Context;
import android.os.Build;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.base.api.MethodChannelServiceWrapper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.IAppLogExtend;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.BDLiveSdkConfig;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.monitor.MonitorContext2B;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.feed.LiveFeedAdParams;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: PangleAdLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J1\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u0018J1\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\u0004H\u0003J\b\u0010!\u001a\u00020\u0004H\u0003J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000eJ\u0016\u0010%\u001a\u00020&2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u0017J'\u0010(\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010)J'\u0010*\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010)R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/pangle/PangleAdLogger;", "", "()V", "adSecGid", "", "getAdSecGid", "()Ljava/lang/String;", "setAdSecGid", "(Ljava/lang/String;)V", "lastReqToken", "openIMEI", "openUDID", "pangleAdRooms", "Ljava/util/LinkedHashSet;", "", "Lkotlin/collections/LinkedHashSet;", "assembleEventMeta", "Lorg/json/JSONObject;", "eventName", "adParam", "Lcom/bytedance/android/livesdk/config/feed/LiveFeedAdParams;", "adType", "position", "", "(Ljava/lang/String;Lcom/bytedance/android/livesdk/config/feed/LiveFeedAdParams;Ljava/lang/String;Ljava/lang/Integer;)Lorg/json/JSONObject;", "assembleReportObject", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Ljava/lang/String;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;Ljava/lang/Integer;)Lorg/json/JSONObject;", "decorateRequestWithAdArgument", "feedUrl", "generateAdRequestJson", "getImei", "getOpenUdid", "isPangleAdRoom", "", "roomId", "recordFeedRoom", "", "typeInFeed", "reportClick", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;Ljava/lang/Integer;)V", "reportShow", "Companion", "livelogger_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ac.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class PangleAdLogger {
    public static final a a = new a(null);
    private static PangleAdLogger g;
    private String b = "";
    private final LinkedHashSet<Long> c = new LinkedHashSet<>();
    private String d = "";
    private String e;
    private String f;

    /* renamed from: a, reason: from getter */
    public final String getD() {
        return this.d;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.d = str;
    }

    public final void a(long j, int i) {
        if (i == 14) {
            if (this.c.size() > 100) {
                LinkedHashSet<Long> linkedHashSet = this.c;
                linkedHashSet.remove(s.c((Iterable) ZeusTransformUtils.preCheckCast(linkedHashSet, Iterable.class, "com.byted.broadcast.lite")));
            }
            this.c.add(Long.valueOf(j));
            return;
        }
        this.c.remove(Long.valueOf(j));
    }

    public final boolean a(long j) {
        return this.c.contains(Long.valueOf(j));
    }

    public final void a(Room room, String str, Integer num) {
        l.d(room, "room");
        l.d(str, "adType");
        JSONObject a2 = a("show", room, str, num);
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog != null) {
            appLog.onEventV3("pangle:show", a2);
        }
    }

    public final void b(Room room, String str, Integer num) {
        l.d(room, "room");
        l.d(str, "adType");
        JSONObject a2 = a("click", room, str, num);
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog != null) {
            appLog.onEventV3("pangle:click", a2);
        }
    }

    public final String b(String str) {
        Object obj;
        String str2;
        l.d(str, "feedUrl");
        MethodChannelServiceWrapper methodChannelServiceWrapper = (MethodChannelServiceWrapper) ZeusTransformUtils.preCheckCast(e.a(MethodChannelServiceWrapper.class), MethodChannelServiceWrapper.class, "com.byted.broadcast.lite");
        if (methodChannelServiceWrapper != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("adType", "7");
            obj = methodChannelServiceWrapper.invokeMethod("getBiddingToken", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        } else {
            obj = null;
        }
        if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
            obj = null;
        }
        String str3 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            str3 = b();
            str2 = "union_ad_request_json";
        } else {
            str2 = "ad_token";
        }
        this.b = str3;
        StringBuilder sb = new StringBuilder(str);
        sb.append(n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), '?', false, 2, (Object) null) ? '&' : '?');
        sb.append(str2);
        sb.append('=');
        sb.append(URLEncoder.encode(str3, "UTF-8"));
        String sb2 = sb.toString();
        l.b(sb2, "StringBuilder(feedUrl).a…lue, \"UTF-8\")).toString()");
        return sb2;
    }

    public String b() {
        String str;
        JSONObject jSONObject = new JSONObject();
        JSONObject put = new JSONObject().put("adslots", new JSONArray("[{\"adtype\": 7, \"accepted_size\":[{\"width\":640,\"height\":320}]}]"));
        JSONObject jSONObject2 = new JSONObject();
        String generalAppId = BDLiveSdkConfig.INSTANCE.getGeneralAppId();
        if (((CharSequence) ZeusTransformUtils.preCheckCast(generalAppId, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            generalAppId = MonitorContext2B.sdkAppId;
        }
        jSONObject2.put("appid", generalAppId);
        jSONObject2.put("id", generalAppId);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "ResUtil.getContext()");
        jSONObject2.put("package_name", context.getPackageName());
        JSONObject put2 = put.put("app", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        IAppLog appLog = BDLiveSdk.appLog();
        jSONObject3.put("applog_did", appLog != null ? appLog.getDid() : null);
        NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        l.b(networkType, "NetworkUtils.getNetworkType(ResUtil.getContext())");
        jSONObject3.put("conn_type", networkType.getValue());
        jSONObject3.put("os", 1);
        jSONObject3.put("did", d());
        IAppLog appLog2 = BDLiveSdk.appLog();
        IAppLogExtend iAppLogExtend = (IAppLogExtend) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(appLog2, IAppLogExtend.class) ? appLog2 : null, IAppLogExtend.class, "com.byted.broadcast.lite");
        if (iAppLogExtend == null || (str = iAppLogExtend.getOaid((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) == null) {
            str = "";
        }
        jSONObject3.put("oaid", str);
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_OPENUDID_HEADER_ENABLE;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_OPENUDID_HEADER_ENABLE");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…NUDID_HEADER_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            jSONObject3.put("openudid", e());
        }
        jSONObject3.put("os_version", Build.VERSION.RELEASE);
        JSONObject put3 = put2.put("device", jSONObject3);
        j a2 = j.a();
        l.b(a2, "LiveAdLog.inst()");
        String jSONObject4 = jSONObject.put("bid_request", put3.put("ua", a2.d())).toString();
        l.b(jSONObject4, "JSONObject().put(\n      ….ua)\n        ).toString()");
        return jSONObject4;
    }

    private final JSONObject a(String str, Room room, String str2, Integer num) {
        LiveFeedAdParams liveFeedAdParams = (LiveFeedAdParams) ZeusTransformUtils.preCheckCast(new Gson().fromJson(room.adRawString, LiveFeedAdParams.class), LiveFeedAdParams.class, "com.byted.broadcast.lite");
        if (liveFeedAdParams == null) {
            liveFeedAdParams = new LiveFeedAdParams(null, null, null, null, 15, null);
        }
        return a(str, liveFeedAdParams, str2, num);
    }

    private final JSONObject a(String str, LiveFeedAdParams liveFeedAdParams, String str2, Integer num) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tag", str2);
        jSONObject.put("label", str);
        jSONObject.put("category", "app_union");
        jSONObject.put("value", liveFeedAdParams.getCreativeId());
        jSONObject.put("is_ad_event", 1);
        jSONObject.put("event_ts", System.currentTimeMillis());
        jSONObject.put("log_extra", liveFeedAdParams.getLogExtra());
        NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        l.b(networkType, "NetworkUtils.getNetworkType(ResUtil.getContext())");
        jSONObject.put("nt", networkType.getValue());
        IAppLog appLog = BDLiveSdk.appLog();
        jSONObject.put("tob_ab_sdk_version", appLog != null ? appLog.getAbSdkVersion() : null);
        j a2 = j.a();
        l.b(a2, "LiveAdLog.inst()");
        jSONObject.put("ua", a2.d());
        if (num != null && num.intValue() >= 0) {
            jSONObject.put("position", num.intValue());
        }
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r1 != null) goto L21;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0063 -> B:16:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String d() {
        /*
            r4 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.String r2 = r4.e
            if (r2 == 0) goto L9
            return r2
        L9:
            java.lang.Class<com.bytedance.android.live.base.api.IHostPermissionWrapper> r2 = com.bytedance.android.live.base.api.IHostPermissionWrapper.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.m.e.a(r2)     // Catch: java.lang.Throwable -> L59
            java.lang.Class<com.bytedance.android.live.base.api.IHostPermissionWrapper> r3 = com.bytedance.android.live.base.api.IHostPermissionWrapper.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)     // Catch: java.lang.Throwable -> L59
            com.bytedance.android.live.base.api.IHostPermissionWrapper r2 = (com.bytedance.android.live.base.api.IHostPermissionWrapper) r2     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = "hostPermission"
            kotlin.jvm.internal.l.b(r2, r3)     // Catch: java.lang.Throwable -> L59
            boolean r3 = r2.isCanUsePhoneState()     // Catch: java.lang.Throwable -> L59
            if (r3 == 0) goto L52
            android.content.Context r2 = com.bytedance.android.live.core.utils.an.getContext()     // Catch: java.lang.Throwable -> L59
            android.content.Context r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r2, r1)     // Catch: java.lang.Throwable -> L59
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)     // Catch: java.lang.Throwable -> L59
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = "phone"
            java.lang.Object r2 = r2.getSystemService(r3)     // Catch: java.lang.Throwable -> L59
            java.lang.Class<android.telephony.TelephonyManager> r3 = android.telephony.TelephonyManager.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r3)     // Catch: java.lang.Throwable -> L59
            if (r3 != 0) goto L41
            r2 = 0
        L41:
            java.lang.Class<android.telephony.TelephonyManager> r3 = android.telephony.TelephonyManager.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)     // Catch: java.lang.Throwable -> L59
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2     // Catch: java.lang.Throwable -> L59
            if (r2 == 0) goto L63
            java.lang.String r1 = com.bytedance.android.openbroadcast.plugin.SystemHookUtils.getDeviceID(r2, r1)     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L63
            goto L64
        L52:
            java.lang.String r1 = r2.getDevImei()     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L63
            goto L64
        L59:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.String r2 = "PangleAdLogger"
            com.bytedance.common.utility.Logger.i(r2, r1)
        L63:
            r1 = r0
        L64:
            r4.e = r1
            if (r1 == 0) goto L69
            r0 = r1
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pangle.PangleAdLogger.d():java.lang.String");
    }

    private final String e() {
        String str;
        IHostPermissionWrapper iHostPermissionWrapper;
        String str2 = this.f;
        if (str2 != null) {
            return str2;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        try {
            iHostPermissionWrapper = (IHostPermissionWrapper) ZeusTransformUtils.preCheckCast(e.a(IHostPermissionWrapper.class), IHostPermissionWrapper.class, "com.byted.broadcast.lite");
            l.b(iHostPermissionWrapper, "hostPermission");
        } catch (Throwable unused) {
            str = "";
        }
        if (iHostPermissionWrapper.isCanGetAndUseAndroidID()) {
            str = SystemHookUtils.getSettingsSecureString(context.getContentResolver(), "android_id", "com.byted.broadcast.lite");
        } else {
            if (iHostPermissionWrapper.getAndroidID() != null) {
                str = "";
            }
            str = "";
        }
        this.f = str;
        return str != null ? str : "";
    }

    /* compiled from: PangleAdLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/pangle/PangleAdLogger$Companion;", "", "()V", "INSTANCE", "Lcom/bytedance/android/livesdk/pangle/PangleAdLogger;", "TAG", "", "getInstance", "livelogger_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ac.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final PangleAdLogger a() {
            PangleAdLogger pangleAdLogger = PangleAdLogger.g;
            if (pangleAdLogger == null) {
                pangleAdLogger = new PangleAdLogger();
            }
            if (PangleAdLogger.g == null) {
                PangleAdLogger.g = pangleAdLogger;
            }
            return pangleAdLogger;
        }
    }
}

package com.bytedance.android.live.browser.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.aa;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.OrientationUtils;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.c.b;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.impl.c.d;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.schema.convert.core.HybridParsing;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.bl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.w;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.o;
import kotlin.p;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HybridParamUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0003J$\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0003J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0003J0\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011H\u0003J&\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011H\u0003J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0007J\"\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0007J0\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007J \u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0003J\u0014\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0003J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\u001a\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u0004H\u0003J\u0010\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/live/browser/utils/HybridParamUtil;", "", "()V", "TAG", "", "appendAppParams", "", "param", "Lcom/bytedance/android/live/browser/utils/GlobalPropsParams;", "appendBusinessParams", "originSchema", "url", "appendContainerParams", "appendDeviceParams", "activity", "Landroid/content/Context;", "commonParams", "", "appendLegacyParams", "convertParamsToJsonString", "convertParamsToMap", "getCommonHybridParam", "checkPermission", "", "getGeckoInfo", "getRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoomId", "", "()Ljava/lang/Long;", "getSettingKey", "key", "getSettings", "Lcom/google/gson/JsonObject;", "isSafeHost", "isSubDomain", "host", "parent", "schemeQueries", "scheme", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.g.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridParamUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridParamUtil f2487a = new HybridParamUtil();

    private HybridParamUtil() {
    }

    @JvmStatic
    public static final GlobalPropsParams a(Context context, String str, boolean z, String str2) {
        Object f;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || n.a(charSequence)) {
            return null;
        }
        if (z && !f2487a.e(str2)) {
            return null;
        }
        GlobalPropsParams globalPropsParams = new GlobalPropsParams();
        try {
            o.a aVar = o.a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            Map commonParams = iNetworkService != null ? iNetworkService.getCommonParams() : null;
            a(globalPropsParams);
            b(globalPropsParams);
            a(globalPropsParams, context2, (Map<String, String>) commonParams);
            a(globalPropsParams, str, str2);
            a(globalPropsParams, (Map<String, String>) commonParams);
            f = o.f(ab.a);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        Throwable c2 = o.c(f);
        if (c2 != null) {
            a.b("HybridParamUtil", c2);
        }
        a.c("HybridParamUtil", "common params:" + globalPropsParams);
        return globalPropsParams;
    }

    @JvmStatic
    public static final Map<String, Object> a(Object obj) {
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, GlobalPropsParams.class)) {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
        JsonElement jsonTree = GsonHelper.getDefault().toJsonTree(obj);
        if (jsonTree != null) {
            return aa.a((JsonObject) ZeusTransformUtils.preCheckCast(jsonTree, JsonObject.class, "com.byted.broadcast.lite"));
        }
        throw new u("null cannot be cast to non-null type com.google.gson.JsonObject");
    }

    @JvmStatic
    public static final String b(Object obj) {
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, GlobalPropsParams.class)) {
            return "{}";
        }
        String json = GsonHelper.getDefault().toJson(obj);
        l.b(json, "GsonHelper.getDefault().toJson(param)");
        return json;
    }

    @JvmStatic
    private static final void a(GlobalPropsParams globalPropsParams) {
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        if (iHostContext != null) {
            globalPropsParams.b(String.valueOf(iHostContext.hostAppId()));
            globalPropsParams.U(iHostContext.ecHostAppId());
            globalPropsParams.b(iHostContext.getFEParamExtra());
            String appName = iHostContext.appName();
            l.b(appName, "it.appName()");
            globalPropsParams.c(appName);
            String channel = iHostContext.getChannel();
            l.b(channel, "it.channel");
            globalPropsParams.a(channel);
            String versionCode = iHostContext.getVersionCode();
            l.b(versionCode, "it.versionCode");
            globalPropsParams.e(versionCode);
            globalPropsParams.f(String.valueOf(iHostContext.getUpdateVersionCode()));
            globalPropsParams.a(iHostContext.isNeedProtectUnderage() ? 1 : 0);
        }
        globalPropsParams.g(String.valueOf(2114));
        globalPropsParams.d(com.bytedance.android.uicomponent.a.a.a() ? "light" : "dark");
    }

    @JvmStatic
    private static final void b(GlobalPropsParams globalPropsParams) {
        globalPropsParams.j(String.valueOf(System.currentTimeMillis()));
    }

    @JvmStatic
    private static final void a(GlobalPropsParams globalPropsParams, Context context, Map<String, String> map) {
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        globalPropsParams.r(BDLiveSdk.getAppInfo().devicesId());
        globalPropsParams.b(an.e(an.b()));
        globalPropsParams.c(an.e(an.a(context2).heightPixels - bl.a(context2)));
        globalPropsParams.d(an.b());
        globalPropsParams.e(an.a());
        globalPropsParams.d(an.e(an.c()));
        if (context2 != null) {
            globalPropsParams.h(b.a(context2) ? 1 : 0);
            globalPropsParams.f(com.bytedance.android.live.core.utils.n.a(context2) ? 1 : 0);
            globalPropsParams.c(OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(context2, Activity.class) ? null : context2, Activity.class, "com.byted.broadcast.lite")) ? 1 : 0);
        }
        Resources system = Resources.getSystem();
        l.b(system, "Resources.getSystem()");
        String locale = system.getConfiguration().locale.toString();
        l.b(locale, "Resources.getSystem().co…uration.locale.toString()");
        globalPropsParams.v(locale);
        Locale locale2 = Locale.CHINA;
        l.b(locale2, "Locale.CHINA");
        String language = locale2.getLanguage();
        l.b(language, "Locale.CHINA.language");
        globalPropsParams.y(language);
        globalPropsParams.w(String.valueOf(d.a()));
        globalPropsParams.i(bl.a(context2));
        SettingKey settingKey = LiveSettingKeys.LIVE_MODEL_RATE_AUDIENCE;
        l.b(settingKey, "LiveSettingKeys.LIVE_MODEL_RATE_AUDIENCE");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_MODEL_RATE_AUDIENCE.value");
        globalPropsParams.g(((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue());
        globalPropsParams.a(an.f());
        if (map2 == null) {
            return;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(map2.get("is_android_pad"), String.class, "com.byted.broadcast.lite");
        if (str2 != null) {
            if (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                globalPropsParams.h(Integer.parseInt(str2));
            }
            globalPropsParams.S(str2);
        }
        String str3 = (String) ZeusTransformUtils.preCheckCast(map2.get("device_type"), String.class, "com.byted.broadcast.lite");
        if (str3 != null) {
            globalPropsParams.z(str3);
        }
        String str4 = (String) ZeusTransformUtils.preCheckCast(map2.get("os_version"), String.class, "com.byted.broadcast.lite");
        if (str4 != null) {
            globalPropsParams.s(str4);
        }
        String str5 = (String) ZeusTransformUtils.preCheckCast(map2.get("language"), String.class, "com.byted.broadcast.lite");
        if (str5 != null) {
            globalPropsParams.x(str5);
        }
        SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_OPENUDID_HEADER_ENABLE;
        l.b(settingKey2, "LiveConfigSettingKeys.LIVE_OPENUDID_HEADER_ENABLE");
        Object value2 = settingKey2.getValue();
        l.b(value2, "LiveConfigSettingKeys.LI…NUDID_HEADER_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (str = (String) ZeusTransformUtils.preCheckCast(map2.get("openudid"), String.class, "com.byted.broadcast.lite")) != null) {
            globalPropsParams.q(str);
        }
        String str6 = (String) ZeusTransformUtils.preCheckCast(map2.get("ac"), String.class, "com.byted.broadcast.lite");
        if (str6 != null) {
            globalPropsParams.t(str6);
        }
        String str7 = (String) ZeusTransformUtils.preCheckCast(map2.get("current_network_quality_info"), String.class, "com.byted.broadcast.lite");
        if (str7 != null) {
            globalPropsParams.u(str7);
        }
    }

    @JvmStatic
    private static final void a(GlobalPropsParams globalPropsParams, String str, String str2) {
        String secUid;
        f user;
        w a2;
        i a3 = i.a.a(i.b, (com.bytedance.ies.sdk.widgets.a) null, 0L, 3, (Object) null);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.user.b bVar = (com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite");
        if (bVar != null && (user = bVar.user()) != null) {
            String b2 = user.b();
            if (b2 != null) {
                globalPropsParams.l(b2.toString());
            }
            h a4 = user.a();
            l.b(a4, "iUserCenter.currentUser");
            String secUid2 = a4.getSecUid();
            if (secUid2 != null) {
                globalPropsParams.m(secUid2);
            }
        }
        if (room != null) {
            String idStr = room.getIdStr();
            if (idStr != null) {
                globalPropsParams.p(idStr);
            }
            String ownerUserId = room.getOwnerUserId();
            if (ownerUserId != null) {
                globalPropsParams.n(ownerUserId.toString());
            }
            User owner = room.getOwner();
            if (owner != null && (secUid = owner.getSecUid()) != null) {
                globalPropsParams.o(secUid);
            }
        }
        JsonObject b3 = b(str);
        if (b3 != null) {
            globalPropsParams.a(b3);
        }
        if (str != null) {
            globalPropsParams.b(f2487a.c(str));
        }
        globalPropsParams.a(a((String) ZeusTransformUtils.preCheckCast(new HybridParsing(str != null ? Uri.parse(str) : null, str2, null).a("inject_json_url", ""), String.class, "com.byted.broadcast.lite")));
        globalPropsParams.T(String.valueOf(BDLiveSdk.getAppInfo().appId()));
    }

    @JvmStatic
    private static final void a(GlobalPropsParams globalPropsParams, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            return;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(map2.get("device_brand"), String.class, "com.byted.broadcast.lite");
        if (str != null) {
            globalPropsParams.A(str);
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(map2.get("iid"), String.class, "com.byted.broadcast.lite");
        if (str2 != null) {
            globalPropsParams.B(str2);
        }
        String str3 = (String) ZeusTransformUtils.preCheckCast(map2.get("minor_status"), String.class, "com.byted.broadcast.lite");
        if (str3 != null) {
            globalPropsParams.C(str3);
        }
        String str4 = (String) ZeusTransformUtils.preCheckCast(map2.get("os_api"), String.class, "com.byted.broadcast.lite");
        if (str4 != null) {
            globalPropsParams.D(str4);
        }
        String str5 = (String) ZeusTransformUtils.preCheckCast(map2.get("fake_region"), String.class, "com.byted.broadcast.lite");
        if (str5 != null) {
            globalPropsParams.E(str5);
        }
        String str6 = (String) ZeusTransformUtils.preCheckCast(map2.get("host_abi"), String.class, "com.byted.broadcast.lite");
        if (str6 != null) {
            globalPropsParams.F(str6);
        }
        String str7 = (String) ZeusTransformUtils.preCheckCast(map2.get("cpu_support64"), String.class, "com.byted.broadcast.lite");
        if (str7 != null) {
            globalPropsParams.G(str7);
        }
        String str8 = (String) ZeusTransformUtils.preCheckCast(map2.get("resolution"), String.class, "com.byted.broadcast.lite");
        if (str8 != null) {
            globalPropsParams.H(str8);
        }
        String str9 = (String) ZeusTransformUtils.preCheckCast(map2.get("ts"), String.class, "com.byted.broadcast.lite");
        if (str9 != null) {
            globalPropsParams.I(str9);
        }
        String str10 = (String) ZeusTransformUtils.preCheckCast(map2.get("manifest_version_code"), String.class, "com.byted.broadcast.lite");
        if (str10 != null) {
            globalPropsParams.J(str10);
        }
        String str11 = (String) ZeusTransformUtils.preCheckCast(map2.get("oaid"), String.class, "com.byted.broadcast.lite");
        if (str11 != null) {
            globalPropsParams.K(str11);
        }
        String str12 = (String) ZeusTransformUtils.preCheckCast(map2.get("cdid"), String.class, "com.byted.broadcast.lite");
        if (str12 != null) {
            globalPropsParams.L(str12);
        }
        String str13 = (String) ZeusTransformUtils.preCheckCast(map2.get("app_type"), String.class, "com.byted.broadcast.lite");
        if (str13 != null) {
            globalPropsParams.M(str13);
        }
        String str14 = (String) ZeusTransformUtils.preCheckCast(map2.get("dpi"), String.class, "com.byted.broadcast.lite");
        if (str14 != null) {
            globalPropsParams.N(str14);
        }
        String str15 = (String) ZeusTransformUtils.preCheckCast(map2.get("effect_channel"), String.class, "com.byted.broadcast.lite");
        if (str15 != null) {
            globalPropsParams.O(str15);
        }
        String str16 = (String) ZeusTransformUtils.preCheckCast(map2.get("version_name"), String.class, "com.byted.broadcast.lite");
        if (str16 != null) {
            globalPropsParams.P(str16);
        }
        String str17 = (String) ZeusTransformUtils.preCheckCast(map2.get("address_book_access"), String.class, "com.byted.broadcast.lite");
        if (str17 != null) {
            globalPropsParams.Q(str17);
        }
        String str18 = (String) ZeusTransformUtils.preCheckCast(map2.get("_rticket"), String.class, "com.byted.broadcast.lite");
        if (str18 != null) {
            globalPropsParams.R(str18);
        }
    }

    @JvmStatic
    private static final JsonObject b(String str) {
        JsonObject jsonObject = new JsonObject();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return jsonObject;
        }
        Uri parse = Uri.parse(str);
        String queryParameter = parse != null ? parse.getQueryParameter("settings_keys") : null;
        List b2 = queryParameter != null ? n.b((CharSequence) ZeusTransformUtils.preCheckCast(queryParameter, CharSequence.class, "com.byted.broadcast.lite"), new String[]{","}, false, 0, 6, (Object) null) : null;
        if (b2 != null && (!((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            Iterator it = b2.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                Object d = d(str2);
                if (d != null) {
                    jsonObject.add(str2, new Gson().toJsonTree(d));
                }
            }
        }
        return jsonObject;
    }

    private final JsonObject c(String str) {
        JsonObject jsonObject = new JsonObject();
        try {
            o.a aVar = o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "this");
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            l.b(queryParameterNames, "this.queryParameterNames");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(queryParameterNames, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                jsonObject.addProperty(str2, parse.getQueryParameter(str2));
            }
            o.f(parse);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
        return jsonObject;
    }

    @JvmStatic
    private static final boolean a(String str, String str2) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || charSequence.length() == 0) || str.length() < str2.length() || !n.c(str, str2, false, 2, (Object) null)) {
            return false;
        }
        if (!l.a(str2, str)) {
            if (!n.c(str, '.' + str2, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    private static final Object d(String str) {
        return com.bytedance.android.live.core.setting.n.a("key_ttlive_sdk_setting", str);
    }

    @JvmStatic
    public static final Map<String, Object> a(String str) {
        if (str == null) {
            return (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        }
        WebResourceResponse a2 = com.bytedance.android.livesdk.r.b.a.a((WebView) null, str);
        if (a2 == null) {
            return (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        }
        BufferedReader bufferedReader = new BufferedReader((Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(a2.getData()), Reader.class, "com.byted.broadcast.lite"));
        StringBuilder sb = new StringBuilder();
        w.d dVar = new w.d();
        while (true) {
            String readLine = bufferedReader.readLine();
            dVar.a = readLine;
            if (readLine != null) {
                sb.append(l.a((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"), "\n"));
            } else {
                a.c("HybridParamUtil", "inject_json = " + ((Object) sb));
                try {
                    return aa.a(new JSONObject(sb.toString()));
                } catch (JSONException unused) {
                    a.e("HybridParamUtil", "inject_json parse error");
                    return (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                }
            }
        }
    }

    private final boolean e(String str) {
        Uri parse = Uri.parse(str);
        l.b(parse, "uri");
        if (parse.getHost() != null) {
            Iterator<String> it = LiveBrowserDomainUtils.f2491a.a().iterator();
            while (it.hasNext()) {
                if (a(parse.getHost(), (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            }
        }
        return false;
    }
}

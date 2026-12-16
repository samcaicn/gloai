package com.bytedance.android.live.network.impl.interceptor;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.core.utils.ar;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.a;
import com.bytedance.android.live.network.impl.utils.d;
import com.bytedance.android.live.network.impl.utils.f;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.utils.PluginInfoUtils;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.recommend.IRecommendController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: CommonParamsInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class a implements com.bytedance.android.live.network.a {
    private final String[] a = {"CN", "MR", "SA", "FR", "AE"};

    private void a(StringBuilder sb) {
        if (sb == null) {
            return;
        }
        if (sb.toString().indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a(linkedHashMap);
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        sb.append(a.CC.a(arrayList, "UTF-8"));
    }

    @Override // com.bytedance.android.live.network.a
    public void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        map2.put("webcast_sdk_version", String.valueOf(2114));
        map2.put("webcast_language", Locale.CHINA.getLanguage());
        map2.put("webcast_locale", Resources.getSystem().getConfiguration().locale.toString());
        StringBuilder sb = new StringBuilder();
        String str = "";
        sb.append("");
        sb.append(d.a());
        map2.put("webcast_gps_access", sb.toString());
        map2.put("webcast_app_id", "" + ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId());
        if (PluginInfoUtils.INSTANCE.checkBroadcastPlugin()) {
            map2.put("aid", "" + ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).hostAppId());
        }
        map2.put("app_name", "" + ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appName());
        String ecHostAppId = ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).ecHostAppId();
        if (!com.bytedance.android.live.base.f.a.a(ecHostAppId)) {
            map2.put("ecom_host_appid", ecHostAppId);
        }
        map2.put("openlive_personal_recommend", ((IRecommendController) ZeusTransformUtils.preCheckCast(e.a(IRecommendController.class), IRecommendController.class, "com.byted.broadcast.lite")).getNeedPersonalRecommend() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (n.a()) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(CoreSettingKeys.TEST_FAKE_REGION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (intValue >= 0) {
                String[] strArr = this.a;
                if (intValue < strArr.length) {
                    str = strArr[intValue];
                }
            }
            map2.put("fake_region", str);
        }
    }

    @Override // com.bytedance.android.live.network.a
    public a.C0017a a(a.C0017a c0017a) {
        String a = c0017a.a();
        if (!TextUtils.isEmpty(a)) {
            StringBuilder sb = new StringBuilder(f.a().a(c0017a, a));
            a(sb);
            c0017a.a(sb.toString());
            d(c0017a);
            c(c0017a);
            e(c0017a);
            if (k.a()) {
                b(c0017a);
            }
        }
        return c0017a;
    }

    private void b(a.C0017a c0017a) {
        String b = ar.b("debug.ttlive.ppe.env");
        if (b == null || b.length() <= 0 || "null".equals(b) || "empty".equals(b)) {
            return;
        }
        c0017a.c().add(new com.bytedance.android.live.base.model.e("X-Tt-Env", b));
        c0017a.c().add(new com.bytedance.android.live.base.model.e("X-Use-Ppe", IHostAction.IBeautyValueChangeService.GENDER_FEMALE));
    }

    private void c(a.C0017a c0017a) {
        String hostUserIdentifier = TTLiveSDK.hostService().user().hostUserIdentifier();
        if (com.bytedance.android.live.base.f.a.a(hostUserIdentifier)) {
            return;
        }
        c0017a.c().add(new com.bytedance.android.live.base.model.e("odin-tt", hostUserIdentifier));
    }

    private void d(a.C0017a c0017a) {
        com.bytedance.android.dy.saas.b.d utUid = BDLiveSdk.getUtUid();
        if (utUid != null && utUid.a()) {
            c0017a.c().add(new com.bytedance.android.live.base.model.e("csuu", utUid.f() + "#" + utUid.d() + "#" + utUid.e()));
            String g = utUid.g();
            if (TextUtils.isEmpty(g)) {
                g = "-1";
            }
            c0017a.c().add(new com.bytedance.android.live.base.model.e("nature-open-id", g));
        }
        IAuthAbility iAuthAbility = (IAuthAbility) ZeusTransformUtils.preCheckCast(e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite");
        String accessToken = iAuthAbility.getAccessToken();
        if (accessToken != null) {
            c0017a.c().add(new com.bytedance.android.live.base.model.e("Authorization", "Bearer " + accessToken));
        }
        String openId = iAuthAbility.getOpenId();
        if (openId != null) {
            c0017a.c().add(new com.bytedance.android.live.base.model.e("OpenId", openId));
        }
        String clientKey = BDLiveSdk.getAppInfo().clientKey();
        if (clientKey != null) {
            c0017a.c().add(new com.bytedance.android.live.base.model.e("ClientKey", clientKey));
        }
        String d = PangleAdLogger.a.a().getD();
        if (TextUtils.isEmpty(d)) {
            return;
        }
        c0017a.c().add(new com.bytedance.android.live.base.model.e("id-sign", d));
    }

    private void e(a.C0017a c0017a) {
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog == null || !appLog.isTob()) {
            return;
        }
        try {
            c0017a.c().add(new com.bytedance.android.live.base.model.e("webcast_tob_plugin_version", "" + PluginInfoUtils.INSTANCE.getPluginVersionCode()));
        } catch (Throwable unused) {
        }
    }
}

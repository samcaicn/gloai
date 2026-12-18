package com.bytedance.android.livesdk.jsbridge.methods;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.live.browser.jsbridge.base.AppInfoResultModel;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: AppInfoMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.live.browser.jsbridge.b.a<JSONObject, com.bytedance.android.live.browser.jsbridge.base.AppInfoResultModel> {
    private WebView a;

    private boolean a() {
        return false;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public b(WebView webView) {
        this.a = webView;
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String str;
        String str2;
        Map<String, String> commonParams;
        com.bytedance.android.live.browser.jsbridge.base.AppInfoResultModel hVar = new com.bytedance.android.live.browser.jsbridge.base.AppInfoResultModel();
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        hVar.b(iHostContext.appName());
        hVar.a(String.valueOf(iHostContext.appId()));
        try {
            str = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageManager().getPackageInfo(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            str = iHostContext.getVersionCode();
        }
        hVar.c(str);
        hVar.j(iHostContext.getVersionCode());
        hVar.i(str);
        hVar.e(NetworkUtils.getNetworkAccessType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iHostContext.context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        str2 = "vertical";
        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            str2 = activity.getRequestedOrientation() != 1 ? "horizontal" : "vertical";
            com.bytedance.android.live.core.b_.a.b("app info", "request orientation :" + activity.getRequestedOrientation());
        }
        hVar.h(str2);
        hVar.d(BDLiveSdk.appLog().getDid());
        hVar.f(String.valueOf(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()));
        hVar.g(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getSecUid());
        hVar.b(Float.valueOf(com.bytedance.android.live.core.utils.an.e(com.bytedance.android.live.core.utils.an.b())));
        hVar.a(Float.valueOf(com.bytedance.android.live.core.utils.an.e(com.bytedance.android.live.core.utils.an.a())));
        hVar.k(String.valueOf(iHostContext.getUpdateVersionCode()));
        hVar.l(String.valueOf(2114));
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        com.bytedance.android.live.base.model.user.h a = user.a();
        if (user.d()) {
            hVar.m(a.getId());
        }
        INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
        if (iNetworkService != null && (commonParams = iNetworkService.getCommonParams()) != null) {
            Iterator<String> it = commonParams.keySet().iterator();
            while (it.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (!str3.isEmpty()) {
                    if (str3.equals("device_platform")) {
                        hVar.n((String) ZeusTransformUtils.preCheckCast(commonParams.get(str3), String.class, "com.byted.broadcast.lite"));
                    } else if (str3.equals("os_version")) {
                        hVar.o((String) ZeusTransformUtils.preCheckCast(commonParams.get(str3), String.class, "com.byted.broadcast.lite"));
                    } else if (str3.equals("device_type")) {
                        hVar.p((String) ZeusTransformUtils.preCheckCast(commonParams.get(str3), String.class, "com.byted.broadcast.lite"));
                    } else if (str3.equals("device_brand")) {
                        hVar.q((String) ZeusTransformUtils.preCheckCast(commonParams.get(str3), String.class, "com.byted.broadcast.lite"));
                    }
                }
            }
        }
        hVar.r(String.valueOf(2114));
        hVar.l(String.valueOf(2114));
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hVar.c(Long.valueOf(currentRoom.getCreateTime()));
        }
        hVar.a(h.a.a);
        a(hVar);
        finishWithResult(hVar);
    }

    private void a(com.bytedance.android.live.browser.jsbridge.base.AppInfoResultModel hVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("orientation", hVar == null ? "null" : hVar.a());
        hashMap.put("black_list", String.valueOf(a()));
        hashMap.put("width", String.valueOf(com.bytedance.android.live.core.utils.an.b()));
        hashMap.put("height", String.valueOf(com.bytedance.android.live.core.utils.an.a()));
        com.bytedance.android.live.core.b_.a.b("AppInfoMethod", "monitorAppInfo: " + hashMap.toString());
        com.bytedance.android.live.core.monitor.f.a("ttlive_app_info_status", 0, hashMap);
    }
}

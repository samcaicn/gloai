package com.bytedance.android.live.saas.middleware.applog;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.saas.IAppLogExtend;
import com.bytedance.android.live.saas.OaidChangedCallback;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.pangle.LiveLogNetDepend;
import com.bytedance.android.live.saas.middleware.applog.pangle.LivePangleAdLogDepend;
import com.bytedance.android.live.saas.middleware.applog.pangle.UrlUtils;
import com.bytedance.android.live.saas.middleware.utils.UrlParse;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IDataObserver;
import com.bytedance.bdinstall.BDInstall;
import com.bytedance.bdinstall.IOaidObserver;
import com.bytedance.bdinstall.Level;
import com.bytedance.sdk.component.log.impl.a_;
import com.bytedance.sdk.component.log.impl.b;
import com.bytedance.sdk.component.log.impl.c_.a_.a;
import com.bytedance.sdk.component.log.impl.f;
import com.bytedance.sdk.component.log.impl.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.aa;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: AppLogImp2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016J \u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015H\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0002J\b\u0010\u001d\u001a\u00020\u000eH\u0016J&\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00062\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015H\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\"H\u0016J\u001a\u0010#\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0013H\u0016J$\u0010$\u001a\u00020\b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010\r\u001a\u00020\u000eH\u0016J \u0010%\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002J\u0012\u0010(\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010)\u001a\u00020\bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/applog/AppLogImp2B;", "Lcom/bytedance/android/live/saas/IAppLogExtend;", "()V", "livePangleAdLogDepend", "Lcom/bytedance/android/live/saas/middleware/applog/pangle/LivePangleAdLogDepend;", "mOaid", "", "ObserveOaidChanged", "", "callback", "Lcom/bytedance/android/live/saas/OaidChangedCallback;", "addCommonParams", IHostAction.BUNDLE_URL, "isApi", "", "addCustomHeader", "k", v.a, "buildJsonObject", "Lorg/json/JSONObject;", "map", "", "getAbSdkVersion", "getDid", "getInstallId", "getOaid", "context", "Landroid/content/Context;", "initPangleAdLogManager", "isTob", "log", "eventName", "params", "observeIdChanged", "Lcom/bytedance/android/live/saas/middleware/applog/IdChangedCallback;", "onEventV3", "putCommonParams", "replaceParamInUrl", "key", "value", "reportPangleEvent", "tryWaitDeviceInit", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AppLogImp2B implements IAppLogExtend {
    public static final String PANGLE_PREFIX = "pangle:";
    public static final String TAG = "applog";
    private LivePangleAdLogDepend livePangleAdLogDepend;
    private String mOaid = "";

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public boolean isTob() {
        return true;
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public void tryWaitDeviceInit() {
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public void log(String eventName, Map<String, String> params) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        l.d(eventName, "eventName");
        Log.i(TAG, "log: " + eventName);
        AppLog.onEventV3(eventName, buildJsonObject(map));
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public void onEventV3(String eventName, JSONObject params) {
        l.d(eventName, "eventName");
        if (n.b(eventName, PANGLE_PREFIX, false, 2, (Object) null)) {
            reportPangleEvent(params);
        } else {
            AppLog.onEventV3(eventName, params);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public String getDid() {
        Log.i(TAG, "getDid: " + AppLog.getDid());
        return AppLog.getDid();
    }

    @Override // com.bytedance.android.live.saas.IAppLogExtend
    public String getOaid(Context context) {
        return this.mOaid;
    }

    @Override // com.bytedance.android.live.saas.IAppLogExtend
    public void ObserveOaidChanged(OaidChangedCallback callback) {
        final OaidChangedCallback oaidChangedCallback = (OaidChangedCallback) ZeusTransformUtils.wrapperContextForParams(callback, OaidChangedCallback.class, "com.byted.broadcast.lite");
        BDInstall.addOaidObserver(true, (IOaidObserver) ZeusTransformUtils.preCheckCast(new IOaidObserver(this, oaidChangedCallback) { // from class: com.bytedance.android.live.saas.middleware.applog.AppLogImp2B$ObserveOaidChanged$1
            final /* synthetic */ OaidChangedCallback $callback;
            final /* synthetic */ AppLogImp2B this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                OaidChangedCallback oaidChangedCallback2 = (OaidChangedCallback) ZeusTransformUtils.wrapperContextForParams(oaidChangedCallback, OaidChangedCallback.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.$callback = oaidChangedCallback2;
            }

            public final void onOaidLoaded(IOaidObserver.Oaid oaid) {
                l.d(oaid, "oaid");
                String str = oaid.id;
                if (str != null) {
                    AppLogImp2B appLogImp2B = this.this$0;
                    l.b(str, "it");
                    appLogImp2B.mOaid = str;
                    OaidChangedCallback oaidChangedCallback2 = this.$callback;
                    if (oaidChangedCallback2 != null) {
                        oaidChangedCallback2.onOaidGet(str);
                    }
                }
            }
        }, IOaidObserver.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public String getInstallId() {
        return AppLog.getIid();
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public String getAbSdkVersion() {
        return AppLog.getAbSdkVersion();
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public String addCommonParams(String url, boolean isApi) {
        l.d(url, IHostAction.BUNDLE_URL);
        String addNetCommonParams = AppLog.addNetCommonParams((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), url, isApi, Level.L1);
        if (!(!n.a((CharSequence) ZeusTransformUtils.preCheckCast(BDLiveSdk.getAppInfo().hostAppId(), CharSequence.class, "com.byted.broadcast.lite")))) {
            return addNetCommonParams;
        }
        HashMap<String, String> urlParams = UrlParse.getUrlParams(addNetCommonParams);
        l.b(urlParams, "UrlParse.getUrlParams(resUrl)");
        ((Map) ZeusTransformUtils.preCheckCast(urlParams, Map.class, "com.byted.broadcast.lite")).put("aid", BDLiveSdk.getAppInfo().hostAppId());
        return UrlUtils.addParamsToURL(UrlParse.getUrlHostAndPath(url), (Map) ZeusTransformUtils.preCheckCast(urlParams, Map.class, "com.byted.broadcast.lite"));
    }

    private final String replaceParamInUrl(String url, String key, String value) {
        return n.c(url, key + '=', (String) null, 2, (Object) null) + key + '=' + value + '&' + n.b(n.d(url, key + '=', (String) null, 2, (Object) null), "&", (String) null, 2, (Object) null);
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public void putCommonParams(Map<String, String> params, boolean isApi) {
        String str;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        l.d(map, "params");
        AppLog.putCommonParams((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), map, isApi, Level.L1);
        if ((!n.a((CharSequence) ZeusTransformUtils.preCheckCast(BDLiveSdk.getAppInfo().hostAppId(), CharSequence.class, "com.byted.broadcast.lite"))) && (str = (String) ZeusTransformUtils.preCheckCast(map.get("aid"), String.class, "com.byted.broadcast.lite")) != null && (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")))) {
            if (ZeusTransformUtils.instanceOf(map, HashMap.class)) {
                map.put("aid", BDLiveSdk.getAppInfo().hostAppId());
            } else if (aa.f(map)) {
                map.put("aid", BDLiveSdk.getAppInfo().hostAppId());
            }
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public void addCustomHeader(String k, String v) {
        l.d(k, "k");
        if (v != null) {
            AppLog.setHeaderInfo(k, v);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.applog.IAppLog
    public void observeIdChanged(IdChangedCallback callback) {
        final IdChangedCallback idChangedCallback = (IdChangedCallback) ZeusTransformUtils.wrapperContextForParams(callback, IdChangedCallback.class, "com.byted.broadcast.lite");
        l.d(idChangedCallback, "callback");
        AppLog.addDataObserver((IDataObserver) ZeusTransformUtils.preCheckCast(new IDataObserver(idChangedCallback) { // from class: com.bytedance.android.live.saas.middleware.applog.AppLogImp2B$observeIdChanged$1
            final /* synthetic */ IdChangedCallback $callback;

            public void onAbVidsChange(String p0, String p1) {
            }

            public void onRemoteAbConfigGet(boolean p0, JSONObject p1) {
            }

            public void onRemoteConfigGet(boolean p0, JSONObject p1) {
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$callback = (IdChangedCallback) ZeusTransformUtils.wrapperContextForParams(idChangedCallback, IdChangedCallback.class, "com.byted.broadcast.lite");
            }

            public void onIdLoaded(String did, String iid, String ssid) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(did, CharSequence.class, "com.byted.broadcast.lite");
                if (charSequence == null || charSequence.length() == 0) {
                    CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(iid, CharSequence.class, "com.byted.broadcast.lite");
                    if (charSequence2 == null || charSequence2.length() == 0) {
                        return;
                    }
                }
                IdChangedCallback idChangedCallback2 = this.$callback;
                if (idChangedCallback2 != null) {
                    idChangedCallback2.onChange(did, iid);
                }
            }

            public void onRemoteIdGet(boolean changed, String oldDid, String newDid, String oldIid, String newIid, String oldSsid, String newSsid) {
                if (changed) {
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(oldDid, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(newDid, CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(newIid, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(oldIid, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return;
                    }
                    this.$callback.onChange(newDid, newIid);
                }
            }
        }, IDataObserver.class, "com.byted.broadcast.lite"));
    }

    private final void reportPangleEvent(JSONObject params) {
        if (this.livePangleAdLogDepend == null) {
            initPangleAdLogManager();
        }
        LivePangleAdLogDepend livePangleAdLogDepend = this.livePangleAdLogDepend;
        h logNetDepend = livePangleAdLogDepend != null ? livePangleAdLogDepend.getLogNetDepend() : null;
        LiveLogNetDepend liveLogNetDepend = (LiveLogNetDepend) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(logNetDepend, LiveLogNetDepend.class) ? logNetDepend : null, LiveLogNetDepend.class, "com.byted.broadcast.lite");
        if (liveLogNetDepend != null) {
            liveLogNetDepend.fillArgsFromBody(params);
        }
        String uuid = UUID.randomUUID().toString();
        l.b(uuid, "UUID.randomUUID().toString()");
        a aVar = new a(uuid, params);
        aVar.b((byte) 1);
        aVar.a((byte) 0);
        b.a((com.bytedance.sdk.component.log.impl.c_.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.sdk.component.log.impl.c_.a_.class, "com.byted.broadcast.lite"));
    }

    private final void initPangleAdLogManager() {
        this.livePangleAdLogDepend = new LivePangleAdLogDepend();
        com.bytedance.sdk.component.log.impl.a a = new a.a().c(com.bytedance.sdk.component.log.impl.c_.b_.a.c()).a(com.bytedance.sdk.component.log.impl.c_.b_.a.c()).b(com.bytedance.sdk.component.log.impl.c_.b_.a.c()).d(com.bytedance.sdk.component.log.impl.c_.b_.a.c()).a((f) ZeusTransformUtils.preCheckCast(this.livePangleAdLogDepend, glide.class, "com.byted.broadcast.lite")).a(false).a();
        l.b(a, "AdLogConfig.Builder() //…该接口。\n            .build()");
        b.a(a, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    private final JSONObject buildJsonObject(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        if (map2 != null && !map2.isEmpty()) {
            try {
                Iterator it = map2.keySet().iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    jSONObject.put(str, map2.get(str));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }
}

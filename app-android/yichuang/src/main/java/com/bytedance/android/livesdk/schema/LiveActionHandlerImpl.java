package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.monitor.a;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.interfaces.c;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.report.ReportCommitData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveActionHandlerImpl implements com.bytedance.android.livesdk.schema.interfaces.b {
    public static String DEFAULT_SCHEMA_HOST = "aweme";
    private static final String TAG = "LiveActionHandlerImpl";
    private List<com.bytedance.android.livesdk.schema.interfaces.d> schemaHandlers = new ArrayList();
    private RoomActionHandler roomActionHandler = new RoomActionHandler();
    private n userProfileActionHandler = new n();

    public LiveActionHandlerImpl() {
        this.schemaHandlers.add(this.roomActionHandler);
        this.schemaHandlers.add(this.userProfileActionHandler);
        this.schemaHandlers.add(new OpenDouyinActionHandler());
        this.schemaHandlers.add(new o());
        this.schemaHandlers.add(new CommerceWebActionHandler());
        this.schemaHandlers.add(new h());
        this.schemaHandlers.add(new d());
        this.schemaHandlers.add(new p());
        this.schemaHandlers.add(new i());
        this.schemaHandlers.add(new LiveAdComponentHandler());
        this.schemaHandlers.add(new c());
        this.schemaHandlers.add(new InRoomActionHandler());
        this.schemaHandlers.add(new BroadcastActionHandler());
        this.schemaHandlers.add(new RoomDrawActionHandler());
        this.schemaHandlers.add(new m());
        com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class, this);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public boolean canHandle(Uri uri) {
        if (uri.isOpaque()) {
            return false;
        }
        Iterator<com.bytedance.android.livesdk.schema.interfaces.d> it = this.schemaHandlers.iterator();
        while (it.hasNext()) {
            if (((com.bytedance.android.livesdk.schema.interfaces.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.schema.interfaces.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).canHandle(uri)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public boolean handle(Context context, Uri uri) {
        return handleSchema((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, true, null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public boolean handle(Context context, String str) {
        return handleSchema((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Uri.parse(str), true, null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public boolean handleWithoutHost(Context context, String str) {
        return handleSchema((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Uri.parse(str), false, null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public boolean handleFromHost(Context context, String str, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!z) {
            if (!DEFAULT_SCHEMA_HOST.equals(Uri.parse(str).getQueryParameter("host"))) {
                return false;
            }
        }
        return handleWithoutHost(context2, str);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public com.bytedance.android.livesdk.schema.interfaces.d getHandler(Uri uri) {
        Iterator<com.bytedance.android.livesdk.schema.interfaces.d> it = this.schemaHandlers.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.schema.interfaces.d dVar = (com.bytedance.android.livesdk.schema.interfaces.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.schema.interfaces.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (dVar.canHandle(uri)) {
                return dVar;
            }
        }
        return null;
    }

    private boolean handleSchema(Context context, Uri uri, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        BaseSchemaModel baseSchemaModel;
        Exception e;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor.a();
        if (uri.isOpaque()) {
            com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor.a(a.a.a, g.b.c, "非法URI", uri.toString(), TAG);
            return false;
        }
        if (SchemaInterceptHandler.a(uri)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (e.a.a.a.a_.a.a(context2, intent)) {
                intent.putExtra(AppConstants.KEY_OPEN_URL, uri.toString());
                ZeusTransformUtils.startActivity(context2, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return true;
        }
        if ((TextUtils.equals(uri.getScheme(), HttpHost.DEFAULT_SCHEME_NAME) || TextUtils.equals(uri.getScheme(), "https")) && z) {
            if (com.bytedance.android.live.m.e.a(IBrowserService.class) == null) {
                ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openLiveBrowser(context2, uri.toString());
                return true;
            }
            com.bytedance.android.live.browser.webview.c buildFullScreenWebPage = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).buildFullScreenWebPage(context2, uri.toString());
            try {
                String queryParameter = uri.getQueryParameter(AppConstants.BUNDLE_REQUEST_CODE);
                Objects.requireNonNull(queryParameter);
                com.bytedance.android.live.browser.webview.c a2 = buildFullScreenWebPage.a(Integer.parseInt((String) ZeusTransformUtils.preCheckCast(queryParameter, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                String queryParameter2 = uri.getQueryParameter(AppConstants.BUNDLE_SHOW_BACK);
                Objects.requireNonNull(queryParameter2);
                com.bytedance.android.live.browser.webview.c f = a2.f(bg.c((String) ZeusTransformUtils.preCheckCast(queryParameter2, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == 1);
                String queryParameter3 = uri.getQueryParameter(AppConstants.BUNDLE_ENABLE_SHARE);
                Objects.requireNonNull(queryParameter3);
                com.bytedance.android.live.browser.webview.c g = glide.g(bg.c((String) ZeusTransformUtils.preCheckCast(queryParameter3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == 1);
                String queryParameter4 = uri.getQueryParameter(AppConstants.BUNDLE_HIDE_NAV_BAR);
                Objects.requireNonNull(queryParameter4);
                com.bytedance.android.live.browser.webview.c b = g.b(bg.c((String) ZeusTransformUtils.preCheckCast(queryParameter4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == 1);
                String queryParameter5 = uri.getQueryParameter(AppConstants.BUNDLE_HIDE_STATUS_BAR);
                Objects.requireNonNull(queryParameter5);
                b.d(bg.c((String) ZeusTransformUtils.preCheckCast(queryParameter5, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == 1);
            } catch (Exception unused) {
            }
            buildFullScreenWebPage.a();
            return true;
        }
        com.bytedance.android.livesdk.schema.interfaces.d handler = getHandler(uri);
        if (handler == null) {
            return z && TTLiveSDKContext.getHostService().f().handleSchema(context2, uri.toString(), new Bundle());
        }
        if (ZeusTransformUtils.instanceOf(handler, com.bytedance.android.livesdk.schema.interfaces.a.class)) {
            return ((com.bytedance.android.livesdk.schema.interfaces.a) ZeusTransformUtils.preCheckCast(handler, com.bytedance.android.livesdk.schema.interfaces.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(context2, uri, onDismissListener2);
        }
        try {
            baseSchemaModel = (BaseSchemaModel) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson(new JSONObject(getQueryParamsMap(uri)).toString(), (Class) ZeusTransformUtils.preCheckCast(((ParameterizedType) ZeusTransformUtils.preCheckCast(handler.getClass().getGenericInterfaces()[0], ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getActualTypeArguments()[0], Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BaseSchemaModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e2) {
            baseSchemaModel = null;
            e = e2;
        }
        try {
            com.bytedance.android.live.core.b_.a.c(TAG, "schema: " + baseSchemaModel.toString());
        } catch (Exception e3) {
            e = e3;
            com.bytedance.android.live.core.b_.a.b(TAG, e);
            return handler.handle(context2, uri, baseSchemaModel);
        }
        return handler.handle(context2, uri, baseSchemaModel);
    }

    public static Map<String, Object> getQueryParamsMap(Uri uri) throws UnsupportedEncodingException {
        String str;
        if (uri == null) {
            return Collections.EMPTY_MAP;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null || encodedQuery.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : encodedQuery.split("&")) {
            String[] split = str2.split("=");
            StringBuilder sb = new StringBuilder();
            if (split.length == 2) {
                str = split[0];
                sb.append(split[1]);
            } else {
                str = "";
            }
            if (split.length > 2) {
                str = split[0];
                for (int i = 1; i < split.length; i++) {
                    sb.append(split[i]);
                    sb.append("=");
                }
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(str, Uri.decode(sb.toString()));
            }
        }
        return hashMap;
    }

    private String getUriWithNoParam(Uri uri, Set<String> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        Iterator<String> it = queryParameterNames.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!set2.contains(str)) {
                clearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        return clearQuery.build().toString();
    }

    private String getHeaderString() {
        com.bytedance.android.livesdk.account.a.b bVar = (com.bytedance.android.livesdk.account.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.account.a.b.class), com.bytedance.android.livesdk.account.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Authorization", "Bearer " + bVar.getAccessToken());
        } catch (JSONException unused) {
        }
        try {
            jSONObject.put("OpenId", bVar.getOpenId());
        } catch (JSONException unused2) {
        }
        try {
            jSONObject.put("ClientKey", BDLiveSdk.getAppInfo().clientKey());
        } catch (JSONException unused3) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public boolean openRoom(Context context, c.a aVar) {
        return this.roomActionHandler.handleEnterRoom((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aVar);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public boolean showUserProfile(String str, Context context) {
        return this.userProfileActionHandler.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, null, null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.b
    public boolean showUserProfile(String str, String str2, Map<String, String> map, Context context) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.userProfileActionHandler.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, str2, map2);
    }

    public void postReportReason(long j, String str, long j2, String str2) {
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).postReportReasons(j, str, j2, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.schema.-$$Lambda$LiveActionHandlerImpl$hBxRyTIdH7qb6H6d-91_IvfLU1k
            public final void accept(Object obj) {
                LiveActionHandlerImpl.lambda$postReportReason$0((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.schema.-$$Lambda$LiveActionHandlerImpl$9x-3Rnw5otAFQAjxmEyzQ-Cd1EM
            public final void accept(Object obj) {
                LiveActionHandlerImpl.lambda$postReportReason$1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$postReportReason$0(com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (dVar == null || dVar.data == null || TextUtils.isEmpty(((ReportCommitData) ZeusTransformUtils.preCheckCast(dVar.data, ReportCommitData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).desc)) {
            return;
        }
        au.a(((ReportCommitData) ZeusTransformUtils.preCheckCast(dVar.data, ReportCommitData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).desc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$postReportReason$1(Throwable th) throws Exception {
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
            Logger.throwException(th);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements g.b<com.bytedance.android.livesdk.schema.interfaces.b> {
        public g.b.a<com.bytedance.android.livesdk.schema.interfaces.b> setup(g.b.a<com.bytedance.android.livesdk.schema.interfaces.b> aVar) {
            return aVar.a(new LiveActionHandlerImpl()).a();
        }
    }
}

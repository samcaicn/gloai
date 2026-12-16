package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.schema.model.CjWithdrawSchemaModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.Lists;
import com.google.gson.reflect.TypeToken;
import com.ss.android.common.applog.AppLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: CjWithdrawSchemaHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements com.bytedance.android.livesdk.schema.interfaces.d<CjWithdrawSchemaModel> {
    private List<String> a = new ArrayList();

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public /* synthetic */ boolean handle(Context context, Uri uri, CjWithdrawSchemaModel cjWithdrawSchemaModel) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, (CjWithdrawSchemaModel) ZeusTransformUtils.preCheckCast(cjWithdrawSchemaModel, CjWithdrawSchemaModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public d() {
        List _cj_schema_risk_info_hosts = LiveInitSettingKeys.get_CJ_SCHEMA_RISK_INFO_HOSTS();
        if (Lists.isEmpty(_cj_schema_risk_info_hosts)) {
            this.a.add("snssdk.com");
        } else {
            this.a.addAll(_cj_schema_risk_info_hosts);
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        return TextUtils.equals("cjpay", uri.getHost());
    }

    public boolean a(Context context, Uri uri, CjWithdrawSchemaModel cjWithdrawSchemaModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String queryParameter = uri.getQueryParameter("url");
        String queryParameter2 = uri.getQueryParameter(AppConstants.BUNDLE_TITLE);
        String queryParameter3 = uri.getQueryParameter("tag");
        String queryParameter4 = uri.getQueryParameter(AppConstants.BUNDLE_HIDE_STATUS_BAR);
        if (TextUtils.isEmpty(queryParameter4)) {
            queryParameter4 = Room.USER_FROM_TIMELINE;
        }
        String str = queryParameter4;
        String a = a(queryParameter3, queryParameter);
        String queryParameter5 = uri.getQueryParameter(AppConstants.BUNDLE_STATUS_BAR_TEXT_COLOR);
        try {
            a = a(uri, a);
        } catch (Throwable unused) {
        }
        ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openCJWithdrawCacheDesk(context2, a, queryParameter2, str, queryParameter5);
        return true;
    }

    private String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        Uri.Builder buildUpon = Uri.parse(str2).buildUpon();
        buildUpon.appendQueryParameter("tag", str);
        return buildUpon.build().toString();
    }

    private String a(Uri uri, String str) {
        if (!b(uri, str)) {
            return str;
        }
        String queryParameter = uri.getQueryParameter("risk_data");
        if (TextUtils.isEmpty(queryParameter)) {
            return str;
        }
        return c(str, a((Map<String, String>) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(new String(b(queryParameter)), new TypeToken<HashMap<String, String>>() { // from class: com.bytedance.android.livesdk.schema.d.1
        }.getType()), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    private boolean b(Uri uri, String str) {
        if (uri == null || str == null || str.contains("risk_info") || TextUtils.isEmpty(uri.getQueryParameter("risk_data"))) {
            return false;
        }
        String host = Uri.parse(str).getHost();
        Iterator<String> it = this.a.iterator();
        while (it.hasNext()) {
            if (b(host, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return true;
            }
        }
        return false;
    }

    private static boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || str.length() < str2.length() || !str.endsWith(str2)) {
            return false;
        }
        if (str2.equals(str)) {
            return true;
        }
        int indexOf = str.indexOf(str2);
        return indexOf > 0 && str.charAt(indexOf - 1) == '.';
    }

    private String c(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        buildUpon.appendQueryParameter("risk_info", str2);
        return buildUpon.build().toString();
    }

    private String a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return "";
        }
        map2.put(Api.KEY_VERSION_CODE, ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getVersionCode());
        map2.put("user_agent", a());
        map2.put("app_name", ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appName());
        map2.put("did", ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getServerDeviceId());
        map2.put(Api.KEY_CHANNEL, ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel());
        map2.put("device_platform", "android");
        map2.put("device_type", Build.MODEL);
        map2.put("os_version", Build.VERSION.RELEASE);
        map2.put(Api.KEY_AID, String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appId()));
        map2.put("iid", AppLog.getInstallId());
        return a(GsonHelper.get().toJson(map2));
    }

    private String a() {
        String str;
        try {
            str = System.getProperty("http.agent");
        } catch (Throwable unused) {
            str = "";
        }
        return str == null ? "" : str;
    }

    private static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : new String(Base64.encode(str.getBytes(), 11)).replace('+', '-').replace('/', '_').replaceAll("=", "");
    }

    private static byte[] b(String str) {
        String replace = str.replace('-', '+').replace('_', '/');
        int length = replace.length() % 4;
        if (length > 0) {
            replace = replace + "====".substring(length);
        }
        return Base64.decode(replace, 11);
    }
}

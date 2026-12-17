package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ax;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: WebViewActionHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o extends a implements com.bytedance.android.livesdk.schema.interfaces.a<BaseSchemaModel> {
    private DialogInterface.OnDismissListener a = null;

    public boolean canHandle(Uri uri) {
        return TextUtils.equals("webcast_webview", uri.getHost()) || f(uri);
    }

    public boolean handle(Context context, Uri uri, BaseSchemaModel baseSchemaModel) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, (DialogInterface.OnDismissListener) null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.a
    public boolean a(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String c = c(uri);
        if (StringUtils.isEmpty(c)) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("type");
        if (queryParameter == null) {
            queryParameter = "";
        }
        queryParameter.hashCode();
        if (queryParameter.equals("popup")) {
            this.a = onDismissListener2;
            return a(context2, uri);
        }
        if (queryParameter.equals("in_room_screen")) {
            return d(uri);
        }
        return a(c, context2, uri);
    }

    @Override // com.bytedance.android.livesdk.schema.a, com.bytedance.android.livesdk.schema.interfaces.IWebViewActionHandler
    public com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a(Uri uri) {
        String c = c(uri);
        if (uri == null || StringUtils.isEmpty(c)) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("type");
        if (queryParameter == null) {
            queryParameter = "";
        }
        char c2 = 65535;
        int hashCode = queryParameter.hashCode();
        if (hashCode != 106852524) {
            if (hashCode == 110066619 && queryParameter.equals("fullscreen")) {
                c2 = 1;
            }
        } else if (queryParameter.equals("popup")) {
            c2 = 0;
        }
        if (c2 != 0) {
            return null;
        }
        if (TextUtils.equals("bottom", uri.getQueryParameter("gravity"))) {
            return a(c, uri);
        }
        return b(c, uri);
    }

    @Override // com.bytedance.android.livesdk.schema.a
    public boolean a(Context context, com.bytedance.android.livesdk.LiveDialogFragment hVar) {
        return b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), hVar);
    }

    @Override // com.bytedance.android.livesdk.schema.a
    public boolean a(Context context, Uri uri, Context context2) {
        return b((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.bytedance.android.livesdk.LiveDialogFragment) a(uri));
    }

    private boolean d(Uri uri) {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.commonpop.b(uri, false));
        return true;
    }

    public static boolean b(Context context, com.bytedance.android.livesdk.LiveDialogFragment hVar) {
        return com.bytedance.android.livesdk.i.a(hVar, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public String c(Uri uri) {
        Uri e = e(uri);
        if (e == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter(AppConstants.BUNDLE_STATUS_BAR_HEIGHT);
        if (!StringUtils.isEmpty(queryParameter)) {
            e = e.buildUpon().appendQueryParameter(AppConstants.BUNDLE_STATUS_BAR_HEIGHT, queryParameter).build();
        }
        String queryParameter2 = uri.getQueryParameter("web_bg_color");
        if (StringUtils.isEmpty(e.getQueryParameter("web_bg_color")) && !StringUtils.isEmpty(queryParameter2)) {
            e = e.buildUpon().appendQueryParameter("web_bg_color", queryParameter2).build();
        }
        return e.toString();
    }

    private Uri e(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (StringUtils.isEmpty(queryParameter)) {
            return null;
        }
        return Uri.parse(queryParameter);
    }

    public com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a(String str, Uri uri) {
        com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a = c(str, uri).a(com.bytedance.android.live.i.b.a.c(str, uri, (Bundle) null));
        a.setOnDismissListener(this.a);
        return a;
    }

    public com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment b(String str, Uri uri) {
        return c(str, uri).a(com.bytedance.android.live.i.b.a.a(str, uri, (Bundle) null));
    }

    public boolean a(String str, Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.bytedance.android.live.m.e.a(IBrowserService.class) == null) {
            ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openLiveBrowser(context2, str);
            return true;
        }
        com.bytedance.android.live.i.c.d b = com.bytedance.android.live.i.b.a.b(str, uri, (Bundle) null);
        if (b != null && b.j() != null) {
            b.j().k(true);
        }
        if (b != null) {
            b.b(b(uri));
        }
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).buildFullScreenWebPage(context2, str).a(b);
        return true;
    }

    private com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder c(String str, Uri uri) {
        if (a(uri, "use_host", 0) == 1) {
            return ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).buildHostWebDialog(str);
        }
        return ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).buildWebDialog(str);
    }

    private boolean f(Uri uri) {
        if (uri == null) {
            return false;
        }
        if (g(uri)) {
            return true;
        }
        return g(e(uri));
    }

    private boolean g(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals(ax.a(uri, "__live_platform__", ""), AppConstants.SCHEME_WEBCAST);
    }
}

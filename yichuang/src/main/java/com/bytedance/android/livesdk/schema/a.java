package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.schema.interfaces.IWebViewActionHandler;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Objects;

/* compiled from: BaseHybridHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements IWebViewActionHandler {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IWebViewActionHandler
    public com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a(Uri uri) {
        return null;
    }

    public boolean a(Context context, com.bytedance.android.livesdk.LiveDialogFragment hVar) {
        return false;
    }

    public boolean a(Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.a.a(context2, a(uri, "is_will_finish", 0) == 1), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.live.core.b_.a.c("BaseHybridHandler", "当前有效的activity为: " + context3);
        if (!b(uri) || ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showHybridDialogWithListener(context3, uri, new com.bytedance.android.annie.a.e.a(), (DialogInterface.OnDismissListener) null) == null) {
            return a(context2, uri, context3);
        }
        return true;
    }

    public boolean a(Context context, Uri uri, Context context2) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.bytedance.android.livesdk.LiveDialogFragment) a(uri));
    }

    public static int a(Uri uri, String str, int i) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            Objects.requireNonNull(queryParameter);
            return Integer.parseInt((String) ZeusTransformUtils.preCheckCast(queryParameter, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (Exception unused) {
            return i;
        }
    }

    public boolean b(Uri uri) {
        String queryParameter = uri.getQueryParameter("engine_type");
        if (TextUtils.equals(queryParameter, "old")) {
            return false;
        }
        if (TextUtils.equals(queryParameter, "new")) {
            return true;
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_ANNIE_CONTAINER.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }
}

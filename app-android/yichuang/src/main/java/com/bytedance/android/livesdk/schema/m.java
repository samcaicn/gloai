package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.schema.model.ThirdAppSchemaModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ThirdAppSchemaHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m implements com.bytedance.android.livesdk.schema.interfaces.d<ThirdAppSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public /* synthetic */ boolean handle(Context context, Uri uri, ThirdAppSchemaModel thirdAppSchemaModel) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, (ThirdAppSchemaModel) ZeusTransformUtils.preCheckCast(thirdAppSchemaModel, ThirdAppSchemaModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        String host = uri.getHost();
        return TextUtils.equals("webcast_open_third_app", host) || TextUtils.equals("webcast_open_mall", host) || TextUtils.equals("webcast_return_third_app", host);
    }

    public boolean a(Context context, Uri uri, ThirdAppSchemaModel thirdAppSchemaModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null && uri != null) {
            if (TextUtils.equals("webcast_open_third_app", uri.getHost())) {
                return a(context2, uri);
            }
            if (TextUtils.equals("webcast_open_mall", uri.getHost())) {
                return b(context2, uri);
            }
        }
        return false;
    }

    private boolean a(Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String queryParameter = uri.getQueryParameter("pkg_name_android");
        boolean equals = "1".equals(uri.getQueryParameter("open_mall"));
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        if (equals && !e.a.a.a.a.a.a(context2, queryParameter)) {
            a(context2, queryParameter);
            return true;
        }
        return b(context2, queryParameter);
    }

    private boolean b(Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String queryParameter = uri.getQueryParameter("pkg_name_android");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        a(context2, queryParameter);
        return false;
    }

    private boolean b(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            ZeusTransformUtils.startActivity(context2, context2.getPackageManager().getLaunchIntentForPackage(str), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return true;
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.b("ThirdAppSchemaHandler", e);
            return false;
        }
    }

    public static void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
        intent.addFlags(268435456);
        ZeusTransformUtils.startActivity(context2, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}

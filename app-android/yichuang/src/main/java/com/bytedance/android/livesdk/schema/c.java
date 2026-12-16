package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.schema.model.CjH5ModalSchemaModel;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CJH5ModalViewActionHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements com.bytedance.android.livesdk.schema.interfaces.d<CjH5ModalSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public /* synthetic */ boolean handle(Context context, Uri uri, CjH5ModalSchemaModel cjH5ModalSchemaModel) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, (CjH5ModalSchemaModel) ZeusTransformUtils.preCheckCast(cjH5ModalSchemaModel, CjH5ModalSchemaModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        return TextUtils.equals("webcast_cj_modal_webview", uri.getHost());
    }

    public boolean a(Context context, Uri uri, CjH5ModalSchemaModel cjH5ModalSchemaModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String queryParameter = uri.getQueryParameter("url");
        String queryParameter2 = uri.getQueryParameter("tag");
        if (StringUtils.isEmpty(queryParameter)) {
            return false;
        }
        String a = a(queryParameter2, queryParameter);
        String queryParameter3 = uri.getQueryParameter("web_bg_color");
        if (TextUtils.isEmpty(queryParameter3)) {
            queryParameter3 = "#01000000";
        }
        String str = queryParameter3;
        String queryParameter4 = uri.getQueryParameter("web_screen_type");
        ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openH5ModalView(context2, a, bg.c(queryParameter4), uri.getBooleanQueryParameter("web_enable_animation", false), str, 1);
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
}

package com.bytedance.android.livesdk.schema;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: OpenDouyinActionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ&\u0010\f\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/schema/OpenDouyinActionHandler;", "Lcom/bytedance/android/livesdk/schema/interfaces/ISchemaHandler;", "Lcom/bytedance/android/livesdk/schema/interfaces/BaseSchemaModel;", "()V", "canHandle", "", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "goToMarket", "", "context", "Landroid/content/Context;", "handle", "model", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.schema.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class OpenDouyinActionHandler implements com.bytedance.android.livesdk.schema.interfaces.d<BaseSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        if (uri != null) {
            return kotlin.jvm.internal.l.a(uri.getScheme(), "snssdk1128");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean handle(Context context, Uri uri, BaseSchemaModel model) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uri == null || context2 == null) {
            return false;
        }
        if (context2.getPackageManager().getLaunchIntentForPackage("com.ss.android.ugc.aweme") != null) {
            Intent intent = new Intent();
            intent.setData(uri);
            intent.setFlags(268435456);
            ZeusTransformUtils.startActivity(context2, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return true;
        }
        a(context2);
        return true;
    }

    public final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(context2, "context");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.ss.android.ugc.aweme"));
            intent.addFlags(268435456);
            ZeusTransformUtils.startActivity(context2, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
            au.a("您的手机没有安装Android应用市场", 0);
        }
    }
}

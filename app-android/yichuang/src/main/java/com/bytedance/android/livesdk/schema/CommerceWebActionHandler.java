package com.bytedance.android.livesdk.schema;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: CommerceWebActionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/schema/CommerceWebActionHandler;", "Lcom/bytedance/android/livesdk/schema/WebViewActionHandler;", "()V", "canHandle", "", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "createPopupFragment", "Lcom/bytedance/android/live/browser/webview/fragment/BaseWebDialogFragment;", "handle", "context", "Landroid/content/Context;", "model", "Lcom/bytedance/android/livesdk/schema/interfaces/BaseSchemaModel;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.schema.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class CommerceWebActionHandler extends o {
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (kotlin.jvm.internal.l.a(r4 != null ? r4.getScheme() : null, "https") != false) goto L12;
     */
    @Override // com.bytedance.android.livesdk.schema.o, com.bytedance.android.livesdk.schema.interfaces.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean canHandle(android.net.Uri r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            java.lang.String r1 = r4.getScheme()
            goto L9
        L8:
            r1 = r0
        L9:
            java.lang.String r2 = "http"
            boolean r1 = kotlin.jvm.internal.l.a(r1, r2)
            if (r1 != 0) goto L1f
            if (r4 == 0) goto L17
            java.lang.String r0 = r4.getScheme()
        L17:
            java.lang.String r1 = "https"
            boolean r0 = kotlin.jvm.internal.l.a(r0, r1)
            if (r0 == 0) goto L2f
        L1f:
            java.lang.String r0 = "is_commerce_url"
            java.lang.String r4 = r4.getQueryParameter(r0)
            java.lang.String r0 = "1"
            boolean r4 = kotlin.jvm.internal.l.a(r4, r0)
            if (r4 == 0) goto L2f
            r4 = 1
            goto L30
        L2f:
            r4 = 0
        L30:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.CommerceWebActionHandler.canHandle(android.net.Uri):boolean");
    }

    @Override // com.bytedance.android.livesdk.schema.o, com.bytedance.android.livesdk.schema.interfaces.d
    public boolean handle(Context context, Uri uri, BaseSchemaModel model) {
        Dialog dialog;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uri == null) {
            return false;
        }
        com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a2 = a(uri);
        if (a2 != null && (dialog = a2.getDialog()) != null) {
            dialog.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(a.a, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (o.b(context2, (com.bytedance.android.livesdk.LiveDialogFragment) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.LiveDialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return true;
        }
        return a(uri.toString(), context2, uri);
    }

    /* compiled from: CommerceWebActionHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.schema.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements DialogInterface.OnDismissListener {
        public static final a a = new a();

        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ((IHostCommerceServiceLive) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostCommerceServiceLive.class), IHostCommerceServiceLive.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onWebViewDismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.schema.o, com.bytedance.android.livesdk.schema.a, com.bytedance.android.livesdk.schema.interfaces.IWebViewActionHandler
    public com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a(Uri uri) {
        String str;
        if (uri == null || (str = uri.getQueryParameter("type")) == null) {
            str = "";
        }
        if (str.hashCode() != 106852524 || !str.equals("popup")) {
            return null;
        }
        if (uri == null) {
            kotlin.jvm.internal.l.a();
        }
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("bottom", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(uri.getQueryParameter("gravity"), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return a(uri.toString(), uri);
        }
        return b(uri.toString(), uri);
    }
}

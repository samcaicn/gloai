package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.utils.LynxSafeDomainUtil;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Objects;
import org.json.JSONObject;

/* compiled from: LynxSchemaHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends a implements com.bytedance.android.livesdk.schema.interfaces.d<BaseSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        return TextUtils.equals("webcast_lynxview", uri.getHost());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
    
        if (r0.equals("") == false) goto L14;
     */
    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handle(android.content.Context r6, android.net.Uri r7, com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel r8) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r8 = android.content.Context.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r8, r0)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r8 = r5.c(r7)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r8)
            r1 = 0
            if (r0 == 0) goto L16
            return r1
        L16:
            boolean r0 = r5.b(r8)
            if (r0 != 0) goto L2f
            com.bytedance.android.live.core.c.a$a r6 = com.bytedance.android.live.core.c.a.a.d
            com.bytedance.android.live.core.c.g$b r0 = com.bytedance.android.live.core.c.g.b.l
            java.lang.String r7 = r7.toString()
            java.lang.String r2 = "非法URL"
            java.lang.String r3 = "LynxSchemaHandler"
            com.bytedance.android.live.core.c.g.a(r6, r0, r2, r7, r3)
            r5.a(r8)
            return r1
        L2f:
            java.lang.String r0 = "type"
            java.lang.String r0 = r7.getQueryParameter(r0)
            java.lang.String r2 = ""
            if (r0 != 0) goto L3a
            r0 = r2
        L3a:
            r0.hashCode()
            r3 = -1
            int r4 = r0.hashCode()
            switch(r4) {
                case 0: goto L68;
                case 106852524: goto L5d;
                case 110066619: goto L52;
                case 616725558: goto L47;
                default: goto L45;
            }
        L45:
            r1 = -1
            goto L6f
        L47:
            java.lang.String r1 = "in_room_screen"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L50
            goto L45
        L50:
            r1 = 3
            goto L6f
        L52:
            java.lang.String r1 = "fullscreen"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5b
            goto L45
        L5b:
            r1 = 2
            goto L6f
        L5d:
            java.lang.String r1 = "popup"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L66
            goto L45
        L66:
            r1 = 1
            goto L6f
        L68:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            goto L45
        L6f:
            switch(r1) {
                case 0: goto L81;
                case 1: goto L7c;
                case 2: goto L81;
                case 3: goto L77;
                default: goto L72;
            }
        L72:
            boolean r6 = r5.a(r8, r6, r7)
            return r6
        L77:
            boolean r6 = r5.d(r7)
            return r6
        L7c:
            boolean r6 = r5.a(r6, r7)
            return r6
        L81:
            boolean r6 = r5.a(r8, r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.i.handle(android.content.Context, android.net.Uri, com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel):boolean");
    }

    private void a(String str) {
        LynxSafeDomainUtil.a.b(str);
    }

    private boolean b(String str) {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_WEBVIEW_DEBUG_ENABLE.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            return true;
        }
        return LynxSafeDomainUtil.a.a(str);
    }

    @Override // com.bytedance.android.livesdk.schema.a, com.bytedance.android.livesdk.schema.interfaces.IWebViewActionHandler
    public com.bytedance.android.live.browser.webview.b.d a(Uri uri) {
        String c = c(uri);
        if (StringUtils.isEmpty(c)) {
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
    public boolean a(Context context, com.bytedance.android.livesdk.h hVar) {
        return b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), hVar);
    }

    public static boolean b(Context context, com.bytedance.android.livesdk.h hVar) {
        FragmentActivity fragmentActivity;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || hVar == null || (fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b(context2), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return false;
        }
        com.bytedance.android.livesdk.h.show(fragmentActivity, hVar);
        return true;
    }

    private String c(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (StringUtils.isEmpty(queryParameter)) {
            return null;
        }
        Uri parse = Uri.parse(queryParameter);
        String queryParameter2 = uri.getQueryParameter(AppConstants.BUNDLE_STATUS_BAR_HEIGHT);
        if (!StringUtils.isEmpty(queryParameter2)) {
            parse = parse.buildUpon().appendQueryParameter(AppConstants.BUNDLE_STATUS_BAR_HEIGHT, queryParameter2).build();
        }
        return parse.toString();
    }

    private com.bytedance.android.live.browser.webview.b.d a(String str, Uri uri) {
        return ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).buildLynxDialog(str, a(uri, "fallback_url"), (JSONObject) null).m(a(uri, AppConstants.ARG_ABANDON_COORDINATE, 0) == 1).a(com.bytedance.android.live.i.b.a.e(str, uri, (Bundle) null));
    }

    private boolean d(Uri uri) {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.commonpop.b(uri, true));
        return true;
    }

    private com.bytedance.android.live.browser.webview.b.d b(String str, Uri uri) {
        return ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).buildLynxDialog(str, a(uri, "fallback_url"), (JSONObject) null).m(a(uri, AppConstants.ARG_ABANDON_COORDINATE, 0) == 1).a(com.bytedance.android.live.i.b.a.d(str, uri, (Bundle) null));
    }

    private boolean a(String str, Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.live.browser.g.g.a();
        Parcelable b = com.bytedance.android.live.i.b.a.b(str, uri, (Bundle) null, (com.bytedance.android.live.i.a.a.a) null);
        if (b != null && b.f() != null) {
            b.f().k(true);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_lynx_vo", b);
        bundle.putParcelable("hybrid_pop_vo", b.f());
        bundle.putString(AppConstants.BUNDLE_FALLBACK_URL, b.a());
        bundle.putString(AppConstants.BUNDLE_ORIGINAL_SCHEME, uri == null ? "" : uri.toString());
        bundle.putBoolean(AppConstants.ARG_ABANDON_COORDINATE, b.e());
        boolean b2 = b(uri);
        bundle.putBoolean("use_annie", b2);
        com.bytedance.android.live.core.c.c.a(b2 ? "annie" : "lynx", "", str, "LynxSchemaHandler#handleFullScreen()");
        ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openLiveLynx(str, bundle, context2);
        return true;
    }

    private static String a(Uri uri, String str) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            Objects.requireNonNull(queryParameter);
            return String.valueOf(queryParameter);
        } catch (Exception unused) {
            return "";
        }
    }
}

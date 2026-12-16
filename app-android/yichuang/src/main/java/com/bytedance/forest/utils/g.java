package com.bytedance.forest.utils;

import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.forest.model.DynamicType;
import com.bytedance.forest.model.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: UriParser.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003\u001a\u0014\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00032\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"appendExtraPart", "Landroid/net/Uri$Builder;", "sourceUri", "Landroid/net/Uri;", "parseUriParams", "", "Lcom/bytedance/forest/model/Request;", AppConstants.BUNDLE_URI, "safeGetQueryParameter", "", Api.KEY_ENCRYPT_RESP_KEY, "forest_noasanRelease"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class g {
    public static final String a(Uri uri, String str) {
        l.d(uri, "$this$safeGetQueryParameter");
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        try {
            return uri.getQueryParameter(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Uri.Builder a(Uri.Builder builder, Uri uri) {
        l.d(builder, "$this$appendExtraPart");
        if (uri != null) {
            builder.encodedQuery(uri.getEncodedQuery());
        }
        return builder;
    }

    public static final void a(Request request, Uri uri) {
        Integer c;
        l.d(request, "$this$parseUriParams");
        l.d(uri, AppConstants.BUNDLE_URI);
        String a = a(uri, "only_online");
        if (a != null) {
            request.h(l.a(a, "1"));
        }
        String a2 = a(uri, "wait_gecko_update");
        if (a2 == null) {
            request.a(request.getD() || l.a(a2, "1"));
            return;
        }
        String a3 = a(uri, "dynamic");
        if (a3 == null || (c = n.c(a3)) == null) {
            return;
        }
        request.a(DynamicType.a.a(((Number) ZeusTransformUtils.preCheckCast(c, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
    }
}

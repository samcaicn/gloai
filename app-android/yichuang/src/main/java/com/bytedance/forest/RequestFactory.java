package com.bytedance.forest;

import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.utils.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: RequestFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u000e"}, d2 = {"Lcom/bytedance/forest/RequestFactory;", "", "()V", "buildRequest", "Lcom/bytedance/forest/model/Request;", "url", "", "forest", "Lcom/bytedance/forest/Forest;", Api.COL_PARAM, "Lcom/bytedance/forest/model/RequestParams;", "async", "", "createRequestFromParams", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RequestFactory {
    public static final RequestFactory a = new RequestFactory();

    private RequestFactory() {
    }

    public final Request a(String str, Forest forest, RequestParams requestParams, boolean z) {
        Object f;
        l.d(str, "url");
        l.d(forest, "forest");
        l.d(requestParams, Api.COL_PARAM);
        try {
            o.a aVar = o.a;
            f = o.f(Uri.parse(str));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        Uri build = new Uri.Builder().build();
        if (o.b(f)) {
            f = build;
        }
        Uri uri = (Uri) ZeusTransformUtils.preCheckCast(f, Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Request a2 = a(str, requestParams, forest);
        a2.m(z);
        GeckoXAdapter c = forest.getC();
        l.b(uri, AppConstants.BUNDLE_URI);
        if (c.a(uri, str, a2)) {
            g.a(a2, uri);
        }
        return a2;
    }

    private final Request a(String str, RequestParams requestParams, Forest forest) {
        Request request = new Request(str);
        GeckoModel b = request.getB();
        String d = requestParams.getD();
        if (d == null) {
            d = "";
        }
        b.c(d);
        GeckoModel b2 = request.getB();
        String c = requestParams.getC();
        b2.b(c != null ? c : "");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(requestParams.getB(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
            request.getB().a(forest.getE().getG().getD());
        }
        request.a(requestParams.getE());
        request.b(requestParams.getJ());
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(requestParams.a(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            request.r().add((FetcherType) ZeusTransformUtils.preCheckCast(it.next(), FetcherType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        request.d(requestParams.getH());
        request.e(requestParams.getI());
        request.c(requestParams.getG());
        request.a(requestParams.getL());
        request.h(requestParams.getK());
        request.a(requestParams.getP());
        request.a(requestParams.getResourceScene());
        request.a(requestParams.q());
        Boolean o = requestParams.getO();
        request.l(o != null ? o.booleanValue() : forest.getE().getE());
        Boolean n = requestParams.getN();
        request.k(n != null ? n.booleanValue() : forest.getE().getD());
        Boolean m = requestParams.getM();
        request.j(m != null ? m.booleanValue() : forest.getE().getC());
        request.g(requestParams.getF());
        return request;
    }
}

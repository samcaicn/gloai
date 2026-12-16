package com.bytedance.forest.interceptor;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LogUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GlobalInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\tJ\u000e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/forest/interceptor/GlobalInterceptor;", "", "()V", "TAG", "", "interceptorLists", "", "Lcom/bytedance/forest/interceptor/ForestInterceptor;", "monitorLists", "Lcom/bytedance/forest/interceptor/ForestMonitor;", "onFetchFinished", "", "response", "Lcom/bytedance/forest/model/Response;", "onFetchFinished$forest_noasanRelease", "onFetchStart", "url", "requestParams", "Lcom/bytedance/forest/model/RequestParams;", "onFetchStart$forest_noasanRelease", "onRequestCreated", "request", "Lcom/bytedance/forest/model/Request;", "onRequestCreated$forest_noasanRelease", "registerHook", "interceptor", "registerMonitor", "monitor", "unregisterHook", "unregisterMonitor", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class GlobalInterceptor {
    public static final GlobalInterceptor a = new GlobalInterceptor();
    private static final List<ForestMonitor> b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final List<ForestInterceptor> c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private GlobalInterceptor() {
    }

    public final void a(Request request) {
        l.d(request, "request");
        Iterator<ForestInterceptor> it = c.iterator();
        while (it.hasNext()) {
            try {
                ((ForestInterceptor) ZeusTransformUtils.preCheckCast(it.next(), ForestInterceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(request);
            } catch (Throwable th) {
                LogUtils.a.a("GlobalInterceptor", "intercept onLoadStart error", th);
            }
        }
    }

    public final void a(String str, RequestParams requestParams) {
        l.d(str, "url");
        l.d(requestParams, "requestParams");
        Iterator<ForestMonitor> it = b.iterator();
        while (it.hasNext()) {
            try {
                ((ForestMonitor) ZeusTransformUtils.preCheckCast(it.next(), ForestMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, requestParams);
            } catch (Throwable th) {
                LogUtils.a.a("GlobalInterceptor", "monitor onLoadStart error", th);
            }
        }
    }

    public final void a(Response response) {
        l.d(response, "response");
        Iterator<ForestMonitor> it = b.iterator();
        while (it.hasNext()) {
            try {
                ((ForestMonitor) ZeusTransformUtils.preCheckCast(it.next(), ForestMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(response);
            } catch (Throwable th) {
                LogUtils.a.a("GlobalInterceptor", "monitor onLoadFinished error", th);
            }
        }
    }
}

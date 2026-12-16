package com.bytedance.forest;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.forest.delegates.FetchResultReportDelegate;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.geckox.statistic.monitor.MonitorManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: ResourceReporter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jd\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000e0\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\rH\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bJ(\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002JN\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00042 \u0010\u001f\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000e\u0018\u00010\r2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0015\u0010 \u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b!J!\u0010\"\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0000¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/forest/ResourceReporter;", "", "()V", "LOAD_EVENT", "", "LOAD_FAILED_EVENT", "LOAD_TEMPLATE_EVENT", "LOAD_TEMPLATE_FAILED_EVENT", "TAG", "reportDelegates", "", "Lcom/bytedance/forest/delegates/FetchResultReportDelegate;", "assemble", "", "", "resLoaderInfo", "resInfo", "response", "Lcom/bytedance/forest/model/Response;", "resLoadError", "registerReportDelegate", "", "delegate", "report2Component", Api.KEY_V1, Api.COL_CAT, "Lorg/json/JSONObject;", "metrics", "extra", "report2Custom", "eventName", "data", "reportFetchResult", "reportFetchResult$forest_noasanRelease", "reportForestConsume", "e", "", "reportForestConsume$forest_noasanRelease", "unregisterReportDelegate", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.c */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ResourceReporter {
    public static final ResourceReporter a = new ResourceReporter();
    private static final List<FetchResultReportDelegate> b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    /* compiled from: ResourceReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends m implements Function0<ab> {
        final /* synthetic */ Response a;
        final /* synthetic */ Throwable b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Response response, Throwable th) {
            super(0);
            this.a = response;
            this.b = th;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            Request request = this.a.getRequest();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("resource_url", request.getUrl());
            jSONObject.put("source_type", Response.a(this.a, null, 1, null));
            jSONObject.put("load_to_memory", request.getJ());
            jSONObject.put("access_key", request.getB().getAccessKey());
            jSONObject.put(Api.KEY_CHANNEL, request.getB().getChannel());
            jSONObject.put("bundle", request.getB().getBundle());
            jSONObject.put("version", this.a.getVersion());
            jSONObject.put("resource_tag", request.getR());
            String name = request.getC().name();
            if (name == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = name.toLowerCase();
            l.b(lowerCase, "(this as java.lang.String).toLowerCase()");
            jSONObject.put("config_source", lowerCase);
            jSONObject.put("group_id", request.getU());
            jSONObject.put(Api.KEY_SDK_VERSION, "3.2.22");
            Response response = this.a;
            jSONObject.put("memory_source", response.a(response.getOriginFrom()));
            jSONObject.put("data_type", this.a.f());
            JSONObject jSONObject2 = new JSONObject();
            if (this.b != null && MonitorManager.inst().hasInit()) {
                MonitorManager.inst().monitorEvent("forest_resource_consume_error", jSONObject, jSONObject2, null);
            }
            if (MonitorManager.inst().hasInit()) {
                MonitorManager.inst().monitorEvent("forest_resource_consume", jSONObject, jSONObject2, null);
            }
        }
    }

    private ResourceReporter() {
    }

    public static final /* synthetic */ List a(ResourceReporter resourceReporter) {
        return b;
    }

    public static final /* synthetic */ Map a(ResourceReporter resourceReporter, Map map, Map map2, Response response, Map map3) {
        return resourceReporter.a((Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), response, (Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ void a(ResourceReporter resourceReporter, String str, Map map, Map map2, Response response) {
        resourceReporter.a(str, (Map<String, Map<String, Object>>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map<String, ? extends Object>) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), response);
    }

    public final void a(FetchResultReportDelegate fetchResultReportDelegate) {
        FetchResultReportDelegate fetchResultReportDelegate2 = (FetchResultReportDelegate) ZeusTransformUtils.wrapperContextForParams(fetchResultReportDelegate, FetchResultReportDelegate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(fetchResultReportDelegate2, "delegate");
        b.add(fetchResultReportDelegate2);
    }

    /* compiled from: ResourceReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ Response a;

        a(Response response) {
            this.a = response;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String a;
            JSONObject jSONObject;
            Map a2;
            JSONObject jSONObject2;
            JSONObject jSONObject3;
            Request request = this.a.getRequest();
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            map.put("res_loader_name", "forest");
            map.put("res_loader_version", "3.2.22");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            map2.put("res_src", request.getUrl());
            map2.put("gecko_access_key", request.getB().getAccessKey());
            map2.put("gecko_channel", request.getB().getChannel());
            map2.put("gecko_bundle", request.getB().getBundle());
            map2.put("res_version", Long.valueOf(this.a.getVersion()));
            map2.put("res_state", this.a.getIsSucceed() ? "success" : "failed");
            map2.put("gecko_sync_update", Boolean.valueOf(request.getD()));
            map2.put("cdn_cache_enable", Boolean.valueOf(request.getQ()));
            map2.put("load_to_memory", Boolean.valueOf(request.getJ()));
            String name = request.getR().name();
            if (name == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = name.toLowerCase();
            l.b(lowerCase, "(this as java.lang.String).toLowerCase()");
            map2.put("res_scene", lowerCase);
            String name2 = request.getC().name();
            if (name2 == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase2 = name2.toLowerCase();
            l.b(lowerCase2, "(this as java.lang.String).toLowerCase()");
            map2.put("gecko_config_from", lowerCase2);
            map2.put("res_trace_id", request.getU());
            map2.put("is_async", Boolean.valueOf(request.getS()));
            boolean z = this.a.getFrom() == ResourceFrom.MEMORY;
            map2.put("is_memory", Boolean.valueOf(z));
            if (z) {
                Response response = this.a;
                a = response.a(response.getOriginFrom());
            } else {
                a = Response.a(this.a, null, 1, null);
            }
            map2.put("res_from", a);
            String f = this.a.f();
            if (f == null) {
                f = "";
            }
            map2.put("res_type", f);
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(request.r(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String name3 = ((FetcherType) ZeusTransformUtils.preCheckCast(it.next(), FetcherType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).name();
                Locale locale = Locale.getDefault();
                l.b(locale, "Locale.getDefault()");
                if (name3 == null) {
                    throw new u("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase3 = name3.toLowerCase(locale);
                l.b(lowerCase3, "(this as java.lang.String).toLowerCase(locale)");
                collection.add(lowerCase3);
            }
            map2.put("fetcher_list", (List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            try {
                map2.put("res_size", Long.valueOf(((Number) ZeusTransformUtils.preCheckCast(Long.valueOf(new File(this.a.getFilePath()).length()), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue()));
            } catch (Exception e) {
                Integer.valueOf(LogUtils.a.a("ResourceReporter", "get file length error", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            map3.put("net_library_error_code", Integer.valueOf(this.a.getErrorInfo().getC()));
            map3.put("http_status_code", Integer.valueOf(this.a.getErrorInfo().getD()));
            map3.put("res_loader_error_code", Integer.valueOf(this.a.getErrorInfo().getA()));
            map3.put("res_error_msg", this.a.getErrorInfo());
            map3.put("gecko_error_code", Integer.valueOf(this.a.getErrorInfo().getB()));
            map3.put("gecko_error_msg", this.a.getErrorInfo().getF());
            map3.put("builtin_error_msg", this.a.getErrorInfo().getG());
            map3.put("cdn_error_msg", this.a.getErrorInfo().getH());
            map3.put("memory_error", this.a.getErrorInfo().getE());
            if (ResourceReporter.a(ResourceReporter.a).isEmpty()) {
                jSONObject3 = new JSONObject(this.a.b());
                jSONObject = new JSONObject(this.a.getRequest().t());
                map2.putAll(map);
                map2.putAll(map3);
                jSONObject2 = new JSONObject(map2);
                a2 = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                JSONObject jSONObject4 = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                JSONObject jSONObject5 = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a2 = ResourceReporter.a(ResourceReporter.a, map, map2, this.a, map3);
                jSONObject2 = jSONObject4;
                jSONObject3 = jSONObject5;
            }
            boolean contains = s.b(new Scene[]{Scene.LYNX_TEMPLATE, Scene.WEB_MAIN_RESOURCE}).contains(request.getR());
            if (!this.a.getIsSucceed()) {
                String str = contains ? "res_loader_error_template" : "res_loader_error";
                if (ResourceReporter.a(ResourceReporter.a).isEmpty()) {
                    ResourceReporter resourceReporter = ResourceReporter.a;
                    if (jSONObject2 == null) {
                        l.a();
                    }
                    if (jSONObject3 == null) {
                        l.a();
                    }
                    if (jSONObject == null) {
                        l.a();
                    }
                    resourceReporter.a(str, jSONObject2, jSONObject3, jSONObject);
                } else {
                    ResourceReporter.a(ResourceReporter.a, str, a2, request.t(), this.a);
                }
            }
            String str2 = contains ? "res_loader_perf_template" : "res_loader_perf";
            if (ResourceReporter.a(ResourceReporter.a).isEmpty()) {
                ResourceReporter resourceReporter2 = ResourceReporter.a;
                if (jSONObject2 == null) {
                    l.a();
                }
                if (jSONObject3 == null) {
                    l.a();
                }
                if (jSONObject == null) {
                    l.a();
                }
                resourceReporter2.a(str2, jSONObject2, jSONObject3, jSONObject);
                return;
            }
            ResourceReporter.a(ResourceReporter.a, str2, a2, request.t(), this.a);
        }
    }

    public final void a(Response response) {
        l.d(response, "response");
        ThreadUtils.a.b((Runnable) ZeusTransformUtils.preCheckCast(new a(response), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void a(String str, Map<String, Map<String, Object>> map, Map<String, ? extends Object> map2, Response response) {
        Object f;
        Map<String, ? extends Map<String, ? extends Object>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, ? extends Object> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            FetchResultReportDelegate fetchResultReportDelegate = (FetchResultReportDelegate) ZeusTransformUtils.preCheckCast(it.next(), FetchResultReportDelegate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                o.a aVar = o.a;
                if (map3 == null) {
                    l.a();
                }
                fetchResultReportDelegate.onReportResult(str, map3, map4, response);
                f = o.f(ab.a);
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            Throwable c = o.c(f);
            if (c != null) {
                LogUtils.a.a("ResourceReporter", "custom report error", c);
            }
        }
    }

    private final Map<String, Map<String, Object>> a(Map<String, Object> map, Map<String, Object> map2, Response response, Map<String, Object> map3) {
        Map<String, Object> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Object> map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Object> map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Map<String, Object>> map7 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map7.put("res_loader_info", map4);
        map7.put("res_info", map5);
        map7.put("res_load_perf", response.b());
        map7.put("res_load_error", map6);
        return map7;
    }

    public final void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (MonitorManager.inst().hasInit()) {
            MonitorManager.inst().monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static /* synthetic */ void a(ResourceReporter resourceReporter, Response response, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        resourceReporter.a(response, th);
    }

    public final void a(Response response, Throwable th) {
        l.d(response, "response");
        ThreadUtils.a.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(response, th), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}

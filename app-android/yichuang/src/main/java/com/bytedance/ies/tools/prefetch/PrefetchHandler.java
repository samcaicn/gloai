package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.d.e;
import kotlin.d.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;

/* compiled from: PrefetchHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00120\u000bj\u0002`\u0013\u0018\u00010\u0011¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0017J\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\nH\u0016J\u0018\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016Jd\u0010\u001e\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\b\u0001\u0012\u00020'\u0018\u00010$H\u0002J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\nH\u0017J&\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\n2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$H\u0017J4\u0010-\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\n2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016J&\u0010/\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\n2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$H\u0017J4\u00100\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\n2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016J(\u00101\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\n2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\b\u0001\u0012\u00020'\u0018\u00010$H\u0016J6\u00102\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\n2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\b\u0001\u0012\u00020'\u0018\u00010$2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016R\"\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/PrefetchHandler;", "Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;", "processManager", "Lcom/bytedance/ies/tools/prefetch/IProcessManager;", "configManager", "Lcom/bytedance/ies/tools/prefetch/IConfigManager;", "prefetchMonitor", "Lcom/bytedance/ies/tools/prefetch/IMonitor;", "conditionMap", "", "", "Lkotlin/Function0;", "", "urlAdapterList", "", "Lcom/bytedance/ies/tools/prefetch/IUriAdapter;", "initCallbackRef", "Ljava/lang/ref/WeakReference;", "", "Lcom/bytedance/ies/tools/prefetch/InitCallback;", "(Lcom/bytedance/ies/tools/prefetch/IProcessManager;Lcom/bytedance/ies/tools/prefetch/IConfigManager;Lcom/bytedance/ies/tools/prefetch/IMonitor;Ljava/util/Map;Ljava/util/List;Ljava/lang/ref/WeakReference;)V", "get", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "request", "Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", "listener", "Lcom/bytedance/ies/tools/prefetch/ProcessListener;", "getCacheByScheme", "scheme", "getSkipCache", "handlePrefetch", "logKey", "requestConfigs", "", "Lcom/bytedance/ies/tools/prefetch/RequestConfig;", "pathParamMap", "Ljava/util/SortedMap;", "queryMap", "variableMap", "", "prefetch", "url", "prefetchWithOccasion", "occasion", "variables", "prefetchWithOccasionAndConfig", "configCollection", "prefetchWithScheme", "prefetchWithSchemeAndConfig", "prefetchWithVariables", "prefetchWithVariablesAndConfig", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.w, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PrefetchHandler implements IPrefetchHandler {
    private final IProcessManager a;
    private final IConfigManager b;
    private final IMonitor c;
    private final Map<String, Function0<Boolean>> d;
    private final List<IUriAdapter> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrefetchHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.w$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class AnonymousClass1 extends m implements Function0<ab> {
        final /* synthetic */ WeakReference b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WeakReference weakReference) {
            super(0);
            this.b = weakReference;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            PrefetchHandler.this.a.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new Function0<ab>() { // from class: com.bytedance.ies.c.a.w.1.1
                public /* synthetic */ Object invoke() {
                    a();
                    return ab.a;
                }

                public void a() {
                    Function0 function0;
                    WeakReference weakReference = AnonymousClass1.this.b;
                    if (weakReference == null || (function0 = (Function0) ZeusTransformUtils.preCheckCast(weakReference.get(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                        return;
                    }
                }
            }, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrefetchHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/ies/tools/prefetch/IUriAdapter;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.w$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends m implements Function1<IUriAdapter, Boolean> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.a = str;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((IUriAdapter) ZeusTransformUtils.preCheckCast(obj, IUriAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }

        public final boolean a(IUriAdapter iUriAdapter) {
            IUriAdapter iUriAdapter2 = (IUriAdapter) ZeusTransformUtils.wrapperContextForParams(iUriAdapter, IUriAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iUriAdapter2, "it");
            return iUriAdapter2.b(this.a);
        }
    }

    public PrefetchHandler(IProcessManager iProcessManager, IConfigManager iConfigManager, IMonitor iMonitor, Map<String, ? extends Function0<Boolean>> map, List<? extends IUriAdapter> list, WeakReference<Function0<ab>> weakReference) {
        IProcessManager iProcessManager2 = (IProcessManager) ZeusTransformUtils.wrapperContextForParams(iProcessManager, IProcessManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IConfigManager iConfigManager2 = (IConfigManager) ZeusTransformUtils.wrapperContextForParams(iConfigManager, IConfigManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IMonitor iMonitor2 = (IMonitor) ZeusTransformUtils.wrapperContextForParams(iMonitor, IMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Function0<Boolean>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<IUriAdapter> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iProcessManager2, "processManager");
        l.d(iConfigManager2, "configManager");
        this.a = iProcessManager2;
        this.b = iConfigManager2;
        this.c = iMonitor2;
        this.d = map2;
        this.e = list2;
        iConfigManager2.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(weakReference), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchHandler
    public void a(String str) {
        l.d(str, "url");
        a(str, (SortedMap<String, String>) null);
    }

    public void a(String str, SortedMap<String, String> sortedMap) {
        SortedMap<String, ? extends Object> sortedMap2 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "scheme");
        b(str, sortedMap2);
    }

    public void b(String str, SortedMap<String, ? extends Object> sortedMap) {
        String str2;
        e r;
        e a2;
        SortedMap<String, ? extends Object> sortedMap2 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "scheme");
        LogUtil.a.a("Start prefetch, page scheme: " + str);
        List<IUriAdapter> list = this.e;
        if (list == null || (r = s.r((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) == null || (a2 = h.a(r, (Function1) ZeusTransformUtils.preCheckCast(new a(str), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) == null) {
            str2 = str;
        } else {
            Iterator a3 = a2.a();
            String str3 = str;
            while (a3.hasNext()) {
                str3 = ((IUriAdapter) ZeusTransformUtils.preCheckCast(a3.next(), IUriAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str);
                LogUtil.a.b("Scheme convert to [schema:" + str3 + "], origin_scheme:" + str);
            }
            str2 = str3;
        }
        UriWrapper uriWrapper = new UriWrapper(str2);
        n<Collection<RequestConfig>, SortedMap<String, String>> a4 = this.b.a(uriWrapper);
        if (a4 == null) {
            LogUtil.a(LogUtil.a, "No config found for page " + str2 + ", skipping...", null, 2, null);
            return;
        }
        a(str2, (Collection) ZeusTransformUtils.preCheckCast(a4.a(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (SortedMap) ZeusTransformUtils.preCheckCast(a4.b(), SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uriWrapper.c(), sortedMap2);
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchHandler
    public PrefetchProcess a(PrefetchRequest prefetchRequest, ProcessListener processListener) {
        ProcessListener processListener2 = (ProcessListener) ZeusTransformUtils.wrapperContextForParams(processListener, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(prefetchRequest, "request");
        l.d(processListener2, "listener");
        long currentTimeMillis = System.currentTimeMillis();
        PrefetchProcess a2 = this.a.a(prefetchRequest);
        a2.a(currentTimeMillis);
        a2.a(this.c);
        return a2;
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchHandler
    public PrefetchProcess b(PrefetchRequest prefetchRequest, ProcessListener processListener) {
        ProcessListener processListener2 = (ProcessListener) ZeusTransformUtils.wrapperContextForParams(processListener, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(prefetchRequest, "request");
        l.d(processListener2, "listener");
        long currentTimeMillis = System.currentTimeMillis();
        PrefetchProcess b = this.a.b(prefetchRequest);
        b.a(currentTimeMillis);
        b.a(this.c);
        return b;
    }

    private final void a(String str, Collection<RequestConfig> collection, SortedMap<String, String> sortedMap, SortedMap<String, String> sortedMap2, SortedMap<String, ? extends Object> sortedMap3) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap<String, String> sortedMap4 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap<String, String> sortedMap5 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap2, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap<String, ? extends Object> sortedMap6 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap3, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a.a();
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            RequestConfig requestConfig = (RequestConfig) ZeusTransformUtils.preCheckCast(it.next(), RequestConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (this.d != null && requestConfig.c() != null) {
                Iterator<String> it2 = requestConfig.c().iterator();
                while (it2.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Function0 function0 = (Function0) ZeusTransformUtils.preCheckCast(this.d.get(str2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (function0 == null || !((Boolean) ZeusTransformUtils.preCheckCast(function0.invoke(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                        LogUtil.a.a("Condition " + str2 + " returned false, skipping this page.");
                        break;
                    }
                }
            }
            this.a.a(str, sortedMap4, sortedMap5, sortedMap6, requestConfig);
        }
    }
}

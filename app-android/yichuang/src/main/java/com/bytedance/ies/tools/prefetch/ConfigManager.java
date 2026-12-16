package com.bytedance.ies.tools.prefetch;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: ConfigManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ2\u0010\u0011\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\nH\u0017J2\u0010\u0017\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0017J\u001a\u0010\u001a\u001a\u00020\u001b2\u0010\u0010\u001c\u001a\f\u0012\u0004\u0012\u00020\u001b0\u001dj\u0002`\u001eH\u0016J\u0015\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b J\u0012\u0010!\u001a\u00020\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010!\u001a\u00020\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0$H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/ConfigManager;", "Lcom/bytedance/ies/tools/prefetch/IConfigManager;", "workerExecutor", "Ljava/util/concurrent/Executor;", "configProvider", "Lcom/bytedance/ies/tools/prefetch/IConfigProvider;", "monitor", "Lcom/bytedance/ies/tools/prefetch/IMonitor;", "(Ljava/util/concurrent/Executor;Lcom/bytedance/ies/tools/prefetch/IConfigProvider;Lcom/bytedance/ies/tools/prefetch/IMonitor;)V", "businessTag", "", "configMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/bytedance/ies/tools/prefetch/PrefetchConfig;", "debug", "", "initialized", "getConfigListByOccasion", "Lkotlin/Pair;", "", "Lcom/bytedance/ies/tools/prefetch/RequestConfig;", "Ljava/util/SortedMap;", "occasion", "getConfigListByUrl", "uriWrapper", "Lcom/bytedance/ies/tools/prefetch/UriWrapper;", "init", "", "callback", "Lkotlin/Function0;", "Lcom/bytedance/ies/tools/prefetch/InitCallback;", "setDebug", "setDebug$prefetch_release", "updateConfig", "newConfigProvider", "configList", "", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ConfigManager implements IConfigManager {
    private boolean a;
    private final ConcurrentHashMap<String, PrefetchConfig> b;
    private boolean c;
    private String d;
    private final Executor e;
    private final IConfigProvider f;
    private final IMonitor g;

    public ConfigManager(Executor executor, IConfigProvider iConfigProvider, IMonitor iMonitor) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IConfigProvider iConfigProvider2 = (IConfigProvider) ZeusTransformUtils.wrapperContextForParams(iConfigProvider, IConfigProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IMonitor iMonitor2 = (IMonitor) ZeusTransformUtils.wrapperContextForParams(iMonitor, IMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(executor2, "workerExecutor");
        l.d(iConfigProvider2, "configProvider");
        this.e = executor2;
        this.f = iConfigProvider2;
        this.g = iMonitor2;
        this.b = new ConcurrentHashMap<>();
        this.d = "";
    }

    public static final /* synthetic */ void a(ConfigManager configManager, List list) {
        configManager.a((List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.tools.prefetch.IConfigManager
    public void a(Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function02, "callback");
        if (this.a) {
            function02.invoke();
        } else {
            this.e.execute((Runnable) ZeusTransformUtils.preCheckCast(new a(this, function02), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: ConfigManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements Runnable {
        final /* synthetic */ ConfigManager a;
        final /* synthetic */ Function0 b;

        a(ConfigManager configManager, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = configManager;
            this.b = function02;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.b.clear();
            ConfigManager configManager = this.a;
            ConfigManager.a(configManager, configManager.f.a());
            this.a.a = true;
            LogUtil.a.a("ConfigManager initialized successfully.");
            this.b.invoke();
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IConfigManager
    public n<Collection<RequestConfig>, SortedMap<String, String>> a(UriWrapper uriWrapper) {
        l.d(uriWrapper, "uriWrapper");
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            n<List<RequestConfig>, SortedMap<String, String>> a2 = ((PrefetchConfig) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue(), PrefetchConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(uriWrapper);
            if (a2 != null && (!((Collection) ZeusTransformUtils.preCheckCast(a2.a(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
                return a2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConfigManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        final /* synthetic */ ConfigManager a;
        final /* synthetic */ List b;

        b(ConfigManager configManager, List list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = configManager;
            this.b = list2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object f;
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                try {
                    o.a aVar = o.a;
                    PrefetchConfig prefetchConfig = new PrefetchConfig(new JSONObject(str));
                    ((Map) ZeusTransformUtils.preCheckCast(this.a.b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(prefetchConfig.getA(), prefetchConfig);
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(prefetchConfig.getA(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        IMonitor iMonitor = this.a.g;
                        if (iMonitor != null) {
                            iMonitor.a(true, null);
                        }
                    } else {
                        IMonitor iMonitor2 = this.a.g;
                        if (iMonitor2 != null) {
                            iMonitor2.a(false, "'project' missing.");
                        }
                    }
                    if (this.a.c) {
                        PrefetchDebugTool.b.a(this.a.d, prefetchConfig.getA(), str);
                    }
                    f = o.f(ab.a);
                } catch (Throwable th) {
                    o.a aVar2 = o.a;
                    f = o.f(p.a(th));
                }
                Throwable c = o.c(f);
                if (c != null) {
                    LogUtil.a.b("Failed to parse config json.", c);
                    IMonitor iMonitor3 = this.a.g;
                    if (iMonitor3 != null) {
                        iMonitor3.a(false, "Failed to parse config json, throwable: " + ak.a(c));
                    }
                }
            }
        }
    }

    private final void a(List<String> list) {
        this.e.execute((Runnable) ZeusTransformUtils.preCheckCast(new b(this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void a(String str) {
        l.d(str, "businessTag");
        this.d = str;
        this.c = true;
    }
}

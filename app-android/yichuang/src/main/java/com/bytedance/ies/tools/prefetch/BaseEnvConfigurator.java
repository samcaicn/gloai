package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.tools.prefetch.BasePrefetchProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: BasePrefetchProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u000f\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010M\u001a\u00028\u0000¢\u0006\u0002\u0010NJ%\u0010O\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020SH$¢\u0006\u0002\u0010TJ\"\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010V\u001a\u00020\u00052\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010X\u001a\u00020\bJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00020\u0016J\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u0010J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010(\u001a\u00020)J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010.\u001a\u00020/J\u0014\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00104\u001a\u000205J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010:\u001a\u00020;J\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010@\u001a\b\u0012\u0004\u0012\u00020B0AJ\u001e\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\u0010Z\u001a\f\u0012\u0004\u0012\u00020\"0\u000fj\u0002`#J\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010G\u001a\u00020HR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR.\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR,\u0010 \u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\"0\u000fj\u0002`#\u0018\u00010!X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u000105X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010@\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010AX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010G\u001a\u0004\u0018\u00010HX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006["}, d2 = {"Lcom/bytedance/ies/tools/prefetch/BaseEnvConfigurator;", "T", "Lcom/bytedance/ies/tools/prefetch/BasePrefetchProcessor;", "", "business", "", "(Ljava/lang/String;)V", "cacheCapacity", "", "getCacheCapacity", "()I", "setCacheCapacity", "(I)V", "conditionMap", "", "Lkotlin/Function0;", "", "getConditionMap", "()Ljava/util/Map;", "setConditionMap", "(Ljava/util/Map;)V", "configProvider", "Lcom/bytedance/ies/tools/prefetch/IConfigProvider;", "getConfigProvider", "()Lcom/bytedance/ies/tools/prefetch/IConfigProvider;", "setConfigProvider", "(Lcom/bytedance/ies/tools/prefetch/IConfigProvider;)V", "debug", "getDebug", "()Z", "setDebug", "(Z)V", "initListenerRef", "Ljava/lang/ref/WeakReference;", "", "Lcom/bytedance/ies/tools/prefetch/InitCallback;", "getInitListenerRef", "()Ljava/lang/ref/WeakReference;", "setInitListenerRef", "(Ljava/lang/ref/WeakReference;)V", "localStorage", "Lcom/bytedance/ies/tools/prefetch/ILocalStorage;", "getLocalStorage", "()Lcom/bytedance/ies/tools/prefetch/ILocalStorage;", "setLocalStorage", "(Lcom/bytedance/ies/tools/prefetch/ILocalStorage;)V", "logger", "Lcom/bytedance/ies/tools/prefetch/IPrefetchLogger;", "getLogger", "()Lcom/bytedance/ies/tools/prefetch/IPrefetchLogger;", "setLogger", "(Lcom/bytedance/ies/tools/prefetch/IPrefetchLogger;)V", "monitor", "Lcom/bytedance/ies/tools/prefetch/IMonitor;", "getMonitor", "()Lcom/bytedance/ies/tools/prefetch/IMonitor;", "setMonitor", "(Lcom/bytedance/ies/tools/prefetch/IMonitor;)V", "networkExecutor", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor;", "getNetworkExecutor", "()Lcom/bytedance/ies/tools/prefetch/INetworkExecutor;", "setNetworkExecutor", "(Lcom/bytedance/ies/tools/prefetch/INetworkExecutor;)V", "urlAdapterList", "", "Lcom/bytedance/ies/tools/prefetch/IUriAdapter;", "getUrlAdapterList", "()Ljava/util/List;", "setUrlAdapterList", "(Ljava/util/List;)V", "workerExecutor", "Ljava/util/concurrent/Executor;", "getWorkerExecutor", "()Ljava/util/concurrent/Executor;", "setWorkerExecutor", "(Ljava/util/concurrent/Executor;)V", "apply", "()Lcom/bytedance/ies/tools/prefetch/BasePrefetchProcessor;", "create", "handler", "Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;", "configManager", "Lcom/bytedance/ies/tools/prefetch/IConfigManager;", "(Ljava/lang/String;Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;Lcom/bytedance/ies/tools/prefetch/IConfigManager;)Lcom/bytedance/ies/tools/prefetch/BasePrefetchProcessor;", "registerCondition", "condition", "predicate", "capacity", "setWeakInitListener", "listener", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BaseEnvConfigurator<T extends BasePrefetchProcessor> {
    private ILocalStorage a;
    private Executor b;
    private INetworkExecutor c;
    private IConfigProvider d;
    private List<? extends IUriAdapter> e;
    private IMonitor f;
    private IPrefetchLogger g;
    private boolean h;
    private int i;
    private WeakReference<Function0<ab>> j;
    private Map<String, Function0<Boolean>> k;
    private final String l;

    public abstract T a(String str, IPrefetchHandler iPrefetchHandler, IConfigManager iConfigManager);

    public BaseEnvConfigurator(String str) {
        l.d(str, "business");
        this.l = str;
        this.i = 32;
    }

    public final BaseEnvConfigurator<T> a(ILocalStorage iLocalStorage) {
        ILocalStorage iLocalStorage2 = (ILocalStorage) ZeusTransformUtils.wrapperContextForParams(iLocalStorage, ILocalStorage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLocalStorage2, "localStorage");
        this.a = iLocalStorage2;
        return this;
    }

    public final BaseEnvConfigurator<T> a(Executor executor) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(executor2, "workerExecutor");
        this.b = executor2;
        return this;
    }

    public final BaseEnvConfigurator<T> a(INetworkExecutor iNetworkExecutor) {
        INetworkExecutor iNetworkExecutor2 = (INetworkExecutor) ZeusTransformUtils.wrapperContextForParams(iNetworkExecutor, INetworkExecutor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iNetworkExecutor2, "networkExecutor");
        this.c = iNetworkExecutor2;
        return this;
    }

    public final BaseEnvConfigurator<T> a(IConfigProvider iConfigProvider) {
        IConfigProvider iConfigProvider2 = (IConfigProvider) ZeusTransformUtils.wrapperContextForParams(iConfigProvider, IConfigProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iConfigProvider2, "configProvider");
        this.d = iConfigProvider2;
        return this;
    }

    public final BaseEnvConfigurator<T> a(boolean z) {
        this.h = z;
        return this;
    }

    public final T a() {
        IConfigProvider iConfigProvider = this.d;
        if (iConfigProvider == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("configProvider must be provided.".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        INetworkExecutor iNetworkExecutor = this.c;
        if (iNetworkExecutor == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("networkExecutor must be provided.".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        Executor executor = this.b;
        if (executor == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("workerExecutor must be provided.".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        IPrefetchLogger iPrefetchLogger = this.g;
        if (iPrefetchLogger != null) {
            LogUtil.a.a(iPrefetchLogger);
        }
        ConfigManager configManager = new ConfigManager(executor, iConfigProvider, this.f);
        ProcessManager processManager = new ProcessManager(this.a, iNetworkExecutor, executor, this.i);
        T a = a(this.l, (IPrefetchHandler) ZeusTransformUtils.preCheckCast(new PrefetchHandler((IProcessManager) ZeusTransformUtils.preCheckCast(processManager, IProcessManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IConfigManager) ZeusTransformUtils.preCheckCast(configManager, IConfigManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.f, this.k, this.e, this.j), IPrefetchHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IConfigManager) ZeusTransformUtils.preCheckCast(configManager, IConfigManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (this.h) {
            String str = this.l + "@" + a.hashCode();
            configManager.a(str);
            PrefetchDebugTool.b.a(str, processManager.b());
        }
        return a;
    }
}

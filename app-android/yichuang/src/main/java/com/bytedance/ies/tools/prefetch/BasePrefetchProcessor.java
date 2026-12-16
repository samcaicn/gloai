package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BasePrefetchProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u001f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0017J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0017J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010 2\u0006\u0010!\u001a\u00020\u0003H\u0016J\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0017J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0003H\u0017J&\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010)H\u0017J4\u0010*\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0017J&\u0010.\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010)H\u0017J4\u0010/\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0017J(\u00100\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00032\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\b\u0001\u0012\u000201\u0018\u00010)H\u0016J6\u00102\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00032\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\b\u0001\u0012\u000201\u0018\u00010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016J\u0012\u00103\u001a\u00020$2\b\u00104\u001a\u0004\u0018\u000105H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0007X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u00066"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/BasePrefetchProcessor;", "Lcom/bytedance/ies/tools/prefetch/IPrefetchProcessor;", "business", "", "handler", "Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;", "configManager", "Lcom/bytedance/ies/tools/prefetch/IConfigManager;", "(Ljava/lang/String;Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;Lcom/bytedance/ies/tools/prefetch/IConfigManager;)V", "getBusiness", "()Ljava/lang/String;", "getConfigManager", "()Lcom/bytedance/ies/tools/prefetch/IConfigManager;", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "getHandler", "()Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;", "createMethodStub", "Lcom/bytedance/ies/tools/prefetch/IPrefetchMethodStub;", "resultListener", "Lcom/bytedance/ies/tools/prefetch/IPrefetchResultListener;", "get", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "request", "Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", "listener", "Lcom/bytedance/ies/tools/prefetch/ProcessListener;", "getCacheByScheme", "", "scheme", "getIgnoreCache", "prefetch", "", "pageUrl", "prefetchWithOccasion", "occasion", "variables", "Ljava/util/SortedMap;", "prefetchWithOccasionAndConfig", "configCollection", "", "Lcom/bytedance/ies/tools/prefetch/RequestConfig;", "prefetchWithScheme", "prefetchWithSchemeAndConfig", "prefetchWithVariables", "", "prefetchWithVariablesAndConfig", "updateConfig", "newConfigProvider", "Lcom/bytedance/ies/tools/prefetch/IConfigProvider;", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BasePrefetchProcessor implements IPrefetchProcessor {
    private boolean a;
    private final String b;
    private final IPrefetchHandler c;
    private final IConfigManager d;

    public BasePrefetchProcessor(String str, IPrefetchHandler iPrefetchHandler, IConfigManager iConfigManager) {
        IPrefetchHandler iPrefetchHandler2 = (IPrefetchHandler) ZeusTransformUtils.wrapperContextForParams(iPrefetchHandler, IPrefetchHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IConfigManager iConfigManager2 = (IConfigManager) ZeusTransformUtils.wrapperContextForParams(iConfigManager, IConfigManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "business");
        l.d(iPrefetchHandler2, "handler");
        l.d(iConfigManager2, "configManager");
        this.b = str;
        this.c = iPrefetchHandler2;
        this.d = iConfigManager2;
        this.a = true;
    }

    /* renamed from: a, reason: from getter */
    public String getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public IPrefetchHandler getC() {
        return this.c;
    }

    public void a(String str) {
        l.d(str, "pageUrl");
        if (this.a) {
            getC().a(str);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public PrefetchProcess a(PrefetchRequest prefetchRequest, ProcessListener processListener) {
        ProcessListener processListener2 = (ProcessListener) ZeusTransformUtils.wrapperContextForParams(processListener, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(prefetchRequest, "request");
        l.d(processListener2, "listener");
        if (this.a) {
            return getC().a(prefetchRequest, processListener2);
        }
        return getC().b(prefetchRequest, processListener2);
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public PrefetchProcess b(PrefetchRequest prefetchRequest, ProcessListener processListener) {
        ProcessListener processListener2 = (ProcessListener) ZeusTransformUtils.wrapperContextForParams(processListener, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(prefetchRequest, "request");
        l.d(processListener2, "listener");
        return getC().b(prefetchRequest, processListener2);
    }

    public IPrefetchMethodStub a(IPrefetchResultListener iPrefetchResultListener) {
        IPrefetchResultListener iPrefetchResultListener2 = (IPrefetchResultListener) ZeusTransformUtils.wrapperContextForParams(iPrefetchResultListener, IPrefetchResultListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iPrefetchResultListener2, "resultListener");
        return (IPrefetchMethodStub) ZeusTransformUtils.preCheckCast(new PrefetchMethodStub((IPrefetchProcessor) ZeusTransformUtils.preCheckCast(this, IPrefetchProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iPrefetchResultListener2), IPrefetchMethodStub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}

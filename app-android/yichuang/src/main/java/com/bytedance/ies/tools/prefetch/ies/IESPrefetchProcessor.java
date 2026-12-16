package com.bytedance.ies.tools.prefetch.ies;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.tools.prefetch.BaseEnvConfigurator;
import com.bytedance.ies.tools.prefetch.BasePrefetchProcessor;
import com.bytedance.ies.tools.prefetch.IConfigManager;
import com.bytedance.ies.tools.prefetch.IPrefetchHandler;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.PrefetchRequest;
import com.bytedance.ies.tools.prefetch.ProcessListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: IESPrefetchProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u00012\u00020\u0002:\u0002\u000f\u0010B'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor;", "Lcom/bytedance/ies/tools/prefetch/BasePrefetchProcessor;", "Lcom/bytedance/ies/tools/prefetch/ies/IIESPrefetchProcessor;", "business", "", "handler", "Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;", "configManager", "Lcom/bytedance/ies/tools/prefetch/IConfigManager;", "jsBridgeName", "(Ljava/lang/String;Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;Lcom/bytedance/ies/tools/prefetch/IConfigManager;Ljava/lang/String;)V", "bindJsBridge", "", "bridge", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "Companion", "EnvConfigurator", "prefetch-ies_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class IESPrefetchProcessor extends BasePrefetchProcessor implements IIESPrefetchProcessor {
    public static final a a = new a(null);
    private static IESPrefetchProcessor c;
    private final String b;

    public /* synthetic */ IESPrefetchProcessor(String str, IPrefetchHandler iPrefetchHandler, IConfigManager iConfigManager, String str2, g gVar) {
        this(str, (IPrefetchHandler) ZeusTransformUtils.wrapperContextForParams(iPrefetchHandler, IPrefetchHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IConfigManager) ZeusTransformUtils.wrapperContextForParams(iConfigManager, IConfigManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str2);
    }

    private IESPrefetchProcessor(String str, IPrefetchHandler iPrefetchHandler, IConfigManager iConfigManager, String str2) {
        super(str, (IPrefetchHandler) ZeusTransformUtils.wrapperContextForParams(iPrefetchHandler, IPrefetchHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IConfigManager) ZeusTransformUtils.wrapperContextForParams(iConfigManager, IConfigManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = str2;
    }

    /* compiled from: IESPrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0016J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0004H\u0016J&\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"H\u0016J4\u0010#\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016J&\u0010'\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00042\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"H\u0016J4\u0010(\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00042\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016J(\u0010)\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00042\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\b\u0001\u0012\u00020*\u0018\u00010\"H\u0016J6\u0010+\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00042\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\b\u0001\u0012\u00020*\u0018\u00010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016J\u0012\u0010,\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor$Companion;", "Lcom/bytedance/ies/tools/prefetch/ies/IIESPrefetchProcessor;", "()V", "DEFAULT_BUSINESS", "", "defaultInstance", "Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor;", "bindJsBridge", "", "bridge", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "createMethodStub", "Lcom/bytedance/ies/tools/prefetch/IPrefetchMethodStub;", "resultListener", "Lcom/bytedance/ies/tools/prefetch/IPrefetchResultListener;", "get", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "request", "Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", "listener", "Lcom/bytedance/ies/tools/prefetch/ProcessListener;", "getCacheByScheme", "", "scheme", "getIgnoreCache", "initDefault", "Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor$EnvConfigurator;", "initWith", "business", "prefetch", "pageUrl", "prefetchWithOccasion", "occasion", "variables", "Ljava/util/SortedMap;", "prefetchWithOccasionAndConfig", "configCollection", "", "Lcom/bytedance/ies/tools/prefetch/RequestConfig;", "prefetchWithScheme", "prefetchWithSchemeAndConfig", "prefetchWithVariables", "", "prefetchWithVariablesAndConfig", "updateConfig", "newConfigProvider", "Lcom/bytedance/ies/tools/prefetch/IConfigProvider;", "prefetch-ies_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements IIESPrefetchProcessor {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final b a(String str) {
            l.d(str, "business");
            return new b(str);
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public PrefetchProcess a(PrefetchRequest prefetchRequest, ProcessListener processListener) {
            ProcessListener processListener2 = (ProcessListener) ZeusTransformUtils.wrapperContextForParams(processListener, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(prefetchRequest, "request");
            l.d(processListener2, "listener");
            IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.c;
            PrefetchProcess a = iESPrefetchProcessor != null ? iESPrefetchProcessor.a(prefetchRequest, processListener2) : null;
            if (a == null) {
                l.a();
            }
            return a;
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public PrefetchProcess b(PrefetchRequest prefetchRequest, ProcessListener processListener) {
            ProcessListener processListener2 = (ProcessListener) ZeusTransformUtils.wrapperContextForParams(processListener, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(prefetchRequest, "request");
            l.d(processListener2, "listener");
            IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.c;
            PrefetchProcess b = iESPrefetchProcessor != null ? iESPrefetchProcessor.b(prefetchRequest, processListener2) : null;
            if (b == null) {
                l.a();
            }
            return b;
        }
    }

    /* compiled from: IESPrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J \u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0004R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor$EnvConfigurator;", "Lcom/bytedance/ies/tools/prefetch/BaseEnvConfigurator;", "Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor;", "business", "", "(Ljava/lang/String;)V", "jsBridgeName", "create", "handler", "Lcom/bytedance/ies/tools/prefetch/IPrefetchHandler;", "configManager", "Lcom/bytedance/ies/tools/prefetch/IConfigManager;", "setJsBridgeName", "name", "prefetch-ies_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends BaseEnvConfigurator<IESPrefetchProcessor> {
        private String a;

        /* JADX WARN: Type inference failed for: r3v3, types: [com.bytedance.ies.c.a.b, com.bytedance.ies.c.a.a.a] */
        @Override // com.bytedance.ies.tools.prefetch.BaseEnvConfigurator
        public /* synthetic */ IESPrefetchProcessor a(String str, IPrefetchHandler iPrefetchHandler, IConfigManager iConfigManager) {
            return (BasePrefetchProcessor) ZeusTransformUtils.preCheckCast(b(str, (IPrefetchHandler) ZeusTransformUtils.wrapperContextForParams(iPrefetchHandler, IPrefetchHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IConfigManager) ZeusTransformUtils.wrapperContextForParams(iConfigManager, IConfigManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BasePrefetchProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(str);
            l.d(str, "business");
            this.a = "__prefetch";
        }

        public IESPrefetchProcessor b(String str, IPrefetchHandler iPrefetchHandler, IConfigManager iConfigManager) {
            IPrefetchHandler iPrefetchHandler2 = (IPrefetchHandler) ZeusTransformUtils.wrapperContextForParams(iPrefetchHandler, IPrefetchHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IConfigManager iConfigManager2 = (IConfigManager) ZeusTransformUtils.wrapperContextForParams(iConfigManager, IConfigManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(str, "business");
            l.d(iPrefetchHandler2, "handler");
            l.d(iConfigManager2, "configManager");
            IESPrefetchProcessor iESPrefetchProcessor = new IESPrefetchProcessor(str, iPrefetchHandler2, iConfigManager2, this.a, null);
            if (l.a(iESPrefetchProcessor.getB(), "default_business")) {
                IESPrefetchProcessor.c = iESPrefetchProcessor;
            }
            return iESPrefetchProcessor;
        }
    }
}

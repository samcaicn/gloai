package com.bytedance.android.annie.service;

import com.bytedance.android.annie.bridge.DefaultAsyncRegisterMethodService;
import com.bytedance.android.annie.bridge.DefaultMethodInvokeCallbackService;
import com.bytedance.android.annie.bridge.IAsyncRegisterMethodService;
import com.bytedance.android.annie.bridge.IMethodInvokeCallbackService;
import com.bytedance.android.annie.param.DefaultGlobalPropsExtService;
import com.bytedance.android.annie.param.DefaultUserAgentExService;
import com.bytedance.android.annie.param.IGlobalPropsExtService;
import com.bytedance.android.annie.param.IUserAgentExtService;
import com.bytedance.android.annie.service.ability.DefaultAbilityProvider;
import com.bytedance.android.annie.service.ability.IAbilityProvider;
import com.bytedance.android.annie.service.alog.DefaultALogService;
import com.bytedance.android.annie.service.alog.IALogService;
import com.bytedance.android.annie.service.bridge.IJSBridgeService;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.debug.DefaultDebugToolService;
import com.bytedance.android.annie.service.debug.IDebugToolService;
import com.bytedance.android.annie.service.expand.DefaultExpandService;
import com.bytedance.android.annie.service.expand.IExpandService;
import com.bytedance.android.annie.service.external.DefaultExternalService;
import com.bytedance.android.annie.service.external.IExternalService;
import com.bytedance.android.annie.service.latch.DefaultLatchService;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.log.DefaultAnnieLogService;
import com.bytedance.android.annie.service.log.IAnnieLogService;
import com.bytedance.android.annie.service.monitor.hybrid.DefaultHybridMonitor;
import com.bytedance.android.annie.service.monitor.hybrid.DefaultHybridMonitorService;
import com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitor;
import com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService;
import com.bytedance.android.annie.service.monitor.lynx.DefaultLynxMonitorService;
import com.bytedance.android.annie.service.monitor.lynx.ILynxMonitorService;
import com.bytedance.android.annie.service.monitor.web.DefaultWebMonitorService;
import com.bytedance.android.annie.service.monitor.web.IWebMonitorService;
import com.bytedance.android.annie.service.network.DefaultAnnieNetworkService;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.params.AnnieParamsService;
import com.bytedance.android.annie.service.params.DefaultFinalGlobalPropsService;
import com.bytedance.android.annie.service.params.DefaultHostParamsService;
import com.bytedance.android.annie.service.params.DefaultLiveParamsService;
import com.bytedance.android.annie.service.params.IAnnieParamsService;
import com.bytedance.android.annie.service.params.IFinalGlobalPropsParamsService;
import com.bytedance.android.annie.service.params.IHostParamsService;
import com.bytedance.android.annie.service.params.ILiveParamsService;
import com.bytedance.android.annie.service.pia.DefaultPiaService;
import com.bytedance.android.annie.service.pia.IPiaService;
import com.bytedance.android.annie.service.prefetch.DefaultPrefetchService;
import com.bytedance.android.annie.service.prefetch.IPrefetchService;
import com.bytedance.android.annie.service.prefetch.lynx.DefaultInternalLynxService;
import com.bytedance.android.annie.service.prefetch.lynx.DefaultLynxOperationService;
import com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService;
import com.bytedance.android.annie.service.prefetch.lynx.ILynxOperationService;
import com.bytedance.android.annie.service.protobuf.DefaultExternalProtobufService;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufService;
import com.bytedance.android.annie.service.resource.DefaultAnnieResourceLoader;
import com.bytedance.android.annie.service.resource.DefaultResourceService;
import com.bytedance.android.annie.service.resource.IResourceLoaderService;
import com.bytedance.android.annie.service.resource.IResourceService;
import com.bytedance.android.annie.service.scheme.DefaultSchemeHandlerService;
import com.bytedance.android.annie.service.scheme.ISchemeHandlerService;
import com.bytedance.android.annie.service.sendlog.DefaultSendLogService;
import com.bytedance.android.annie.service.sendlog.ISendLogService;
import com.bytedance.android.annie.service.setting.AnnieSettingService;
import com.bytedance.android.annie.service.setting.DefaultAnnieSettingService;
import com.bytedance.android.annie.service.setting.IAnnieSettingService;
import com.bytedance.android.annie.service.share.DefaultShareService;
import com.bytedance.android.annie.service.share.IShareService;
import com.bytedance.android.annie.service.xbridge.DefaultXBridgeService;
import com.bytedance.android.annie.service.xbridge.IXBridgeService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: AnnieServiceCenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\b\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\t0\u0005¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0002J-\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\t*\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00052\u0006\u0010\u000f\u001a\u0002H\t¢\u0006\u0002\u0010\u0010R\"\u0010\u0003\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/service/AnnieServiceCenter;", "", "()V", "mDefaultServices", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lcom/bytedance/android/annie/service/IAnnieService;", "mServices", "getService", "T", "clazz", "(Ljava/lang/Class;)Lcom/bytedance/android/annie/service/IAnnieService;", "registerDefaultService", "", "registerService", "obj", "(Ljava/lang/Class;Lcom/bytedance/android/annie/service/IAnnieService;)V", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieServiceCenter {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieServiceCenter f1689a;

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<Class<? extends IAnnieService>, IAnnieService> f1690b;

    /* renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap<Class<? extends IAnnieService>, IAnnieService> f1691c;

    static {
        AnnieServiceCenter annieServiceCenter = new AnnieServiceCenter();
        f1689a = annieServiceCenter;
        f1690b = new ConcurrentHashMap<>();
        f1691c = new ConcurrentHashMap<>();
        annieServiceCenter.a(IJSBridgeService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(JSBridgeService.f1694a, IAnnieService.class, "com.byted.broadcast.lite"));
        annieServiceCenter.a(IAnnieSettingService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new AnnieSettingService(), IAnnieService.class, "com.byted.broadcast.lite"));
        annieServiceCenter.a(IAnnieParamsService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(AnnieParamsService.f1730a, IAnnieService.class, "com.byted.broadcast.lite"));
    }

    private AnnieServiceCenter() {
    }

    public final <T extends IAnnieService> void a(Class<? extends IAnnieService> cls, T t) {
        IAnnieService iAnnieService = (IAnnieService) ZeusTransformUtils.wrapperContextForParams(t, IAnnieService.class, "com.byted.broadcast.lite");
        l.d(cls, "clazz");
        l.d(iAnnieService, "obj");
        ((Map) ZeusTransformUtils.preCheckCast(f1690b, Map.class, "com.byted.broadcast.lite")).put(cls, iAnnieService);
    }

    public final <T extends IAnnieService> T a(Class<? extends T> cls) {
        l.d(cls, "clazz");
        T t = (T) ZeusTransformUtils.preCheckCast(f1690b.get(cls), IAnnieService.class, "com.byted.broadcast.lite");
        if (t != null) {
            return t;
        }
        ConcurrentHashMap<Class<? extends IAnnieService>, IAnnieService> concurrentHashMap = f1691c;
        if (concurrentHashMap.size() == 0) {
            a();
        }
        IAnnieService iAnnieService = concurrentHashMap.get(cls);
        if (iAnnieService != null) {
            return (T) ZeusTransformUtils.preCheckCast(iAnnieService, IAnnieService.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type T");
    }

    private final void a() {
        ConcurrentHashMap<Class<? extends IAnnieService>, IAnnieService> concurrentHashMap = f1691c;
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IALogService.class, new DefaultALogService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IResourceService.class, new DefaultResourceService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IPrefetchService.class, new DefaultPrefetchService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(ILatchService.class, new DefaultLatchService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(ISchemeHandlerService.class, new DefaultSchemeHandlerService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(ISendLogService.class, new DefaultSendLogService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IAnnieNetworkService.class, new DefaultAnnieNetworkService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IXBridgeService.class, new DefaultXBridgeService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IAnnieSettingService.class, new DefaultAnnieSettingService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IShareService.class, new DefaultShareService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IHybridMonitorService.class, new DefaultHybridMonitorService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IWebMonitorService.class, new DefaultWebMonitorService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(ILynxMonitorService.class, new DefaultLynxMonitorService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IExternalService.class, new DefaultExternalService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(ILiveParamsService.class, new DefaultLiveParamsService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IHostParamsService.class, new DefaultHostParamsService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IAbilityProvider.class, new DefaultAbilityProvider());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IExpandService.class, new DefaultExpandService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(ILynxOperationService.class, new DefaultLynxOperationService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IInternalLynxService.class, new DefaultInternalLynxService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IHybridMonitor.class, new DefaultHybridMonitor());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IAnnieLogService.class, new DefaultAnnieLogService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IExternalProtobufService.class, new DefaultExternalProtobufService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IDebugToolService.class, new DefaultDebugToolService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IPiaService.class, new DefaultPiaService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IGlobalPropsExtService.class, new DefaultGlobalPropsExtService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IUserAgentExtService.class, new DefaultUserAgentExService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IFinalGlobalPropsParamsService.class, new DefaultFinalGlobalPropsService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IAsyncRegisterMethodService.class, new DefaultAsyncRegisterMethodService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IMethodInvokeCallbackService.class, new DefaultMethodInvokeCallbackService());
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(IResourceLoaderService.class, new DefaultAnnieResourceLoader());
    }
}

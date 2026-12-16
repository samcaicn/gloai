package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.IPrefetchResultListener;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PrefetchMethodStub.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/PrefetchMethodStub;", "Lcom/bytedance/ies/tools/prefetch/IPrefetchMethodStub;", "prefetchProcessor", "Lcom/bytedance/ies/tools/prefetch/IPrefetchProcessor;", "resultListener", "Lcom/bytedance/ies/tools/prefetch/IPrefetchResultListener;", "(Lcom/bytedance/ies/tools/prefetch/IPrefetchProcessor;Lcom/bytedance/ies/tools/prefetch/IPrefetchResultListener;)V", "process", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "resultListenerRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "invoke", "", "request", "Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", Api.COL_PARAM, "Lorg/json/JSONObject;", "invokeForceFallback", "onFailed", "throwable", "", "onSucceed", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "onTerminate", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.x, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PrefetchMethodStub implements IPrefetchMethodStub {
    private PrefetchProcess a;
    private final WeakReference<IPrefetchResultListener> b;
    private final IPrefetchProcessor c;

    public PrefetchMethodStub(IPrefetchProcessor iPrefetchProcessor, IPrefetchResultListener iPrefetchResultListener) {
        IPrefetchProcessor iPrefetchProcessor2 = (IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IPrefetchResultListener iPrefetchResultListener2 = (IPrefetchResultListener) ZeusTransformUtils.wrapperContextForParams(iPrefetchResultListener, IPrefetchResultListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iPrefetchProcessor2, "prefetchProcessor");
        l.d(iPrefetchResultListener2, "resultListener");
        this.c = iPrefetchProcessor2;
        this.b = new WeakReference<>(iPrefetchResultListener2);
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchMethodStub
    public void a(JSONObject jSONObject) {
        l.d(jSONObject, Api.COL_PARAM);
        a(new PrefetchRequest(jSONObject));
    }

    public void a(PrefetchRequest prefetchRequest) {
        l.d(prefetchRequest, "request");
        PrefetchProcess a = this.c.a(prefetchRequest, (ProcessListener) ZeusTransformUtils.preCheckCast(this, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = a;
        if (a != null) {
            a.a((ProcessListener) ZeusTransformUtils.preCheckCast(this, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchMethodStub
    public void b(JSONObject jSONObject) {
        l.d(jSONObject, Api.COL_PARAM);
        b(new PrefetchRequest(jSONObject));
    }

    public void b(PrefetchRequest prefetchRequest) {
        l.d(prefetchRequest, "request");
        PrefetchProcess b = this.c.b(prefetchRequest, (ProcessListener) ZeusTransformUtils.preCheckCast(this, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = b;
        if (b != null) {
            b.a((ProcessListener) ZeusTransformUtils.preCheckCast(this, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchMethodStub
    public void a() {
        PrefetchProcess prefetchProcess = this.a;
        if (prefetchProcess != null) {
            prefetchProcess.b((ProcessListener) ZeusTransformUtils.preCheckCast(this, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.ProcessListener
    public void a(INetworkExecutor.b bVar) {
        PrefetchProcess.b bVar2;
        l.d(bVar, "response");
        PrefetchProcess prefetchProcess = this.a;
        if (prefetchProcess == null || (bVar2 = prefetchProcess.getD()) == null) {
            bVar2 = PrefetchProcess.b.FALLBACK;
        }
        bVar.b(bVar2.ordinal());
        IPrefetchResultListener iPrefetchResultListener = (IPrefetchResultListener) ZeusTransformUtils.preCheckCast(this.b.get(), IPrefetchResultListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iPrefetchResultListener != null) {
            if (ZeusTransformUtils.instanceOf(iPrefetchResultListener, IPrefetchResultListener.a.class)) {
                ((IPrefetchResultListener.a) ZeusTransformUtils.preCheckCast(iPrefetchResultListener, IPrefetchResultListener.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(bVar);
            } else {
                iPrefetchResultListener.a(bVar.a(false));
            }
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.ProcessListener
    public void a(Throwable th) {
        l.d(th, "throwable");
        IPrefetchResultListener iPrefetchResultListener = (IPrefetchResultListener) ZeusTransformUtils.preCheckCast(this.b.get(), IPrefetchResultListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iPrefetchResultListener != null) {
            iPrefetchResultListener.a(th);
        }
    }
}

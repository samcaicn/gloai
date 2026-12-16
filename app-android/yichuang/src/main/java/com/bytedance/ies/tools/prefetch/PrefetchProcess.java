package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PrefetchProcess.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 82\u00020\u0001:\u000289B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0016J\u000e\u0010/\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0016J\b\u00100\u001a\u00020-H\u0002J\u0010\u00101\u001a\u00020-2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u00102\u001a\u00020-2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u000e\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\u0007J\u0010\u00105\u001a\u00020-2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0006\u00106\u001a\u000207R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R2\u0010\u0014\u001a&\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u0016 \u0017*\u0012\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u0016\u0018\u00010\u00180\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\rR\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006:"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$Callback;", "pageUrl", "", "request", "Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", "expires", "", "(Ljava/lang/String;Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;J)V", "startTimeStamp", "(Ljava/lang/String;Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;JJ)V", "businessGetDataStartTimeStamp", "getExpires", "()J", "hitState", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess$HitState;", "getHitState", "()Lcom/bytedance/ies/tools/prefetch/PrefetchProcess$HitState;", "setHitState", "(Lcom/bytedance/ies/tools/prefetch/PrefetchProcess$HitState;)V", "listenerSet", "", "Lcom/bytedance/ies/tools/prefetch/ProcessListener;", "kotlin.jvm.PlatformType", "", "monitor", "Lcom/bytedance/ies/tools/prefetch/IMonitor;", "getPageUrl", "()Ljava/lang/String;", "getRequest", "()Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "getResponse", "()Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "setResponse", "(Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;)V", "getStartTimeStamp", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "setThrowable", "(Ljava/lang/Throwable;)V", "attachListener", "", "processListener", "detachListener", "monitorDataFetched", "onRequestFailed", "onRequestSucceed", "setBusinessGetDataStartTimeStamp", "timeStamp", "setMonitor", "toJSONObject", "Lorg/json/JSONObject;", "Companion", "HitState", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.y, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PrefetchProcess implements INetworkExecutor.a {
    public static final a a = new a(null);
    private final transient Set<ProcessListener> b;
    private transient IMonitor c;
    private transient b d;
    private transient long e;
    private transient Throwable f;
    private INetworkExecutor.b g;
    private final String h;
    private final PrefetchRequest i;
    private final long j;
    private final long k;

    /* compiled from: PrefetchProcess.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/PrefetchProcess$HitState;", "", "(Ljava/lang/String;I)V", "FALLBACK", "PENDING", "CACHED", "prefetch_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.y$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum b {
        FALLBACK,
        PENDING,
        CACHED;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public PrefetchProcess(String str, PrefetchRequest prefetchRequest, long j, long j2) {
        l.d(str, "pageUrl");
        l.d(prefetchRequest, "request");
        this.h = str;
        this.i = prefetchRequest;
        this.j = j;
        this.k = j2;
        this.b = Collections.synchronizedSet((Set) ZeusTransformUtils.preCheckCast(new HashSet(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.d = b.FALLBACK;
        this.e = System.currentTimeMillis();
    }

    /* renamed from: d, reason: from getter */
    public final PrefetchRequest getI() {
        return this.i;
    }

    /* renamed from: e, reason: from getter */
    public final long getJ() {
        return this.j;
    }

    /* renamed from: f, reason: from getter */
    public final long getK() {
        return this.k;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrefetchProcess(String str, PrefetchRequest prefetchRequest, long j) {
        this(str, prefetchRequest, System.currentTimeMillis(), j);
        l.d(str, "pageUrl");
        l.d(prefetchRequest, "request");
    }

    /* renamed from: a, reason: from getter */
    public final b getD() {
        return this.d;
    }

    public final void a(b bVar) {
        l.d(bVar, "<set-?>");
        this.d = bVar;
    }

    /* renamed from: b, reason: from getter */
    public final INetworkExecutor.b getG() {
        return this.g;
    }

    public final void b(INetworkExecutor.b bVar) {
        this.g = bVar;
    }

    public final void a(ProcessListener processListener) {
        ProcessListener processListener2 = (ProcessListener) ZeusTransformUtils.wrapperContextForParams(processListener, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(processListener2, "processListener");
        this.b.add(processListener2);
        INetworkExecutor.b bVar = this.g;
        if (bVar != null) {
            g();
            processListener2.a(bVar);
        }
        Throwable th = this.f;
        if (th != null) {
            g();
            processListener2.a(th);
        }
    }

    public final void b(ProcessListener processListener) {
        ProcessListener processListener2 = (ProcessListener) ZeusTransformUtils.wrapperContextForParams(processListener, ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(processListener2, "processListener");
        this.b.remove(processListener2);
    }

    public final void a(long j) {
        this.e = j;
    }

    public final void a(IMonitor iMonitor) {
        this.c = (IMonitor) ZeusTransformUtils.wrapperContextForParams(iMonitor, IMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor.a
    public void a(INetworkExecutor.b bVar) {
        l.d(bVar, "response");
        this.g = bVar;
        g();
        Set<ProcessListener> set = this.b;
        l.b(set, "listenerSet");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ProcessListener) ZeusTransformUtils.preCheckCast(it.next(), ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(bVar);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor.a
    public void a(Throwable th) {
        l.d(th, "throwable");
        this.f = th;
        g();
        Set<ProcessListener> set = this.b;
        l.b(set, "listenerSet");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ProcessListener) ZeusTransformUtils.preCheckCast(it.next(), ProcessListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(th);
        }
    }

    public final JSONObject c() {
        JSONObject put = new JSONObject().put("page_url", this.h).put("request", this.i.a()).put("timestamp", this.j).put("expires", this.k);
        INetworkExecutor.b bVar = this.g;
        JSONObject put2 = put.put("response", bVar != null ? bVar.f() : null);
        l.b(put2, "JSONObject()\n        .pu…response?.toJSONObject())");
        return put2;
    }

    private final void g() {
        Class<?> cls;
        if (this.c == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.e;
        IMonitor iMonitor = this.c;
        if (iMonitor != null) {
            iMonitor.a(this.i, currentTimeMillis, this.g != null, this.d);
        }
        LogUtil logUtil = LogUtil.a;
        StringBuilder sb = new StringBuilder();
        sb.append("{ request: ");
        sb.append(this.i.getE());
        sb.append("], ");
        sb.append("duration: ");
        sb.append(currentTimeMillis);
        sb.append(", ");
        sb.append("hitState: ");
        sb.append(this.d);
        sb.append(", ");
        sb.append("content: ");
        sb.append(this.i.a());
        sb.append(", ");
        sb.append("error: ");
        Throwable th = this.f;
        sb.append((th == null || (cls = th.getClass()) == null) ? null : cls.getSimpleName());
        sb.append(" }");
        logUtil.b(sb.toString());
    }

    /* compiled from: PrefetchProcess.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/PrefetchProcess$Companion;", "", "()V", "fromJSONObject", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "requestObject", "Lorg/json/JSONObject;", "fromJSONObject$prefetch_release", "prefetch_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.y$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final PrefetchProcess a(JSONObject jSONObject) {
            l.d(jSONObject, "requestObject");
            String string = jSONObject.getString("page_url");
            l.b(string, "requestObject.getString(\"page_url\")");
            JSONObject jSONObject2 = jSONObject.getJSONObject("request");
            l.b(jSONObject2, "requestObject.getJSONObject(\"request\")");
            PrefetchProcess prefetchProcess = new PrefetchProcess(string, new PrefetchRequest(jSONObject2), jSONObject.getLong("timestamp"), jSONObject.getLong("expires"));
            JSONObject jSONObject3 = jSONObject.getJSONObject("response");
            INetworkExecutor.b bVar = new INetworkExecutor.b();
            l.b(jSONObject3, "this");
            prefetchProcess.b(bVar.a(jSONObject3));
            return prefetchProcess;
        }
    }
}

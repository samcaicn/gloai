package com.ss.ugc.effectplatform.task;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.algorithm.BuiltInResourceManager;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.listener.IModelDownloadEventListener;
import com.ss.ugc.effectplatform.model.ServerConfig;
import com.ss.ugc.effectplatform.model.TagInfo;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.model.net.DownloadableModelResponse;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.ss.ugc.effectplatform.util.NetworkUtils;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ab;

/* compiled from: FetchModelListTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0017B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchModelListTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "config", "Lcom/ss/ugc/effectplatform/EffectConfig;", "buildInAssetsManager", "Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "bid", "", "resultCallback", "Lcom/ss/ugc/effectplatform/task/FetchModelListTask$Callback;", "(Lcom/ss/ugc/effectplatform/EffectConfig;Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;ILcom/ss/ugc/effectplatform/task/FetchModelListTask$Callback;)V", "hasStarted", "Lbytekn/foundation/concurrent/lock/AtomicBoolean;", "buildRequest", "Lcom/ss/ugc/effectplatform/bridge/network/NetRequest;", "execute", "", "onCancel", "parseResponse", "Lcom/ss/ugc/effectplatform/model/ServerConfig;", "responseString", "", "waitForCompletion", "Callback", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchModelListTask extends BaseTask {
    private final c.a.b.c.a a;
    private final EffectConfig b;
    private final BuiltInResourceManager c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1180d;

    /* renamed from: e, reason: collision with root package name */
    private final a f1181e;

    /* compiled from: FetchModelListTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\f"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchModelListTask$Callback;", "", "onFail", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "bid", "", "onResult", "result", "Lcom/ss/ugc/effectplatform/model/ServerConfig;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(ServerConfig serverConfig, int i);

        void a(Exception exc, int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchModelListTask(EffectConfig config, BuiltInResourceManager buildInAssetsManager, int i, a aVar) {
        super(null, null, 2, null);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(config, "config");
        kotlin.jvm.internal.l.d(buildInAssetsManager, "buildInAssetsManager");
        this.b = config;
        this.c = buildInAssetsManager;
        this.f1180d = i;
        this.f1181e = aVar2;
        this.a = new c.a.b.c.a(false);
    }

    public final void c() {
        c.a.b.c.g gVar;
        gVar = k.a;
        gVar.a();
        try {
            if (!this.a.a()) {
                b();
                this.a.a(true);
            }
            ab abVar = ab.a;
        } finally {
            gVar.b();
        }
    }

    private final NetRequest d() {
        Object f2;
        Object f3;
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String f1070d = this.b.getF1070d();
        if (f1070d == null) {
            f1070d = "";
        }
        map.put("sdk_version", f1070d);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String i = this.b.getI();
        map2.put("device_type", i != null ? i : "");
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        EffectConfig.c g2 = this.b.getG();
        if (g2 == null) {
            g2 = EffectConfig.c.ONLINE;
        }
        map3.put("status", String.valueOf(g2.ordinal()));
        if (this.f1180d > 0) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("busi_id", String.valueOf(this.f1180d));
        }
        try {
            Result.a aVar = Result.a;
            f2 = Result.f(this.c.b("model/effect_local_config.json"));
        } catch (Throwable th) {
            Result.a aVar2 = Result.a;
            f2 = Result.f(kotlin.p.a(th));
        }
        if (Result.b(f2)) {
            f2 = null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(f2, String.class, "com.byted.broadcast.lite");
        if (str != null) {
            try {
                Result.a aVar3 = Result.a;
                IJsonConverter r = ((FetchModelListTask) ZeusTransformUtils.preCheckCast(this, FetchModelListTask.class, "com.byted.broadcast.lite")).b.getR();
                f3 = Result.f(r != null ? (TagInfo) ZeusTransformUtils.preCheckCast(r.getA().a(str, TagInfo.class), TagInfo.class, "com.byted.broadcast.lite") : null);
            } catch (Throwable th2) {
                Result.a aVar4 = Result.a;
                f3 = Result.f(kotlin.p.a(th2));
            }
            TagInfo tagInfo = (TagInfo) ZeusTransformUtils.preCheckCast(Result.b(f3) ? null : f3, TagInfo.class, "com.byted.broadcast.lite");
            if (tagInfo != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("tag", tagInfo.getTag());
            }
        }
        hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(EffectRequestUtil.a.a(this.b), Map.class, "com.byted.broadcast.lite"));
        return new NetRequest(NetworkUtils.a.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), kotlin.jvm.internal.l.a(this.b.getB(), (Object) "/model/api/arithmetics")), HTTPMethod.GET, null, null, null, false, 60, null);
    }

    private final ServerConfig a(String str) {
        Map<String, List<ModelInfo>> arithmetics;
        IJsonConverter r = this.b.getR();
        DownloadableModelResponse downloadableModelResponse = r != null ? (DownloadableModelResponse) ZeusTransformUtils.preCheckCast(r.getA().a(str, DownloadableModelResponse.class), DownloadableModelResponse.class, "com.byted.broadcast.lite") : null;
        if (downloadableModelResponse == null) {
            return null;
        }
        c.a.g.c cVar = new c.a.g.c();
        int status_code = downloadableModelResponse.getStatus_code();
        if (status_code == 0) {
            DownloadableModelResponse.Data data = downloadableModelResponse.getData();
            if (data != null && (arithmetics = data.getArithmetics()) != null) {
                Iterator<Map.Entry<String, List<ModelInfo>>> it = arithmetics.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                    List list = (List) ZeusTransformUtils.preCheckCast(arithmetics.get(str2), List.class, "com.byted.broadcast.lite");
                    if (list == null) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("modelInfo list is null".toString()), Throwable.class, "com.byted.broadcast.lite"));
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        cVar.a(str2, (ModelInfo) ZeusTransformUtils.preCheckCast(it2.next(), ModelInfo.class, "com.byted.broadcast.lite"));
                    }
                }
                if (arithmetics != null) {
                    return new ServerConfig(cVar);
                }
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("status_code == 0 but data == null, indicates there may be an internal server error"), Throwable.class, "com.byted.broadcast.lite"));
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("status code == " + status_code + " , indicates there is no model config from server, sdk version is " + this.b.getF1070d()), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public void f() {
        ByteReadStream b;
        c.a.g.e a2 = c.a.g.e.a.a();
        try {
            if (getA()) {
                return;
            }
            NetRequest d2 = d();
            INetworkClient iNetworkClient = (INetworkClient) ZeusTransformUtils.preCheckCast(this.b.r().a(), INetworkClient.class, "com.byted.broadcast.lite");
            NetResponse a3 = iNetworkClient != null ? iNetworkClient.a(d2) : null;
            String a4 = (a3 == null || (b = a3.getB()) == null) ? null : com.ss.ugc.effectplatform.f.c.a(b);
            if (a4 != null) {
                if (!TextUtils.a.a(a4)) {
                    ServerConfig a5 = a(a4);
                    if (a5 != null) {
                        a aVar = this.f1181e;
                        if (aVar != null) {
                            aVar.a(a5, this.f1180d);
                        }
                        IModelDownloadEventListener h = this.b.getH();
                        if (h != null) {
                            h.a(true, null, a2.a(), this.b.getF1070d());
                        }
                    } else {
                        a aVar2 = this.f1181e;
                        if (aVar2 != null) {
                            aVar2.a((Exception) ZeusTransformUtils.preCheckCast(new RuntimeException("result return null when parseResponse"), Exception.class, "com.byted.broadcast.lite"), this.f1180d);
                        }
                    }
                } else {
                    a aVar3 = this.f1181e;
                    if (aVar3 != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("responseString is empty when convertToString, errorMsg: ");
                        sb.append(a3 != null ? a3.getF1081d() : null);
                        aVar3.a((Exception) ZeusTransformUtils.preCheckCast(new RuntimeException(sb.toString()), Exception.class, "com.byted.broadcast.lite"), this.f1180d);
                    }
                }
                if (a4 != null) {
                    return;
                }
            }
            FetchModelListTask fetchModelListTask = (FetchModelListTask) ZeusTransformUtils.preCheckCast(this, FetchModelListTask.class, "com.byted.broadcast.lite");
            a aVar4 = fetchModelListTask.f1181e;
            if (aVar4 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("responseString return null when convertToString, errorMsg: ");
                sb2.append(a3 != null ? a3.getF1081d() : null);
                aVar4.a((Exception) ZeusTransformUtils.preCheckCast(new RuntimeException(sb2.toString()), Exception.class, "com.byted.broadcast.lite"), fetchModelListTask.f1180d);
            }
        } catch (Exception e2) {
            IModelDownloadEventListener h2 = this.b.getH();
            if (h2 != null) {
                h2.a(false, e2.getMessage(), a2.a(), this.b.getF1070d());
            }
            a aVar5 = this.f1181e;
            if (aVar5 != null) {
                aVar5.a(e2, this.f1180d);
            }
        }
    }
}

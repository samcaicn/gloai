package com.bytedance.android.annie.resource;

import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.resource.RequestTask;
import com.bytedance.android.annie.service.resource.Response;
import com.bytedance.forest.b.m;
import com.bytedance.forest.b.n;
import com.bytedance.forest.b.q;
import com.bytedance.forest.b.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: RequestTaskAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B<\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012%\b\u0002\u0010\u0006\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\u0002\u0010\rJ\b\u0010\u0010\u001a\u00020\fH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016J\f\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0002J\f\u0010\u0016\u001a\u00020\u0017*\u00020\u0005H\u0002J\f\u0010\u0018\u001a\u00020\u0019*\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0006\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/annie/resource/RequestTaskAdapter;", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "url", "", "requestConfig", "Lcom/bytedance/android/annie/service/resource/RequestConfig;", "resolve", "Lkotlin/Function1;", "Lcom/bytedance/android/annie/service/resource/Response;", "Lkotlin/ParameterName;", "name", "response", "", "(Ljava/lang/String;Lcom/bytedance/android/annie/service/resource/RequestConfig;Lkotlin/jvm/functions/Function1;)V", "requestOperation", "Lcom/bytedance/forest/model/RequestOperation;", "cancel", "createRequestOption", "execute", "toAnnieResponse", "Lcom/bytedance/android/annie/resource/ResponseAdapter;", "Lcom/bytedance/forest/model/Response;", "toForestRequest", "Lcom/bytedance/forest/model/RequestParams;", "toForestScene", "Lcom/bytedance/forest/model/Scene;", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "annie-forest_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RequestTaskAdapter extends RequestTask {

    /* renamed from: a, reason: collision with root package name */
    private m f1516a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1517b;

    /* renamed from: c, reason: collision with root package name */
    private final RequestConfig f1518c;
    private final Function1<Response, ab> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestTaskAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/forest/model/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends kotlin.jvm.internal.m implements Function1<q, ab> {
        a() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((q) ZeusTransformUtils.preCheckCast(obj, q.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(q qVar) {
            l.d(qVar, "it");
            RequestTaskAdapter.this.d.invoke(RequestTaskAdapter.this.a(qVar));
        }
    }

    public RequestTaskAdapter(String str, RequestConfig requestConfig, Function1<? super Response, ab> function1) {
        Function1<Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(requestConfig, "requestConfig");
        this.f1517b = str;
        this.f1518c = requestConfig;
        this.d = function12;
        this.f1516a = c();
    }

    public /* synthetic */ RequestTaskAdapter(String str, RequestConfig requestConfig, Function1 function1, int i, g gVar) {
        this(str, requestConfig, (i & 4) != 0 ? (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, "com.byted.broadcast.lite") : (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    private final m c() {
        if (this.d == null) {
            com.bytedance.forest.a a2 = ForestLoader.f1512a.a();
            if (a2 != null) {
                return a2.a(this.f1517b, a(this.f1518c));
            }
            return null;
        }
        com.bytedance.forest.a a3 = ForestLoader.f1512a.a();
        if (a3 != null) {
            return a3.a(this.f1517b, a(this.f1518c), (Function1) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    private final s a(AnnieResType annieResType) {
        int i = j.f1520a[annieResType.ordinal()];
        if (i == 1) {
            return s.k;
        }
        if (i == 2) {
            return s.l;
        }
        if (i == 3) {
            return s.a;
        }
        if (i == 4) {
            return s.j;
        }
        return s.m;
    }

    private final n a(RequestConfig requestConfig) {
        n nVar = new n(a(requestConfig.getResType()));
        nVar.c(requestConfig.getF1869a());
        nVar.a(Boolean.valueOf(requestConfig.getF1870b()));
        nVar.a(requestConfig.getF1870b());
        nVar.b(requestConfig.getF1871c());
        nVar.q().putAll(requestConfig.d());
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResponseAdapter a(q qVar) {
        return new ResponseAdapter(qVar);
    }

    @Override // com.bytedance.android.annie.service.resource.RequestTask
    public Response a() {
        q a2;
        m mVar = this.f1516a;
        return (Response) ZeusTransformUtils.preCheckCast((mVar == null || (a2 = mVar.a()) == null) ? null : a(a2), Response.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.service.resource.RequestTask
    public void b() {
        m mVar = this.f1516a;
        if (mVar != null) {
            mVar.b();
        }
    }
}

package com.bytedance.android.annie.resource;

import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.service.resource.Response;
import com.bytedance.forest.b.o;
import com.bytedance.forest.b.q;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ResponseAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0014\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/resource/ResponseAdapter;", "Lcom/bytedance/android/annie/service/resource/Response;", "realResponse", "Lcom/bytedance/forest/model/Response;", "(Lcom/bytedance/forest/model/Response;)V", "provideBytes", "", "providePerformanceInfo", "", "", "", "provideWebResponse", "Landroid/webkit/WebResourceResponse;", "annie-forest_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ResponseAdapter extends Response {

    /* renamed from: a, reason: collision with root package name */
    private final q f1525a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseAdapter(q qVar) {
        super(qVar.i());
        l.d(qVar, "realResponse");
        this.f1525a = qVar;
        a(qVar.n());
        b(qVar.a());
        if (!qVar.i()) {
            a(qVar.j().toString());
        }
        b(q.a(qVar, (o) null, 1, (Object) null));
    }

    @Override // com.bytedance.android.annie.service.resource.Response
    public Map<String, Long> a() {
        return this.f1525a.b();
    }

    @Override // com.bytedance.android.annie.service.resource.Response
    public WebResourceResponse b() {
        return this.f1525a.g();
    }

    @Override // com.bytedance.android.annie.service.resource.Response
    public byte[] c() {
        return this.f1525a.d();
    }
}

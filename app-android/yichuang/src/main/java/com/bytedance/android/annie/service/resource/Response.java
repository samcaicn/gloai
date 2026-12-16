package com.bytedance.android.annie.service.resource;

import android.webkit.WebResourceResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Response.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0014\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0004R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/annie/service/resource/Response;", "", "isSucceed", "", "(Z)V", "errorInfo", "", "getErrorInfo", "()Ljava/lang/String;", "setErrorInfo", "(Ljava/lang/String;)V", "isCache", "()Z", "setCache", "isCanceled", "setCanceled", "sourceFrom", "getSourceFrom", "setSourceFrom", "provideBytes", "", "providePerformanceInfo", "", "", "provideWebResponse", "Landroid/webkit/WebResourceResponse;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.o.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class Response {

    /* renamed from: b, reason: collision with root package name */
    private boolean f1874b;
    private boolean d;
    private final boolean e;

    /* renamed from: a, reason: collision with root package name */
    private String f1873a = "";

    /* renamed from: c, reason: collision with root package name */
    private String f1875c = "";

    public WebResourceResponse b() {
        return null;
    }

    public byte[] c() {
        return null;
    }

    public Response(boolean z) {
        this.e = z;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.f1873a = str;
    }

    /* renamed from: d, reason: from getter */
    public final String getF1873a() {
        return this.f1873a;
    }

    public final void a(boolean z) {
        this.f1874b = z;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getF1874b() {
        return this.f1874b;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.f1875c = str;
    }

    /* renamed from: f, reason: from getter */
    public final String getF1875c() {
        return this.f1875c;
    }

    public final void b(boolean z) {
        this.d = z;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    public Map<String, Long> a() {
        return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    }
}

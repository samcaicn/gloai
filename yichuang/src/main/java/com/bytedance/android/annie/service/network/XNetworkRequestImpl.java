package com.bytedance.android.annie.service.network;

import android.util.Log;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.http.RequestContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.w;
import kotlin.o;

/* compiled from: NetworkRequestImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J>\u0010\u000b\u001a0\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u000e0\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cJ\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/annie/service/network/XNetworkRequestImpl;", "", "()V", "CONTENT_ENCODING", "", "CONTENT_TYPE", "TAG", "createRequestContext", "Lcom/bytedance/ttnet/http/RequestContext;", "request", "Lcom/bytedance/android/annie/service/network/HttpRequest;", "parseBaseInfo", "Lkotlin/Triple;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "parseHeaderList", "", "Lcom/bytedance/retrofit2/client/Header;", "parseInternalErrorCode", "", NotificationCompat.CATEGORY_MESSAGE, "parseTypedOutput", "Lcom/bytedance/retrofit2/mime/TypedOutput;", "requestForStream", "Lcom/bytedance/android/annie/service/network/AbsStreamConnection;", "method", "Lcom/bytedance/android/annie/service/network/RequestMethod;", "hostNetworkDepend", "Lcom/bytedance/android/annie/depend/IHostNetworkDepend;", "requestForString", "Lcom/bytedance/android/annie/service/network/AbsStringConnection;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.r, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XNetworkRequestImpl {

    /* renamed from: a, reason: collision with root package name */
    public static final XNetworkRequestImpl f1859a = new XNetworkRequestImpl();

    private XNetworkRequestImpl() {
    }

    private final kotlin.s<String, String, LinkedHashMap<String, String>> a(HttpRequest httpRequest) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair parseUrl = UrlUtils.parseUrl(new UrlBuilder(httpRequest.getK()).build(), (Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite"));
        return new kotlin.s<>((String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, "com.byted.broadcast.lite"), linkedHashMap);
    }

    private final List<Header> b(HttpRequest httpRequest) {
        List<Header> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        LinkedHashMap<String, String> a2 = httpRequest.a();
        if (a2 != null) {
            Iterator it = ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                list.add(new Header((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
            }
        }
        String e = httpRequest.getE();
        if (e != null) {
            list.add(new Header("Content-Encoding", e));
        }
        String f = httpRequest.getF();
        if (f != null) {
            list.add(new Header("Content-Type", f));
        }
        return list;
    }

    private final RequestContext c(HttpRequest httpRequest) {
        RequestContext requestContext = new RequestContext();
        requestContext.timeout_connect = httpRequest.getG();
        requestContext.timeout_read = httpRequest.getH();
        requestContext.timeout_write = httpRequest.getI();
        requestContext.force_handle_response = !httpRequest.getF1841b();
        return requestContext;
    }

    private final TypedOutput d(HttpRequest httpRequest) {
        TypedOutput typedOutput = (TypedOutput) ZeusTransformUtils.preCheckCast((Object) null, TypedOutput.class, "com.byted.broadcast.lite");
        LinkedHashMap<String, File> j = httpRequest.j();
        if (j != null) {
            if (!(!((Map) ZeusTransformUtils.preCheckCast(j, Map.class, "com.byted.broadcast.lite")).isEmpty())) {
                j = null;
            }
            if (j != null) {
                MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
                Map<String, String> c2 = httpRequest.c();
                if (c2 != null) {
                    Iterator<Map.Entry<String, String>> it = c2.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        multipartTypedOutput.addPart((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (TypedOutput) ZeusTransformUtils.preCheckCast(new TypedString((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")), TypedOutput.class, "com.byted.broadcast.lite"));
                    }
                }
                Iterator it2 = ((Map) ZeusTransformUtils.preCheckCast(j, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    multipartTypedOutput.addPart((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (TypedOutput) ZeusTransformUtils.preCheckCast(new TypedFile((String) null, (File) ZeusTransformUtils.preCheckCast(entry2.getValue(), File.class, "com.byted.broadcast.lite")), TypedOutput.class, "com.byted.broadcast.lite"));
                }
                return (TypedOutput) ZeusTransformUtils.preCheckCast(multipartTypedOutput, TypedOutput.class, "com.byted.broadcast.lite");
            }
        }
        if (httpRequest.getD() != null) {
            typedOutput = (TypedOutput) ZeusTransformUtils.preCheckCast(new TypedByteArray(httpRequest.getF(), httpRequest.getD(), new String[0]), TypedOutput.class, "com.byted.broadcast.lite");
        }
        return typedOutput;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:20|(9:96|23|(9:25|26|27|28|29|(4:31|(1:33)(3:64|(1:66)(1:68)|67)|34|(6:36|(2:37|(3:39|(2:41|42)(2:44|45)|43)(1:46))|47|48|49|(3:51|52|53)))|69|49|(0))(1:93)|55|56|57|58|52|53)|22|23|(0)(0)|55|56|57|58|52|53) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0331, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0333, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02fa  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.internal.w$d] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [kotlin.jvm.internal.w$d] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18, types: [kotlin.jvm.internal.w$d] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlin.jvm.internal.w$d] */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AbsStringConnection a(com.bytedance.android.annie.service.network.RequestMethod r32, com.bytedance.android.annie.service.network.HttpRequest r33, com.bytedance.android.annie.depend.IHostNetworkDepend r34) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.network.XNetworkRequestImpl.a(com.bytedance.android.annie.service.network.m, com.bytedance.android.annie.service.network.i, com.bytedance.android.annie.depend.IHostNetworkDepend):com.bytedance.android.annie.service.network.b");
    }

    /* compiled from: NetworkRequestImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\r\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u0004J$\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/annie/service/network/XNetworkRequestImpl$requestForString$3", "Lcom/bytedance/android/annie/service/network/AbsStringConnection;", "getClientCode", "", "()Ljava/lang/Integer;", "getErrorMsg", "", "getException", "", "getResponseCode", "getResponseHeader", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "getStringResponseBody", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.network.r$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends AbsStringConnection {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LinkedHashMap f1863a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ w.b f1864b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ w.d f1865c;
        final /* synthetic */ w.d d;
        final /* synthetic */ w.d e;
        final /* synthetic */ w.b f;

        b(LinkedHashMap linkedHashMap, w.b bVar, w.d dVar, w.d dVar2, w.d dVar3, w.b bVar2) {
            this.f1863a = linkedHashMap;
            this.f1864b = bVar;
            this.f1865c = dVar;
            this.d = dVar2;
            this.e = dVar3;
            this.f = bVar2;
        }

        @Override // com.bytedance.android.annie.service.network.AbsStringConnection
        public LinkedHashMap<String, String> b() {
            return this.f1863a;
        }

        @Override // com.bytedance.android.annie.service.network.AbsStringConnection
        public Integer c() {
            return Integer.valueOf(this.f1864b.a);
        }

        @Override // com.bytedance.android.annie.service.network.AbsStringConnection
        public String a() {
            return (String) ZeusTransformUtils.preCheckCast(this.f1865c.a, String.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.network.AbsStringConnection
        public String d() {
            return (String) ZeusTransformUtils.preCheckCast(this.d.a, String.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.network.AbsStringConnection
        public Throwable e() {
            return (Throwable) ZeusTransformUtils.preCheckCast(this.e.a, Throwable.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.network.AbsStringConnection
        public Integer f() {
            return Integer.valueOf(this.f.a);
        }
    }

    private final int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            o.a aVar = kotlin.o.a;
            int b2 = kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "InternalErrorCode=", 0, false, 6, (Object) null);
            String substring = str.substring(b2 + 18, kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), ',', b2, false, 4, (Object) null));
            kotlin.jvm.internal.l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return Integer.parseInt(substring);
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            Object f = kotlin.o.f(kotlin.p.a(th));
            if (kotlin.o.b(f)) {
                f = 0;
            }
            return ((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite")).intValue();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(9:82|19|(9:21|22|23|24|25|(4:27|(1:29)(1:60)|30|(6:32|(2:33|(3:35|(2:37|38)(2:40|41)|39)(1:42))|43|44|45|(3:47|48|49)))|61|45|(0))(1:79)|51|52|53|54|48|49)|18|19|(0)(0)|51|52|53|54|48|49) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0260, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0262, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0229  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13, types: [int[]] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object, java.lang.ref.WeakReference] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v33, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.jvm.internal.w$d] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AbsStreamConnection b(com.bytedance.android.annie.service.network.RequestMethod r29, com.bytedance.android.annie.service.network.HttpRequest r30, com.bytedance.android.annie.depend.IHostNetworkDepend r31) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.network.XNetworkRequestImpl.b(com.bytedance.android.annie.service.network.m, com.bytedance.android.annie.service.network.i, com.bytedance.android.annie.depend.IHostNetworkDepend):com.bytedance.android.annie.service.network.a");
    }

    /* compiled from: NetworkRequestImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J$\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000fj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u0010H\u0016¨\u0006\u0011"}, d2 = {"com/bytedance/android/annie/service/network/XNetworkRequestImpl$requestForStream$3", "Lcom/bytedance/android/annie/service/network/AbsStreamConnection;", "cancel", "", "getClientCode", "", "()Ljava/lang/Integer;", "getErrorMsg", "", "getException", "", "getInputStreamResponseBody", "Ljava/io/InputStream;", "getResponseCode", "getResponseHeader", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.network.r$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends AbsStreamConnection {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LinkedHashMap f1860a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ w.b f1861b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ w.d f1862c;
        final /* synthetic */ w.d d;
        final /* synthetic */ w.d e;
        final /* synthetic */ w.b f;
        final /* synthetic */ w.d g;

        a(LinkedHashMap linkedHashMap, w.b bVar, w.d dVar, w.d dVar2, w.d dVar3, w.b bVar2, w.d dVar4) {
            this.f1860a = linkedHashMap;
            this.f1861b = bVar;
            this.f1862c = dVar;
            this.d = dVar2;
            this.e = dVar3;
            this.f = bVar2;
            this.g = dVar4;
        }

        @Override // com.bytedance.android.annie.service.network.AbsStreamConnection
        public LinkedHashMap<String, String> b() {
            return this.f1860a;
        }

        @Override // com.bytedance.android.annie.service.network.AbsStreamConnection
        public int c() {
            return this.f1861b.a;
        }

        @Override // com.bytedance.android.annie.service.network.AbsStreamConnection
        public InputStream a() {
            return (InputStream) ZeusTransformUtils.preCheckCast(this.f1862c.a, InputStream.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.network.AbsStreamConnection
        public String d() {
            return (String) ZeusTransformUtils.preCheckCast(this.d.a, String.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.network.AbsStreamConnection
        public Throwable e() {
            return (Throwable) ZeusTransformUtils.preCheckCast(this.e.a, Throwable.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.network.AbsStreamConnection
        public Integer f() {
            return Integer.valueOf(this.f.a);
        }

        @Override // com.bytedance.android.annie.service.network.AbsStreamConnection
        public void g() {
            Call call;
            try {
                InputStream inputStream = (InputStream) ZeusTransformUtils.preCheckCast(this.f1862c.a, InputStream.class, "com.byted.broadcast.lite");
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                Log.e("HostNetworkDependImpl", "close inputStream failed", th);
            }
            try {
                WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(this.g.a, WeakReference.class, "com.byted.broadcast.lite");
                if (weakReference == null || (call = (Call) ZeusTransformUtils.preCheckCast(weakReference.get(), Call.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                kotlin.jvm.internal.l.b(call, "it");
                if (call.isCanceled()) {
                    return;
                }
                call.cancel();
            } catch (Throwable th2) {
                Log.e("HostNetworkDependImpl", "close call failed", th2);
            }
        }
    }
}

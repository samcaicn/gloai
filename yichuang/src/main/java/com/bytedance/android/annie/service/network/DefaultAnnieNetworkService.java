package com.bytedance.android.annie.service.network;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;

/* compiled from: DefaultAnnieNetworkService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JB\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u0010H\u0016JH\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u0012H\u0016JH\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u0012H\u0016J1\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00190\u0018H\u0096\u0002JB\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\r2\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0019\u0018\u00010\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0 H\u0016J\b\u0010!\u001a\u00020\rH\u0016J\b\u0010\"\u001a\u00020\rH\u0016J*\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020)H\u0016J\u001c\u0010*\u001a\u00020$2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J@\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00190\u00182\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u000202H\u0016JU\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\r2\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0019\u0018\u00010\u00182\b\u00100\u001a\u0004\u0018\u00010\r2\b\u00101\u001a\u0004\u0018\u0001022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u00103JX\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00190\u00182\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u0002022\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\rH\u0016R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u00068"}, d2 = {"Lcom/bytedance/android/annie/service/network/DefaultAnnieNetworkService;", "Lcom/bytedance/android/annie/service/network/IAnnieNetworkService;", "()V", "emptyCall", "Lcom/bytedance/android/annie/service/network/AnnieCall;", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "getEmptyCall", "()Lcom/bytedance/android/annie/service/network/AnnieCall;", "emptyCall$delegate", "Lkotlin/Lazy;", "doPost", "Ljava/io/InputStream;", "url", "", "contentType", "headers", "", "params", "", "downloadFile", "addCommonPara", "", "maxLength", "", "", "Landroid/util/Pair;", "extraInfo", "downloadFileStreaming", "get", "addCommonParam", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/bytedance/android/annie/service/network/AnnieCall;", "getCommonParams", "", "getHostDomain", "getNetworkAccessType", "handleFetchError", "", "view", "Landroid/view/View;", "method", "throwable", "", "handleStatusCodeInterception", "result", "Lcom/google/gson/JsonObject;", "context", "Landroid/content/Context;", "post", "mediaType", "body", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;[BLjava/lang/Boolean;)Lcom/bytedance/android/annie/service/network/AnnieCall;", "uploadFile", "length", "", "md5Stub", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultAnnieNetworkService implements IAnnieNetworkService {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.g f1836a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1837a, Function0.class, "com.byted.broadcast.lite"));

    public final c<f> a() {
        return (c) ZeusTransformUtils.preCheckCast(this.f1836a.a(), c.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public InputStream doPost(String url, String contentType, Map<String, String> headers, Map<String, Object> params) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(headers, Map.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(url, "url");
        kotlin.jvm.internal.l.d(contentType, "contentType");
        kotlin.jvm.internal.l.d(map, "headers");
        kotlin.jvm.internal.l.d(map2, "params");
        return null;
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public String getHostDomain() {
        return "";
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public String getNetworkAccessType() {
        return "";
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public void handleFetchError(View view, String url, String method, Throwable throwable) {
        kotlin.jvm.internal.l.d(url, "url");
        kotlin.jvm.internal.l.d(method, "method");
        kotlin.jvm.internal.l.d(throwable, "throwable");
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public void handleStatusCodeInterception(JsonObject result, Context context) {
    }

    /* compiled from: DefaultAnnieNetworkService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/annie/service/network/DefaultAnnieNetworkService$emptyCall$2$1", "invoke", "()Lcom/bytedance/android/annie/service/network/DefaultAnnieNetworkService$emptyCall$2$1;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.network.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<AnonymousClass1> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1837a = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.annie.service.network.g$a$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new c<f>() { // from class: com.bytedance.android.annie.service.network.g.a.1
                @Override // com.bytedance.android.annie.service.network.c
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public f a() {
                    return new f();
                }
            };
        }
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> get(String str, List<Pair<String, String>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(list2, "headers");
        return a();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> get(String str, List<Pair<String, String>> list, Boolean bool) {
        kotlin.jvm.internal.l.d(str, "url");
        return a();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> post(String str, List<Pair<String, String>> list, String str2, byte[] bArr) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(list2, "headers");
        kotlin.jvm.internal.l.d(str2, "mediaType");
        kotlin.jvm.internal.l.d(bArr, "body");
        return a();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> post(String str, List<Pair<String, String>> list, String str2, byte[] bArr, Boolean bool) {
        kotlin.jvm.internal.l.d(str, "url");
        return a();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> downloadFile(boolean z, int i, String str, List<Pair<String, String>> list, Object obj) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(list2, "headers");
        kotlin.jvm.internal.l.d(obj, "extraInfo");
        return a();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> downloadFileStreaming(boolean z, int i, String str, List<Pair<String, String>> list, Object obj) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(list2, "headers");
        kotlin.jvm.internal.l.d(obj, "extraInfo");
        return a();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> uploadFile(int i, String str, List<Pair<String, String>> list, String str2, byte[] bArr, long j, String str3) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(list2, "headers");
        kotlin.jvm.internal.l.d(str2, "mediaType");
        kotlin.jvm.internal.l.d(bArr, "body");
        kotlin.jvm.internal.l.d(str3, "md5Stub");
        return a();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public Map<String, String> getCommonParams() {
        return ak.a();
    }
}

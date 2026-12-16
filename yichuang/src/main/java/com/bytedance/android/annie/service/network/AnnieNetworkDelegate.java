package com.bytedance.android.annie.service.network;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: DefaultAnnieNetworkService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J»\u0001\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00070\u00072F\u0010\t\u001aB\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u000b0\n2F\u0010\f\u001aB\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\r0\r \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\r0\r\u0018\u00010\u000b0\nH\u0096\u0001Jõ\u0001\u0010\u000e\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u009b\u0001\u0010\t\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016 \u0005*J\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016\u0018\u00010\u00170\u00152\u000e\u0010\u0018\u001a\n \u0005*\u0004\u0018\u00010\r0\rH\u0096\u0001Jõ\u0001\u0010\u0019\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u009b\u0001\u0010\t\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016 \u0005*J\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016\u0018\u00010\u00170\u00152\u000e\u0010\u0018\u001a\n \u0005*\u0004\u0018\u00010\r0\rH\u0096\u0001JÕ\u0001\u0010\u001a\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u009b\u0001\u0010\t\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016 \u0005*J\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016\u0018\u00010\u00170\u0015H\u0096\u0003Jê\u0001\u0010\u001a\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u009b\u0001\u0010\t\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016 \u0005*J\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016\u0018\u00010\u00170\u00152\u000e\u0010\u001b\u001a\n \u0005*\u0004\u0018\u00010\u00120\u0012H\u0096\u0003¢\u0006\u0002\u0010\u001cJI\u0010\u001d\u001aB\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u000b0\nH\u0096\u0001J\u0011\u0010\u001e\u001a\n \u0005*\u0004\u0018\u00010\u00070\u0007H\u0096\u0001J\u0011\u0010\u001f\u001a\n \u0005*\u0004\u0018\u00010\u00070\u0007H\u0096\u0001JC\u0010 \u001a\u00020!2\u000e\u0010\"\u001a\n \u0005*\u0004\u0018\u00010#0#2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u000e\u0010$\u001a\n \u0005*\u0004\u0018\u00010\u00070\u00072\u000e\u0010%\u001a\n \u0005*\u0004\u0018\u00010&0&H\u0096\u0001J)\u0010'\u001a\u00020!2\u000e\u0010(\u001a\n \u0005*\u0004\u0018\u00010)0)2\u000e\u0010*\u001a\n \u0005*\u0004\u0018\u00010+0+H\u0096\u0001Jõ\u0001\u0010,\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u009b\u0001\u0010\t\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016 \u0005*J\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016\u0018\u00010\u00170\u00152\u000e\u0010-\u001a\n \u0005*\u0004\u0018\u00010\u00070\u00072\u000e\u0010.\u001a\n \u0005*\u0004\u0018\u00010/0/H\u0096\u0001J\u008a\u0002\u0010,\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u009b\u0001\u0010\t\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016 \u0005*J\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016\u0018\u00010\u00170\u00152\u000e\u0010-\u001a\n \u0005*\u0004\u0018\u00010\u00070\u00072\u000e\u0010.\u001a\n \u0005*\u0004\u0018\u00010/0/2\u000e\u0010\u001b\u001a\n \u0005*\u0004\u0018\u00010\u00120\u0012H\u0096\u0001¢\u0006\u0002\u00100J\u0095\u0002\u00101\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u009b\u0001\u0010\t\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016 \u0005*J\u0012D\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00160\u0016\u0018\u00010\u00170\u00152\u000e\u0010-\u001a\n \u0005*\u0004\u0018\u00010\u00070\u00072\u000e\u0010.\u001a\n \u0005*\u0004\u0018\u00010/0/2\u0006\u00102\u001a\u0002032\u000e\u00104\u001a\n \u0005*\u0004\u0018\u00010\u00070\u0007H\u0096\u0001¨\u00065"}, d2 = {"Lcom/bytedance/android/annie/service/network/AnnieNetworkDelegate;", "Lcom/bytedance/android/annie/service/network/IAnnieNetworkService;", "()V", "doPost", "Ljava/io/InputStream;", "kotlin.jvm.PlatformType", "url", "", "contentType", "headers", "", "", "params", "", "downloadFile", "Lcom/bytedance/android/annie/service/network/AnnieCall;", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "addCommonPara", "", "maxLength", "", "", "Landroid/util/Pair;", "", "extraInfo", "downloadFileStreaming", "get", "addCommonParam", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/bytedance/android/annie/service/network/AnnieCall;", "getCommonParams", "getHostDomain", "getNetworkAccessType", "handleFetchError", "", "view", "Landroid/view/View;", "method", "throwable", "", "handleStatusCodeInterception", "result", "Lcom/google/gson/JsonObject;", "context", "Landroid/content/Context;", "post", "mediaType", "body", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;[BLjava/lang/Boolean;)Lcom/bytedance/android/annie/service/network/AnnieCall;", "uploadFile", "length", "", "md5Stub", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieNetworkDelegate implements IAnnieNetworkService {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieNetworkDelegate f1829a = new AnnieNetworkDelegate();

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ IAnnieNetworkService f1830b = (IAnnieNetworkService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAnnieNetworkService.class), IAnnieNetworkService.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public InputStream doPost(String url, String contentType, Map<String, String> headers, Map<String, Object> params) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(headers, Map.class, "com.byted.broadcast.lite");
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(url, "url");
        return this.f1830b.doPost(url, contentType, map, map2);
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> downloadFile(boolean z, int i, String str, List<Pair<String, String>> list, Object obj) {
        List<Pair<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        return this.f1830b.downloadFile(z, i, str, list2, obj);
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> downloadFileStreaming(boolean z, int i, String str, List<Pair<String, String>> list, Object obj) {
        List<Pair<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        return this.f1830b.downloadFileStreaming(z, i, str, list2, obj);
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> get(String str, List<Pair<String, String>> list) {
        List<Pair<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        return this.f1830b.get(str, list2);
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> get(String str, List<Pair<String, String>> list, Boolean bool) {
        List<Pair<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        return this.f1830b.get(str, list2, bool);
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public Map<String, String> getCommonParams() {
        return this.f1830b.getCommonParams();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public String getHostDomain() {
        return this.f1830b.getHostDomain();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public String getNetworkAccessType() {
        return this.f1830b.getNetworkAccessType();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public void handleFetchError(View view, String url, String method, Throwable throwable) {
        kotlin.jvm.internal.l.d(url, "url");
        this.f1830b.handleFetchError(view, url, method, throwable);
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public void handleStatusCodeInterception(JsonObject result, Context context) {
        this.f1830b.handleStatusCodeInterception(result, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> post(String str, List<Pair<String, String>> list, String str2, byte[] bArr) {
        List<Pair<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        return this.f1830b.post(str, list2, str2, bArr);
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> post(String str, List<Pair<String, String>> list, String str2, byte[] bArr, Boolean bool) {
        List<Pair<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        return this.f1830b.post(str, list2, str2, bArr, bool);
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public c<f> uploadFile(int i, String str, List<Pair<String, String>> list, String str2, byte[] bArr, long j, String str3) {
        List<Pair<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        return this.f1830b.uploadFile(i, str, list2, str2, bArr, j, str3);
    }

    private AnnieNetworkDelegate() {
    }
}

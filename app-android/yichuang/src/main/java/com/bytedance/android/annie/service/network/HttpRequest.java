package com.bytedance.android.annie.service.network;

import com.bytedance.android.annie.depend.IHostNetworkDepend;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: HttpRequest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u0002002\u0006\u0010-\u001a\u00020.J\u000e\u00101\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u000e\u00102\u001a\u0002002\u0006\u0010-\u001a\u00020.J\u000e\u00103\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u000e\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u0006\u00105\u001a\u00020\u0003J\u0006\u00106\u001a\u00020\u0003J*\u0010\u0015\u001a\u00020\u00002\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0014J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018J\u001a\u0010\u001d\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001cJ*\u0010!\u001a\u00020\u00002\"\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020 0\u0013j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020 `\u0014J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\nJ\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010%J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\nR\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R^\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00142&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR:\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001c2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR^\u0010!\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020 \u0018\u00010\u0013j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020 \u0018\u0001`\u00142&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020 \u0018\u00010\u0013j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020 \u0018\u0001`\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u001e\u0010#\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\rR\"\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0005\u001a\u0004\u0018\u00010%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\r¨\u00067"}, d2 = {"Lcom/bytedance/android/annie/service/network/HttpRequest;", "", "url", "", "(Ljava/lang/String;)V", "<set-?>", "", "cacheTime", "getCacheTime", "()I", "", "connectTimeOut", "getConnectTimeOut", "()J", "contentEncoding", "getContentEncoding", "()Ljava/lang/String;", "contentType", "getContentType", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "headers", "getHeaders", "()Ljava/util/LinkedHashMap;", "", "needAddCommonParams", "getNeedAddCommonParams", "()Z", "", "params", "getParams", "()Ljava/util/Map;", "Ljava/io/File;", "postFilePart", "getPostFilePart", "readTimeOut", "getReadTimeOut", "", "sendData", "getSendData", "()[B", "writeTimeOut", "getWriteTimeOut", "doDeleteForString", "Lcom/bytedance/android/annie/service/network/AbsStringConnection;", "hostNetworkDepend", "Lcom/bytedance/android/annie/depend/IHostNetworkDepend;", "doDownloadFile", "Lcom/bytedance/android/annie/service/network/AbsStreamConnection;", "doGetForString", "doPostForStream", "doPostForString", "doPutForString", "getInfo", "getUrl", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HttpRequest {

    /* renamed from: a, reason: collision with root package name */
    private LinkedHashMap<String, String> f1840a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1841b;

    /* renamed from: c, reason: collision with root package name */
    private Map<String, String> f1842c;
    private byte[] d;
    private String e;
    private String f;
    private long g;
    private long h;
    private long i;
    private LinkedHashMap<String, File> j;
    private String k;

    public HttpRequest(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        this.k = str;
    }

    public final LinkedHashMap<String, String> a() {
        return this.f1840a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getF1841b() {
        return this.f1841b;
    }

    public final Map<String, String> c() {
        return this.f1842c;
    }

    /* renamed from: d, reason: from getter */
    public final byte[] getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final long getG() {
        return this.g;
    }

    /* renamed from: h, reason: from getter */
    public final long getH() {
        return this.h;
    }

    /* renamed from: i, reason: from getter */
    public final long getI() {
        return this.i;
    }

    public final LinkedHashMap<String, File> j() {
        return this.j;
    }

    /* renamed from: k, reason: from getter */
    public final String getK() {
        return this.k;
    }

    public final HttpRequest a(LinkedHashMap<String, String> linkedHashMap) {
        kotlin.jvm.internal.l.d(linkedHashMap, "headers");
        this.f1840a = linkedHashMap;
        return this;
    }

    public final HttpRequest a(boolean z) {
        this.f1841b = z;
        return this;
    }

    public final AbsStringConnection a(IHostNetworkDepend iHostNetworkDepend) {
        IHostNetworkDepend iHostNetworkDepend2 = (IHostNetworkDepend) ZeusTransformUtils.wrapperContextForParams(iHostNetworkDepend, IHostNetworkDepend.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iHostNetworkDepend2, "hostNetworkDepend");
        return XNetworkRequestImpl.f1859a.a(RequestMethod.DELETE, this, iHostNetworkDepend2);
    }

    public final AbsStreamConnection b(IHostNetworkDepend iHostNetworkDepend) {
        IHostNetworkDepend iHostNetworkDepend2 = (IHostNetworkDepend) ZeusTransformUtils.wrapperContextForParams(iHostNetworkDepend, IHostNetworkDepend.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iHostNetworkDepend2, "hostNetworkDepend");
        return XNetworkRequestImpl.f1859a.b(RequestMethod.DOWNLOAD, this, iHostNetworkDepend2);
    }
}

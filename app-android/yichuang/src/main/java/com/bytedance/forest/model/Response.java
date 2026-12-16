package com.bytedance.forest.model;

import android.app.Application;
import android.content.res.AssetManager;
import android.webkit.WebResourceResponse;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.forest.Forest;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.MemoryUtils;
import com.bytedance.forest.utils.OfflineUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: Response.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0002\u0010\u0011J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u000fHÆ\u0003J\t\u0010>\u001a\u00020\tHÆ\u0003Ji\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\tHÆ\u0001J\u0013\u0010@\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010B\u001a\u0004\u0018\u00010\tJ\u0012\u0010C\u001a\u00020\t2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u000bJ\t\u0010E\u001a\u00020FHÖ\u0001J\u0006\u0010G\u001a\u00020\u0005J\b\u0010H\u001a\u0004\u0018\u00010\u0014J\u0012\u0010I\u001a\u00020J2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010JJ\b\u0010L\u001a\u0004\u0018\u00010MJ\u0017\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020\u0005H\u0000¢\u0006\u0002\bOJ\b\u0010P\u001a\u0004\u0018\u00010QJ#\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\t2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\bV\u0010WJ\u000e\u0010X\u001a\u00020S2\u0006\u0010Y\u001a\u00020\tJ\u0017\u0010Z\u001a\u00020S2\b\u0010[\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0002\b\\J\t\u0010]\u001a\u00020\tHÖ\u0001R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010 \"\u0004\b'\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001d\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001a\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006^"}, d2 = {"Lcom/bytedance/forest/model/Response;", "", "request", "Lcom/bytedance/forest/model/Request;", "isSucceed", "", "errorInfo", "Lcom/bytedance/forest/model/ErrorInfo;", "filePath", "", "from", "Lcom/bytedance/forest/model/ResourceFrom;", "originFrom", "isCache", "version", "", "successFetcher", "(Lcom/bytedance/forest/model/Request;ZLcom/bytedance/forest/model/ErrorInfo;Ljava/lang/String;Lcom/bytedance/forest/model/ResourceFrom;Lcom/bytedance/forest/model/ResourceFrom;ZJLjava/lang/String;)V", "charset", "dataContent", "", "dataType", "getErrorInfo", "()Lcom/bytedance/forest/model/ErrorInfo;", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", "getFrom", "()Lcom/bytedance/forest/model/ResourceFrom;", "setFrom", "(Lcom/bytedance/forest/model/ResourceFrom;)V", "()Z", "setCache", "(Z)V", "isCanceled", "setCanceled", "isStreamProvided", "Ljava/util/concurrent/atomic/AtomicBoolean;", "setSucceed", "getOriginFrom", "setOriginFrom", "performanceInfo", "", "getPerformanceInfo", "()Ljava/util/Map;", "getRequest", "()Lcom/bytedance/forest/model/Request;", "getSuccessFetcher", "setSuccessFetcher", "getVersion", "()J", "setVersion", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "getDataType", "getSourceType", "theFrom", "hashCode", "", "isDataTypeEmpty", "provideBytes", "provideFile", "Ljava/io/File;", "rootFile", "provideInputStream", "Ljava/io/InputStream;", "forbidCache", "provideInputStream$forest_noasanRelease", "provideWebResourceResponse", "Landroid/webkit/WebResourceResponse;", "recordPerformanceTiming", "", "timingName", "timing", "recordPerformanceTiming$forest_noasanRelease", "(Ljava/lang/String;Ljava/lang/Long;)V", "setDataType", "type", "setFileContent", "byteArray", "setFileContent$forest_noasanRelease", "toString", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b.q, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class Response {
    private boolean a;
    private String b;
    private byte[] c;
    private final AtomicBoolean d;
    private String e;
    private final Map<String, Long> f;

    /* renamed from: g, reason: from toString */
    private final Request request;

    /* renamed from: h, reason: from toString */
    private boolean isSucceed;

    /* renamed from: i, reason: from toString */
    private final ErrorInfo errorInfo;

    /* renamed from: j, reason: from toString */
    private String filePath;

    /* renamed from: k, reason: from toString */
    private ResourceFrom from;

    /* renamed from: l, reason: from toString */
    private ResourceFrom originFrom;

    /* renamed from: m, reason: from toString */
    private boolean isCache;

    /* renamed from: n, reason: from toString */
    private long version;

    /* renamed from: o, reason: from toString */
    private String successFetcher;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, Response.class)) {
            return false;
        }
        Response response = (Response) ZeusTransformUtils.preCheckCast(other, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.request, response.request) && this.isSucceed == response.isSucceed && l.a(this.errorInfo, response.errorInfo) && l.a(this.filePath, response.filePath) && l.a(this.from, response.from) && l.a(this.originFrom, response.originFrom) && this.isCache == response.isCache && this.version == response.version && l.a(this.successFetcher, response.successFetcher);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Request request = this.request;
        int hashCode = (request != null ? request.hashCode() : 0) * 31;
        boolean z = this.isSucceed;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        ErrorInfo errorInfo = this.errorInfo;
        int hashCode2 = (i2 + (errorInfo != null ? errorInfo.hashCode() : 0)) * 31;
        String str = this.filePath;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        ResourceFrom resourceFrom = this.from;
        int hashCode4 = (hashCode3 + (resourceFrom != null ? resourceFrom.hashCode() : 0)) * 31;
        ResourceFrom resourceFrom2 = this.originFrom;
        int hashCode5 = (hashCode4 + (resourceFrom2 != null ? resourceFrom2.hashCode() : 0)) * 31;
        boolean z2 = this.isCache;
        int i3 = z2 ? 1 : z2 ? 1 : 0;
        long j = this.version;
        int i4 = (((hashCode5 + i3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.successFetcher;
        return i4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Response(request=" + this.request + ", isSucceed=" + this.isSucceed + ", errorInfo=" + this.errorInfo + ", filePath=" + this.filePath + ", from=" + this.from + ", originFrom=" + this.originFrom + ", isCache=" + this.isCache + ", version=" + this.version + ", successFetcher=" + this.successFetcher + ")";
    }

    public Response(Request request, boolean z, ErrorInfo errorInfo, String str, ResourceFrom resourceFrom, ResourceFrom resourceFrom2, boolean z2, long j, String str2) {
        l.d(request, "request");
        l.d(errorInfo, "errorInfo");
        l.d(str2, "successFetcher");
        this.request = request;
        this.isSucceed = z;
        this.errorInfo = errorInfo;
        this.filePath = str;
        this.from = resourceFrom;
        this.originFrom = resourceFrom2;
        this.isCache = z2;
        this.version = j;
        this.successFetcher = str2;
        this.d = new AtomicBoolean(false);
        this.f = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: h, reason: from getter */
    public final Request getRequest() {
        return this.request;
    }

    public final void c(boolean z) {
        this.isSucceed = z;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsSucceed() {
        return this.isSucceed;
    }

    public /* synthetic */ Response(Request request, boolean z, ErrorInfo errorInfo, String str, ResourceFrom resourceFrom, ResourceFrom resourceFrom2, boolean z2, long j, String str2, int i, g gVar) {
        this(request, (i & 2) != 0 ? false : z, (i & 4) != 0 ? new ErrorInfo(null, null, null, null, null, 31, null) : errorInfo, (i & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : str, (i & 16) != 0 ? (ResourceFrom) ZeusTransformUtils.preCheckCast((Object) null, ResourceFrom.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : resourceFrom, (i & 32) != 0 ? (ResourceFrom) ZeusTransformUtils.preCheckCast((Object) null, ResourceFrom.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : resourceFrom2, (i & 64) == 0 ? z2 : false, (i & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? 0L : j, (i & 256) != 0 ? "" : str2);
    }

    /* renamed from: j, reason: from getter */
    public final ErrorInfo getErrorInfo() {
        return this.errorInfo;
    }

    public final void b(String str) {
        this.filePath = str;
    }

    /* renamed from: k, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    public final void b(ResourceFrom resourceFrom) {
        this.from = resourceFrom;
    }

    /* renamed from: l, reason: from getter */
    public final ResourceFrom getFrom() {
        return this.from;
    }

    public final void c(ResourceFrom resourceFrom) {
        this.originFrom = resourceFrom;
    }

    /* renamed from: m, reason: from getter */
    public final ResourceFrom getOriginFrom() {
        return this.originFrom;
    }

    public final void d(boolean z) {
        this.isCache = z;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsCache() {
        return this.isCache;
    }

    public final void a(long j) {
        this.version = j;
    }

    /* renamed from: o, reason: from getter */
    public final long getVersion() {
        return this.version;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.successFetcher = str;
    }

    public final void a(boolean z) {
        this.a = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    public final Map<String, Long> b() {
        return this.f;
    }

    public static /* synthetic */ void a(Response response, String str, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            l = (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        response.a(str, l);
    }

    public final void a(String str, Long l) {
        l.d(str, "timingName");
        this.f.put(str, Long.valueOf(l != null ? l.longValue() : System.currentTimeMillis()));
    }

    public final void a(byte[] bArr) {
        if (this.isSucceed && this.c == null && bArr != null) {
            this.c = bArr;
        }
    }

    public final InputStream c() {
        if (this.d.compareAndSet(false, true)) {
            return b(false);
        }
        return b(true);
    }

    public final byte[] d() {
        byte[] c;
        if (!this.isSucceed) {
            return null;
        }
        byte[] bArr = this.c;
        return bArr != null ? bArr : (this.from != ResourceFrom.MEMORY || (c = MemoryUtils.a.c(this)) == null) ? LoaderUtils.a(LoaderUtils.a, this, false, 2, null) : c;
    }

    public final InputStream b(boolean z) {
        if (!this.isSucceed) {
            return null;
        }
        if (this.c != null) {
            return (InputStream) ZeusTransformUtils.preCheckCast(new ByteArrayInputStream(this.c), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InputStream inputStream = (InputStream) ZeusTransformUtils.preCheckCast((Object) null, InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.from == ResourceFrom.BUILTIN) {
            try {
                AssetManager assets = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(Forest.b.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssets();
                String str2 = this.filePath;
                if (str2 == null) {
                    l.a();
                }
                inputStream = assets.open(str2);
            } catch (Throwable th) {
                str = th.getMessage();
            }
        } else {
            try {
                inputStream = (InputStream) ZeusTransformUtils.preCheckCast(new FileInputStream(new File(this.filePath)), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Throwable th2) {
                str = th2.getMessage();
            }
        }
        if (inputStream != null) {
            return z ? inputStream : (InputStream) ZeusTransformUtils.preCheckCast(new ForestInputStreamWrapper(this, inputStream), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        MemoryUtils.a.b(this);
        LogUtils.a(LogUtils.a, "FOREST", "fetch succeeded but IO failed, " + str, null, 4, null);
        return null;
    }

    public final void a(String str) {
        l.d(str, "type");
        this.b = n.a(str, ";", (String) null, 2, (Object) null);
        String b = n.b(str, "charset=", "");
        this.e = b;
        if (b == null) {
            l.a();
        }
        this.e = (String) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast(b, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"; "}, false, 0, 6, (Object) null).get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final boolean e() {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return charSequence == null || charSequence.length() == 0;
    }

    public final String f() {
        String a;
        if (!this.isSucceed) {
            return null;
        }
        if (this.b == null) {
            if (this.filePath != null) {
                OfflineUtil offlineUtil = OfflineUtil.a;
                String str = this.filePath;
                if (str == null) {
                    l.a();
                }
                a = offlineUtil.a(str, true);
            } else {
                a = OfflineUtil.a.a(this.request.getUrl(), false);
            }
            String a2 = OfflineUtil.a.a(a);
            if (a2 == null) {
                a2 = MagicNumber.UNKNOWN;
            }
            this.b = a2;
        }
        return this.b;
    }

    public final WebResourceResponse g() {
        InputStream c;
        ResourceFrom resourceFrom = this.from;
        if (resourceFrom == null) {
            return null;
        }
        int i = r.b[resourceFrom.ordinal()];
        if (i == 1) {
            return OfflineUtil.a.a(((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(Forest.b.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssets(), this.filePath);
        }
        if ((i == 2 || i == 3 || i == 4) && (c = c()) != null) {
            return OfflineUtil.a.a(this.filePath, c, this.b, this.e);
        }
        return null;
    }

    public static /* synthetic */ String a(Response response, ResourceFrom resourceFrom, int i, Object obj) {
        if ((i & 1) != 0) {
            resourceFrom = response.from;
        }
        return response.a(resourceFrom);
    }

    public final String a(ResourceFrom resourceFrom) {
        if (resourceFrom != null) {
            int i = r.c[resourceFrom.ordinal()];
            if (i == 1) {
                return "memory";
            }
            if (i == 2) {
                return this.isCache ? "gecko" : "gecko_update";
            }
            if (i == 3) {
                return "builtin";
            }
            if (i == 4) {
                return this.isCache ? "cdn_cache" : "cdn";
            }
        }
        return MagicNumber.UNKNOWN;
    }
}

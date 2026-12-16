package com.ss.ugc.effectplatform.task;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.common.EffectConstants;
import com.ss.ugc.effectplatform.model.CategoryEffectModel;
import com.ss.ugc.effectplatform.model.CategoryPageModel;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.NetResponseChecker;
import com.ss.ugc.effectplatform.model.net.CategoryEffectListResponse;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.util.EffectCacheKeyGenerator;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.ss.ugc.effectplatform.util.EffectUtils;
import com.ss.ugc.effectplatform.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: FetchCategoryEffectTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 )2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002()Ba\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u000bH\u0014J\b\u0010\u0015\u001a\u00020\u000bH\u0014J$\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J(\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0003H\u0014J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0007H\u0014J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u0003H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchCategoryEffectTask;", "Lcom/ss/ugc/effectplatform/task/BaseNetworkTask;", "Lcom/ss/ugc/effectplatform/model/CategoryPageModel;", "Lcom/ss/ugc/effectplatform/model/net/CategoryEffectListResponse;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "panel", "", "taskFlag", "category", "count", "", "cursor", "sortingPosition", "version", "extraParams", "", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/util/Map;)V", "buildRequest", "Lcom/ss/ugc/effectplatform/bridge/network/NetRequest;", "getFailCode", "getRetryCount", "onFailure", "", "requestedUrl", "remoteIp", "exceptionResult", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "startTime", "", "netTime", "jsonTime", "result", "parseResponse", "jsonConverter", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "responseString", "saveEffectList", "model", "CategoryVersion", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchCategoryEffectTask extends BaseNetworkTask<CategoryPageModel, CategoryEffectListResponse> {
    public static final a a = new a(null);
    private final EffectConfig b;
    private final String c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1141d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1142e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1143f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1144g;
    private final String h;
    private final Map<String, String> i;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public int e() {
        return 10002;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.ugc.effectplatform.model.h, com.ss.ugc.effectplatform.model.net.CategoryEffectListResponse] */
    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public /* synthetic */ CategoryEffectListResponse a(IJsonConverter iJsonConverter, String str) {
        return (NetResponseChecker) ZeusTransformUtils.preCheckCast(b(iJsonConverter, str), NetResponseChecker.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public /* synthetic */ void a(long j, long j2, long j3, CategoryEffectListResponse categoryEffectListResponse) {
        a2(j, j2, j3, (CategoryEffectListResponse) ZeusTransformUtils.preCheckCast(categoryEffectListResponse, CategoryEffectListResponse.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: FetchCategoryEffectTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchCategoryEffectTask$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public int d() {
        return this.b.getO();
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(long j, long j2, long j3, CategoryEffectListResponse result) {
        kotlin.jvm.internal.l.d(result, "result");
        CategoryPageModel data = result.getData();
        if (data != null) {
            EffectUtils effectUtils = EffectUtils.a;
            String j4 = this.b.getJ();
            String str = this.c;
            CategoryEffectModel category_effects = data.getCategory_effects();
            effectUtils.a(j4, str, category_effects != null ? category_effects.getCategory_effects() : null);
            EffectUtils effectUtils2 = EffectUtils.a;
            String j5 = this.b.getJ();
            String str2 = this.c;
            CategoryEffectModel category_effects2 = data.getCategory_effects();
            effectUtils2.a(j5, str2, category_effects2 != null ? category_effects2.getCollection() : null);
            EffectUtils effectUtils3 = EffectUtils.a;
            String j6 = this.b.getJ();
            String str3 = this.c;
            CategoryEffectModel category_effects3 = data.getCategory_effects();
            effectUtils3.a(j6, str3, category_effects3 != null ? category_effects3.getBind_effects() : null);
            if (this.b.getQ() == 2) {
                EffectUtils effectUtils4 = EffectUtils.a;
                List<String> url_prefix = data.getUrl_prefix();
                CategoryEffectModel category_effects4 = data.getCategory_effects();
                effectUtils4.a(url_prefix, category_effects4 != null ? category_effects4.getCategory_effects() : null);
                EffectUtils effectUtils5 = EffectUtils.a;
                List<String> url_prefix2 = data.getUrl_prefix();
                CategoryEffectModel category_effects5 = data.getCategory_effects();
                effectUtils5.a(url_prefix2, category_effects5 != null ? category_effects5.getCollection() : null);
                EffectUtils effectUtils6 = EffectUtils.a;
                List<String> url_prefix3 = data.getUrl_prefix();
                CategoryEffectModel category_effects6 = data.getCategory_effects();
                effectUtils6.a(url_prefix3, category_effects6 != null ? category_effects6.getBind_effects() : null);
            }
            long a2 = a(result);
            super.a(j, j2, j3, (long) ZeusTransformUtils.preCheckCast(result, NetResponseChecker.class, "com.byted.broadcast.lite"));
            long a3 = c.a.b.a.a.a.a();
            IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.b.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
            if (iMonitorReport != null) {
                EffectConfig effectConfig = this.b;
                String str4 = this.c;
                String str5 = this.f1141d;
                if (str5 == null) {
                    str5 = "";
                }
                com.ss.ugc.effectplatform.monitor.b.a((IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite"), true, effectConfig, str4, str5, (Map<String, ? extends Object>) ZeusTransformUtils.wrapperContextForParams(ak.a(t.a("duration", Long.valueOf(a3 - j)), t.a("network_time", Long.valueOf(j2 - j)), t.a("json_time", Long.valueOf(j3 - j2)), t.a("io_time", Long.valueOf(a3 - j3)), t.a("size", Long.valueOf(a2))), Map.class, "com.byted.broadcast.lite"), (r16 & 32) != 0 ? "" : null);
            }
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public void a(String str, String str2, ExceptionResult exceptionResult) {
        kotlin.jvm.internal.l.d(exceptionResult, "exceptionResult");
        exceptionResult.a(str, this.b.getB(), str2);
        super.a(str, str2, exceptionResult);
        IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.b.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
        if (iMonitorReport != null) {
            EffectConfig effectConfig = this.b;
            String str3 = this.c;
            String str4 = this.f1141d;
            if (str4 == null) {
                str4 = "";
            }
            Pair[] pairArr = new Pair[3];
            pairArr[0] = t.a(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, Integer.valueOf(exceptionResult.getA()));
            if (str2 == null) {
                str2 = "";
            }
            pairArr[1] = t.a(MonitorConstants.HOST_IP, str2);
            if (str == null) {
                str = "";
            }
            pairArr[2] = t.a("download_url", str);
            com.ss.ugc.effectplatform.monitor.b.a(iMonitorReport, false, effectConfig, str3, str4, (Map<String, ? extends Object>) ak.a(pairArr), exceptionResult.getB());
        }
    }

    private final long a(CategoryEffectListResponse categoryEffectListResponse) {
        String str;
        ICache iCache;
        CategoryEffectModel category_effects;
        CategoryEffectModel category_effects2;
        CategoryEffectModel category_effects3;
        String a2 = EffectCacheKeyGenerator.a.a(this.c, this.f1141d, this.f1142e, this.f1143f, this.f1144g);
        long j = 0;
        try {
            IJsonConverter r = this.b.getR();
            String a3 = r != null ? r.getA().a(categoryEffectListResponse) : null;
            if (a3 != null) {
                ICache iCache2 = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.b.w()), ICache.class, "com.byted.broadcast.lite");
                j = (iCache2 != null ? iCache2.a(a2, a3) : 0L) / EffectConstants.a.a();
            }
        } catch (Exception e2) {
            c.a.e.b.a(c.a.e.b.a, "FetchCategoryEffectTask", "Json Exception: " + e2, (Throwable) null, 4, (Object) null);
        }
        try {
            CategoryPageModel data = categoryEffectListResponse.getData();
            if (data == null || (category_effects3 = data.getCategory_effects()) == null || (str = category_effects3.getVersion()) == null) {
                str = "0";
            }
            CategoryPageModel data2 = categoryEffectListResponse.getData();
            int i = 0;
            int cursor = (data2 == null || (category_effects2 = data2.getCategory_effects()) == null) ? 0 : category_effects2.getCursor();
            CategoryPageModel data3 = categoryEffectListResponse.getData();
            if (data3 != null && (category_effects = data3.getCategory_effects()) != null) {
                i = category_effects.getSorting_position();
            }
            CategoryVersion categoryVersion = new CategoryVersion(str, cursor, i);
            IJsonConverter r2 = this.b.getR();
            String a4 = r2 != null ? r2.getA().a(categoryVersion) : null;
            if (a4 != null && (iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.b.w()), ICache.class, "com.byted.broadcast.lite")) != null) {
                iCache.a(EffectCacheKeyGenerator.a.c(this.c, this.f1141d), a4);
            }
        } catch (Exception e3) {
            c.a.e.b.a(c.a.e.b.a, "FetchCategoryEffectTask", "Json Exception: " + e3, (Throwable) null, 4, (Object) null);
        }
        return j;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public NetRequest c() {
        HashMap<String, String> a2 = EffectRequestUtil.a.a(this.b);
        ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("panel", this.c);
        Map map = (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite");
        String str = this.f1141d;
        if (str == null) {
            str = "hot";
        }
        map.put("category", str);
        ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("cursor", String.valueOf(this.f1143f));
        ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("count", String.valueOf(this.f1142e));
        ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("sorting_position", String.valueOf(this.f1144g));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite");
        String str2 = this.h;
        if (str2 == null) {
            str2 = "0";
        }
        map2.put("version", str2);
        String z = this.b.getZ();
        if (z != null) {
            ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("test_status", z);
        }
        Map<String, String> map3 = this.i;
        if (map3 != null) {
            a2.putAll(map3);
        }
        HTTPMethod hTTPMethod = HTTPMethod.GET;
        NetworkUtils networkUtils = NetworkUtils.a;
        Map<String, String> map4 = (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.getB());
        sb.append(this.b.getB());
        sb.append(this.b.getQ() == 2 ? "/category/effects/v2" : "/category/effects");
        return new NetRequest(networkUtils.a(map4, sb.toString()), hTTPMethod, null, null, null, false, 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FetchCategoryEffectTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0083\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchCategoryEffectTask$CategoryVersion;", "", "version", "", "cursor", "", "sorting_position", "(Ljava/lang/String;II)V", "getCursor", "()I", "getSorting_position", "getVersion", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final /* data */ class CategoryVersion {
        private final int cursor;
        private final int sorting_position;
        private final String version;

        public static /* synthetic */ CategoryVersion copy$default(CategoryVersion categoryVersion, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = categoryVersion.version;
            }
            if ((i3 & 2) != 0) {
                i = categoryVersion.cursor;
            }
            if ((i3 & 4) != 0) {
                i2 = categoryVersion.sorting_position;
            }
            return categoryVersion.copy(str, i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCursor() {
            return this.cursor;
        }

        /* renamed from: component3, reason: from getter */
        public final int getSorting_position() {
            return this.sorting_position;
        }

        public final CategoryVersion copy(String version, int cursor, int sorting_position) {
            kotlin.jvm.internal.l.d(version, "version");
            return new CategoryVersion(version, cursor, sorting_position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, CategoryVersion.class)) {
                return false;
            }
            CategoryVersion categoryVersion = (CategoryVersion) ZeusTransformUtils.preCheckCast(other, CategoryVersion.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a((Object) this.version, (Object) categoryVersion.version) && this.cursor == categoryVersion.cursor && this.sorting_position == categoryVersion.sorting_position;
        }

        public int hashCode() {
            String str = this.version;
            return ((((str != null ? str.hashCode() : 0) * 31) + this.cursor) * 31) + this.sorting_position;
        }

        public String toString() {
            return "CategoryVersion(version=" + this.version + ", cursor=" + this.cursor + ", sorting_position=" + this.sorting_position + ")";
        }

        public CategoryVersion(String version, int i, int i2) {
            kotlin.jvm.internal.l.d(version, "version");
            this.version = version;
            this.cursor = i;
            this.sorting_position = i2;
        }

        public final String getVersion() {
            return this.version;
        }

        public final int getCursor() {
            return this.cursor;
        }

        public final int getSorting_position() {
            return this.sorting_position;
        }
    }

    public CategoryEffectListResponse b(IJsonConverter jsonConverter, String responseString) {
        kotlin.jvm.internal.l.d(jsonConverter, "jsonConverter");
        kotlin.jvm.internal.l.d(responseString, "responseString");
        return (CategoryEffectListResponse) ZeusTransformUtils.preCheckCast(jsonConverter.getA().a(responseString, CategoryEffectListResponse.class), CategoryEffectListResponse.class, "com.byted.broadcast.lite");
    }
}

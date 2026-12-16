package com.ss.ugc.effectplatform.task;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.common.EffectConstants;
import com.ss.ugc.effectplatform.model.CategoryEffectModel;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.NetResponseChecker;
import com.ss.ugc.effectplatform.model.PanelInfoModel;
import com.ss.ugc.effectplatform.model.net.PanelInfoResponse;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.util.EffectCacheKeyGenerator;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.ss.ugc.effectplatform.util.EffectUtils;
import com.ss.ugc.effectplatform.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: FetchPanelInfoTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 *2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002*+BW\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\rH\u0014J\b\u0010\u0018\u001a\u00020\rH\u0014J$\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J(\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0003H\u0014J\u001a\u0010$\u001a\u0004\u0018\u00010\u00032\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0007H\u0014J\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u0003H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchPanelInfoTask;", "Lcom/ss/ugc/effectplatform/task/BaseNetworkTask;", "Lcom/ss/ugc/effectplatform/model/PanelInfoModel;", "Lcom/ss/ugc/effectplatform/model/net/PanelInfoResponse;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "panel", "", "taskFlag", "withCategoryEffect", "", "category", "count", "", "cursor", "extraParams", "", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/util/Map;)V", "fileSize", "Lbytekn/foundation/concurrent/SharedReference;", "", "buildRequest", "Lcom/ss/ugc/effectplatform/bridge/network/NetRequest;", "getFailCode", "getRetryCount", "onFailure", "", "requestedUrl", "remoteIp", "exceptionResult", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "startTime", "netTime", "jsonTime", "result", "parseResponse", "jsonConverter", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "responseString", "saveEffectList", "newChannel", "Companion", "Version", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchPanelInfoTask extends BaseNetworkTask<PanelInfoModel, PanelInfoResponse> {
    public static final a a = new a(null);
    private c.a.b.b<Long> b;
    private final EffectConfig c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1148d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f1149e;

    /* renamed from: f, reason: collision with root package name */
    private final String f1150f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1151g;
    private final int h;
    private final Map<String, String> i;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public int e() {
        return 10002;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.ugc.effectplatform.model.h, com.ss.ugc.effectplatform.model.net.PanelInfoResponse] */
    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public /* synthetic */ PanelInfoResponse a(IJsonConverter iJsonConverter, String str) {
        return (NetResponseChecker) ZeusTransformUtils.preCheckCast(b(iJsonConverter, str), NetResponseChecker.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public /* synthetic */ void a(long j, long j2, long j3, PanelInfoResponse panelInfoResponse) {
        a2(j, j2, j3, (PanelInfoResponse) ZeusTransformUtils.preCheckCast(panelInfoResponse, PanelInfoResponse.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: FetchPanelInfoTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchPanelInfoTask$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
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
        return this.c.getO();
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(long j, long j2, long j3, PanelInfoResponse result) {
        kotlin.jvm.internal.l.d(result, "result");
        PanelInfoModel data = result.getData();
        if (data != null) {
            CategoryEffectModel category_effects = data.getCategory_effects();
            if (category_effects != null) {
                EffectUtils.a.a(this.c.getJ(), this.f1148d, category_effects.getCategory_effects());
                EffectUtils.a.a(this.c.getJ(), this.f1148d, category_effects.getCollection());
                EffectUtils.a.a(this.c.getJ(), this.f1148d, category_effects.getBind_effects());
                if (this.c.getQ() == 2) {
                    EffectUtils.a.a(data.getUrl_prefix(), category_effects.getCategory_effects());
                    EffectUtils.a.a(data.getUrl_prefix(), category_effects.getCollection());
                    EffectUtils.a.a(data.getUrl_prefix(), category_effects.getBind_effects());
                }
            }
            a(result);
            super.a(j, j2, j3, (long) ZeusTransformUtils.preCheckCast(result, NetResponseChecker.class, "com.byted.broadcast.lite"));
            long a2 = c.a.b.a.a.a.a();
            IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.c.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
            if (iMonitorReport != null) {
                com.ss.ugc.effectplatform.monitor.b.a(iMonitorReport, true, this.c, this.f1148d, ak.a(t.a("duration", Long.valueOf(a2 - j)), t.a("network_time", Long.valueOf(j2 - j)), t.a("json_time", Long.valueOf(j3 - j2)), t.a("io_time", Long.valueOf(a2 - j3)), t.a("size", this.b.a())), null, 16, null);
            }
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public void a(String str, String str2, ExceptionResult exceptionResult) {
        kotlin.jvm.internal.l.d(exceptionResult, "exceptionResult");
        c.a.e.b.a(c.a.e.b.a, "FetchPanelInfoTask", "Failed: " + exceptionResult, (Throwable) null, 4, (Object) null);
        exceptionResult.a(str, this.c.getB(), str2);
        super.a(str, str2, exceptionResult);
        IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.c.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
        if (iMonitorReport != null) {
            EffectConfig effectConfig = this.c;
            String str3 = this.f1148d;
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
            com.ss.ugc.effectplatform.monitor.b.a(iMonitorReport, false, effectConfig, str3, ak.a(pairArr), exceptionResult.getB());
        }
    }

    private final void a(PanelInfoResponse panelInfoResponse) {
        ICache iCache;
        String a2 = EffectCacheKeyGenerator.a.a(this.c.getF1073g(), this.f1148d, this.f1149e, this.f1150f, this.h, this.f1151g);
        try {
            IJsonConverter r = this.c.getR();
            String a3 = r != null ? r.getA().a(panelInfoResponse) : null;
            if (a3 != null) {
                c.a.b.b<Long> bVar = this.b;
                ICache iCache2 = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.c.w()), ICache.class, "com.byted.broadcast.lite");
                c.a.b.c.a(bVar, Long.valueOf((iCache2 != null ? iCache2.a(a2, a3) : 0L) / EffectConstants.a.a()));
            }
        } catch (Exception e2) {
            c.a.e.b.a(c.a.e.b.a, "NewFetchPanelInfoTask", "Exception: " + e2, (Throwable) null, 4, (Object) null);
        }
        try {
            PanelInfoModel responseData = panelInfoResponse.getResponseData();
            Version version = new Version(responseData != null ? responseData.getVersion() : null);
            IJsonConverter r2 = this.c.getR();
            String a4 = r2 != null ? r2.getA().a(version) : null;
            if (a4 == null || (iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.c.w()), ICache.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            iCache.a(EffectCacheKeyGenerator.a.a(this.f1148d), a4);
        } catch (Exception e3) {
            c.a.e.b.a(c.a.e.b.a, "FetchPanelInfoTask", "Json Exception: " + e3, (Throwable) null, 4, (Object) null);
        }
    }

    /* compiled from: FetchPanelInfoTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchPanelInfoTask$Version;", "", "version", "", "(Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "setVersion", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final /* data */ class Version {
        private String version;

        /* JADX WARN: Multi-variable type inference failed */
        public Version() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Version copy$default(Version version, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = version.version;
            }
            return version.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public final Version copy(String version) {
            return new Version(version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Version.class)) {
                return kotlin.jvm.internal.l.a((Object) this.version, (Object) ((Version) ZeusTransformUtils.preCheckCast(other, Version.class, "com.byted.broadcast.lite")).version);
            }
            return false;
        }

        public int hashCode() {
            String str = this.version;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Version(version=" + this.version + ")";
        }

        public Version(String str) {
            this.version = str;
        }

        public /* synthetic */ Version(String str, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? "0" : str);
        }

        public final String getVersion() {
            return this.version;
        }

        public final void setVersion(String str) {
            this.version = str;
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public NetRequest c() {
        HashMap<String, String> a2 = EffectRequestUtil.a.a(this.c);
        ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("panel", this.f1148d);
        if (this.f1149e) {
            ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("has_category_effects", String.valueOf(true));
            Map map = (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite");
            String str = this.f1150f;
            if (str == null) {
                str = DownloadSettingKeys.BugFix.DEFAULT;
            }
            map.put("category", str);
            ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("cursor", String.valueOf(this.h));
            ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("count", String.valueOf(this.f1151g));
        }
        String z = this.c.getZ();
        if (z != null) {
            ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("test_status", z);
        }
        Map<String, String> map2 = this.i;
        if (map2 != null) {
            a2.putAll(map2);
        }
        HTTPMethod hTTPMethod = HTTPMethod.GET;
        NetworkUtils networkUtils = NetworkUtils.a;
        Map<String, String> map3 = (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getB());
        sb.append(this.c.getB());
        sb.append(this.c.getQ() == 2 ? "/panel/info/v2" : "/panel/info");
        return new NetRequest(networkUtils.a(map3, sb.toString()), hTTPMethod, null, null, null, false, 60, null);
    }

    public PanelInfoResponse b(IJsonConverter jsonConverter, String responseString) {
        kotlin.jvm.internal.l.d(jsonConverter, "jsonConverter");
        kotlin.jvm.internal.l.d(responseString, "responseString");
        return (PanelInfoResponse) ZeusTransformUtils.preCheckCast(jsonConverter.getA().a(responseString, PanelInfoResponse.class), PanelInfoResponse.class, "com.byted.broadcast.lite");
    }
}

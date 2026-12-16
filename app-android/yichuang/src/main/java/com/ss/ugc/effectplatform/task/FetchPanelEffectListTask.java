package com.ss.ugc.effectplatform.task;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.common.EffectConstants;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.EffectChannelModel;
import com.ss.ugc.effectplatform.model.EffectChannelResponse;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.NetResponseChecker;
import com.ss.ugc.effectplatform.model.net.EffectNetListResponse;
import com.ss.ugc.effectplatform.model.util.BuildEffectChannelResponse;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.util.EffectCacheKeyGenerator;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.ss.ugc.effectplatform.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.t;

/* compiled from: FetchPanelEffectListTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002#$B5\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014J$\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0014J(\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0003H\u0014J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0014J\u0012\u0010!\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchPanelEffectListTask;", "Lcom/ss/ugc/effectplatform/task/BaseNetworkTask;", "Lcom/ss/ugc/effectplatform/model/EffectChannelModel;", "Lcom/ss/ugc/effectplatform/model/net/EffectNetListResponse;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "panel", "", "extraParams", "", "taskFlag", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "buildRequest", "Lcom/ss/ugc/effectplatform/bridge/network/NetRequest;", "getFailCode", "", "getRetryCount", "onFailure", "", "requestedUrl", "remoteIp", "exceptionResult", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "startTime", "", "netTime", "jsonTime", "result", "parseResponse", "jsonConverter", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "responseString", "saveEffectList", "newChannel", "Companion", "Version", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchPanelEffectListTask extends BaseNetworkTask<EffectChannelModel, EffectNetListResponse> {
    private final EffectConfig b;
    private final String c;

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, String> f1146d;

    /* renamed from: e, reason: collision with root package name */
    private final String f1147e;
    public static final a a = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final String f1145f = f1145f;

    /* renamed from: f, reason: collision with root package name */
    private static final String f1145f = f1145f;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public int e() {
        return 10002;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchPanelEffectListTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends Lambda implements Function0<ab> {
        final /* synthetic */ EffectChannelResponse b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(EffectChannelResponse effectChannelResponse) {
            super(0);
            this.b = effectChannelResponse;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            IEffectPlatformBaseListener a = FetchPanelEffectListTask.this.b.getL().a(FetchPanelEffectListTask.this.f1147e);
            if (a != null) {
                a.a(this.b);
            }
            FetchPanelEffectListTask.this.b.getL().b(FetchPanelEffectListTask.this.f1147e);
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.ugc.effectplatform.model.net.EffectNetListResponse, com.ss.ugc.effectplatform.model.h] */
    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public /* synthetic */ EffectNetListResponse a(IJsonConverter iJsonConverter, String str) {
        return (NetResponseChecker) ZeusTransformUtils.preCheckCast(b(iJsonConverter, str), NetResponseChecker.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public /* synthetic */ void a(long j, long j2, long j3, EffectNetListResponse effectNetListResponse) {
        a2(j, j2, j3, (EffectNetListResponse) ZeusTransformUtils.preCheckCast(effectNetListResponse, EffectNetListResponse.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchPanelEffectListTask(EffectConfig effectConfig, String panel, Map<String, String> map, String taskFlag) {
        super((INetworkClient) ZeusTransformUtils.preCheckCast(effectConfig.r().a(), INetworkClient.class, "com.byted.broadcast.lite"), effectConfig.getR(), effectConfig.getL(), taskFlag);
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        kotlin.jvm.internal.l.d(panel, "panel");
        kotlin.jvm.internal.l.d(taskFlag, "taskFlag");
        this.b = effectConfig;
        this.c = panel;
        this.f1146d = map2;
        this.f1147e = taskFlag;
    }

    /* compiled from: FetchPanelEffectListTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchPanelEffectListTask$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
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
    public void a2(long j, long j2, long j3, EffectNetListResponse result) {
        kotlin.jvm.internal.l.d(result, "result");
        EffectChannelModel data = result.getData();
        if (data != null) {
            EffectChannelResponse a2 = new BuildEffectChannelResponse(this.c, this.b.getJ(), false).a(data);
            long a3 = a(data);
            a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(a2), Function0.class, "com.byted.broadcast.lite"));
            long a4 = c.a.b.a.a.a.a();
            IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.b.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
            if (iMonitorReport != null) {
                com.ss.ugc.effectplatform.monitor.b.b(iMonitorReport, true, this.b, this.c, ak.a(t.a("duration", Long.valueOf(a4 - j)), t.a("network_time", Long.valueOf(j2 - j)), t.a("json_time", Long.valueOf(j3 - j2)), t.a("io_time", Long.valueOf(a4 - j3)), t.a("size", Long.valueOf(a3))), null, 16, null);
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
            Pair[] pairArr = new Pair[2];
            pairArr[0] = t.a(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, Integer.valueOf(exceptionResult.getA()));
            if (str2 == null) {
                str2 = "";
            }
            pairArr[1] = t.a(MonitorConstants.HOST_IP, str2);
            com.ss.ugc.effectplatform.monitor.b.b(iMonitorReport, false, effectConfig, str3, ak.a(pairArr), exceptionResult.getB());
        }
    }

    private final long a(EffectChannelModel effectChannelModel) {
        ICache iCache;
        long j = 0;
        if (effectChannelModel != null) {
            String a2 = EffectCacheKeyGenerator.a.a(this.b.getF1073g(), this.c);
            try {
                IJsonConverter r = this.b.getR();
                String a3 = r != null ? r.getA().a(effectChannelModel) : null;
                if (a3 != null) {
                    ICache iCache2 = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.b.w()), ICache.class, "com.byted.broadcast.lite");
                    j = (iCache2 != null ? iCache2.a(a2, a3) : 0L) / EffectConstants.a.a();
                }
            } catch (Exception e2) {
                c.a.e.b.a(c.a.e.b.a, f1145f, "Exception: " + e2, (Throwable) null, 4, (Object) null);
            }
            try {
                Version version = new Version(effectChannelModel.getVersion());
                IJsonConverter r2 = this.b.getR();
                String a4 = r2 != null ? r2.getA().a(version) : null;
                if (a4 != null && (iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.b.w()), ICache.class, "com.byted.broadcast.lite")) != null) {
                    iCache.a("effect_version" + this.c, a4);
                }
            } catch (Exception e3) {
                c.a.e.b.a(c.a.e.b.a, "FetchPanelInfoTask", "Json Exception: " + e3, (Throwable) null, 4, (Object) null);
            }
        }
        return j;
    }

    /* compiled from: FetchPanelEffectListTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchPanelEffectListTask$Version;", "", "version", "", "(Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "setVersion", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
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
        HashMap<String, String> a2 = EffectRequestUtil.a.a(this.b);
        ((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).put("panel", this.c);
        Map<String, String> map = this.f1146d;
        if (map != null) {
            a2.putAll(map);
        }
        return new NetRequest(NetworkUtils.a.a((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite"), this.b.getB() + this.b.getB() + "/v3/effects"), HTTPMethod.GET, null, null, null, false, 60, null);
    }

    public EffectNetListResponse b(IJsonConverter jsonConverter, String responseString) {
        kotlin.jvm.internal.l.d(jsonConverter, "jsonConverter");
        kotlin.jvm.internal.l.d(responseString, "responseString");
        return (EffectNetListResponse) ZeusTransformUtils.preCheckCast(jsonConverter.getA().a(responseString, EffectNetListResponse.class), EffectNetListResponse.class, "com.byted.broadcast.lite");
    }
}

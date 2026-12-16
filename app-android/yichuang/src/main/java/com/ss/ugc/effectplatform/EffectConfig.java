package com.ss.ugc.effectplatform;

import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.ugc.effectplatform.bridge.EffectFetcher;
import com.ss.ugc.effectplatform.bridge.EffectFetcherImpl;
import com.ss.ugc.effectplatform.bridge.file.IFileUnzipper;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.listener.IModelDownloadEventListener;
import com.ss.ugc.effectplatform.model.algorithm.FetchModelType;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.repository.EffectDownloadManager;
import com.ss.ugc.effectplatform.task.TaskManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EffectConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u0089\u00012\u00020\u0001:\u0006\u0088\u0001\u0089\u0001\u008a\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0083\u0001\u001a\u00030\u0084\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001J\u0012\u0010\u0087\u0001\u001a\u00030\u0084\u00012\b\u00106\u001a\u0004\u0018\u000107R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\"\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\tR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\tR\"\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u001c\u0010$\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010'R\"\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\tR\"\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\tR\u0014\u00102\u001a\u000203X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0019\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u0018¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001bR\u001e\u0010:\u001a\u0002092\u0006\u0010\u0005\u001a\u000209@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0019\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0\u0018¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u001bR\"\u0010@\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\tR\"\u0010C\u001a\u0004\u0018\u00010B2\b\u0010\u0005\u001a\u0004\u0018\u00010B@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\"\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001b\"\u0004\bI\u0010\u001dR$\u0010K\u001a\u0004\u0018\u00010J2\b\u0010\u0005\u001a\u0004\u0018\u00010J@BX\u0086\u000e¢\u0006\n\n\u0002\u0010N\u001a\u0004\bL\u0010MR\"\u0010O\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\tR\"\u0010Q\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\tRV\u0010U\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060Sj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`T2\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060Sj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`T@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\"\u0010Y\u001a\u0004\u0018\u00010X2\b\u0010\u0005\u001a\u0004\u0018\u00010X@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u001e\u0010\\\u001a\u00020J2\u0006\u0010\u0005\u001a\u00020J@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u001c\u0010_\u001a\u0004\u0018\u00010`X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u0004\u0018\u00010e2\b\u0010\u0005\u001a\u0004\u0018\u00010e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bg\u0010hR\u001e\u0010j\u001a\u00020i2\u0006\u0010\u0005\u001a\u00020i@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bk\u0010lR\"\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010n0\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u001b\"\u0004\bp\u0010\u001dR\"\u0010q\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\br\u0010\tR\"\u0010s\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bt\u0010\tR\u001e\u0010u\u001a\u00020J2\u0006\u0010\u0005\u001a\u00020J@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bv\u0010^R\u001e\u0010w\u001a\u00020J2\u0006\u0010\u0005\u001a\u00020J@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bx\u0010^R\"\u0010y\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bz\u0010\tR\u001d\u0010{\u001a\u0004\u0018\u00010|X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R$\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\t¨\u0006\u008b\u0001"}, d2 = {"Lcom/ss/ugc/effectplatform/EffectConfig;", "", "builder", "Lcom/ss/ugc/effectplatform/EffectConfig$Builder;", "(Lcom/ss/ugc/effectplatform/EffectConfig$Builder;)V", "<set-?>", "", "accessKey", "getAccessKey", "()Ljava/lang/String;", "algorithmDir", "getAlgorithmDir", "apiAddress", "getApiAddress", "appContext", "getAppContext", "()Ljava/lang/Object;", "appId", "getAppId", "appLanguage", "getAppLanguage", "appVersion", "getAppVersion", "cache", "Lbytekn/foundation/concurrent/SharedReference;", "Lcom/ss/ugc/effectplatform/cache/ICache;", "getCache", "()Lbytekn/foundation/concurrent/SharedReference;", "setCache", "(Lbytekn/foundation/concurrent/SharedReference;)V", "callbackManager", "Lcom/ss/ugc/effectplatform/listener/CallbackManager;", "getCallbackManager$effectplatform_release", "()Lcom/ss/ugc/effectplatform/listener/CallbackManager;", "channel", "getChannel", "deviceId", "getDeviceId", "setDeviceId", "(Ljava/lang/String;)V", "deviceType", "getDeviceType", "draftList", "", "getDraftList", "()Ljava/util/List;", "setDraftList", "(Ljava/util/List;)V", "effectDir", "getEffectDir", "effectDownloadManager", "Lcom/ss/ugc/effectplatform/repository/EffectDownloadManager;", "getEffectDownloadManager$effectplatform_release", "()Lcom/ss/ugc/effectplatform/repository/EffectDownloadManager;", "effectFetcher", "Lcom/ss/ugc/effectplatform/bridge/EffectFetcher;", "getEffectFetcher", "", "effectMaxCacheSize", "getEffectMaxCacheSize", "()J", "effectNetWorker", "Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;", "getEffectNetWorker", "exclusionPattern", "getExclusionPattern", "Lbytekn/foundation/concurrent/executor/ExecutorService;", "executor", "getExecutor", "()Lbytekn/foundation/concurrent/executor/ExecutorService;", "fileUnZipper", "Lcom/ss/ugc/effectplatform/bridge/file/IFileUnzipper;", "getFileUnZipper", "setFileUnZipper", "", "filterType", "getFilterType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "gpuVersion", "getGpuVersion", "host", "getHost", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "iopInfo", "getIopInfo", "()Ljava/util/HashMap;", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "jsonConverter", "getJsonConverter", "()Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "modelApiMaxTryCount", "getModelApiMaxTryCount", "()I", "modelDownloadEventListener", "Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;", "getModelDownloadEventListener", "()Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;", "setModelDownloadEventListener", "(Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;)V", "Lcom/ss/ugc/effectplatform/EffectConfig$ModelFileEnv;", "modelFileEnv", "getModelFileEnv", "()Lcom/ss/ugc/effectplatform/EffectConfig$ModelFileEnv;", "Lcom/ss/ugc/effectplatform/model/algorithm/FetchModelType;", "modelType", "getModelType", "()Lcom/ss/ugc/effectplatform/model/algorithm/FetchModelType;", "monitorReport", "Lcom/ss/ugc/effectplatform/monitor/IMonitorReport;", "getMonitorReport", "setMonitorReport", "platform", "getPlatform", "region", "getRegion", "requestStrategy", "getRequestStrategy", DBDefinition.RETRY_COUNT, "getRetryCount", "sdkVersion", "getSdkVersion", "taskManager", "Lcom/ss/ugc/effectplatform/task/TaskManager;", "getTaskManager", "()Lcom/ss/ugc/effectplatform/task/TaskManager;", "setTaskManager", "(Lcom/ss/ugc/effectplatform/task/TaskManager;)V", "testStatus", "getTestStatus", "setCustomLogger", "", "customLogger", "Lbytekn/foundation/logger/ILogger;", "setEffectFetcher", "Builder", "Companion", "ModelFileEnv", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EffectConfig {
    public static final b a = new b(null);
    private TaskManager A;
    private String B;
    private List<String> C;
    private Object D;
    private FetchModelType E;
    private String F;
    private c G;
    private IModelDownloadEventListener H;
    private String I;
    private long J;
    private final EffectDownloadManager K;
    private final CallbackManager L;
    private Integer M;
    private String b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private String f1070d;

    /* renamed from: e, reason: collision with root package name */
    private String f1071e;

    /* renamed from: f, reason: collision with root package name */
    private String f1072f;

    /* renamed from: g, reason: collision with root package name */
    private String f1073g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private HashMap<String, String> n;
    private int o;
    private int p;
    private int q;
    private IJsonConverter r;
    private final c.a.b.b<INetworkClient> s;
    private c.a.b.b<IMonitorReport> t;
    private c.a.b.b<IFileUnzipper> u;
    private c.a.b.b.b v;
    private final c.a.b.b<EffectFetcher> w;
    private c.a.b.b<ICache> x;
    private String y;
    private String z;

    /* compiled from: EffectConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/EffectConfig$ModelFileEnv;", "", "(Ljava/lang/String;I)V", "TEST", "ONLINE", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum c {
        TEST,
        ONLINE;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }
    }

    public EffectConfig(a builder) {
        l.d(builder, "builder");
        this.b = "/effect/api";
        this.c = builder.getA();
        this.f1070d = builder.getB();
        this.f1071e = builder.getC();
        this.f1072f = builder.getF1074d();
        String j = builder.getJ();
        this.f1073g = j == null ? "online" : j;
        this.h = builder.getK() == null ? "android" : builder.getK();
        this.i = builder.getL();
        String m = builder.getM();
        this.j = m == null ? "" : m;
        this.k = builder.getF1075e();
        this.l = builder.getF1076f() == null ? "0" : builder.getF1076f();
        this.m = builder.getQ();
        this.n = builder.w();
        this.o = builder.getO();
        this.p = builder.getP();
        this.q = builder.getX();
        IJsonConverter h = builder.getH();
        this.r = h == null ? com.ss.ugc.effectplatform.bridge.jsonconverter.c.a() : h;
        c.a.b.b<INetworkClient> bVar = new c.a.b.b<>((Object) null);
        this.s = bVar;
        this.t = new c.a.b.b<>((Object) null);
        this.u = new c.a.b.b<>((Object) null);
        c.a.b.b.b r = builder.getR();
        this.v = r == null ? (c.a.b.b.b) ZeusTransformUtils.preCheckCast(new c.a.b.b.a(), c.a.b.b.b.class, "com.byted.broadcast.lite") : r;
        c.a.b.b<EffectFetcher> bVar2 = new c.a.b.b<>((Object) null);
        this.w = bVar2;
        this.x = new c.a.b.b<>((Object) null);
        this.y = builder.getV();
        this.z = builder.getU();
        TaskManager.a aVar = new TaskManager.a();
        c.a.b.b.b bVar3 = this.v;
        if (bVar3 == null) {
            l.a();
        }
        this.A = aVar.a(bVar3).a();
        this.B = builder.getY();
        this.C = builder.z();
        this.D = builder.getA();
        this.E = builder.getB();
        this.F = builder.getC();
        this.G = builder.getD();
        String n = builder.getN();
        if (n == null) {
            n = this.j + c.a.d.a.d.a.a() + "algorithm";
        }
        this.I = n;
        this.J = builder.getF();
        this.K = EffectDownloadManager.a;
        this.L = new CallbackManager();
        this.M = builder.getE();
        bVar.a(builder.getF1077g());
        EffectFetcher s = builder.getS();
        c.a.b.c.a(bVar2, s == null ? (EffectFetcher) ZeusTransformUtils.preCheckCast(new EffectFetcherImpl(this), EffectFetcher.class, "com.byted.broadcast.lite") : s);
        c.a.b.c.a(this.t, builder.getT());
        c.a.b.c.a(this.x, builder.getI());
    }

    /* compiled from: EffectConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000206X\u0086T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/ss/ugc/effectplatform/EffectConfig$Companion;", "", "()V", "API_ADDRESS", "", "KEY_ACCESS_KEY", "KEY_APP_ID", "KEY_APP_LANG", "KEY_APP_LANGUAGE", "KEY_APP_VERSION", "KEY_CARRIER_REGION", "KEY_CATEGORY", "KEY_CHANNEL", "KEY_CITY_CODE", "KEY_COUNT", "KEY_CREATION_ID", "KEY_CURSOR", "KEY_CY_CODE", "KEY_DEVICE_ID", "KEY_DEVICE_INFO", "KEY_DEVICE_PLATFORM", "KEY_DEVICE_TYPE", "KEY_EFFECT_IDS", "KEY_FILTER_TYPE", "KEY_GPU", "KEY_GPU_INFO", "KEY_GRADE_KEY", "KEY_IMAGE_URI", "KEY_LIBRARY", "KEY_LX", "KEY_LY", "KEY_PANEL", "KEY_PLATFORM_AB_PARAM", "KEY_PLATFORM_SDK_VERSION", "KEY_PRELOADED_EFFECTS", "KEY_PROVIDER_NAME", "KEY_REGION", "KEY_RESOURCE_IDS", "KEY_SCENE", "KEY_SDK_VERSION", "KEY_SEARCH_ID", "KEY_SEARCH_KEYWORD", "KEY_SEARCH_WORD", "KEY_SEC_ID", "KEY_SORTING_POSITION", "KEY_SOURCE", "KEY_STATUS", "KEY_SYS_REGION", "KEY_TEST_STATUS", "KEY_TYPE", "KEY_VERSION", "KEY_WITH_CATEGORY_EFFECTS", "KEY_WORD", "STRATEGY_OPTIMIZE_CHECK_UPDATE", "", "STRATEGY_OPTIMIZE_JSON", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final String getF1070d() {
        return this.f1070d;
    }

    /* renamed from: d, reason: from getter */
    public final String getF1071e() {
        return this.f1071e;
    }

    /* renamed from: e, reason: from getter */
    public final String getF1072f() {
        return this.f1072f;
    }

    /* renamed from: f, reason: from getter */
    public final String getF1073g() {
        return this.f1073g;
    }

    /* renamed from: g, reason: from getter */
    public final String getH() {
        return this.h;
    }

    /* renamed from: h, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* renamed from: i, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    /* renamed from: j, reason: from getter */
    public final String getK() {
        return this.k;
    }

    /* renamed from: k, reason: from getter */
    public final String getL() {
        return this.l;
    }

    /* renamed from: l, reason: from getter */
    public final String getM() {
        return this.m;
    }

    public final HashMap<String, String> m() {
        return this.n;
    }

    /* renamed from: n, reason: from getter */
    public final int getO() {
        return this.o;
    }

    /* renamed from: o, reason: from getter */
    public final int getP() {
        return this.p;
    }

    /* renamed from: p, reason: from getter */
    public final int getQ() {
        return this.q;
    }

    /* renamed from: q, reason: from getter */
    public final IJsonConverter getR() {
        return this.r;
    }

    public final c.a.b.b<INetworkClient> r() {
        return this.s;
    }

    public final c.a.b.b<IMonitorReport> s() {
        return this.t;
    }

    public final c.a.b.b<IFileUnzipper> t() {
        return this.u;
    }

    /* renamed from: u, reason: from getter */
    public final c.a.b.b.b getV() {
        return this.v;
    }

    public final c.a.b.b<EffectFetcher> v() {
        return this.w;
    }

    public final c.a.b.b<ICache> w() {
        return this.x;
    }

    /* renamed from: x, reason: from getter */
    public final String getY() {
        return this.y;
    }

    /* renamed from: y, reason: from getter */
    public final String getZ() {
        return this.z;
    }

    public final void a(TaskManager taskManager) {
        this.A = taskManager;
    }

    /* renamed from: z, reason: from getter */
    public final TaskManager getA() {
        return this.A;
    }

    /* renamed from: A, reason: from getter */
    public final String getB() {
        return this.B;
    }

    public final List<String> B() {
        return this.C;
    }

    /* renamed from: C, reason: from getter */
    public final Object getD() {
        return this.D;
    }

    /* renamed from: D, reason: from getter */
    public final FetchModelType getE() {
        return this.E;
    }

    /* renamed from: E, reason: from getter */
    public final String getF() {
        return this.F;
    }

    /* renamed from: F, reason: from getter */
    public final c getG() {
        return this.G;
    }

    /* renamed from: G, reason: from getter */
    public final IModelDownloadEventListener getH() {
        return this.H;
    }

    /* renamed from: H, reason: from getter */
    public final String getI() {
        return this.I;
    }

    /* renamed from: I, reason: from getter */
    public final long getJ() {
        return this.J;
    }

    /* renamed from: J, reason: from getter */
    public final EffectDownloadManager getK() {
        return this.K;
    }

    /* renamed from: K, reason: from getter */
    public final CallbackManager getL() {
        return this.L;
    }

    /* renamed from: L, reason: from getter */
    public final Integer getM() {
        return this.M;
    }

    public final void a(c.a.e.a aVar) {
        c.a.e.a customLogger = (c.a.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, c.a.e.a.class, "com.byted.broadcast.lite");
        l.d(customLogger, "customLogger");
        c.a.e.b.a.a(customLogger);
    }

    /* compiled from: EffectConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\n\u001a\u00020\u00002\b\u0010h\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0004J\u0006\u0010i\u001a\u00020jJ\u0010\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0004J\u0014\u0010 \u001a\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001fJ\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0004J\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010%J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010k\u001a\u00020-J\u000e\u00101\u001a\u00020\u00002\u0006\u0010l\u001a\u00020\u0004J\u000e\u0010m\u001a\u00020\u00002\u0006\u0010n\u001a\u00020EJ\u000e\u00104\u001a\u00020\u00002\u0006\u00104\u001a\u000203J\u0010\u0010o\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u00010\u0004J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u0004J$\u0010p\u001a\u00020\u00002\b\u0010q\u001a\u0004\u0018\u00010\u00042\b\u0010r\u001a\u0004\u0018\u00010\u00042\b\u0010s\u001a\u0004\u0018\u00010\u0004J\u000e\u0010B\u001a\u00020\u00002\u0006\u0010B\u001a\u00020AJ\u000e\u0010I\u001a\u00020\u00002\u0006\u0010t\u001a\u000203J\u0010\u0010M\u001a\u00020\u00002\b\u0010M\u001a\u0004\u0018\u00010LJ\u000e\u0010Q\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020PJ\u000e\u0010U\u001a\u00020\u00002\u0006\u0010U\u001a\u00020TJ\u000e\u0010Y\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020XJ\u000e\u0010\\\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020\u0004J\u000e\u0010^\u001a\u00020\u00002\u0006\u0010^\u001a\u00020\u0004J\u000e\u0010`\u001a\u00020\u00002\u0006\u0010`\u001a\u000203J\u000e\u0010b\u001a\u00020\u00002\u0006\u0010b\u001a\u000203J\u000e\u0010d\u001a\u00020\u00002\u0006\u0010d\u001a\u00020\u0004J\u0010\u0010f\u001a\u00020\u00002\b\u0010f\u001a\u0004\u0018\u00010\u0004R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\"\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\"\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R.\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001f2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\"\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007R\"\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0003\u001a\u0004\u0018\u00010%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001e\u0010*\u001a\u00020)2\u0006\u0010\u0003\u001a\u00020)@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\"\u0010.\u001a\u0004\u0018\u00010-2\b\u0010\u0003\u001a\u0004\u0018\u00010-@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\"\u00101\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R$\u00104\u001a\u0004\u0018\u0001032\b\u0010\u0003\u001a\u0004\u0018\u000103@BX\u0086\u000e¢\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106R\"\u00108\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\"\u0010:\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007RV\u0010>\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040<j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`=2\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040<j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`=@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\"\u0010B\u001a\u0004\u0018\u00010A2\b\u0010\u0003\u001a\u0004\u0018\u00010A@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\"\u0010F\u001a\u0004\u0018\u00010E2\b\u0010\u0003\u001a\u0004\u0018\u00010E@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001e\u0010I\u001a\u0002032\u0006\u0010\u0003\u001a\u000203@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\"\u0010M\u001a\u0004\u0018\u00010L2\b\u0010\u0003\u001a\u0004\u0018\u00010L@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\"\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010\u0003\u001a\u0004\u0018\u00010P@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u001e\u0010U\u001a\u00020T2\u0006\u0010\u0003\u001a\u00020T@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\"\u0010Y\u001a\u0004\u0018\u00010X2\b\u0010\u0003\u001a\u0004\u0018\u00010X@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\"\u0010\\\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0007R\"\u0010^\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0007R\u001e\u0010`\u001a\u0002032\u0006\u0010\u0003\u001a\u000203@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\ba\u0010KR\u001e\u0010b\u001a\u0002032\u0006\u0010\u0003\u001a\u000203@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bc\u0010KR\"\u0010d\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0007R\"\u0010f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0007¨\u0006u"}, d2 = {"Lcom/ss/ugc/effectplatform/EffectConfig$Builder;", "", "()V", "<set-?>", "", "accessKey", "getAccessKey", "()Ljava/lang/String;", "algorithmDir", "getAlgorithmDir", "appContext", "getAppContext", "()Ljava/lang/Object;", "appID", "getAppID", "appLanguage", "getAppLanguage", "appVersion", "getAppVersion", "cache", "Lcom/ss/ugc/effectplatform/cache/ICache;", "getCache", "()Lcom/ss/ugc/effectplatform/cache/ICache;", "setCache", "(Lcom/ss/ugc/effectplatform/cache/ICache;)V", "channel", "getChannel", "deviceId", "getDeviceId", "deviceType", "getDeviceType", "", "draftList", "getDraftList", "()Ljava/util/List;", "effectDir", "getEffectDir", "Lcom/ss/ugc/effectplatform/bridge/EffectFetcher;", "effectFetcher", "getEffectFetcher", "()Lcom/ss/ugc/effectplatform/bridge/EffectFetcher;", "", "effectMaxCacheSize", "getEffectMaxCacheSize", "()J", "Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;", "effectNetWorker", "getEffectNetWorker", "()Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;", "exclusionPattern", "getExclusionPattern", "", "filterType", "getFilterType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "gpuVersion", "getGpuVersion", "hosts", "getHosts", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "iopInfo", "getIopInfo", "()Ljava/util/HashMap;", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "jsonConverter", "getJsonConverter", "()Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "Lbytekn/foundation/concurrent/executor/ExecutorService;", "mExecutor", "getMExecutor", "()Lbytekn/foundation/concurrent/executor/ExecutorService;", "modelApiMaxTryCount", "getModelApiMaxTryCount", "()I", "Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;", "modelDownloadEventListener", "getModelDownloadEventListener", "()Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;", "Lcom/ss/ugc/effectplatform/EffectConfig$ModelFileEnv;", "modelFileEnv", "getModelFileEnv", "()Lcom/ss/ugc/effectplatform/EffectConfig$ModelFileEnv;", "Lcom/ss/ugc/effectplatform/model/algorithm/FetchModelType;", "modelType", "getModelType", "()Lcom/ss/ugc/effectplatform/model/algorithm/FetchModelType;", "Lcom/ss/ugc/effectplatform/monitor/IMonitorReport;", "monitorReport", "getMonitorReport", "()Lcom/ss/ugc/effectplatform/monitor/IMonitorReport;", "platform", "getPlatform", "region", "getRegion", "requestStrategy", "getRequestStrategy", DBDefinition.RETRY_COUNT, "getRetryCount", "sdkVersion", "getSdkVersion", "testStatus", "getTestStatus", "context", "build", "Lcom/ss/ugc/effectplatform/EffectConfig;", "effectINetworkClient", "pattern", "executor", "executorService", "gpuInfo", "iop", "lx", "ly", "cyCode", "count", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private Object A;
        private String C;
        private c D;
        private Integer E;
        private String a;
        private String b;
        private String c;

        /* renamed from: d, reason: collision with root package name */
        private String f1074d;

        /* renamed from: e, reason: collision with root package name */
        private String f1075e;

        /* renamed from: f, reason: collision with root package name */
        private String f1076f;

        /* renamed from: g, reason: collision with root package name */
        private INetworkClient f1077g;
        private IJsonConverter h;
        private ICache i;
        private String j;
        private String k;
        private String l;
        private String m;
        private String n;
        private String q;
        private c.a.b.b.b r;
        private EffectFetcher s;
        private IMonitorReport t;
        private String u;
        private String v;
        private int x;
        private String y;
        private List<String> z;
        private int o = 1;
        private int p = 3;
        private HashMap<String, String> w = new HashMap<>();
        private FetchModelType B = FetchModelType.ORIGIN;
        private long F = 838860800;

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* renamed from: d, reason: from getter */
        public final String getF1074d() {
            return this.f1074d;
        }

        /* renamed from: e, reason: from getter */
        public final String getF1075e() {
            return this.f1075e;
        }

        /* renamed from: f, reason: from getter */
        public final String getF1076f() {
            return this.f1076f;
        }

        /* renamed from: g, reason: from getter */
        public final INetworkClient getF1077g() {
            return this.f1077g;
        }

        /* renamed from: h, reason: from getter */
        public final IJsonConverter getH() {
            return this.h;
        }

        /* renamed from: i, reason: from getter */
        public final ICache getI() {
            return this.i;
        }

        /* renamed from: j, reason: from getter */
        public final String getJ() {
            return this.j;
        }

        /* renamed from: k, reason: from getter */
        public final String getK() {
            return this.k;
        }

        /* renamed from: l, reason: from getter */
        public final String getL() {
            return this.l;
        }

        /* renamed from: m, reason: from getter */
        public final String getM() {
            return this.m;
        }

        /* renamed from: n, reason: from getter */
        public final String getN() {
            return this.n;
        }

        /* renamed from: o, reason: from getter */
        public final int getO() {
            return this.o;
        }

        /* renamed from: p, reason: from getter */
        public final int getP() {
            return this.p;
        }

        /* renamed from: q, reason: from getter */
        public final String getQ() {
            return this.q;
        }

        /* renamed from: r, reason: from getter */
        public final c.a.b.b.b getR() {
            return this.r;
        }

        /* renamed from: s, reason: from getter */
        public final EffectFetcher getS() {
            return this.s;
        }

        /* renamed from: t, reason: from getter */
        public final IMonitorReport getT() {
            return this.t;
        }

        /* renamed from: u, reason: from getter */
        public final String getU() {
            return this.u;
        }

        /* renamed from: v, reason: from getter */
        public final String getV() {
            return this.v;
        }

        public final HashMap<String, String> w() {
            return this.w;
        }

        /* renamed from: x, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* renamed from: y, reason: from getter */
        public final String getY() {
            return this.y;
        }

        public final List<String> z() {
            return this.z;
        }

        /* renamed from: A, reason: from getter */
        public final Object getA() {
            return this.A;
        }

        /* renamed from: B, reason: from getter */
        public final FetchModelType getB() {
            return this.B;
        }

        /* renamed from: C, reason: from getter */
        public final String getC() {
            return this.C;
        }

        /* renamed from: D, reason: from getter */
        public final c getD() {
            return this.D;
        }

        /* renamed from: E, reason: from getter */
        public final Integer getE() {
            return this.E;
        }

        /* renamed from: F, reason: from getter */
        public final long getF() {
            return this.F;
        }

        public final a a(String accessKey) {
            l.d(accessKey, "accessKey");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a = accessKey;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a b(String sdkVersion) {
            l.d(sdkVersion, "sdkVersion");
            this.b = sdkVersion;
            return this;
        }

        public final a c(String appVersion) {
            l.d(appVersion, "appVersion");
            this.c = appVersion;
            return this;
        }

        public final a d(String channel) {
            l.d(channel, "channel");
            this.j = channel;
            return this;
        }

        public final a e(String platform) {
            l.d(platform, "platform");
            this.k = platform;
            return this;
        }

        public final a f(String deviceType) {
            l.d(deviceType, "deviceType");
            this.l = deviceType;
            return this;
        }

        public final a g(String str) {
            this.m = str;
            return this;
        }

        public final a h(String region) {
            l.d(region, "region");
            this.f1075e = region;
            return this;
        }

        public final a i(String appLanguage) {
            l.d(appLanguage, "appLanguage");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).q = appLanguage;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(int i) {
            this.o = i;
            return this;
        }

        public final a a(IJsonConverter jsonConverter) {
            l.d(jsonConverter, "jsonConverter");
            this.h = jsonConverter;
            return this;
        }

        public final a a(INetworkClient iNetworkClient) {
            INetworkClient effectINetworkClient = (INetworkClient) ZeusTransformUtils.wrapperContextForParams(iNetworkClient, INetworkClient.class, "com.byted.broadcast.lite");
            l.d(effectINetworkClient, "effectINetworkClient");
            this.f1077g = effectINetworkClient;
            return this;
        }

        public final a j(String str) {
            this.f1076f = str;
            return this;
        }

        public final a k(String hosts) {
            l.d(hosts, "hosts");
            this.y = hosts;
            return this;
        }

        public final a a(EffectFetcher effectFetcher) {
            this.s = (EffectFetcher) ZeusTransformUtils.wrapperContextForParams(effectFetcher, EffectFetcher.class, "com.byted.broadcast.lite");
            return this;
        }

        public final a a(Object obj) {
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).A = obj;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final EffectConfig G() {
            return new EffectConfig(this);
        }
    }
}

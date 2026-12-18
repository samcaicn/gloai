package com.bytedance.android.monitor.lynx;

import android.view.View;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.entity.ContainerCommon;
import com.bytedance.android.monitor.entity.ContainerInfo;
import com.bytedance.android.monitor.entity.PvData;
import com.bytedance.android.monitor.entity.c;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.monitor.lynx.config.LynxConfigHandler;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.bytedance.android.monitor.lynx.data.entity.LynxBlankData;
import com.bytedance.android.monitor.lynx.data.entity.LynxCommonData;
import com.bytedance.android.monitor.lynx.data.entity.LynxJsbFetchErrorData;
import com.bytedance.android.monitor.lynx.data.entity.LynxLifecycleData;
import com.bytedance.android.monitor.lynx.data.entity.LynxMonitorReportData;
import com.bytedance.android.monitor.lynx.data.entity.LynxNativeErrorData;
import com.bytedance.android.monitor.lynx.data.entity.LynxPerfData;
import com.bytedance.android.monitor.lynx.data.handler.LynxCommonDataHandler;
import com.bytedance.android.monitor.lynx.data.handler.LynxLifeCycleDataHandler;
import com.bytedance.android.monitor.standard.ContainerDataCache;
import com.bytedance.android.monitor.standard.ContainerStandardAction;
import com.bytedance.android.monitor.standard.ContainerStandardApi;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: LynxMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0098\u00012\u00020\u0001:\u0004\u0098\u0001\u0099\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:J\u0016\u0010;\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010<\u001a\u00020\u0010J\u0018\u0010=\u001a\u00020!2\b\u0010>\u001a\u0004\u0018\u0001082\u0006\u0010?\u001a\u000208J\u0012\u0010@\u001a\u0004\u0018\u00010A2\u0006\u00105\u001a\u000206H\u0002J\b\u0010B\u001a\u00020\u0012H\u0002J\b\u0010C\u001a\u00020DH\u0002J\u001c\u0010E\u001a\u0002042\u0006\u00105\u001a\u0002062\n\b\u0002\u0010F\u001a\u0004\u0018\u00010AH\u0007J\"\u0010G\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0016J\"\u0010K\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010H2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0016J\u000e\u0010P\u001a\u00020!2\u0006\u00105\u001a\u000206J\u0018\u0010Q\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010R\u001a\u00020SH\u0002J\u0018\u0010T\u001a\u0002042\u0006\u0010U\u001a\u00020V2\u0006\u0010R\u001a\u00020SH\u0002J\u0016\u0010W\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010R\u001a\u00020SJ8\u0010X\u001a\u0002042\u0006\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010M2\b\u0010\\u001a\u0004\u0018\u00010]2\u0006\u0010R\u001a\u00020S2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010_H\u0002J\u0018\u0010`\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u0010a\u001a\u0004\u0018\u00010bJ\u0016\u0010c\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010d\u001a\u00020eJ\"\u0010f\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010H2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0002J0\u0010g\u001a\u0002042\u0006\u0010R\u001a\u00020S2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020i2\u0006\u0010k\u001a\u00020i2\u0006\u0010l\u001a\u00020!H\u0007JV\u0010g\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u0010?\u001a\u0004\u0018\u0001082\b\u0010m\u001a\u0004\u0018\u0001082\b\u0010h\u001a\u0004\u0018\u00010i2\b\u0010j\u001a\u0004\u0018\u00010i2\b\u0010k\u001a\u0004\u0018\u00010i2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010i2\u0006\u0010o\u001a\u00020!J`\u0010g\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u0010?\u001a\u0004\u0018\u0001082\b\u0010m\u001a\u0004\u0018\u0001082\b\u0010h\u001a\u0004\u0018\u00010i2\b\u0010j\u001a\u0004\u0018\u00010i2\b\u0010k\u001a\u0004\u0018\u00010i2\b\u0010p\u001a\u0004\u0018\u00010i2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010i2\u0006\u0010o\u001a\u00020!J\u0016\u0010q\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010r\u001a\u00020sJ\u001a\u0010t\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u0010u\u001a\u0004\u0018\u00010vJ:\u0010w\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u0010x\u001a\u0004\u0018\u0001082\b\u0010y\u001a\u0004\u0018\u0001082\b\u0010z\u001a\u0004\u0018\u0001082\n\b\u0002\u0010{\u001a\u0004\u0018\u000108J\u0016\u0010|\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010}\u001a\u00020~J\u0017\u0010\u007f\u001a\u0002042\u0006\u00105\u001a\u0002062\u0007\u0010}\u001a\u00030\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001J\u0019\u0010\u0087\u0001\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u0010a\u001a\u0004\u0018\u00010bJE\u0010\u0088\u0001\u001a\u0002042\u0007\u0010\u0089\u0001\u001a\u00020Z2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010M2\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010_2\u0007\u0010\u008c\u0001\u001a\u00020b2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u00012\u0006\u0010R\u001a\u00020SH\u0002J%\u0010\u008f\u0001\u001a\u0002042\u0006\u00105\u001a\u0002062\u0007\u0010\u0090\u0001\u001a\u0002082\u000b\b\u0002\u0010\u0091\u0001\u001a\u0004\u0018\u000108J%\u0010\u0092\u0001\u001a\u0002042\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u00012\u000e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u0002040\u0096\u0001H\u0002J\u0019\u0010\u0097\u0001\u001a\u0002042\b\u0010>\u001a\u0004\u0018\u0001082\u0006\u0010?\u001a\u000208R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0002\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020.X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006\u009a\u0001"}, d2 = {"Lcom/bytedance/android/monitor/lynx/LynxMonitor;", "Lcom/bytedance/android/monitor/standard/ContainerStandardAction;", "()V", "commonDataHandler", "Lcom/bytedance/android/monitor/lynx/data/handler/LynxCommonDataHandler;", "getCommonDataHandler$lynx_release", "()Lcom/bytedance/android/monitor/lynx/data/handler/LynxCommonDataHandler;", "setCommonDataHandler$lynx_release", "(Lcom/bytedance/android/monitor/lynx/data/handler/LynxCommonDataHandler;)V", "configHandler", "Lcom/bytedance/android/monitor/lynx/config/LynxConfigHandler;", "getConfigHandler$lynx_release", "()Lcom/bytedance/android/monitor/lynx/config/LynxConfigHandler;", "setConfigHandler$lynx_release", "(Lcom/bytedance/android/monitor/lynx/config/LynxConfigHandler;)V", "corePoolSize", "", "defaultExecutor", "Ljava/util/concurrent/Executor;", "keepAliveTime", "", "lifeCycleDataHandler", "Lcom/bytedance/android/monitor/lynx/data/handler/LynxLifeCycleDataHandler;", "getLifeCycleDataHandler$lynx_release", "()Lcom/bytedance/android/monitor/lynx/data/handler/LynxLifeCycleDataHandler;", "setLifeCycleDataHandler$lynx_release", "(Lcom/bytedance/android/monitor/lynx/data/handler/LynxLifeCycleDataHandler;)V", "lifeCycleDelegate", "Lcom/bytedance/android/monitor/lynx/ILynxViewLifeCycleDelegate;", "lifeCycleDelegate$annotations", "getLifeCycleDelegate", "()Lcom/bytedance/android/monitor/lynx/ILynxViewLifeCycleDelegate;", "logEnable", "", "getLogEnable", "()Z", "setLogEnable", "(Z)V", "logger", "Lcom/bytedance/android/monitor/logger/ILogger;", "getLogger", "()Lcom/bytedance/android/monitor/logger/ILogger;", "setLogger", "(Lcom/bytedance/android/monitor/logger/ILogger;)V", "maximumPoolSize", "reportCheckHandler", "Lcom/bytedance/android/monitor/lynx/data/handler/ReportCheckHandler;", "getReportCheckHandler$lynx_release", "()Lcom/bytedance/android/monitor/lynx/data/handler/ReportCheckHandler;", "setReportCheckHandler$lynx_release", "(Lcom/bytedance/android/monitor/lynx/data/handler/ReportCheckHandler;)V", "addContext", "", "view", "Lcom/lynx/tasm/LynxView;", Api.KEY_ENCRYPT_RESP_KEY, "", "o", "", "addTemplateState", "state", "checkHasReport", "navigationId", "eventType", "getBlankDetectCallback", "Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;", "getDefaultExecutor", "getLynxSettingConfig", "Lcom/bytedance/android/monitor/setting/LynxSettingConfig;", "handleBlankDetect", "onLynxBlankCallback", "handleCollectEvent", "Landroid/view/View;", "field", "value", "handleContainerError", "base", "Lcom/bytedance/android/monitor/entity/ContainerCommon;", PlayerMonitorEvent.LEVEL_ERROR, "Lcom/bytedance/android/monitor/standard/ContainerError;", "isEnableMonitor", "putConfig", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/monitor/lynx/config/LynxMonitorConfig;", "realReport", "monitorData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxMonitorReportData;", "registerLynxViewMonitor", "report", "lynxCommonData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxCommonData;", "containerCommon", "baseMonitorData", "Lcom/bytedance/android/monitor/base/BaseNativeInfo;", "containerInfo", "Lcom/bytedance/android/monitor/entity/ContainerInfo;", "reportABTest", "lynxPerfData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxPerfData;", "reportBlank", "lynxBlankData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxBlankData;", "reportContainerError", "reportCustom", Api.COL_CAT, "Lorg/json/JSONObject;", "metric", "extra", "isSample", "url", "common", "canSample", "timing", "reportError", "lynxNativeErrorData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxNativeErrorData;", "reportFallbackPage", "fallBackInfo", "Lcom/bytedance/android/monitor/entity/FallBackInfo;", "reportGeckoInfo", "resStatus", "resType", "resUrl", "resVersion", "reportJsbError", "errorData", "Lcom/bytedance/android/monitor/entity/JsbErrorData;", "reportJsbFetchError", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxJsbFetchErrorData;", "reportJsbInfo", "infoData", "Lcom/bytedance/android/monitor/entity/JsbInfoData;", "reportPV", "pvData", "Lcom/bytedance/android/monitor/entity/PvData;", "reportPerf", "reportPerfInner", "commonData", "containerCommonData", "containerInfoData", "perfData", "lifecycleData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxLifecycleData;", "reportTemplateInfo", "from", "version", "runReport", "executor", "Ljava/util/concurrent/ExecutorService;", "block", "Lkotlin/Function0;", "setHasReport", "Companion", "SingletonHolder", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxMonitor implements ContainerStandardAction {
    public static final a a = new a(null);
    private static final LynxMonitor m = b.a.a();
    private static final long n;
    private LynxConfigHandler b;
    private LynxCommonDataHandler c;
    private LynxLifeCycleDataHandler d;
    private com.bytedance.android.monitor.lynx.data.handler.e e;
    private int f;
    private int g;
    private long h;
    private boolean i;
    private com.bytedance.android.monitor.h.a j;
    private final ILynxViewLifeCycleDelegate k;
    private Executor l;

    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function0<ab> {
        final /* synthetic */ LynxCommonData b;
        final /* synthetic */ ContainerCommon c;
        final /* synthetic */ LynxBlankData d;
        final /* synthetic */ LynxMonitorConfig e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(LynxCommonData lynxCommonData, ContainerCommon containerCommon, LynxBlankData lynxBlankData, LynxMonitorConfig lynxMonitorConfig) {
            super(0);
            this.b = lynxCommonData;
            this.c = containerCommon;
            this.d = lynxBlankData;
            this.e = lynxMonitorConfig;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LynxMonitor.a(LynxMonitor.this, this.b, this.c, (com.bytedance.android.monitor.b_.b) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.android.monitor.b_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.e, (ContainerInfo) null, 16, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends m implements Function0<ab> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ LynxView c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ JSONObject f;
        final /* synthetic */ JSONObject g;
        final /* synthetic */ JSONObject h;
        final /* synthetic */ JSONObject i;
        final /* synthetic */ boolean j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(JSONObject jSONObject, LynxView lynxView, String str, String str2, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5, boolean z) {
            super(0);
            this.b = jSONObject;
            this.c = lynxView;
            this.d = str;
            this.e = str2;
            this.f = jSONObject2;
            this.g = jSONObject3;
            this.h = jSONObject4;
            this.i = jSONObject5;
            this.j = z;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            String a;
            JSONObject jSONObject = this.b;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            com.bytedance.android.monitor.util.e.a(jSONObject, "platform", 3);
            com.bytedance.android.monitor.webview.a aVar = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = "";
            if (this.c != null) {
                LynxCommonData d = LynxMonitor.this.getC().d(this.c);
                if (d == null) {
                    d = LynxMonitor.this.getC().e(this.c);
                }
                if (d != null) {
                    com.bytedance.android.monitor.util.e.a(jSONObject, "virtual_aid", d.f);
                }
                LynxMonitorConfig a2 = LynxMonitor.this.getB().a(this.c);
                if (a2 != null && (a = a2.getA()) != null) {
                    str = a;
                }
                LynxMonitorConfig a3 = LynxMonitor.this.getB().a(this.c);
                aVar = a3 != null ? a3.getG() : null;
            }
            String str2 = this.d;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (charSequence == null || charSequence.length() == 0) {
                LynxView lynxView = this.c;
                str2 = lynxView != null ? lynxView.getTemplateUrl() : null;
            }
            HybridMonitor.getInstance().customReport(new c.a(this.e).b(str).a(str2).a(this.f).b(this.g).c(this.h).d(this.i).e(jSONObject).a(this.j).a(aVar).a());
        }
    }

    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e extends m implements Function0<ab> {
        final /* synthetic */ LynxCommonData b;
        final /* synthetic */ ContainerCommon c;
        final /* synthetic */ LynxNativeErrorData d;
        final /* synthetic */ LynxMonitorConfig e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(LynxCommonData lynxCommonData, ContainerCommon containerCommon, LynxNativeErrorData lynxNativeErrorData, LynxMonitorConfig lynxMonitorConfig) {
            super(0);
            this.b = lynxCommonData;
            this.c = containerCommon;
            this.d = lynxNativeErrorData;
            this.e = lynxMonitorConfig;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LynxMonitor.a(LynxMonitor.this, this.b, this.c, (com.bytedance.android.monitor.b_.b) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.android.monitor.b_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.e, (ContainerInfo) null, 16, (Object) null);
        }
    }

    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f extends m implements Function0<ab> {
        final /* synthetic */ LynxCommonData b;
        final /* synthetic */ ContainerCommon c;
        final /* synthetic */ LynxJsbFetchErrorData d;
        final /* synthetic */ LynxMonitorConfig e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(LynxCommonData lynxCommonData, ContainerCommon containerCommon, LynxJsbFetchErrorData lynxJsbFetchErrorData, LynxMonitorConfig lynxMonitorConfig) {
            super(0);
            this.b = lynxCommonData;
            this.c = containerCommon;
            this.d = lynxJsbFetchErrorData;
            this.e = lynxMonitorConfig;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LynxMonitor.a(LynxMonitor.this, this.b, this.c, (com.bytedance.android.monitor.b_.b) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.android.monitor.b_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.e, (ContainerInfo) null, 16, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g extends m implements Function0<ab> {
        final /* synthetic */ LynxCommonData b;
        final /* synthetic */ ContainerCommon c;
        final /* synthetic */ PvData d;
        final /* synthetic */ LynxMonitorConfig e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(LynxCommonData lynxCommonData, ContainerCommon containerCommon, PvData pvData, LynxMonitorConfig lynxMonitorConfig) {
            super(0);
            this.b = lynxCommonData;
            this.c = containerCommon;
            this.d = pvData;
            this.e = lynxMonitorConfig;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LynxMonitor.a(LynxMonitor.this, this.b, this.c, (com.bytedance.android.monitor.b_.b) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.android.monitor.b_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.e, (ContainerInfo) null, 16, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h extends m implements Function0<ab> {
        final /* synthetic */ LynxCommonData b;
        final /* synthetic */ ContainerCommon c;
        final /* synthetic */ ContainerInfo d;
        final /* synthetic */ LynxPerfData e;
        final /* synthetic */ LynxLifecycleData f;
        final /* synthetic */ LynxMonitorConfig g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(LynxCommonData lynxCommonData, ContainerCommon containerCommon, ContainerInfo containerInfo, LynxPerfData lynxPerfData, LynxLifecycleData lynxLifecycleData, LynxMonitorConfig lynxMonitorConfig) {
            super(0);
            this.b = lynxCommonData;
            this.c = containerCommon;
            this.d = containerInfo;
            this.e = lynxPerfData;
            this.f = lynxLifecycleData;
            this.g = lynxMonitorConfig;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LynxMonitor lynxMonitor = LynxMonitor.this;
            LynxCommonData lynxCommonData = this.b;
            ContainerCommon containerCommon = this.c;
            ContainerInfo containerInfo = this.d;
            LynxPerfData lynxPerfData = this.e;
            if (lynxPerfData == null) {
                lynxPerfData = new LynxPerfData();
            }
            lynxMonitor.a(lynxCommonData, containerCommon, containerInfo, lynxPerfData, this.f, this.g);
        }
    }

    private LynxMonitor() {
        ContainerStandardApi.a.a("lynx", (ContainerStandardAction) ZeusTransformUtils.preCheckCast(this, ContainerStandardAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = new LynxConfigHandler();
        this.c = new LynxCommonDataHandler();
        this.d = new LynxLifeCycleDataHandler();
        this.e = new com.bytedance.android.monitor.lynx.data.handler.e();
        this.f = 4;
        this.g = 8;
        this.h = 15L;
        this.k = (ILynxViewLifeCycleDelegate) ZeusTransformUtils.preCheckCast(new LynxViewLifeCycleDelegate(), ILynxViewLifeCycleDelegate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public /* synthetic */ LynxMonitor(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/monitor/lynx/LynxMonitor$Companion;", "", "()V", "INSTANCE", "Lcom/bytedance/android/monitor/lynx/LynxMonitor;", "getINSTANCE", "()Lcom/bytedance/android/monitor/lynx/LynxMonitor;", "JVM_DIFF", "", "getJVM_DIFF", "()J", "TAG", "", "lynx_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LynxMonitor a() {
            return LynxMonitor.m;
        }
    }

    static {
        long j = 1000;
        n = (System.currentTimeMillis() * j) - (System.nanoTime() / j);
    }

    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/monitor/lynx/LynxMonitor$SingletonHolder;", "", "()V", "holder", "Lcom/bytedance/android/monitor/lynx/LynxMonitor;", "getHolder", "()Lcom/bytedance/android/monitor/lynx/LynxMonitor;", "lynx_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class b {
        public static final b a = new b();
        private static final LynxMonitor b = new LynxMonitor(null);

        private b() {
        }

        public final LynxMonitor a() {
            return b;
        }
    }

    /* renamed from: a, reason: from getter */
    public final LynxConfigHandler getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final LynxCommonDataHandler getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final LynxLifeCycleDataHandler getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final ILynxViewLifeCycleDelegate getK() {
        return this.k;
    }

    public final void a(LynxView lynxView, LynxBlankData lynxBlankData) {
        LynxCommonData d2;
        l.d(lynxView, "view");
        l.d(lynxBlankData, "lynxBlankData");
        LynxMonitorConfig a2 = this.b.a(lynxView);
        if (a2 == null || (d2 = this.c.d(lynxView)) == null) {
            return;
        }
        a(a2.h(), (Function0<ab>) ZeusTransformUtils.preCheckCast(new c(d2, ContainerDataCache.a.b((View) ZeusTransformUtils.preCheckCast(lynxView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), lynxBlankData, a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final boolean a(LynxView lynxView) {
        l.d(lynxView, "view");
        LynxMonitorConfig a2 = this.b.a(lynxView);
        return a2 != null && a2.getB() && f().a;
    }

    private final com.bytedance.android.monitor.i.c f() {
        HybridMonitor hybridMonitor = HybridMonitor.getInstance();
        l.b(hybridMonitor, "HybridMonitor.getInstance()");
        com.bytedance.android.monitor.i.b settingManager = hybridMonitor.getSettingManager();
        l.b(settingManager, "HybridMonitor.getInstance().settingManager");
        com.bytedance.android.monitor.i.c c2 = settingManager.c();
        l.b(c2, "HybridMonitor.getInstanc…settingManager.lynxConfig");
        return c2;
    }

    public final void a(LynxView lynxView, LynxPerfData lynxPerfData) {
        LynxCommonData d2;
        l.d(lynxView, "view");
        LynxMonitorConfig a2 = this.b.a(lynxView);
        if (a2 == null || !a2.getC() || (d2 = this.c.d(lynxView)) == null) {
            return;
        }
        String str = d2.b;
        if (a(str, "perf")) {
            return;
        }
        b(str, "perf");
        a(a2.h(), (Function0<ab>) ZeusTransformUtils.preCheckCast(new h(d2, ContainerDataCache.a.b((View) ZeusTransformUtils.preCheckCast(lynxView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ContainerDataCache.a.c((View) ZeusTransformUtils.preCheckCast(lynxView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), lynxPerfData, (LynxLifecycleData) ZeusTransformUtils.preCheckCast(this.d.b(lynxView), LynxLifecycleData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final boolean a(String str, String str2) {
        l.d(str2, "eventType");
        return this.e.b(str, str2);
    }

    public final void b(String str, String str2) {
        l.d(str2, "eventType");
        this.e.a(str, str2);
    }

    public final void b(LynxView lynxView, LynxPerfData lynxPerfData) {
        LynxCommonData d2;
        l.d(lynxView, "view");
        LynxMonitorConfig a2 = this.b.a(lynxView);
        if (a2 == null || !a2.getH() || (d2 = this.c.d(lynxView)) == null || lynxPerfData == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.monitor.util.e.a(jSONObject, "prefEnable", String.valueOf(a2.getC()));
        com.bytedance.android.monitor.util.e.a(jSONObject, "url", d2 != null ? d2.a : null);
        com.bytedance.android.monitor.util.e.a(jSONObject, "container_type", "lynx");
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.android.monitor.util.e.a(jSONObject2, "tti", Double.valueOf(lynxPerfData.getD()));
        if (a2.getG() != null) {
            a(lynxView, "performance_test", lynxView.getTemplateUrl(), jSONObject, jSONObject2, (JSONObject) null, (JSONObject) null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LynxCommonData lynxCommonData, ContainerCommon containerCommon, ContainerInfo containerInfo, LynxPerfData lynxPerfData, LynxLifecycleData lynxLifecycleData, LynxMonitorConfig lynxMonitorConfig) {
        lynxPerfData.a(lynxLifecycleData);
        a(lynxCommonData, containerCommon, (com.bytedance.android.monitor.b_.b) ZeusTransformUtils.preCheckCast(lynxPerfData, com.bytedance.android.monitor.b_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lynxMonitorConfig, containerInfo);
    }

    public final void a(LynxView lynxView, PvData pvData) {
        LynxCommonData d2;
        l.d(lynxView, "view");
        l.d(pvData, "pvData");
        LynxMonitorConfig a2 = this.b.a(lynxView);
        if (a2 == null || (d2 = this.c.d(lynxView)) == null) {
            return;
        }
        a(a2.h(), (Function0<ab>) ZeusTransformUtils.preCheckCast(new g(d2, ContainerDataCache.a.b((View) ZeusTransformUtils.preCheckCast(lynxView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), pvData, a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void a(LynxView lynxView, LynxNativeErrorData lynxNativeErrorData) {
        LynxCommonData d2;
        l.d(lynxView, "view");
        l.d(lynxNativeErrorData, "lynxNativeErrorData");
        LynxMonitorConfig a2 = this.b.a(lynxView);
        if (a2 == null || (d2 = this.c.d(lynxView)) == null) {
            return;
        }
        a(a2.h(), (Function0<ab>) ZeusTransformUtils.preCheckCast(new e(d2, ContainerDataCache.a.b((View) ZeusTransformUtils.preCheckCast(lynxView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), lynxNativeErrorData, a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void a(LynxView lynxView, LynxJsbFetchErrorData lynxJsbFetchErrorData) {
        LynxCommonData d2;
        l.d(lynxView, "view");
        l.d(lynxJsbFetchErrorData, "errorData");
        LynxMonitorConfig a2 = this.b.a(lynxView);
        if (a2 == null || !a2.getF() || !f().c || (d2 = this.c.d(lynxView)) == null) {
            return;
        }
        a(a2.h(), (Function0<ab>) ZeusTransformUtils.preCheckCast(new f(d2, ContainerDataCache.a.b((View) ZeusTransformUtils.preCheckCast(lynxView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), lynxJsbFetchErrorData, a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final Executor g() {
        if (this.l == null) {
            this.l = (Executor) ZeusTransformUtils.preCheckCast(new PThreadPoolExecutor(this.f, this.g, this.h, TimeUnit.SECONDS, (BlockingQueue) ZeusTransformUtils.preCheckCast(new LinkedBlockingQueue(), BlockingQueue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ThreadFactory) ZeusTransformUtils.preCheckCast(new DefaultThreadFactory("x/LynxMonitor"), ThreadFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (RejectedExecutionHandler) ZeusTransformUtils.preCheckCast(new ThreadPoolExecutor.DiscardPolicy(), RejectedExecutionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Executor executor = this.l;
        if (executor == null) {
            l.a();
        }
        return executor;
    }

    private final void a(ExecutorService executorService, Function0<ab> function0) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            (executorService2 != null ? (Executor) ZeusTransformUtils.preCheckCast(executorService2, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : g()).execute((Runnable) ZeusTransformUtils.preCheckCast(new i((Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements Runnable {
        final /* synthetic */ Function0 a;

        i(Function0 function0) {
            this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    static /* synthetic */ void a(LynxMonitor lynxMonitor, LynxCommonData lynxCommonData, ContainerCommon containerCommon, com.bytedance.android.monitor.b_.b bVar, LynxMonitorConfig lynxMonitorConfig, ContainerInfo containerInfo, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            containerInfo = (ContainerInfo) ZeusTransformUtils.preCheckCast((Object) null, ContainerInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        lynxMonitor.a(lynxCommonData, containerCommon, bVar, lynxMonitorConfig, containerInfo);
    }

    private final void a(LynxCommonData lynxCommonData, ContainerCommon containerCommon, com.bytedance.android.monitor.b_.b bVar, LynxMonitorConfig lynxMonitorConfig, ContainerInfo containerInfo) {
        a(new LynxMonitorReportData((com.bytedance.android.monitor.entity.e) ZeusTransformUtils.preCheckCast(lynxCommonData, com.bytedance.android.monitor.entity.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bVar, containerCommon, containerInfo), lynxMonitorConfig);
    }

    private final void a(LynxMonitorReportData lynxMonitorReportData, LynxMonitorConfig lynxMonitorConfig) {
        com.bytedance.android.monitor.h.a aVar;
        if (lynxMonitorConfig.getB()) {
            lynxMonitorReportData.a(lynxMonitorConfig.getA());
            com.bytedance.android.monitor.webview.a g2 = lynxMonitorConfig.getG();
            if (g2 != null) {
                com.bytedance.android.monitor.b_.a((com.bytedance.android.monitor.b_.g) ZeusTransformUtils.preCheckCast(lynxMonitorReportData, com.bytedance.android.monitor.b_.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), g2);
                if (!this.i || (aVar = this.j) == null) {
                    return;
                }
                aVar.a("LynxMonitor", lynxMonitorReportData.toString());
            }
        }
    }

    public final void a(LynxView lynxView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        a(lynxView, str, str2, jSONObject, jSONObject2, jSONObject3, null, jSONObject4, z);
    }

    public final void a(LynxView lynxView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5, boolean z) {
        MonitorExecutor.a.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new d(jSONObject5, lynxView, str2, str, jSONObject, jSONObject2, jSONObject3, jSONObject4, z), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}

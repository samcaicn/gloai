package com.bytedance.android.logsdk.collect;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LogCollector.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\fH\u0007J\b\u0010\u0013\u001a\u00020\u000eH\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u001a\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0007J$\u0010\u0018\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0007J\u001c\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0007J\u0012\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0007J\u001c\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0007J\u0012\u0010 \u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0007J\u001c\u0010 \u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/logsdk/collect/LogCollector;", "", "()V", "sExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "spmBlackList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "spmListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/bytedance/android/logsdk/collect/SpmListener;", "addSpmBlackList", "", "black", "", "addSpmListener", "listener", "init", "isSpmInBlackList", "", "spm", "Lcom/bytedance/android/logsdk/format/Spm;", AppConstants.API_HOST_LOG_PREFIX, "tagSuffix", "tag", "msg", "level", "", "loge", "logi", "logw", "logsdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.logsdk.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LogCollector {
    public static final LogCollector a = new LogCollector();
    private static final ArrayList<String> b = new ArrayList<>();
    private static ExecutorService c = PThreadExecutorsUtils.newSingleThreadExecutor((ThreadFactory) ZeusTransformUtils.preCheckCast(new SimpleThreadFactory("logsdk_gson"), ThreadFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final CopyOnWriteArrayList<SpmListener> d = new CopyOnWriteArrayList<>();

    private LogCollector() {
    }

    public static final /* synthetic */ CopyOnWriteArrayList a(LogCollector logCollector) {
        return d;
    }

    @JvmStatic
    public static final void a(Spm spm, String str) {
        l.d(spm, "spm");
        if (a.a(spm)) {
            return;
        }
        c.submit((Runnable) ZeusTransformUtils.preCheckCast(new a(str, spm), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LogCollector.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.logsdk.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ Spm b;

        a(String str, Spm spm) {
            this.a = str;
            this.b = spm;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[Catch: Exception -> 0x00c4, TryCatch #0 {Exception -> 0x00c4, blocks: (B:3:0x0002, B:5:0x000e, B:11:0x0030, B:12:0x0048, B:14:0x004e, B:18:0x0063, B:22:0x0067, B:24:0x0075, B:27:0x0079, B:29:0x0081, B:31:0x0085, B:33:0x008d, B:35:0x0091, B:37:0x0099, B:39:0x009d, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00bc, B:50:0x00c0, B:52:0x001d), top: B:2:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0075 A[Catch: Exception -> 0x00c4, TryCatch #0 {Exception -> 0x00c4, blocks: (B:3:0x0002, B:5:0x000e, B:11:0x0030, B:12:0x0048, B:14:0x004e, B:18:0x0063, B:22:0x0067, B:24:0x0075, B:27:0x0079, B:29:0x0081, B:31:0x0085, B:33:0x008d, B:35:0x0091, B:37:0x0099, B:39:0x009d, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00bc, B:50:0x00c0, B:52:0x001d), top: B:2:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0079 A[Catch: Exception -> 0x00c4, TryCatch #0 {Exception -> 0x00c4, blocks: (B:3:0x0002, B:5:0x000e, B:11:0x0030, B:12:0x0048, B:14:0x004e, B:18:0x0063, B:22:0x0067, B:24:0x0075, B:27:0x0079, B:29:0x0081, B:31:0x0085, B:33:0x008d, B:35:0x0091, B:37:0x0099, B:39:0x009d, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00bc, B:50:0x00c0, B:52:0x001d), top: B:2:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x001d A[Catch: Exception -> 0x00c4, TryCatch #0 {Exception -> 0x00c4, blocks: (B:3:0x0002, B:5:0x000e, B:11:0x0030, B:12:0x0048, B:14:0x004e, B:18:0x0063, B:22:0x0067, B:24:0x0075, B:27:0x0079, B:29:0x0081, B:31:0x0085, B:33:0x008d, B:35:0x0091, B:37:0x0099, B:39:0x009d, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00bc, B:50:0x00c0, B:52:0x001d), top: B:2:0x0002 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r7 = this;
                java.lang.String r0 = "com.byted.broadcast.lite"
                java.lang.String r1 = r7.a     // Catch: java.lang.Exception -> Lc4
                java.lang.Class<java.lang.CharSequence> r2 = java.lang.CharSequence.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r0)     // Catch: java.lang.Exception -> Lc4
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Exception -> Lc4
                if (r1 == 0) goto L17
                int r1 = r1.length()     // Catch: java.lang.Exception -> Lc4
                if (r1 != 0) goto L15
                goto L17
            L15:
                r1 = 0
                goto L18
            L17:
                r1 = 1
            L18:
                if (r1 == 0) goto L1d
                java.lang.String r1 = "ttlive_logger"
                goto L30
            L1d:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc4
                r1.<init>()     // Catch: java.lang.Exception -> Lc4
                java.lang.String r2 = "ttlive_logger_"
                r1.append(r2)     // Catch: java.lang.Exception -> Lc4
                java.lang.String r2 = r7.a     // Catch: java.lang.Exception -> Lc4
                r1.append(r2)     // Catch: java.lang.Exception -> Lc4
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lc4
            L30:
                com.bytedance.android.logsdk.format.Spm r2 = r7.b     // Catch: java.lang.Exception -> Lc4
                java.lang.String r2 = r2.log()     // Catch: java.lang.Exception -> Lc4
                com.bytedance.android.logsdk.a.a r3 = com.bytedance.android.logsdk.collect.LogCollector.a     // Catch: java.lang.Exception -> Lc4
                java.util.concurrent.CopyOnWriteArrayList r3 = com.bytedance.android.logsdk.collect.LogCollector.a(r3)     // Catch: java.lang.Exception -> Lc4
                java.lang.Class<java.lang.Iterable> r4 = java.lang.Iterable.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r0)     // Catch: java.lang.Exception -> Lc4
                java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Exception -> Lc4
                java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Exception -> Lc4
            L48:
                boolean r4 = r3.hasNext()     // Catch: java.lang.Exception -> Lc4
                if (r4 == 0) goto L67
                java.lang.Object r4 = r3.next()     // Catch: java.lang.Exception -> Lc4
                java.lang.Class<com.bytedance.android.logsdk.a.e> r5 = com.bytedance.android.logsdk.collect.SpmListener.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)     // Catch: java.lang.Exception -> Lc4
                com.bytedance.android.logsdk.a.e r4 = (com.bytedance.android.logsdk.collect.SpmListener) r4     // Catch: java.lang.Exception -> Lc4
                com.bytedance.android.logsdk.format.Spm r5 = r7.b     // Catch: java.lang.Exception -> Lc4
                java.lang.String r6 = r7.a     // Catch: java.lang.Exception -> Lc4
                if (r6 == 0) goto L61
                goto L63
            L61:
                java.lang.String r6 = ""
            L63:
                r4.a(r5, r2, r6)     // Catch: java.lang.Exception -> Lc4
                goto L48
            L67:
                com.bytedance.android.logsdk.format.Spm r0 = r7.b     // Catch: java.lang.Exception -> Lc4
                int r0 = r0.getPriority()     // Catch: java.lang.Exception -> Lc4
                com.bytedance.android.logsdk.b.a.b r3 = com.bytedance.android.logsdk.report.api.LogPriority.a     // Catch: java.lang.Exception -> Lc4
                int r3 = r3.a()     // Catch: java.lang.Exception -> Lc4
                if (r0 != r3) goto L79
                com.bytedance.android.logsdk.report.TTLog.a(r1, r2)     // Catch: java.lang.Exception -> Lc4
                goto Lc8
            L79:
                com.bytedance.android.logsdk.b.a.b r3 = com.bytedance.android.logsdk.report.api.LogPriority.a     // Catch: java.lang.Exception -> Lc4
                int r3 = r3.c()     // Catch: java.lang.Exception -> Lc4
                if (r0 != r3) goto L85
                com.bytedance.android.logsdk.report.TTLog.c(r1, r2)     // Catch: java.lang.Exception -> Lc4
                goto Lc8
            L85:
                com.bytedance.android.logsdk.b.a.b r3 = com.bytedance.android.logsdk.report.api.LogPriority.a     // Catch: java.lang.Exception -> Lc4
                int r3 = r3.b()     // Catch: java.lang.Exception -> Lc4
                if (r0 != r3) goto L91
                com.bytedance.android.logsdk.report.TTLog.b(r1, r2)     // Catch: java.lang.Exception -> Lc4
                goto Lc8
            L91:
                com.bytedance.android.logsdk.b.a.b r3 = com.bytedance.android.logsdk.report.api.LogPriority.a     // Catch: java.lang.Exception -> Lc4
                int r3 = r3.d()     // Catch: java.lang.Exception -> Lc4
                if (r0 != r3) goto L9d
                com.bytedance.android.logsdk.report.TTLog.d(r1, r2)     // Catch: java.lang.Exception -> Lc4
                goto Lc8
            L9d:
                com.bytedance.android.logsdk.b.a.b r3 = com.bytedance.android.logsdk.report.api.LogPriority.a     // Catch: java.lang.Exception -> Lc4
                int r3 = r3.e()     // Catch: java.lang.Exception -> Lc4
                if (r0 != r3) goto La9
                com.bytedance.android.logsdk.report.TTLog.e(r1, r2)     // Catch: java.lang.Exception -> Lc4
                goto Lc8
            La9:
                com.bytedance.android.logsdk.format.Spm r0 = r7.b     // Catch: java.lang.Exception -> Lc4
                int r0 = r0.getResult()     // Catch: java.lang.Exception -> Lc4
                r3 = 200(0xc8, float:2.8E-43)
                if (r0 == r3) goto Lc0
                com.bytedance.android.logsdk.format.Spm r0 = r7.b     // Catch: java.lang.Exception -> Lc4
                int r0 = r0.getResult()     // Catch: java.lang.Exception -> Lc4
                if (r0 != 0) goto Lbc
                goto Lc0
            Lbc:
                com.bytedance.android.logsdk.report.TTLog.d(r1, r2)     // Catch: java.lang.Exception -> Lc4
                goto Lc8
            Lc0:
                com.bytedance.android.logsdk.report.TTLog.c(r1, r2)     // Catch: java.lang.Exception -> Lc4
                goto Lc8
            Lc4:
                r0 = move-exception
                r0.printStackTrace()
            Lc8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.logsdk.collect.LogCollector.a.run():void");
        }
    }

    private final boolean a(Spm spm) {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            if (l.a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), spm.getSpm())) {
                return true;
            }
        }
        return false;
    }
}

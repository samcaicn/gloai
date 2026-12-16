package com.bytedance.android.latch.internal.jsb.module;

import com.bytedance.android.latch.Latch;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.internal.LatchMonitorWrapper;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.android.latch.internal.jsb.e;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LatchInternalModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001!B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u0010H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0012H\u0007J \u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\b\u0010\u001f\u001a\u00020\u0017H\u0007J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u001eH\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/module/LatchInternalModule;", "Lcom/bytedance/vmsdk/jsbridge/JSModule;", "context", "Landroid/content/Context;", "params", "", "(Landroid/content/Context;Ljava/lang/Object;)V", "dataHolder", "Lcom/bytedance/android/latch/Latch$DataHolder;", "logger", "Lcom/bytedance/android/latch/LatchOptions$Logger;", "monitor", "Lcom/bytedance/android/latch/internal/LatchMonitorWrapper;", "stateHolder", "Lcom/bytedance/android/latch/internal/LatchStateHolder;", "getFromInitialProps", "Lcom/bytedance/vmsdk/jsbridge/utils/WritableMap;", "key", "", "getGlobalProps", "getSDKVersion", "", "initJsFinished", "", "log", "level", "message", "onError", "occasion", "extra", "Lcom/bytedance/vmsdk/jsbridge/utils/ReadableMap;", "readyToRunScript", "returnValue", "Params", "lib_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchInternalModule extends JSModule {
    private final Latch.b dataHolder;
    private final LatchOptions.b logger;
    private final LatchMonitorWrapper monitor;
    private final LatchStateHolder stateHolder;

    /* compiled from: LatchInternalModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/module/LatchInternalModule$Params;", "", "logger", "Lcom/bytedance/android/latch/LatchOptions$Logger;", "stateHolder", "Lcom/bytedance/android/latch/internal/LatchStateHolder;", "dataHolder", "Lcom/bytedance/android/latch/Latch$DataHolder;", "monitor", "Lcom/bytedance/android/latch/internal/LatchMonitorWrapper;", "(Lcom/bytedance/android/latch/LatchOptions$Logger;Lcom/bytedance/android/latch/internal/LatchStateHolder;Lcom/bytedance/android/latch/Latch$DataHolder;Lcom/bytedance/android/latch/internal/LatchMonitorWrapper;)V", "getDataHolder", "()Lcom/bytedance/android/latch/Latch$DataHolder;", "getLogger", "()Lcom/bytedance/android/latch/LatchOptions$Logger;", "getMonitor", "()Lcom/bytedance/android/latch/internal/LatchMonitorWrapper;", "getStateHolder", "()Lcom/bytedance/android/latch/internal/LatchStateHolder;", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final LatchOptions.b f2127a;

        /* renamed from: b, reason: collision with root package name */
        private final LatchStateHolder f2128b;

        /* renamed from: c, reason: collision with root package name */
        private final Latch.b f2129c;
        private final LatchMonitorWrapper d;

        public a(LatchOptions.b bVar, LatchStateHolder latchStateHolder, Latch.b bVar2, LatchMonitorWrapper latchMonitorWrapper) {
            LatchOptions.b bVar3 = (LatchOptions.b) ZeusTransformUtils.wrapperContextForParams(bVar, LatchOptions.b.class, "com.byted.broadcast.lite");
            Latch.b bVar4 = (Latch.b) ZeusTransformUtils.wrapperContextForParams(bVar2, Latch.b.class, "com.byted.broadcast.lite");
            l.d(bVar3, "logger");
            l.d(latchStateHolder, "stateHolder");
            l.d(bVar4, "dataHolder");
            l.d(latchMonitorWrapper, "monitor");
            this.f2127a = bVar3;
            this.f2128b = latchStateHolder;
            this.f2129c = bVar4;
            this.d = latchMonitorWrapper;
        }

        /* renamed from: a, reason: from getter */
        public final LatchOptions.b getF2127a() {
            return this.f2127a;
        }

        /* renamed from: b, reason: from getter */
        public final LatchStateHolder getF2128b() {
            return this.f2128b;
        }

        /* renamed from: c, reason: from getter */
        public final Latch.b getF2129c() {
            return this.f2129c;
        }

        /* renamed from: d, reason: from getter */
        public final LatchMonitorWrapper getD() {
            return this.d;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LatchInternalModule(android.content.Context r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            java.lang.Class<com.bytedance.android.latch.internal.jsb.module.LatchInternalModule$a> r3 = com.bytedance.android.latch.internal.jsb.module.LatchInternalModule.a.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            com.bytedance.android.latch.internal.jsb.module.LatchInternalModule$a r3 = (com.bytedance.android.latch.internal.jsb.module.LatchInternalModule.a) r3
            com.bytedance.android.latch.b$b r4 = r3.getF2127a()
            r2.logger = r4
            com.bytedance.android.latch.internal.d r4 = r3.getF2128b()
            r2.stateHolder = r4
            com.bytedance.android.latch.a$b r4 = r3.getF2129c()
            r2.dataHolder = r4
            com.bytedance.android.latch.internal.b r3 = r3.getD()
            r2.monitor = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.latch.internal.jsb.module.LatchInternalModule.<init>(android.content.Context, java.lang.Object):void");
    }

    @JSMethod
    public final void returnValue(ReadableMap params) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, "com.byted.broadcast.lite");
        l.d(readableMap, "params");
        this.stateHolder.a(e.a(readableMap));
        this.monitor.c();
        LatchOptions.b bVar = this.logger;
        String hashMap = readableMap.toHashMap().toString();
        l.b(hashMap, "params.toHashMap().toString()");
        LatchOptions.b.a.b(bVar, hashMap, null, 2, null);
    }

    @JSMethod
    public final WritableMap getGlobalProps() {
        JavaOnlyMap from = JavaOnlyMap.from((Map) ZeusTransformUtils.preCheckCast(e.a((Map) this.dataHolder.a()), Map.class, "com.byted.broadcast.lite"));
        l.b(from, "JavaOnlyMap.from(dataHol….rConvertToJavaOnlyMap())");
        return (WritableMap) ZeusTransformUtils.preCheckCast(from, WritableMap.class, "com.byted.broadcast.lite");
    }

    @JSMethod
    public final WritableMap getFromInitialProps(String key) {
        l.d(key, "key");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Object a2 = this.dataHolder.a(key);
        if (ZeusTransformUtils.instanceOf(a2, Map.class)) {
            a2 = e.a((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(a2, List.class)) {
            a2 = e.a((List) ZeusTransformUtils.preCheckCast(a2, List.class, "com.byted.broadcast.lite"));
        }
        javaOnlyMap.put(key, a2);
        return (WritableMap) ZeusTransformUtils.preCheckCast(javaOnlyMap, WritableMap.class, "com.byted.broadcast.lite");
    }

    @JSMethod
    public final void onError(int occasion, String message, ReadableMap extra) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(extra, ReadableMap.class, "com.byted.broadcast.lite");
        l.d(message, "message");
        l.d(readableMap, "extra");
        String str = "Occasion: " + occasion + ", message: " + message + ", extra: " + readableMap.toHashMap();
        this.stateHolder.a(occasion, str);
        LatchOptions.b.a.d(this.logger, str, null, 2, null);
        LatchMonitorWrapper latchMonitorWrapper = this.monitor;
        HashMap hashMap = readableMap.toHashMap();
        l.b(hashMap, "extra.toHashMap()");
        latchMonitorWrapper.a(occasion, message, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    @JSMethod
    public final void log(int level, String message) {
        l.d(message, "message");
        if (level == 0) {
            LatchOptions.b.a.a(this.logger, message, null, 2, null);
            return;
        }
        if (level == 1) {
            LatchOptions.b.a.b(this.logger, message, null, 2, null);
        } else if (level == 2) {
            LatchOptions.b.a.c(this.logger, message, null, 2, null);
        } else {
            LatchOptions.b.a.d(this.logger, message, null, 2, null);
        }
    }

    @JSMethod
    public final void readyToRunScript() {
        this.monitor.a();
    }

    @JSMethod
    public final void initJsFinished() {
        this.monitor.b();
    }

    @JSMethod
    public final int getSDKVersion() {
        return Latch.f2046a.a();
    }
}

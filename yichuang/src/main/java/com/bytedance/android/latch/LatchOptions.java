package com.bytedance.android.latch;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.latch.internal.defaultImpl.DefaultJsBridgeHolder;
import com.bytedance.android.latch.internal.defaultImpl.DefaultLogger;
import com.bytedance.android.latch.internal.defaultImpl.DefaultMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LatchOptions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004)*+,B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R,\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R \u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/bytedance/android/latch/LatchOptions;", "", "scriptContentLoader", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader;", "(Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader;)V", "createJsBridgeHolder", "Lkotlin/Function2;", "Landroid/content/Context;", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "Lcom/bytedance/android/latch/LatchOptions$JsBridgeHolder;", "getCreateJsBridgeHolder", "()Lkotlin/jvm/functions/Function2;", "setCreateJsBridgeHolder", "(Lkotlin/jvm/functions/Function2;)V", "enableCodeCache", "", "getEnableCodeCache", "()Z", "setEnableCodeCache", "(Z)V", "logger", "Lcom/bytedance/android/latch/LatchOptions$Logger;", "getLogger", "()Lcom/bytedance/android/latch/LatchOptions$Logger;", "setLogger", "(Lcom/bytedance/android/latch/LatchOptions$Logger;)V", "monitor", "Lcom/bytedance/android/latch/LatchOptions$Monitor;", "getMonitor", "()Lcom/bytedance/android/latch/LatchOptions$Monitor;", "setMonitor", "(Lcom/bytedance/android/latch/LatchOptions$Monitor;)V", "getScriptContentLoader", "()Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader;", "workerThreadCompatibleMethodNames", "", "", "getWorkerThreadCompatibleMethodNames", "()Ljava/util/Set;", "setWorkerThreadCompatibleMethodNames", "(Ljava/util/Set;)V", "JsBridgeHolder", "Logger", "Monitor", "ScriptContentLoader", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchOptions {

    /* renamed from: a, reason: collision with root package name */
    private b f2050a;

    /* renamed from: b, reason: collision with root package name */
    private Function2<? super Context, ? super com.bytedance.ies.web.jsbridge2.b, ? extends a> f2051b;

    /* renamed from: c, reason: collision with root package name */
    private c f2052c;
    private boolean d;
    private Set<String> e;
    private final d f;

    /* compiled from: LatchOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/bytedance/android/latch/LatchOptions$JsBridgeHolder;", "", "instance", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "getInstance", "()Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "release", "", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a();
    }

    /* compiled from: LatchOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\bH&J4\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\fH&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/latch/LatchOptions$Monitor;", "", "duration", "", "pageUrl", "", "occasion", "", "", "error", "message", "extra", "", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(String str, int i, long j);

        void a(String str, int i, String str2, Map<String, ? extends Object> map);
    }

    public LatchOptions(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "scriptContentLoader");
        this.f = dVar2;
        this.f2050a = (b) ZeusTransformUtils.preCheckCast(DefaultLogger.f2060a, b.class, "com.byted.broadcast.lite");
        this.f2051b = (Function2) ZeusTransformUtils.preCheckCast(DefaultJsBridgeHolder.f2057a, Function2.class, "com.byted.broadcast.lite");
        this.f2052c = (c) ZeusTransformUtils.preCheckCast(DefaultMonitor.f2061a, c.class, "com.byted.broadcast.lite");
        this.d = true;
        this.e = SetsKt.emptySet();
    }

    /* renamed from: e, reason: from getter */
    public final d getF() {
        return this.f;
    }

    /* renamed from: a, reason: from getter */
    public final b getF2050a() {
        return this.f2050a;
    }

    public final void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "<set-?>");
        this.f2050a = bVar2;
    }

    public final void a(Function2<? super Context, ? super com.bytedance.ies.web.jsbridge2.b, ? extends a> function2) {
        Function2<? super Context, ? super com.bytedance.ies.web.jsbridge2.b, ? extends a> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function22, "<set-?>");
        this.f2051b = function22;
    }

    public final Function2<Context, com.bytedance.ies.web.jsbridge2.b, a> b() {
        return this.f2051b;
    }

    public final void a(c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "<set-?>");
        this.f2052c = cVar2;
    }

    /* renamed from: c, reason: from getter */
    public final c getF2052c() {
        return this.f2052c;
    }

    public final void a(Set<String> set) {
        Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        l.d(set2, "<set-?>");
        this.e = set2;
    }

    public final Set<String> d() {
        return this.e;
    }

    /* compiled from: LatchOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J\u001c\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J\u001c\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/latch/LatchOptions$Logger;", "", "d", "", NotificationCompat.CATEGORY_MESSAGE, "", "throwable", "", "e", "i", "w", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(String str, Throwable th);

        void b(String str, Throwable th);

        void c(String str, Throwable th);

        void d(String msg, Throwable throwable);

        /* compiled from: LatchOptions.kt */
        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.latch.b$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a {
            public static /* synthetic */ void a(b bVar, String str, Throwable th, int i, Object obj) {
                b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
                }
                if ((i & 2) != 0) {
                    th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                }
                bVar2.a(str, th);
            }

            public static /* synthetic */ void b(b bVar, String str, Throwable th, int i, Object obj) {
                b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
                }
                if ((i & 2) != 0) {
                    th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                }
                bVar2.b(str, th);
            }

            public static /* synthetic */ void c(b bVar, String str, Throwable th, int i, Object obj) {
                b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
                }
                if ((i & 2) != 0) {
                    th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                }
                bVar2.c(str, th);
            }

            public static /* synthetic */ void d(b bVar, String str, Throwable th, int i, Object obj) {
                b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
                }
                if ((i & 2) != 0) {
                    th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                }
                bVar2.d(str, th);
            }
        }
    }

    /* compiled from: LatchOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000eJ;\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\tH'¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader;", "", "load", "", "context", "Landroid/content/Context;", "input", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input;", "callback", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "content", "Input", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d {
        void a(Context context, a aVar, Function1<? super String, ab> function1);

        /* compiled from: LatchOptions.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input;", "", "pageUrl", "", "(Ljava/lang/String;)V", "getPageUrl", "()Ljava/lang/String;", "Init", "Prefetch", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input$Prefetch;", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input$Init;", "lib_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.latch.b$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static abstract class a {

            /* renamed from: a, reason: collision with root package name */
            private final String f2053a;

            /* compiled from: LatchOptions.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input$Prefetch;", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input;", "pageUrl", "", "(Ljava/lang/String;)V", "lib_release"}, k = 1, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.latch.b$d$a$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            public static final class b extends a {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(String str) {
                    super(str, null);
                    l.d(str, "pageUrl");
                }
            }

            private a(String str) {
                this.f2053a = str;
            }

            public /* synthetic */ a(String str, g gVar) {
                this(str);
            }

            /* renamed from: a, reason: from getter */
            public final String getF2053a() {
                return this.f2053a;
            }

            /* compiled from: LatchOptions.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input$Init;", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input;", "pageUrl", "", "(Ljava/lang/String;)V", "lib_release"}, k = 1, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.latch.b$d$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            public static final class C0072a extends a {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0072a(String str) {
                    super(str, null);
                    l.d(str, "pageUrl");
                }
            }
        }
    }
}

package com.bytedance.android.annie.service.prefetch;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.FetchV2Method;
import com.bytedance.android.annie.service.prefetch.IPrefetchConfigProvider;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.ranges.RangesKt;

/* compiled from: AnniePrefetchProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\u0016\u0010\u001d\u001a\u00020\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006$"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/AnniePrefetchProcessor;", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchProcessor;", "()V", "config", "Lcom/bytedance/android/annie/service/prefetch/PrefetchConfig;", "processors", "", "", "Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor;", "providers", "", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider;", "getProviders", "()Ljava/util/Set;", "providers$delegate", "Lkotlin/Lazy;", "bindComponent", "", "component", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "getCacheJsonByScheme", "Lorg/json/JSONObject;", "url", "getChannelFrom", "getPath", "matcher", "Ljava/util/regex/Matcher;", "init", "initActual", "initProcessors", "configList", "", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "obtainProcessor", "prefetch", "LocalStorageImpl", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnniePrefetchProcessor {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, com.bytedance.ies.c.a.a.a> f1749a = ak.a();

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.g f1750b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(j.f1765a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: c, reason: collision with root package name */
    private PrefetchConfig f1751c;

    private final Set<IPrefetchConfigProvider> a() {
        return (Set) ZeusTransformUtils.preCheckCast(this.f1750b.a(), Set.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/prefetch/AnniePrefetchMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements e.b {
        a() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final AnniePrefetchMethod a() {
            return new AnniePrefetchMethod(AnniePrefetchProcessor.this);
        }
    }

    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/FetchV2Method;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1753a = new b();

        b() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final FetchV2Method a() {
            return new FetchV2Method();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/regex/Matcher;", "kotlin.jvm.PlatformType", "it", "Ljava/util/regex/Pattern;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends m implements Function1<Pattern, Matcher> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1754a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(1);
            this.f1754a = str;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Pattern) ZeusTransformUtils.preCheckCast(obj, Pattern.class, "com.byted.broadcast.lite"));
        }

        public final Matcher a(Pattern pattern) {
            l.d(pattern, "it");
            return pattern.matcher((CharSequence) ZeusTransformUtils.preCheckCast(this.f1754a, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/util/regex/Matcher;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends m implements Function1<Matcher, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f1755a = new d();

        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((Matcher) ZeusTransformUtils.preCheckCast(obj, Matcher.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(Matcher matcher) {
            return matcher.find();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T> implements Predicate<IPrefetchConfigProvider.ChanneledConfig> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f1756a = new e();

        e() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((IPrefetchConfigProvider.ChanneledConfig) ZeusTransformUtils.preCheckCast(obj, IPrefetchConfigProvider.ChanneledConfig.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(IPrefetchConfigProvider.ChanneledConfig channeledConfig) {
            l.d(channeledConfig, "<name for destructuring parameter 0>");
            return !n.a((CharSequence) ZeusTransformUtils.preCheckCast(channeledConfig.d(), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "kotlin.jvm.PlatformType", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f<T> implements Consumer<List<IPrefetchConfigProvider.ChanneledConfig>> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<IPrefetchConfigProvider.ChanneledConfig> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            AnniePrefetchProcessor anniePrefetchProcessor = AnniePrefetchProcessor.this;
            l.b(list2, "it");
            AnniePrefetchProcessor.a(anniePrefetchProcessor, list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final g f1758a = new g();

        g() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "it", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h extends m implements Function1<IPrefetchConfigProvider, Observable<IPrefetchConfigProvider.ChanneledConfig>> {

        /* renamed from: a, reason: collision with root package name */
        public static final h f1759a = new h();

        h() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((IPrefetchConfigProvider) ZeusTransformUtils.preCheckCast(obj, IPrefetchConfigProvider.class, "com.byted.broadcast.lite"));
        }

        public final Observable<IPrefetchConfigProvider.ChanneledConfig> a(IPrefetchConfigProvider iPrefetchConfigProvider) {
            IPrefetchConfigProvider iPrefetchConfigProvider2 = (IPrefetchConfigProvider) ZeusTransformUtils.wrapperContextForParams(iPrefetchConfigProvider, IPrefetchConfigProvider.class, "com.byted.broadcast.lite");
            l.d(iPrefetchConfigProvider2, "it");
            return iPrefetchConfigProvider2.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"createProcessor", "Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor;", "configStringList", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i extends m implements Function1<List<? extends String>, com.bytedance.ies.c.a.a.a> {
        i() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final com.bytedance.ies.c.a.a.a a(List<String> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "configStringList");
            return (com.bytedance.ies.c.a.a.a) ZeusTransformUtils.preCheckCast(com.bytedance.ies.c.a.a.a.a.a(AnniePrefetchProcessor.a(AnniePrefetchProcessor.this).getF1777a()).a(false).a((Executor) ZeusTransformUtils.preCheckCast(new Executor() { // from class: com.bytedance.android.annie.service.l.d.i.1
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    Observable.just((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Runnable>() { // from class: com.bytedance.android.annie.service.l.d.i.1.1
                        public /* synthetic */ void accept(Object obj) {
                            a((Runnable) ZeusTransformUtils.preCheckCast(obj, Runnable.class, "com.byted.broadcast.lite"));
                        }

                        public final void a(Runnable runnable2) {
                            ((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite")).run();
                        }
                    }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.annie.service.l.d.i.1.2
                        public final void a(Throwable th) {
                        }

                        public /* synthetic */ void accept(Object obj) {
                            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                        }
                    }, Consumer.class, "com.byted.broadcast.lite"));
                }
            }, Executor.class, "com.byted.broadcast.lite")).a((com.bytedance.ies.c.a.e) ZeusTransformUtils.preCheckCast(new com.bytedance.ies.c.a.e(list2) { // from class: com.bytedance.android.annie.service.l.d.i.2

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ List f1764a;

                {
                    this.f1764a = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
                }

                public List<String> a() {
                    return this.f1764a;
                }
            }, com.bytedance.ies.c.a.e.class, "com.byted.broadcast.lite")).a((com.bytedance.ies.tools.prefetch.INetworkExecutor) ZeusTransformUtils.preCheckCast(new PrefetchNetworkExecutorImpl(), com.bytedance.ies.tools.prefetch.INetworkExecutor.class, "com.byted.broadcast.lite")).a(), com.bytedance.ies.c.a.a.a.class, "com.byted.broadcast.lite");
        }
    }

    public static final /* synthetic */ PrefetchConfig a(AnniePrefetchProcessor anniePrefetchProcessor) {
        PrefetchConfig prefetchConfig = anniePrefetchProcessor.f1751c;
        if (prefetchConfig == null) {
            l.c("config");
        }
        return prefetchConfig;
    }

    public static final /* synthetic */ void a(AnniePrefetchProcessor anniePrefetchProcessor, List list) {
        anniePrefetchProcessor.a((List<IPrefetchConfigProvider.ChanneledConfig>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AnniePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.d$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class j extends m implements Function0<Set<? extends IPrefetchConfigProvider>> {

        /* renamed from: a, reason: collision with root package name */
        public static final j f1765a = new j();

        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<IPrefetchConfigProvider> invoke() {
            return SetsKt.setOf(new IPrefetchConfigProvider[]{(IPrefetchConfigProvider) ZeusTransformUtils.preCheckCast(new OnlinePrefetchConfig(), IPrefetchConfigProvider.class, "com.byted.broadcast.lite"), (IPrefetchConfigProvider) ZeusTransformUtils.preCheckCast(new LocalPrefetchConfig(), IPrefetchConfigProvider.class, "com.byted.broadcast.lite")});
        }
    }

    public void a(PrefetchConfig prefetchConfig) {
        l.d(prefetchConfig, "config");
        this.f1751c = prefetchConfig;
        b();
    }

    public void a(String str) {
        l.d(str, "url");
        com.bytedance.ies.c.a.a.a b2 = b(str);
        if (b2 != null) {
            b2.a(str);
        }
    }

    public void a(IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        l.d(iHybridComponent2, "component");
        if (!this.f1749a.isEmpty()) {
            iHybridComponent2.a("__prefetch", (e.b) ZeusTransformUtils.preCheckCast(new a(), e.b.class, "com.byted.broadcast.lite"));
        } else {
            iHybridComponent2.a("__prefetch", (e.b) ZeusTransformUtils.preCheckCast(b.f1753a, e.b.class, "com.byted.broadcast.lite"));
        }
    }

    public final com.bytedance.ies.c.a.a.a b(String str) {
        if (str == null) {
            return null;
        }
        com.bytedance.ies.c.a.a.a aVar = (com.bytedance.ies.c.a.a.a) ZeusTransformUtils.preCheckCast(this.f1749a.get(c(str)), com.bytedance.ies.c.a.a.a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            aVar = (com.bytedance.ies.c.a.a.a) ZeusTransformUtils.preCheckCast(this.f1749a.get(null), com.bytedance.ies.c.a.a.a.class, "com.byted.broadcast.lite");
        }
        return aVar;
    }

    private final void b() {
        Observable.merge(kotlin.d.h.j(kotlin.d.h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(a(), Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(h.f1759a, Function1.class, "com.byted.broadcast.lite")))).subscribeOn(Schedulers.io()).filter((Predicate) ZeusTransformUtils.preCheckCast(e.f1756a, Predicate.class, "com.byted.broadcast.lite")).toList().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.f1758a, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void a(List<IPrefetchConfigProvider.ChanneledConfig> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.isEmpty()) {
            return;
        }
        i iVar = new i();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(RangesKt.coerceAtLeast(ak.a(s.a(iterable, 10)), 16)), Map.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            IPrefetchConfigProvider.ChanneledConfig channeledConfig = (IPrefetchConfigProvider.ChanneledConfig) ZeusTransformUtils.preCheckCast(it.next(), IPrefetchConfigProvider.ChanneledConfig.class, "com.byted.broadcast.lite");
            kotlin.n nVar = new kotlin.n(channeledConfig.getChannel(), iVar.a(s.a(channeledConfig.getConfigString())));
            map.put(nVar.a(), nVar.b());
        }
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            collection.add(((IPrefetchConfigProvider.ChanneledConfig) ZeusTransformUtils.preCheckCast(it2.next(), IPrefetchConfigProvider.ChanneledConfig.class, "com.byted.broadcast.lite")).getConfigString());
        }
        this.f1749a = ak.a(map, new kotlin.n((Object) null, iVar.a((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"))));
    }

    public String c(String str) {
        l.d(str, "url");
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        com.bytedance.android.annie.service.setting.d<List<String>> dVar = com.bytedance.android.annie.service.setting.a.f1879b;
        l.b(dVar, "AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS");
        List<String> a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS.value");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Pattern compile = Pattern.compile((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            l.b(compile, "Pattern.compile(it)");
            list.add(compile);
        }
        Matcher matcher = (Matcher) ZeusTransformUtils.preCheckCast(kotlin.d.h.b(kotlin.d.h.a(kotlin.d.h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(new c(str), Function1.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(d.f1755a, Function1.class, "com.byted.broadcast.lite"))), Matcher.class, "com.byted.broadcast.lite");
        if (matcher != null) {
            return n.a(a(str, matcher), '/', (String) null, 2, (Object) null);
        }
        return null;
    }

    private final String a(String str, Matcher matcher) {
        String substring;
        int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "?", 0, false, 6, (Object) null);
        int a3 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "#", 0, false, 6, (Object) null);
        Integer valueOf = Integer.valueOf(RangesKt.coerceAtMost(a2, a3));
        if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue() >= 0)) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : RangesKt.coerceAtLeast(a2, a3);
        if (intValue != -1) {
            int end = matcher.end();
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            substring = str.substring(end, intValue);
            l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        } else {
            int end2 = matcher.end();
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            substring = str.substring(end2);
            l.c(substring, "(this as java.lang.String).substring(startIndex)");
        }
        return n.a(substring, new char[]{'/'});
    }
}

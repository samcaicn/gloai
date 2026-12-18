package com.bytedance.android.annie.service.latch;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.service.debug.AnnieDebugDelegate;
import com.bytedance.android.annie.service.network.RetrofitFactory;
import com.bytedance.android.annie.service.prefetch.AnnieGeckoResLoader;
import com.bytedance.android.annie.service.resource.AnnieResourceLoader;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.ranges.RangesKt;

/* compiled from: LatchScriptContentLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J;\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00150\u001bH\u0016J3\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020 2!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00150\u001bH\u0002J3\u0010!\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\"2!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00150\u001bH\u0002J\f\u0010#\u001a\u00020\u0010*\u00020\u0010H\u0002R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006&"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchScriptContentLoader;", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader;", "()V", "api", "Lcom/bytedance/android/annie/service/latch/LatchScriptContentLoader$ILatchRetrofitApi;", "kotlin.jvm.PlatformType", "getApi", "()Lcom/bytedance/android/annie/service/latch/LatchScriptContentLoader$ILatchRetrofitApi;", "api$delegate", "Lkotlin/Lazy;", "loader", "Lcom/bytedance/android/annie/service/prefetch/AnnieGeckoResLoader;", "getLoader", "()Lcom/bytedance/android/annie/service/prefetch/AnnieGeckoResLoader;", "loader$delegate", "getPath", "", "url", "matcher", "Ljava/util/regex/Matcher;", "load", "", "context", "Landroid/content/Context;", "input", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input;", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "content", "loadInitScript", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input$Init;", "loadPrefetchScript", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader$Input$Prefetch;", "extractChannel", "Companion", "ILatchRetrofitApi", "annie_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchScriptContentLoader implements LatchOptions.d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1799a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.g f1800b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(e.f1805a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.g f1801c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.f1802a, Function0.class, "com.byted.broadcast.lite"));

    /* compiled from: LatchScriptContentLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchScriptContentLoader$ILatchRetrofitApi;", "", "get", "Lcom/bytedance/retrofit2/Call;", "", "url", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ILatchRetrofitApi {
        @GET
        Call<String> get(@Url String url);
    }

    private final AnnieGeckoResLoader b() {
        return (AnnieGeckoResLoader) ZeusTransformUtils.preCheckCast(this.f1800b.a(), AnnieGeckoResLoader.class, "com.byted.broadcast.lite");
    }

    public final ILatchRetrofitApi a() {
        return (ILatchRetrofitApi) ZeusTransformUtils.preCheckCast(this.f1801c.a(), ILatchRetrofitApi.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchScriptContentLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/regex/Matcher;", "kotlin.jvm.PlatformType", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends m implements Function1<String, Matcher> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1803a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(1);
            this.f1803a = str;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final Matcher a(String str) {
            return Pattern.compile(str).matcher((CharSequence) ZeusTransformUtils.preCheckCast(this.f1803a, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchScriptContentLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/util/regex/Matcher;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends m implements Function1<Matcher, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f1804a = new d();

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

    /* compiled from: LatchScriptContentLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/prefetch/AnnieGeckoResLoader;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e extends m implements Function0<AnnieGeckoResLoader> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f1805a = new e();

        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnnieGeckoResLoader invoke() {
            return new AnnieGeckoResLoader();
        }
    }

    /* compiled from: LatchScriptContentLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/latch/LatchScriptContentLoader$ILatchRetrofitApi;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<ILatchRetrofitApi> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1802a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ILatchRetrofitApi invoke() {
            return (ILatchRetrofitApi) ZeusTransformUtils.preCheckCast(RetrofitFactory.a(RetrofitFactory.f1849a, "https://your.api.url/", false, 2, null).create(ILatchRetrofitApi.class), ILatchRetrofitApi.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.latch.LatchOptions.d
    public void a(Context context, LatchOptions.d.a aVar, Function1<? super String, ab> function1) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function1<? super String, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "input");
        l.d(function12, "callback");
        if (ZeusTransformUtils.instanceOf(aVar, LatchOptions.d.a_.C0072a.class)) {
            a((LatchOptions.d.a_.C0072a) ZeusTransformUtils.preCheckCast(aVar, LatchOptions.d.a_.C0072a.class, "com.byted.broadcast.lite"), function12);
        } else {
            if (!ZeusTransformUtils.instanceOf(aVar, LatchOptions.d.a_.b.class)) {
                throw new kotlin.l();
            }
            a((LatchOptions.d.a_.b) ZeusTransformUtils.preCheckCast(aVar, LatchOptions.d.a_.b.class, "com.byted.broadcast.lite"), function12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.bytedance.android.latch.LatchOptions.d.a_.C0072a r22, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.ab> r23) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.latch.LatchScriptContentLoader.a(com.bytedance.android.latch.b$d$a$a, kotlin.jvm.functions.Function1):void");
    }

    private final void a(LatchOptions.d.a_.b bVar, Function1<? super String, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Uri parse = Uri.parse(bVar.getF2053a());
        l.b(parse, "pageUri");
        String path = parse.getPath();
        if (path == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("No path in url: " + bVar.getF2053a()).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (!n.c(path, "template.js", false, 2, (Object) null)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Unsupported page url: " + bVar.getF2053a()).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        Uri.Builder buildUpon = parse.buildUpon();
        StringBuilder sb = new StringBuilder();
        int length = path.length() - 11;
        Objects.requireNonNull(path, "null cannot be cast to non-null type java.lang.String");
        String substring = path.substring(0, length);
        l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb.append(substring);
        sb.append("prefetch.js");
        String uri = buildUpon.path(sb.toString()).build().toString();
        l.b(uri, "pageUri.buildUpon()\n    …)\n            .toString()");
        if (!AnnieDebugDelegate.f1717a.a()) {
            Object body = a().get(uri).execute().body();
            l.b(body, "response.body()");
            function12.invoke(body);
            return;
        }
        WebResourceResponse a2 = AnnieResourceLoader.f1868a.a(uri);
        InputStream data = a2 != null ? a2.getData() : null;
        if (data == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("Failed to load prefetch.js from url: " + uri).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        Reader reader = (Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(data, kotlin.e.d.b), Reader.class, "com.byted.broadcast.lite");
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(reader, BufferedReader.class) ? (BufferedReader) ZeusTransformUtils.preCheckCast(reader, BufferedReader.class, "com.byted.broadcast.lite") : new BufferedReader(reader, 8192), Closeable.class, "com.byted.broadcast.lite");
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        try {
            String b2 = kotlin.io.n.b((Reader) ZeusTransformUtils.preCheckCast((BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite"), Reader.class, "com.byted.broadcast.lite"));
            kotlin.io.c.a(closeable, th);
            function12.invoke(b2);
        } finally {
        }
    }

    private final String a(String str) {
        String a2;
        com.bytedance.android.annie.service.setting.d<List<String>> dVar = com.bytedance.android.annie.service.setting.a.f1879b;
        l.b(dVar, "AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS");
        List<String> a3 = dVar.a();
        l.b(a3, "AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS.value");
        Matcher matcher = (Matcher) ZeusTransformUtils.preCheckCast(kotlin.d.h.b(kotlin.d.h.a(kotlin.d.h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(a3, Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(new c(str), Function1.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(d.f1804a, Function1.class, "com.byted.broadcast.lite"))), Matcher.class, "com.byted.broadcast.lite");
        if (matcher != null && (a2 = n.a(a(str, matcher), '/', (String) null, 2, (Object) null)) != null) {
            return a2;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Failed to extract channel from url: " + str).toString()), Throwable.class, "com.byted.broadcast.lite"));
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

    /* compiled from: LatchScriptContentLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchScriptContentLoader$Companion;", "", "()V", "INIT_JS_FILE_NAME", "", "PREFETCH_JS_FILE_NAME", "TEMPLATE_JS_FILE_NAME", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}

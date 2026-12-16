package com.bytedance.android.annie.card.web.resource;

import android.net.Uri;
import android.os.AsyncTask;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.web.WebLifecycleCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: WebResourceMonitorCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010&\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0002J$\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u001c\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J4\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bH\u0016J$\u0010\u001e\u001a\u00020\u0007*\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000b0\u001fH\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/annie/card/web/resource/WebResourceMonitorCallback;", "Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "disableForestCdn", "", "(Z)V", "commonInfo", "Ljava/util/concurrent/ConcurrentHashMap;", "", "hasReport", "pageUrl", "performInfo", "", "", "collectCommon", "", "field", "value", "collectPerform", "url", "info", "doRealReport", "onEngineLoadStart", "onPageFinished", "view", "Landroid/view/View;", "onRequestFinish", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "toPerformData", "", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebResourceMonitorCallback extends WebLifecycleCallback {

    /* renamed from: b, reason: collision with root package name */
    public static final a f1392b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<String, String> f1393c;
    private final ConcurrentHashMap<String, Map<String, Long>> d;
    private String e;
    private boolean f;
    private final boolean g;

    public WebResourceMonitorCallback() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebResourceMonitorCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "o1", "", "kotlin.jvm.PlatformType", "o2", "compare"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Comparator<String> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1394a = new b();

        b() {
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(String str, String str2) {
            return a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
        }

        public final int a(String str, String str2) {
            l.b(str2, "o2");
            return str.compareTo(str2);
        }
    }

    public /* synthetic */ WebResourceMonitorCallback(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    public WebResourceMonitorCallback(boolean z) {
        super(null, 1, null);
        this.g = z;
        this.f1393c = new ConcurrentHashMap<>();
        this.d = new ConcurrentHashMap<>();
    }

    static /* synthetic */ void a(WebResourceMonitorCallback webResourceMonitorCallback, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = String.valueOf(System.currentTimeMillis());
        }
        webResourceMonitorCallback.a(str, str2);
    }

    private final void a(String str, String str2) {
        ((Map) ZeusTransformUtils.preCheckCast(this.f1393c, Map.class, "com.byted.broadcast.lite")).put(str, str2);
    }

    private final void a(String str, Map<String, Long> map) {
        ((Map) ZeusTransformUtils.preCheckCast(this.d, Map.class, "com.byted.broadcast.lite")).put(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback, com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b() {
        a(this, "request_load_start", null, 2, null);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback, com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str) {
        String str2;
        List b2;
        if (this.f) {
            return;
        }
        this.f = true;
        this.e = str;
        if (str == null || (b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"?"}, false, 0, 6, (Object) null)) == null || (str2 = (String) ZeusTransformUtils.preCheckCast(s.c(b2, 0), String.class, "com.byted.broadcast.lite")) == null) {
            str2 = "";
        }
        a("url", str2);
        a(this, "request_load_finish", null, 2, null);
        if (((String) ZeusTransformUtils.preCheckCast(this.f1393c.get("url"), String.class, "com.byted.broadcast.lite")) == null || !(!n.a((CharSequence) ZeusTransformUtils.preCheckCast(r9, CharSequence.class, "com.byted.broadcast.lite")))) {
            return;
        }
        AsyncTask.THREAD_POOL_EXECUTOR.execute((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: WebResourceMonitorCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebResourceMonitorCallback.this.n();
        }
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback, com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map) {
        Map<String, Long> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "type");
        l.d(map2, "performInfo");
        a(str, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.resource.WebResourceMonitorCallback.n():void");
    }

    private final String a(Map.Entry<String, ? extends Map<String, Long>> entry) {
        Object f;
        Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject((Map) ZeusTransformUtils.preCheckCast(entry2.getValue(), Map.class, "com.byted.broadcast.lite"));
        String str = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite");
        jSONObject.put("url", str);
        try {
            o.a aVar = o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "Uri.parse(url)");
            f = o.f(parse.getPath());
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = "";
        }
        jSONObject.put("path", f);
        String jSONObject2 = jSONObject.toString();
        l.b(jSONObject2, "JSONObject(this.value).a…\"\"))\n        }.toString()");
        return jSONObject2;
    }

    /* compiled from: WebResourceMonitorCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/card/web/resource/WebResourceMonitorCallback$Companion;", "", "()V", "EVENT_NAME", "", "PATH", "REQUEST_LOAD_FINISH", "REQUEST_LOAD_START", "RES_LOADER_NAME", "URL", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}

package com.bytedance.android.annie.card.web;

import android.content.Context;
import android.webkit.WebView;
import com.bytedance.android.annie.card.web.view.AnnieWebView;
import com.bytedance.android.annie.scheme.vo.WebHybridParamVo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.k;

/* compiled from: WebViewFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0006R;\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebViewFactory;", "", "()V", "mCreators", "Ljava/util/HashMap;", "Lcom/bytedance/android/annie/card/web/WebViewFactory$WebViewType;", "Lcom/bytedance/android/annie/card/web/WebViewFactory$WebViewCreator;", "Lkotlin/collections/HashMap;", "getMCreators", "()Ljava/util/HashMap;", "mCreators$delegate", "Lkotlin/Lazy;", "createWebView", "Landroid/webkit/WebView;", "type", "context", "Landroid/content/Context;", "webParams", "Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "lifecycleCallbacks", "", "Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "registerWebViewCreator", "", "creator", "WebViewCreator", "WebViewType", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final WebViewFactory f1414a;

    /* renamed from: b, reason: collision with root package name */
    private static final g f1415b;

    /* compiled from: WebViewFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebViewFactory$WebViewCreator;", "", "createWebView", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "webParams", "Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "lifecycleCallbacks", "", "Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        WebView a(Context context, WebHybridParamVo webHybridParamVo, List<? extends WebLifecycleCallback> list);
    }

    private final HashMap<b, a> a() {
        return (HashMap) ZeusTransformUtils.preCheckCast(f1415b.a(), HashMap.class, "com.byted.broadcast.lite");
    }

    static {
        WebViewFactory webViewFactory = new WebViewFactory();
        f1414a = webViewFactory;
        f1415b = h.a(k.c, (Function0) ZeusTransformUtils.preCheckCast(c.f1420a, Function0.class, "com.byted.broadcast.lite"));
        webViewFactory.a(b.ANNIE, (a) ZeusTransformUtils.preCheckCast(new a() { // from class: com.bytedance.android.annie.card.web.d.1
            @Override // com.bytedance.android.annie.card.web.WebViewFactory.a
            public WebView a(Context context, WebHybridParamVo webHybridParamVo, List<? extends WebLifecycleCallback> list) {
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                l.d(context2, "context");
                l.d(webHybridParamVo, "webParams");
                l.d(list2, "lifecycleCallbacks");
                return (WebView) ZeusTransformUtils.preCheckCast(new AnnieWebView(context2, webHybridParamVo, list2), WebView.class, "com.byted.broadcast.lite");
            }
        }, a.class, "com.byted.broadcast.lite"));
    }

    private WebViewFactory() {
    }

    /* compiled from: WebViewFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebViewFactory$WebViewType;", "", "hybridName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getHybridName", "()Ljava/lang/String;", "ANNIE", "PIA", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum b {
        ANNIE("Annie"),
        PIA("Pia");

        private final String d;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(String str) {
            this.d = str;
        }
    }

    /* compiled from: WebViewFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "Lcom/bytedance/android/annie/card/web/WebViewFactory$WebViewType;", "Lcom/bytedance/android/annie/card/web/WebViewFactory$WebViewCreator;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function0<HashMap<b, a>> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f1420a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<b, a> invoke() {
            return new HashMap<>();
        }
    }

    public final boolean a(b bVar, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(bVar, "type");
        l.d(aVar2, "creator");
        if (a().containsKey(bVar)) {
            return false;
        }
        ((Map) ZeusTransformUtils.preCheckCast(a(), Map.class, "com.byted.broadcast.lite")).put(bVar, aVar2);
        return true;
    }

    public final WebView a(b bVar, Context context, WebHybridParamVo webHybridParamVo, List<? extends WebLifecycleCallback> list) {
        WebView a2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List<? extends WebLifecycleCallback> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(bVar, "type");
        l.d(context2, "context");
        l.d(webHybridParamVo, "webParams");
        l.d(list2, "lifecycleCallbacks");
        if (a().containsKey(bVar)) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(a().get(bVar), a.class, "com.byted.broadcast.lite");
            return (aVar == null || (a2 = aVar.a(context2, webHybridParamVo, list2)) == null) ? (WebView) ZeusTransformUtils.preCheckCast(new AnnieWebView(context2, webHybridParamVo, list2), WebView.class, "com.byted.broadcast.lite") : a2;
        }
        return (WebView) ZeusTransformUtils.preCheckCast(new AnnieWebView(context2, webHybridParamVo, list2), WebView.class, "com.byted.broadcast.lite");
    }
}

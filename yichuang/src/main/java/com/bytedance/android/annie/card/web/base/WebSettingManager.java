package com.bytedance.android.annie.card.web.base;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Toast;
import com.byted.broadcast.lite.R;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.config.IWebViewDownloadProvider;
import com.bytedance.android.annie.param.IUserAgentExtService;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.WebHybridParamVo;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.external.AnnieExternalService;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.common.util.HoneyCombV11Compat;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.util.LollipopV21Compat;
import com.bytedance.common.utility.DigestUtils;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import org.json.JSONObject;

/* compiled from: WebSettingManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\"\u0010\u0013\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u001a\u0010\u0018\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\u001a\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/annie/card/web/base/WebSettingManager;", "", "()V", "SKIN_BLACK", "", "SKIN_WHITE", "getCustomUserAgent", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "getHeader", "", "webParams", "Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "innerSaveImage", "", "url", "cacheFilePath", "moveImageToDCIM", "processLongClick", "isEnableLongClickSaveImage", "", "saveImageToLocal", "setCookieAndHeader", "setCustomUA", "setUpWebView", "showToast", "text", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebSettingManager {

    /* renamed from: a, reason: collision with root package name */
    public static final WebSettingManager f1374a = new WebSettingManager();

    private WebSettingManager() {
    }

    public static final /* synthetic */ void a(WebSettingManager webSettingManager, Context context, int i) {
        webSettingManager.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i);
    }

    public static final /* synthetic */ void a(WebSettingManager webSettingManager, Context context, String str) {
        webSettingManager.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
    }

    public static final /* synthetic */ void a(WebSettingManager webSettingManager, Context context, String str, String str2) {
        webSettingManager.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, str2);
    }

    public static final /* synthetic */ void b(WebSettingManager webSettingManager, Context context, String str, String str2) {
        webSettingManager.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, str2);
    }

    @JvmStatic
    public static final void a(WebView webView, WebHybridParamVo webHybridParamVo, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(webView, "webView");
        l.d(context2, "context");
        webView.setScrollBarStyle(0);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        if (Build.VERSION.SDK_INT >= 21) {
            WebSettings settings = webView.getSettings();
            l.b(settings, "webView.settings");
            settings.setMixedContentMode(2);
        }
        if (webHybridParamVo != null && webHybridParamVo.getLoadNoCache()) {
            WebSettings settings2 = webView.getSettings();
            l.b(settings2, "webView.settings");
            settings2.setCacheMode(2);
        } else {
            WebSettings settings3 = webView.getSettings();
            l.b(settings3, "webView.settings");
            settings3.setCacheMode((webHybridParamVo == null || !webHybridParamVo.getD()) ? -1 : 1);
        }
        webView.setDownloadListener((DownloadListener) ZeusTransformUtils.preCheckCast(new d(context2, webView), DownloadListener.class, "com.byted.broadcast.lite"));
        if (Build.VERSION.SDK_INT >= 19 && AnnieEnv.f1249c.a().getF977b()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            WebSettings settings4 = webView.getSettings();
            l.b(settings4, "webView.settings");
            settings4.setMixedContentMode(2);
        }
        try {
            WebSettings settings5 = webView.getSettings();
            l.b(settings5, "webView.settings");
            settings5.setJavaScriptEnabled(true);
            webView.getSettings().setSupportZoom(true);
            WebSettings settings6 = webView.getSettings();
            l.b(settings6, "webView.settings");
            settings6.setTextZoom(100);
            WebSettings settings7 = webView.getSettings();
            l.b(settings7, "webView.settings");
            settings7.setBuiltInZoomControls(true);
            HoneyCombV11Compat.setDisplayZoomControl(webView.getSettings(), false);
        } catch (Exception unused) {
        }
        WebSettings settings8 = webView.getSettings();
        l.b(settings8, "webView.settings");
        settings8.setLoadWithOverviewMode(true);
        WebSettings settings9 = webView.getSettings();
        l.b(settings9, "webView.settings");
        settings9.setUseWideViewPort(true);
        WebSettings settings10 = webView.getSettings();
        l.b(settings10, "webView.settings");
        settings10.setDomStorageEnabled(true);
        WebSettings settings11 = webView.getSettings();
        l.b(settings11, "webView.settings");
        settings11.setAllowFileAccess(AnnieEnv.f1249c.c().getF986a());
        JellyBeanMR1V17Compat.setMediaPlaybackRequiresUserGesture(webView.getSettings(), false);
        LollipopV21Compat.setAcceptThirdPartyCookies(webView, true);
        if (Build.VERSION.SDK_INT >= 21) {
            LollipopV21Compat.setMixedContentMode(webView.getSettings(), 2);
        }
        WebSettingManager webSettingManager = f1374a;
        webSettingManager.a(webView, AnnieEnv.f1249c.c().getF987b());
        webSettingManager.a(webView, webHybridParamVo);
        webSettingManager.a(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebSettingManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0006\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\b\u001a\u00020\tH\n¢\u0006\u0002\b\n"}, d2 = {"<anonymous>", "", "url", "", "kotlin.jvm.PlatformType", "userAgent", "contentDisposition", "mimeType", "contentLength", "", "onDownloadStart"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.a.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements DownloadListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1384a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ WebView f1385b;

        d(Context context, WebView webView) {
            this.f1384a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.f1385b = webView;
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            IWebViewDownloadProvider d;
            Context context = this.f1384a;
            if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                context = null;
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
            if (activity == null || (d = AnnieEnv.f1249c.c().getD()) == null) {
                return;
            }
            d.a(activity, this.f1385b, str, str2, str3, str4, j);
        }
    }

    private final void a(WebView webView, boolean z) {
        if (!z) {
            webView.setOnLongClickListener(null);
            webView.setLongClickable(false);
        } else {
            webView.setLongClickable(true);
            webView.setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(b.f1378a, View.OnLongClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebSettingManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.a.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1378a = new b();

        b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(final View view) {
            final String extra;
            if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
                try {
                    WebView.HitTestResult hitTestResult = ((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite")).getHitTestResult();
                    if (hitTestResult != null && ((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite")).getSettings() != null && ((hitTestResult.getType() == 5 || hitTestResult.getType() == 8) && (extra = hitTestResult.getExtra()) != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && WebViewUtil.a(extra))) {
                        new AlertDialog.Builder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).setTitle((CharSequence) ZeusTransformUtils.preCheckCast(extra, CharSequence.class, "com.byted.broadcast.lite")).setItems(new String[]{((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.annie_web_save_image, "string", "annie_web_save_image"))}, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.annie.card.web.a.f.b_.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface p0, int p1) {
                                WebSettingManager webSettingManager = WebSettingManager.f1374a;
                                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                                l.b(context, "it.context");
                                WebSettingManager.a(webSettingManager, context, extra);
                            }
                        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).show();
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    private final void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        File cacheDir = context2.getCacheDir();
        l.b(cacheDir, "context.cacheDir");
        sb.append(cacheDir.getAbsolutePath());
        sb.append("/webview/");
        String sb2 = sb.toString();
        Downloader.with(context2).url(str).name("long_click_img.tmp").savePath(sb2).mainThreadListener((IDownloadListener) ZeusTransformUtils.preCheckCast(new c(context2, str, sb2, "long_click_img.tmp"), IDownloadListener.class, "com.byted.broadcast.lite")).download();
    }

    /* compiled from: WebSettingManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/annie/card/web/base/WebSettingManager$saveImageToLocal$1", "Lcom/ss/android/socialbase/downloader/depend/AbsDownloadListener;", "onFailed", "", "entity", "Lcom/ss/android/socialbase/downloader/model/DownloadInfo;", "e", "Lcom/ss/android/socialbase/downloader/exception/BaseException;", "onSuccessed", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.a.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends AbsDownloadListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1381a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1382b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f1383c;
        final /* synthetic */ String d;

        c(Context context, String str, String str2, String str3) {
            this.f1381a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.f1382b = str;
            this.f1383c = str2;
            this.d = str3;
        }

        public void onSuccessed(DownloadInfo entity) {
            if (entity == null || entity.getTargetFilePath() == null) {
                return;
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entity.getTargetFilePath(), CharSequence.class, "com.byted.broadcast.lite"))) {
                WebSettingManager.a(WebSettingManager.f1374a, this.f1381a, ZeusTransformUtils.mapRes(R.string.annie_web_save_image_failed, "string", "annie_web_save_image_failed"));
                return;
            }
            WebSettingManager.a(WebSettingManager.f1374a, this.f1381a, this.f1382b, this.f1383c + this.d);
        }

        public void onFailed(DownloadInfo entity, BaseException e) {
            WebSettingManager.a(WebSettingManager.f1374a, this.f1381a, ZeusTransformUtils.mapRes(R.string.annie_web_save_image_failed, "string", "annie_web_save_image_failed"));
        }
    }

    private final void a(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new a(context2, str, str2), ObservableOnSubscribe.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebSettingManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "subscriber", "Lio/reactivex/ObservableEmitter;", "", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1375a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1376b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f1377c;

        a(Context context, String str, String str2) {
            this.f1375a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.f1376b = str;
            this.f1377c = str2;
        }

        public final void subscribe(ObservableEmitter<Object> observableEmitter) {
            WebSettingManager.b(WebSettingManager.f1374a, this.f1375a, this.f1376b, this.f1377c);
        }
    }

    private final void b(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Uri a2 = b.b.c.a(context2, DigestUtils.md5Hex(str) + ".png");
        OutputStream outputStream = (OutputStream) ZeusTransformUtils.preCheckCast((Object) null, OutputStream.class, "com.byted.broadcast.lite");
        FileInputStream fileInputStream = (FileInputStream) ZeusTransformUtils.preCheckCast((Object) null, FileInputStream.class, "com.byted.broadcast.lite");
        try {
            outputStream = context2.getContentResolver().openOutputStream(a2);
            FileInputStream fileInputStream2 = new FileInputStream(str2);
            try {
                w.b bVar = new w.b();
                while (true) {
                    int read = fileInputStream2.read();
                    bVar.a = read;
                    if (read == -1) {
                        break;
                    }
                    if (outputStream == null) {
                        l.a();
                    }
                    outputStream.write(bVar.a);
                }
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused) {
                    }
                }
                try {
                    fileInputStream2.close();
                } catch (Throwable unused2) {
                }
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(a2);
                context2.sendBroadcast(intent);
                File file = new File(str2);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            } catch (Throwable unused3) {
                fileInputStream = fileInputStream2;
                try {
                    a(context2, ZeusTransformUtils.mapRes(R.string.annie_web_save_image_failed, "string", "annie_web_save_image_failed"));
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused5) {
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable unused6) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebSettingManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.a.f$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1386a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1387b;

        e(Context context, int i) {
            this.f1386a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.f1387b = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toast.makeText(this.f1386a, this.f1387b, 0).show();
        }
    }

    private final void a(Context context, int i) {
        new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new e((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i), Runnable.class, "com.byted.broadcast.lite"));
    }

    private final void a(WebView webView, WebHybridParamVo webHybridParamVo) {
        CookieManager.getInstance().setAcceptCookie(true);
    }

    public final Map<String, String> a(WebHybridParamVo webHybridParamVo) {
        Map<String, String> map;
        String headStr;
        BaseHybridParamVo commonHybridParam;
        String url;
        if (webHybridParamVo != null && (commonHybridParam = webHybridParamVo.getCommonHybridParam()) != null && (url = commonHybridParam.getUrl()) != null) {
            map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.putAll(AnnieExternalService.f1722a.a(url));
        } else {
            map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
        if (webHybridParamVo == null || (headStr = webHybridParamVo.getHeadStr()) == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(headStr, CharSequence.class, "com.byted.broadcast.lite"))) {
            return map;
        }
        JSONObject jSONObject = new JSONObject(headStr);
        Iterator<String> keys = jSONObject.keys();
        while (keys != null && keys.hasNext()) {
            try {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                String optString = jSONObject.optString(str);
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite"))) {
                    l.b(str, "key");
                    l.b(optString, "value");
                    map.put(str, optString);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    private final void a(WebView webView) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "webView.context");
        String a2 = a(context, webView);
        if (a2 != null) {
            WebSettings settings = webView.getSettings();
            l.b(settings, "webView.settings");
            settings.setUserAgentString(a2);
        }
    }

    private final String a(Context context, WebView webView) {
        String a2 = WebViewUtil.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), webView);
        StringBuilder sb = new StringBuilder(a2);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return a2;
        }
        sb.append(" " + AnnieEnv.f1249c.a().getD() + "_" + AnnieEnv.f1249c.a().getF());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" AppVersion/");
        sb2.append(AnnieEnv.f1249c.a().getF());
        sb.append(sb2.toString());
        sb.append(" JsSdk/2.0");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(" NetType/");
        String networkAccessType = ((IAnnieNetworkService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAnnieNetworkService.class), IAnnieNetworkService.class, "com.byted.broadcast.lite")).getNetworkAccessType();
        l.b(networkAccessType, "AnnieServiceCenter.getSe…      ).networkAccessType");
        Locale locale = Locale.ROOT;
        l.b(locale, "Locale.ROOT");
        Objects.requireNonNull(networkAccessType, "null cannot be cast to non-null type java.lang.String");
        String upperCase = networkAccessType.toUpperCase(locale);
        l.c(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        sb3.append(upperCase);
        sb.append(sb3.toString());
        sb.append(" Channel/" + AnnieEnv.f1249c.a().getH());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(" ByteLocale/");
        Locale locale2 = Locale.CHINA;
        l.b(locale2, "Locale.CHINA");
        sb4.append(locale2.getLanguage());
        sb.append(sb4.toString());
        StringBuilder sb5 = new StringBuilder();
        sb5.append(" Webcast_ByteLocale/");
        Locale locale3 = Locale.CHINA;
        l.b(locale3, "Locale.CHINA");
        sb5.append(locale3.getLanguage());
        sb.append(sb5.toString());
        StringBuilder sb6 = new StringBuilder();
        sb6.append(" Region/");
        Locale locale4 = Locale.CHINA;
        l.b(locale4, "Locale.CHINA");
        sb6.append(locale4.getCountry());
        sb.append(sb6.toString());
        sb.append(" App/" + AnnieEnv.f1249c.a().getD());
        sb.append(" WebcastSDK/" + AnnieEnv.f1249c.e().getD());
        if (AnnieEnv.f1249c.e().getF981c()) {
            sb.append(" AppTheme/light");
        }
        String a3 = ((IUserAgentExtService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IUserAgentExtService.class), IUserAgentExtService.class, "com.byted.broadcast.lite")).a();
        if (a3 != null) {
            sb.append(a3);
        }
        return sb.toString();
    }
}

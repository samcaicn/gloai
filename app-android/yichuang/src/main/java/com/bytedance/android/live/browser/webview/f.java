package com.bytedance.android.live.browser.webview;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.view.ViewCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.t;
import com.bytedance.android.live.uikit.dialog.b;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.common.util.HoneyCombV11Compat;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.util.LollipopV21Compat;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.io.FileUtils;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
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
import java.lang.ref.WeakReference;

/* compiled from: SSWebSettings.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<Context> f3238a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3239b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3240c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;

    static /* synthetic */ void a(f fVar, Context context, String str, String str2) {
        fVar.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, str2);
    }

    public static f a(Context context) {
        return new f((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    private f(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f3239b = true;
        this.f3240c = true;
        this.d = true;
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = true;
        this.i = true;
        this.f3238a = new WeakReference<>(context2);
    }

    public f a(boolean z) {
        this.i = z;
        return this;
    }

    public void a(WebView webView) {
        WebSettings settings;
        if (webView == null || this.f3238a.get() == null || (settings = webView.getSettings()) == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(this.f3239b);
        } catch (Exception unused) {
            Logger.w("SSWebSettings", "setJavaScriptEnabled failed");
        }
        try {
            if (this.f3240c) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
                HoneyCombV11Compat.setDisplayZoomControl(settings, false);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable unused2) {
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(this.d);
        settings.setDomStorageEnabled(this.f);
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_DISABLE_WEBVIEW_FILE_URI.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            settings.setAllowFileAccess(this.g);
        } else {
            settings.setAllowFileAccess(false);
        }
        settings.setBlockNetworkImage(!this.h);
        if (!this.i) {
            try {
                ViewCompat.setLayerType(webView, 1, null);
            } catch (Throwable unused3) {
            }
        }
        settings.setTextZoom(100);
        JellyBeanMR1V17Compat.setMediaPlaybackRequiresUserGesture(settings, false);
        a(webView, this.e);
        LollipopV21Compat.setMixedContentMode(settings, 2);
        LollipopV21Compat.setAcceptThirdPartyCookies(webView, true);
    }

    private void a(WebView webView, boolean z) {
        if (!z || !((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.WEBVIEW_LONG_CLICK_SAVE_IMAGE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            webView.setOnLongClickListener(null);
            webView.setLongClickable(false);
        } else {
            webView.setLongClickable(true);
            webView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.bytedance.android.live.browser.webview.-$$Lambda$f$xXmzANDctoMaktaebkmpdRSCQO8
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean a2;
                    a2 = f.this.a(view);
                    return a2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view) {
        if (!ZeusTransformUtils.instanceOf(view, WebView.class)) {
            return false;
        }
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite");
        try {
            WebView.HitTestResult hitTestResult = webView.getHitTestResult();
            if (hitTestResult != null && webView.getSettings() != null && (hitTestResult.getType() == 5 || hitTestResult.getType() == 8)) {
                final String extra = hitTestResult.getExtra();
                final Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (extra != null && context != null && com.bytedance.android.live.browser.webview.util.c.a(extra)) {
                    new b.a(context).a(extra).a(new String[]{context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_webview_save_image, "string", "ttlive_webview_save_image"))}, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.-$$Lambda$f$N5Bh_jq3lUVk6Lda64noIv5hjh0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            f.this.a(context, extra, dialogInterface, i);
                        }
                    }).b();
                    return true;
                }
            }
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.b("SSWebSettings", e);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context, String str, DialogInterface dialogInterface, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a(context2, str);
    }

    private void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = context2.getCacheDir().getAbsolutePath() + "/webview/";
        Downloader.with(context2).url(str).name("long_click_img.tmp").savePath(str2).mainThreadListener(new AbsDownloadListener(this, context2, str, str2, "long_click_img.tmp") { // from class: com.bytedance.android.live.browser.webview.f.1

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f3241a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f3242b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f3243c;
            final /* synthetic */ String d;
            final /* synthetic */ f e;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                this.e = this;
                this.f3241a = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                this.f3242b = str;
                this.f3243c = str2;
                this.d = r7;
            }

            public void onSuccessed(DownloadInfo downloadInfo) {
                if (downloadInfo == null || downloadInfo.getTargetFilePath() == null) {
                    return;
                }
                if (TextUtils.isEmpty(downloadInfo.getTargetFilePath())) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_save_image_failed, "string", "ttlive_webview_save_image_failed"));
                    return;
                }
                f.a(this.e, this.f3241a, this.f3242b, this.f3243c + this.d);
            }

            public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_save_image_failed, "string", "ttlive_webview_save_image_failed"));
            }
        }).download();
    }

    private void a(Context context, String str, final String str2) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_save_image_failed, "string", "ttlive_webview_save_image_failed"));
            return;
        }
        final String str3 = com.bytedance.android.live.core.utils.d.a(context2, true) + "/bd_pic";
        final String str4 = DigestUtils.md5Hex(str) + ".png";
        Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.browser.webview.-$$Lambda$f$jujWLIk3eFLvs2NkHvfeQAc-hg4
            public final void subscribe(ObservableEmitter observableEmitter) {
                f.a(str2, str3, str4, context2, observableEmitter);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, String str2, String str3, Context context, ObservableEmitter observableEmitter) throws Exception {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (FileUtils.copyFile(str, str2, str3)) {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.fromFile(new File(str2, str3)));
            context2.sendBroadcast(intent);
            t.a().post(new Runnable() { // from class: com.bytedance.android.live.browser.webview.-$$Lambda$f$9MbEbld3a4zInGk9qai4m-IQIGU
                @Override // java.lang.Runnable
                public final void run() {
                    f.b();
                }
            });
        } else {
            t.a().post(new Runnable() { // from class: com.bytedance.android.live.browser.webview.-$$Lambda$f$yz_ROQIpD7qfS78dJvoHgS7LrRo
                @Override // java.lang.Runnable
                public final void run() {
                    f.a();
                }
            });
        }
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b() {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_save_image_success, "string", "ttlive_webview_save_image_success"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a() {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_save_image_failed, "string", "ttlive_webview_save_image_failed"));
    }
}

package com.bytedance.android.live.browser.webview.a;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.ad.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.lang.ref.WeakReference;

/* compiled from: UploadableWebChromeClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    private ValueCallback<Uri> f3152a;

    /* renamed from: b, reason: collision with root package name */
    private ValueCallback<Uri[]> f3153b;

    /* renamed from: c, reason: collision with root package name */
    private WeakReference<Fragment> f3154c;
    private WeakReference<Activity> d;
    private String e;
    private boolean f;

    static /* synthetic */ ValueCallback a(b bVar, ValueCallback valueCallback) {
        ValueCallback<Uri[]> valueCallback2 = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite");
        bVar.f3153b = valueCallback2;
        return valueCallback2;
    }

    public b(Fragment fragment) {
        this.f3154c = new WeakReference<>(fragment);
    }

    private Activity getActivity() {
        Fragment fragment;
        Activity activity;
        WeakReference<Activity> weakReference = this.d;
        if (weakReference != null && (activity = (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, "com.byted.broadcast.lite")) != null) {
            return activity;
        }
        WeakReference<Fragment> weakReference2 = this.f3154c;
        if (weakReference2 == null || (fragment = (Fragment) ZeusTransformUtils.preCheckCast(weakReference2.get(), Fragment.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        f.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b.f(this, (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite"), fileChooserParams.getAcceptTypes().length > 0 ? fileChooserParams.getAcceptTypes()[0] : "") { // from class: com.bytedance.android.live.browser.webview.a.b.1

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ ValueCallback f3155a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f3156b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f3157c;

            {
                ValueCallback valueCallback2 = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(r4, ValueCallback.class, "com.byted.broadcast.lite");
                this.f3157c = this;
                this.f3155a = valueCallback2;
                this.f3156b = r5;
            }

            public void a(String... strArr) {
                b.a(this.f3157c, this.f3155a);
                this.f3157c.a(this.f3156b, "");
            }

            public void b(String... strArr) {
                this.f3155a.onReceiveValue(null);
                b.a(this.f3157c, (ValueCallback) null);
            }
        }, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"});
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ProgressBar progressBar = new ProgressBar(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(progressBar, layoutParams);
        return frameLayout;
    }

    public void a(int i, int i2, Intent intent) {
        if ((i != 2048 || this.f3152a == null) && this.f3153b == null) {
            return;
        }
        if (i2 == 0 && this.f) {
            this.f = false;
            return;
        }
        Uri data = (intent == null || i2 != -1) ? null : intent.getData();
        if (data == null && intent == null && i2 == -1) {
            File file = new File(this.e);
            if (file.exists()) {
                data = Uri.fromFile(file);
                ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", data));
            }
        }
        ValueCallback<Uri> valueCallback = this.f3152a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(data);
        }
        ValueCallback<Uri[]> valueCallback2 = this.f3153b;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(data == null ? null : new Uri[]{data});
        }
        this.f = false;
        this.f3152a = null;
        this.f3153b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        try {
            String[] split = str.split(";");
            String str3 = split[0];
            String str4 = !TextUtils.isEmpty(str2) ? str2 : "filesystem";
            if (str2.equals("filesystem")) {
                for (String str5 : split) {
                    String[] split2 = str5.split("=");
                    if (split2.length == 2 && "capture".equals(split2[0])) {
                        str4 = split2[1];
                    }
                }
            }
            this.e = null;
            if (str3.equals("image/*")) {
                if (str4.equals("camera")) {
                    startActivity(b());
                    return;
                }
                Intent a2 = a(b());
                a2.putExtra("android.intent.extra.INTENT", a("image/*"));
                startActivity(a2);
                return;
            }
            if (str3.equals("video/*")) {
                if (str4.equals("camcorder")) {
                    startActivity(c());
                    return;
                }
                Intent a3 = a(c());
                a3.putExtra("android.intent.extra.INTENT", a("video/*"));
                startActivity(a3);
                return;
            }
            if (str3.equals("audio/*")) {
                if (str4.equals("microphone")) {
                    startActivity(d());
                    return;
                }
                Intent a4 = a(d());
                a4.putExtra("android.intent.extra.INTENT", a("audio/*"));
                startActivity(a4);
                return;
            }
            startActivity(a());
        } catch (ActivityNotFoundException unused) {
            this.f = true;
            startActivity(a());
        } catch (ActivityNotFoundException | Exception unused2) {
        }
    }

    private void startActivity(Intent intent) {
        WeakReference<Fragment> weakReference = this.f3154c;
        if (weakReference != null && weakReference.get() != null) {
            ZeusTransformUtils.startActivityForResult((Fragment) ZeusTransformUtils.preCheckCast(this.f3154c.get(), Fragment.class, "com.byted.broadcast.lite"), intent, 2048, "com.byted.broadcast.lite");
            return;
        }
        WeakReference<Activity> weakReference2 = this.d;
        if (weakReference2 == null || weakReference2.get() == null) {
            return;
        }
        ZeusTransformUtils.startActivityForResult((Activity) ZeusTransformUtils.preCheckCast(this.d.get(), Activity.class, "com.byted.broadcast.lite"), intent, 2048, "com.byted.broadcast.lite");
    }

    private Context getContext() {
        WeakReference<Fragment> weakReference = this.f3154c;
        if (weakReference != null && weakReference.get() != null) {
            return (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Fragment) ZeusTransformUtils.preCheckCast(this.f3154c.get(), Fragment.class, "com.byted.broadcast.lite")).getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        }
        WeakReference<Activity> weakReference2 = this.d;
        if (weakReference2 == null || weakReference2.get() == null) {
            return null;
        }
        return (Context) ZeusTransformUtils.preCheckCast(this.d.get(), Context.class, "com.byted.broadcast.lite");
    }

    private Intent a() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        Intent a2 = a(b(), c(), d());
        a2.putExtra("android.intent.extra.INTENT", intent);
        return a2;
    }

    private Intent a(Intent... intentArr) {
        Intent intent = new Intent("android.intent.action.CHOOSER");
        intent.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        return intent;
    }

    private Intent a(String str) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(str);
        return intent;
    }

    private Intent b() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + File.separator + "browser-photos");
        file.mkdirs();
        this.e = file.getAbsolutePath() + File.separator + System.currentTimeMillis() + ".jpg";
        intent.putExtra("output", Uri.fromFile(new File(this.e)));
        return intent;
    }

    private Intent c() {
        return new Intent("android.media.action.VIDEO_CAPTURE");
    }

    private Intent d() {
        return new Intent("android.provider.MediaStore.RECORD_SOUND");
    }
}

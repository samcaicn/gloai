package com.luxin.yichuang.kefu;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.content.FileProvider;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.KeFuConfigInfoBean;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.e.h;
import glide.r_.a.e.i;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class KefuWebviewActivity extends BaseActivity implements i.a {
    public Uri g;
    public Intent h;
    public ValueCallback<Uri> i;
    public ValueCallback<Uri[]> j;

    @BindView(R.id.web_view2)
    public WebView webView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            TextUtils.isEmpty(webView.getTitle());
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            KefuWebviewActivity.this.webView.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            sslErrorHandler.proceed();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http") && !str.endsWith(".mp4") && !str.endsWith(".mp3")) {
                webView.loadUrl(str);
                return false;
            }
            try {
                KefuWebviewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements DownloadListener {
        public b() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            Intent intent = new Intent((Context) KefuWebviewActivity.this, (Class<?>) FileDownloadActivity.class);
            intent.putExtra("file_name", str3.replace("attachment; filename=", ""));
            intent.putExtra("file_url", str);
            intent.putExtra("file_size", j);
            KefuWebviewActivity.this.startActivity(intent);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnLongClickListener {
        public c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            WebView.HitTestResult hitTestResult = KefuWebviewActivity.this.webView.getHitTestResult();
            int type = hitTestResult.getType();
            glide.r_.a.e.g.b("hitTestResultType: " + type);
            String extra = hitTestResult.getExtra();
            glide.r_.a.e.g.b("hitTestResultExtra: " + extra);
            if (type == 2) {
                return true;
            }
            if (type == 4) {
                KefuWebviewActivity.this.P(extra);
                return true;
            }
            if (type != 7) {
                return type == 8 || type == 9;
            }
            KefuWebviewActivity.this.P(extra);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<KeFuConfigInfoBean>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<KeFuConfigInfoBean> baseObjectResponse) {
            KeFuConfigInfoBean data = baseObjectResponse.getData();
            String str2 = "https://tb.53kf.com/code/app/" + glide.w_.a.b.a.s + "/" + data.getStyle() + "?u_cust_id=" + glide.w_.a.b.b.i() + "&u_cust_name=" + data.getName() + "&device=android";
            glide.w_.a.m.a.f("testccc", "url=" + str2);
            KefuWebviewActivity.this.webView.loadUrl(str2);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == 0) {
                KefuWebviewActivity.this.M();
            } else {
                KefuWebviewActivity.this.N();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == 0) {
                KefuWebviewActivity.this.M();
            } else if (i == 1) {
                KefuWebviewActivity.this.N();
            } else {
                KefuWebviewActivity.this.L();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements DialogInterface.OnCancelListener {
        public g() {
        }

        public /* synthetic */ g(KefuWebviewActivity kefuWebviewActivity, a aVar) {
            this();
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            KefuWebviewActivity.this.O();
        }
    }

    public static void S(Context context) {
        context.startActivity(new Intent(context, (Class<?>) KefuWebviewActivity.class));
    }

    public void J(Context context, String str) {
        try {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, str));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void K() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).m2(), new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L() {
        if (Build.VERSION.SDK_INT < 16) {
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.setType("*/*");
                intent.addCategory("android.intent.category.OPENABLE");
                startActivityForResult(intent, 3);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                Toast.makeText((Context) this, (CharSequence) e2.getLocalizedMessage(), 0).show();
                O();
                return;
            }
        }
        if (!h.b(this, "android.permission.READ_EXTERNAL_STORAGE")) {
            h.d(this, 257, "android.permission.READ_EXTERNAL_STORAGE");
            return;
        }
        try {
            Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
            intent2.setType("*/*");
            intent2.addCategory("android.intent.category.OPENABLE");
            startActivityForResult(intent2, 3);
        } catch (Exception e3) {
            e3.printStackTrace();
            Toast.makeText((Context) this, (CharSequence) e3.getLocalizedMessage(), 0).show();
            O();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        if (Build.VERSION.SDK_INT < 16) {
            try {
                Intent a2 = glide.r_.a.e.e.a();
                this.h = a2;
                startActivityForResult(a2, 1);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                Toast.makeText((Context) this, (CharSequence) e2.getLocalizedMessage(), 0).show();
                O();
                return;
            }
        }
        if (!h.b(this, "android.permission.READ_EXTERNAL_STORAGE")) {
            h.d(this, 257, "android.permission.READ_EXTERNAL_STORAGE");
            return;
        }
        try {
            Intent a3 = glide.r_.a.e.e.a();
            this.h = a3;
            startActivityForResult(a3, 1);
        } catch (Exception e3) {
            e3.printStackTrace();
            Toast.makeText((Context) this, (CharSequence) e3.getLocalizedMessage(), 0).show();
            O();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N() {
        if (!h.c(this, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA")) {
            h.d(this, 258, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA");
            return;
        }
        try {
            String e2 = glide.r_.a.e.d.e(this);
            File file = new File(e2);
            if (!file.exists() && !file.mkdirs()) {
                Toast.makeText((Context) this, (CharSequence) "拍照失败，无法创建根目录", 0).show();
                O();
                return;
            }
            File file2 = new File(e2, System.currentTimeMillis() + ".jpg");
            if (Build.VERSION.SDK_INT >= 24) {
                this.g = FileProvider.getUriForFile(this, "com.luxin.yichuang.fileProvider", file2);
            } else {
                this.g = Uri.fromFile(file2);
            }
            glide.r_.a.e.e.c(this, this.g, 2);
        } catch (Exception e3) {
            e3.printStackTrace();
            Toast.makeText((Context) this, (CharSequence) e3.getLocalizedMessage(), 0).show();
            O();
        }
    }

    public final void O() {
        ValueCallback<Uri> valueCallback = this.i;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.i = null;
            return;
        }
        ValueCallback<Uri[]> valueCallback2 = this.j;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
            this.j = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void P(String str) {
        J(this, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setOnCancelListener(new g(this, null));
        builder.setTitle("请选择操作");
        builder.setItems(new String[]{"相册", "拍照", "文件"}, new f()).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void R() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setOnCancelListener(new g(this, null));
        builder.setTitle("请选择操作");
        builder.setItems(new String[]{"相册", "拍照"}, new e()).show();
    }

    @Override // glide.r_.a.e.i.a
    @RequiresApi(api = 21)
    public boolean c(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        this.j = valueCallback;
        if (fileChooserParams.getMode() == 0) {
            R();
        } else if (fileChooserParams.getMode() == 1) {
            Q();
        }
        return true;
    }

    @Override // glide.r_.a.e.i.a
    public void i(ValueCallback<Uri> valueCallback, String str) {
        this.i = valueCallback;
        R();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_web_view_kefu;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            O();
            return;
        }
        if (i == 1) {
            Uri b2 = glide.r_.a.e.e.b(intent, this.h);
            if (b2 == null) {
                Toast.makeText((Context) this, (CharSequence) "获取图片失败", 0).show();
                O();
                return;
            }
            ValueCallback<Uri[]> valueCallback = this.j;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(new Uri[]{b2});
                this.j = null;
                return;
            }
            ValueCallback<Uri> valueCallback2 = this.i;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(b2);
                this.i = null;
                return;
            }
            return;
        }
        if (i == 2) {
            ValueCallback<Uri[]> valueCallback3 = this.j;
            if (valueCallback3 != null) {
                valueCallback3.onReceiveValue(new Uri[]{this.g});
                this.j = null;
                return;
            } else {
                if (this.i != null) {
                    this.i.onReceiveValue(intent == null ? this.g : intent.getData());
                    this.i = null;
                    return;
                }
                return;
            }
        }
        if (i != 3) {
            return;
        }
        if (intent == null) {
            Toast.makeText((Context) this, (CharSequence) "获取文件失败", 0).show();
            O();
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            Toast.makeText((Context) this, (CharSequence) "获取文件失败", 0).show();
            O();
            return;
        }
        ValueCallback<Uri[]> valueCallback4 = this.j;
        if (valueCallback4 != null) {
            valueCallback4.onReceiveValue(new Uri[]{data});
            this.j = null;
            return;
        }
        ValueCallback<Uri> valueCallback5 = this.i;
        if (valueCallback5 != null) {
            valueCallback5.onReceiveValue(data);
            this.i = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        boolean z;
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        boolean z2 = true;
        switch (i) {
            case 257:
                int length = iArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = true;
                    } else if (iArr[i2] != 0) {
                        z = false;
                    } else {
                        i2++;
                    }
                }
                if (!z) {
                    Toast.makeText((Context) this, (CharSequence) "请去\"设置\"中开启本应用的媒体文件读取权限", 0).show();
                    O();
                    return;
                }
                if (this.j == null && this.i == null) {
                    return;
                }
                try {
                    Intent a2 = glide.r_.a.e.e.a();
                    this.h = a2;
                    startActivityForResult(a2, 1);
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    Toast.makeText((Context) this, (CharSequence) e2.getLocalizedMessage(), 0).show();
                    O();
                    return;
                }
            case 258:
                int length2 = iArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length2) {
                        if (iArr[i3] != 0) {
                            z2 = false;
                        } else {
                            i3++;
                        }
                    }
                }
                if (!z2) {
                    Toast.makeText((Context) this, (CharSequence) "请去\"设置\"中开启本应用的媒体文件读写权限和相机权限", 0).show();
                    O();
                    return;
                }
                if (this.j == null && this.i == null) {
                    return;
                }
                try {
                    String e3 = glide.r_.a.e.d.e(this);
                    File file = new File(e3);
                    if (!file.exists() && !file.mkdirs()) {
                        Toast.makeText((Context) this, (CharSequence) "拍照失败，无法创建根目录", 0).show();
                        O();
                        return;
                    }
                    File file2 = new File(e3, System.currentTimeMillis() + ".jpg");
                    if (Build.VERSION.SDK_INT >= 24) {
                        this.g = FileProvider.getUriForFile(this, "com.luxin.yichuang.fileProvider", file2);
                    } else {
                        this.g = Uri.fromFile(file2);
                    }
                    glide.r_.a.e.e.c(this, this.g, 2);
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    Toast.makeText((Context) this, (CharSequence) e4.getLocalizedMessage(), 0).show();
                    O();
                    return;
                }
            case 259:
                int length3 = iArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length3) {
                        if (iArr[i4] != 0) {
                            z2 = false;
                        } else {
                            i4++;
                        }
                    }
                }
                if (!z2) {
                    Toast.makeText((Context) this, (CharSequence) "请去\"设置\"中开启本应用的媒体文件读取权限", 0).show();
                    O();
                    return;
                } else {
                    if (this.j == null && this.i == null) {
                        return;
                    }
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("*/*");
                    intent.addCategory("android.intent.category.OPENABLE");
                    startActivityForResult(intent, 3);
                    return;
                }
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBlockNetworkImage(false);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(true);
        settings.setCacheMode(2);
        settings.setAllowFileAccess(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDefaultTextEncodingName("utf-8");
        this.webView.addJavascriptInterface(new glide.r_.a.e.f(this), "Android");
        this.webView.setWebViewClient(new a());
        this.webView.setWebChromeClient(new i(this));
        this.webView.setDownloadListener(new b());
        this.webView.setOnLongClickListener(new c());
        K();
    }
}

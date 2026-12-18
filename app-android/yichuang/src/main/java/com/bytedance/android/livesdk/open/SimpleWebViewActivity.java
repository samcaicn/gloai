package com.bytedance.android.livesdk.open;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.base.ILiveBrowserActivity;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import e.a.a.a.a_.a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SimpleWebViewActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\rH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/open/SimpleWebViewActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/bytedance/android/livesdkapi/base/ILiveBrowserActivity;", "()V", "titleTv", "Landroid/widget/TextView;", "webView", "Landroid/webkit/WebView;", "getBrowserFragment", "Lcom/bytedance/android/livesdkapi/base/ILiveBrowserFragment;", "isActive", "", "onBackPressed", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "SimpleWebViewClient", "live-host-integration-default_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SimpleWebViewActivity extends AppCompatActivity implements ILiveBrowserActivity {
    private HashMap _$_findViewCache;
    private TextView titleTv;
    private WebView webView;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public ILiveBrowserFragment getBrowserFragment() {
        return null;
    }

    public boolean isActive() {
        return false;
    }

    public static final /* synthetic */ TextView access$getTitleTv$p(SimpleWebViewActivity simpleWebViewActivity) {
        TextView textView = ((SimpleWebViewActivity) ZeusTransformUtils.wrapperContextForParams(simpleWebViewActivity, SimpleWebViewActivity.class, "com.byted.broadcast.lite")).titleTv;
        if (textView == null) {
            l.c("titleTv");
        }
        return textView;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_live_simple_webview_layout, "layout", "ttlive_live_simple_webview_layout"));
        a.a((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), getWindow(), ZeusTransformUtils.mapRes(R.color.white, "color", "white"), false);
        findViewById(ZeusTransformUtils.mapRes(R.id.back, "id", "back")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this) { // from class: com.bytedance.android.livesdk.open.SimpleWebViewActivity$onCreate$1
            final /* synthetic */ SimpleWebViewActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (SimpleWebViewActivity) ZeusTransformUtils.wrapperContextForParams(this, SimpleWebViewActivity.class, "com.byted.broadcast.lite");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.this$0.finish();
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE));
        l.b(findViewById, "findViewById(R.id.title)");
        this.titleTv = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.webview, "id", "webview"));
        l.b(findViewById2, "findViewById(R.id.webview)");
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(findViewById2, WebView.class, "com.byted.broadcast.lite");
        this.webView = webView;
        if (webView == null) {
            l.c("webView");
        }
        webView.setHorizontalScrollBarEnabled(false);
        WebView webView2 = this.webView;
        if (webView2 == null) {
            l.c("webView");
        }
        webView2.setVerticalScrollBarEnabled(false);
        WebView webView3 = this.webView;
        if (webView3 == null) {
            l.c("webView");
        }
        WebSettings settings = webView3.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
        WebView webView4 = this.webView;
        if (webView4 == null) {
            l.c("webView");
        }
        webView4.setWebViewClient((WebViewClient) ZeusTransformUtils.preCheckCast(new SimpleWebViewClient(this), WebViewClient.class, "com.byted.broadcast.lite"));
        WebView webView5 = this.webView;
        if (webView5 == null) {
            l.c("webView");
        }
        webView5.loadUrl(getIntent().getStringExtra(IHostAction.BUNDLE_URL));
    }

    public void onBackPressed() {
        WebView webView = this.webView;
        if (webView == null) {
            l.c("webView");
        }
        if (!webView.canGoBack()) {
            super.onBackPressed();
            return;
        }
        WebView webView2 = this.webView;
        if (webView2 == null) {
            l.c("webView");
        }
        webView2.goBack();
    }

    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.webView;
        if (webView == null) {
            l.c("webView");
        }
        webView.destroy();
    }

    /* compiled from: SimpleWebViewActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/open/SimpleWebViewActivity$SimpleWebViewClient;", "Landroid/webkit/WebViewClient;", "(Lcom/bytedance/android/livesdk/open/SimpleWebViewActivity;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "live-host-integration-default_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class SimpleWebViewClient extends WebViewClient {
        final /* synthetic */ SimpleWebViewActivity this$0;

        public SimpleWebViewClient(SimpleWebViewActivity simpleWebViewActivity) {
            this.this$0 = (SimpleWebViewActivity) ZeusTransformUtils.wrapperContextForParams(simpleWebViewActivity, SimpleWebViewActivity.class, "com.byted.broadcast.lite");
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            l.d(view, "view");
            super.onPageFinished(view, url);
            SimpleWebViewActivity.access$getTitleTv$p(this.this$0).setText((CharSequence) ZeusTransformUtils.preCheckCast(view.getTitle(), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }
}

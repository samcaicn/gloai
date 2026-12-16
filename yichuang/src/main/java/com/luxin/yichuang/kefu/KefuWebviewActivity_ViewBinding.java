package com.luxin.yichuang.kefu;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class KefuWebviewActivity_ViewBinding implements Unbinder {
    public KefuWebviewActivity a;

    @UiThread
    public KefuWebviewActivity_ViewBinding(KefuWebviewActivity kefuWebviewActivity, View view) {
        this.a = kefuWebviewActivity;
        kefuWebviewActivity.webView = (WebView) Utils.findRequiredViewAsType(view, R.id.web_view2, "field 'webView'", WebView.class);
    }

    @CallSuper
    public void unbind() {
        KefuWebviewActivity kefuWebviewActivity = this.a;
        if (kefuWebviewActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        kefuWebviewActivity.webView = null;
    }
}

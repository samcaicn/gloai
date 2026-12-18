package glide.c_.b.k;

import android.view.View;
import com.alipay.sdk.widget.WebViewWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n implements View.OnClickListener {
    public final /* synthetic */ WebViewWindow a;

    public n(WebViewWindow webViewWindow) {
        this.a = webViewWindow;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WebViewWindow.c b = WebViewWindow.b(this.a);
        if (b != null) {
            view.setEnabled(false);
            WebViewWindow.h().postDelayed(new o(this, view), 256L);
            if (view == WebViewWindow.i(this.a)) {
                b.h(this.a);
            } else if (view == WebViewWindow.k(this.a)) {
                b.d(this.a);
            }
        }
    }
}

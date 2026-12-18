package glide.c_.b.k;

import android.view.animation.Animation;
import com.alipay.sdk.widget.WebViewWindow;
import com.alipay.sdk.widget.j;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i extends j.a {
    public final /* synthetic */ WebViewWindow a;
    public final /* synthetic */ com.alipay.sdk.widget.j b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.alipay.sdk.widget.j jVar, WebViewWindow webViewWindow) {
        super(jVar, (h) null);
        this.b = jVar;
        this.a = webViewWindow;
    }

    public void onAnimationEnd(Animation animation) {
        this.a.c();
        com.alipay.sdk.widget.j.q(this.b, false);
    }
}

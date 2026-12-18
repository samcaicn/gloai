package glide.c_.b.k;

import android.view.animation.Animation;
import com.alipay.sdk.widget.WebViewWindow;
import com.alipay.sdk.widget.j;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j extends j.a {
    public final /* synthetic */ WebViewWindow a;
    public final /* synthetic */ String b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.alipay.sdk.widget.j f821c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(com.alipay.sdk.widget.j jVar, WebViewWindow webViewWindow, String str) {
        super(jVar, (h) null);
        this.f821c = jVar;
        this.a = webViewWindow;
        this.b = str;
    }

    public void onAnimationEnd(Animation animation) {
        this.f821c.removeView(this.a);
        com.alipay.sdk.widget.j.m(this.f821c).f(this.b);
        com.alipay.sdk.widget.j.q(this.f821c, false);
    }
}

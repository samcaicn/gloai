package glide.c_.b.k;

import android.webkit.SslErrorHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k implements Runnable {
    public final /* synthetic */ SslErrorHandler a;
    public final /* synthetic */ com.alipay.sdk.widget.j b;

    public k(com.alipay.sdk.widget.j jVar, SslErrorHandler sslErrorHandler) {
        this.b = jVar;
        this.a = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        e.b(((com.alipay.sdk.widget.g) this.b).a, "安全警告", "安全連接證書校驗無效，將無法保證訪問資料的安全性，可能存在風險，請選擇是否繼續？", "繼續", new l(this), "退出", new m(this));
    }
}

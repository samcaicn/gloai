package f.c.b.a;

import android.app.Activity;
import android.webkit.SslErrorHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ SslErrorHandler b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f786c;

    public c(b bVar, Activity activity, SslErrorHandler sslErrorHandler) {
        this.f786c = bVar;
        this.a = activity;
        this.b = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        f.c.b.k.e.b(this.a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，可能存在风险，请选择是否继续？", "继续", new d(this), "退出", new e(this));
    }
}

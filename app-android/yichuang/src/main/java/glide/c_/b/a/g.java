package glide.c_.b.a;

import com.alipay.sdk.app.H5PayCallback;
import com.alipay.sdk.app.PayTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H5PayCallback f787c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PayTask f788d;

    public g(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.f788d = payTask;
        this.a = str;
        this.b = z;
        this.f787c = h5PayCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f787c.onPayResult(this.f788d.h5Pay(this.a, this.b));
    }
}

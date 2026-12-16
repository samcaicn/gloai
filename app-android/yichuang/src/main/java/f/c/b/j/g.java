package f.c.b.j;

import com.alipay.sdk.app.AlipayResultActivity;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g implements AlipayResultActivity.a {
    public final /* synthetic */ CountDownLatch a;
    public final /* synthetic */ e b;

    public g(e eVar, CountDownLatch countDownLatch) {
        this.b = eVar;
        this.a = countDownLatch;
    }

    public void a(int i, String str, String str2) {
        this.b.g = f.c.b.a.j.b(i, str, str2);
        this.a.countDown();
    }
}

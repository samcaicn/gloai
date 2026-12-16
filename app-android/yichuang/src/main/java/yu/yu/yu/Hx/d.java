package yu.yu.yu.Hx;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class d implements b {
    public String a = "";
    public volatile int b = 1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public class a implements yu.yu.yu.ab.ab.a {
        public final CountDownLatch a;

        public a(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }
    }

    @Override // yu.yu.yu.Hx.b
    public int a(int i, String str) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String str2 = this.a;
        a aVar = new a(countDownLatch);
        int i2 = 5;
        if (yu.yu.yu.ab.ab.c.c == null) {
            i2 = 4;
        } else {
            try {
                i2 = yu.yu.yu.ab.ab.c.c.a(str2, new yu.yu.yu.ab.ab.b(aVar));
            } catch (Exception e) {
                yu.yu.yu.ab.d.a(5, e.toString());
            }
        }
        if (i2 != 6) {
            this.b = i2;
            countDownLatch.countDown();
        }
        try {
            countDownLatch.await(24L, TimeUnit.SECONDS);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        yu.yu.yu.ab.d.a("mqtt doRequest=%d", Integer.valueOf(this.b));
        return this.b;
    }

    @Override // yu.yu.yu.Hx.b
    public void a(int i) {
    }

    @Override // yu.yu.yu.Hx.b
    public void a(String str, String str2) {
    }

    @Override // yu.yu.yu.Hx.b
    public void b() {
    }

    @Override // yu.yu.yu.Hx.b
    public void b(int i) {
    }

    @Override // yu.yu.yu.Hx.b
    public void a(String str) {
        this.a = str;
    }

    @Override // yu.yu.yu.Hx.b
    public String a() {
        if (this.b != 0) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}

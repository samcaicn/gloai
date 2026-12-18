package glide.v_.a.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.alipay.sdk.app.PayTask;
import com.sgl.library.activity.LibBaseActivity;
import java.util.Map;

/* compiled from: LibBasePayActivity.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class a extends LibBaseActivity {
    public static String e = "PAYSDK_BasePayActivity";
    public Context b;
    public String c;

    @SuppressLint({"HandlerLeak"})
    public Handler d = new c();

    /* compiled from: LibBasePayActivity.java */
    /* renamed from: glide.v_.a.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class RunnableC0228a implements Runnable {
        public final /* synthetic */ String a;

        public RunnableC0228a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map payV2 = new PayTask(a.this).payV2(this.a, true);
            Log.i(a.e, "payAlipay::" + payV2.toString());
            Message message = new Message();
            message.what = 1;
            message.obj = payV2;
            a.this.d.sendMessage(message);
        }
    }

    /* compiled from: LibBasePayActivity.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.v_.a.f.c_.a {
        public b(a aVar) {
        }

        @Override // glide.v_.a.f.c_.a
        public void a(String str) {
        }

        @Override // glide.v_.a.f.c_.a
        public void onSuccess(String str) {
            glide.v_.a.h.b.a(a.e, "cancelOrder:: " + str);
        }
    }

    /* compiled from: LibBasePayActivity.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            glide.v_.a.d.a aVar = new glide.v_.a.d.a((Map) message.obj);
            aVar.a();
            String b = aVar.b();
            if (TextUtils.equals(b, "9000")) {
                a.this.t();
            } else if (TextUtils.equals(b, "6001")) {
                a.this.q();
            } else {
                a.this.s();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.sgl.library.activity.LibBaseActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b = this;
    }

    @Override // com.sgl.library.activity.LibBaseActivity
    public void onDestroy() {
        super.onDestroy();
        this.d.removeMessages(1);
    }

    public final void q() {
        glide.v_.a.f.b_.b(this.c, new b(this));
    }

    public void r(String str, String str2) {
        this.c = str2;
        new Thread(new RunnableC0228a(str)).start();
    }

    public abstract void s();

    public abstract void t();
}

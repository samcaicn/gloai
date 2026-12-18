package glide.w_.a.m;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.six.common.R;

/* compiled from: AppToastUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static View a;
    public static TextView b;
    public static Context c;
    public static Toast d;

    /* compiled from: AppToastUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.h(this.a, 0);
        }
    }

    /* compiled from: AppToastUtils.java */
    /* renamed from: glide.w_.a.m.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class RunnableC0239b implements Runnable {
        public final /* synthetic */ String a;

        public RunnableC0239b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.i(this.a, 0);
        }
    }

    /* compiled from: AppToastUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class c implements Runnable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.h(this.a, 1);
        }
    }

    public static void c(Context context) {
        c = context;
        View inflate = View.inflate(context, R.layout.layout_utils_toast, null);
        a = inflate;
        b = (TextView) inflate.findViewById(R.id.toast_content);
    }

    public static boolean d() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static void e(String str) {
        if (d()) {
            h(str, 1);
            return;
        }
        Activity j = glide.w_.a.b.c.i().j();
        if (j != null) {
            j.runOnUiThread(new c(str));
        }
    }

    public static void f(String str) {
        if (d()) {
            h(str, 0);
            return;
        }
        Activity j = glide.w_.a.b.c.i().j();
        if (j != null) {
            j.runOnUiThread(new a(str));
        }
    }

    public static void g(String str) {
        if (d()) {
            h(str, 0);
            return;
        }
        Activity j = glide.w_.a.b.c.i().j();
        if (j != null) {
            j.runOnUiThread(new RunnableC0239b(str));
        }
    }

    public static void h(String str, int i) {
        TextView textView = b;
        if (textView == null) {
            return;
        }
        if (d != null) {
            textView.setVisibility(8);
            d.cancel();
            d = null;
        }
        if (TextUtils.isEmpty(str)) {
            b.setVisibility(8);
            return;
        }
        b.setText(str.trim());
        b.setVisibility(0);
        Toast makeText = Toast.makeText(c, str, i);
        d = makeText;
        makeText.setGravity(17, 0, 0);
        d.setView(a);
        d.show();
    }

    public static void i(String str, int i) {
        TextView textView = b;
        if (textView == null) {
            return;
        }
        if (d != null) {
            textView.setVisibility(8);
            d.cancel();
            d = null;
        }
        if (TextUtils.isEmpty(str)) {
            b.setVisibility(8);
            return;
        }
        b.setText(str.trim());
        b.setVisibility(0);
        Toast makeText = Toast.makeText(c, str, i);
        d = makeText;
        makeText.setGravity(48, 0, glide.w_.a.m.c.i(45.0f));
        d.setView(a);
        d.show();
    }
}

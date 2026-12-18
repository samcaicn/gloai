package glide.w_.a.i.a;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import com.six.common.R;
import com.wang.avi.AVLoadingIndicatorView;
import glide.w_.a.m.b;

/* compiled from: Loading.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends ProgressDialog {
    public AVLoadingIndicatorView a;
    public TextView b;
    public Handler c;
    public final Runnable d;
    public int e;

    /* compiled from: Loading.java */
    /* renamed from: glide.w_.a.i.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class RunnableC0238a implements Runnable {
        public RunnableC0238a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.f("处理超时~");
            a.this.dismiss();
        }
    }

    public a(Context context) {
        super(context, 3);
        this.e = 10;
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        if (getWindow() != null) {
            getWindow().setDimAmount(0.0f);
            getWindow().clearFlags(2);
        }
        this.c = new Handler();
        this.d = new RunnableC0238a();
    }

    public void a() {
        if (isShowing()) {
            dismiss();
        }
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacks(this.d);
            this.c = null;
        }
    }

    public void b() {
        setCancelable(true);
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(String str) {
        this.b.setText(str);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.a.smoothToHide();
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacks(this.d);
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.pop_loading_layout);
        this.a = findViewById(R.id.avi_rhi_azx);
        this.b = (TextView) findViewById(R.id.tv_tip);
    }

    @Override // android.app.Dialog
    public void show() {
        Handler handler;
        super.show();
        this.a.smoothToShow();
        if (this.e >= 180 || (handler = this.c) == null) {
            return;
        }
        handler.removeCallbacks(this.d);
        this.c.postDelayed(this.d, this.e * 1000);
    }
}

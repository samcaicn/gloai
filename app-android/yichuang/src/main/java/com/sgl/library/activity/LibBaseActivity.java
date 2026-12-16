package com.sgl.library.activity;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class LibBaseActivity extends AppCompatActivity {
    public ProgressDialog a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements DialogInterface.OnCancelListener {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            if (this.a) {
                LibBaseActivity.this.finish();
            }
        }
    }

    public void j() {
        try {
            ProgressDialog progressDialog = this.a;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean k() {
        ProgressDialog progressDialog = this.a;
        if (progressDialog != null) {
            return progressDialog.isShowing();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l() {
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(9216);
        }
    }

    public void m(String str) {
        n(str, false, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(String str, boolean z, boolean z2, boolean z3) {
        if (k()) {
            j();
        }
        if (this.a == null) {
            this.a = new ProgressDialog(this, 3);
        }
        this.a.setCancelable(z2);
        this.a.setCanceledOnTouchOutside(z);
        this.a.setOnCancelListener(new a(z3));
        this.a.setMessage(str);
        try {
            this.a.show();
        } catch (WindowManager.BadTokenException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            if (i >= 21) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 256 | 1024);
                window.setStatusBarColor(0);
            } else {
                window.addFlags(67108864);
            }
        }
        setRequestedOrientation(1);
    }

    public void onDestroy() {
        j();
        this.a = null;
        super.onDestroy();
    }
}

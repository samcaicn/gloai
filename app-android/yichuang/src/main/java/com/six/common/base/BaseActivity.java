package com.six.common.base;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.noober.background.BackgroundLibrary;
import com.six.common.R;
import com.six.common.view.TitleBar;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import glide.w_.a.d.f;
import glide.w_.a.m.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class BaseActivity extends RxAppCompatActivity {

    /* renamed from: b, reason: collision with root package name */
    public final String f64482b = getClass().getSimpleName();

    /* renamed from: c, reason: collision with root package name */
    public Handler f64483c;

    /* renamed from: d, reason: collision with root package name */
    public Unbinder f64484d;

    /* renamed from: e, reason: collision with root package name */
    public TitleBar f64485e;

    /* renamed from: f, reason: collision with root package name */
    public glide.w_.a.i.a.a f64486f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TitleBar.a {
        public a() {
        }

        @Override // com.six.common.view.TitleBar.a
        public void a() {
            BaseActivity.this.E();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f64488a;

        public b(String str) {
            this.f64488a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseActivity.this.isFinishing()) {
                return;
            }
            if (!BaseActivity.this.f64486f.isShowing()) {
                BaseActivity.this.f64486f.show();
            }
            BaseActivity.this.f64486f.d(this.f64488a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseActivity.this.f64486f.isShowing()) {
                BaseActivity.this.f64486f.dismiss();
            }
        }
    }

    public void A() {
        glide.w_.a.j.c.j(this);
    }

    public void B() {
        C("正在处理请稍后...");
    }

    public void C(String str) {
        m().post(new b(str));
    }

    public void D(String str) {
        if (isFinishing()) {
            return;
        }
        glide.w_.a.m.b.f(str);
    }

    public void E() {
        finish();
    }

    @Override // com.volcengine.zeus.activity.GeneratePluginActivity, android.app.Activity
    public void finish() {
        if (isFinishing()) {
            return;
        }
        super.finish();
        glide.w_.a.b.c.i().d(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        Configuration configuration = new Configuration();
        configuration.setToDefaults();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return resources;
    }

    public <T> glide.z_.a.b<T> k() {
        return j();
    }

    public BaseActivity l() {
        return this;
    }

    public Handler m() {
        if (this.f64483c == null) {
            this.f64483c = new Handler(Looper.getMainLooper());
        }
        return this.f64483c;
    }

    public abstract int n();

    public void o() {
        m().post(new c());
    }

    @Override // androidx.fragment.app.FragmentActivity, com.volcengine.zeus.activity.GeneratePluginActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1122) {
            q.a.a.c.c().l(new f(i3, intent));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity, com.volcengine.zeus.activity.GeneratePluginActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        View findViewById;
        BackgroundLibrary.inject(this);
        super.onCreate(bundle);
        if (!getClass().getName().equals("com.luxin.yichuang.kefu.KefuWebviewActivity")) {
            glide.w_.a.j.c.o(this);
        }
        glide.w_.a.j.c.k(this);
        setRequestedOrientation(1);
        glide.w_.a.b.c.i().a(this);
        Intent intent = getIntent();
        if (intent != null) {
            v(intent);
        }
        if (r() && !q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        if (n() != 0) {
            if (s()) {
                h.b(this, 360.0f, 0, 0);
            }
            setContentView(n());
            this.f64486f = new glide.w_.a.i.a.a(this);
            this.f64484d = ButterKnife.bind(this);
            this.f64485e = (TitleBar) findViewById(R.id.title_bar);
            q();
            p();
            TitleBar titleBar = this.f64485e;
            if (titleBar != null && titleBar.getOnBackListener() == null) {
                this.f64485e.setOnBackListener(new a());
            }
            if (Build.VERSION.SDK_INT < 19 || (findViewById = findViewById(R.id.view_state_bar_bg)) == null) {
                return;
            }
            findViewById.getLayoutParams().height = glide.w_.a.m.c.z();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.volcengine.zeus.activity.GeneratePluginActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.b.c.i().d(this);
        Handler handler = this.f64483c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f64483c = null;
        }
        Unbinder unbinder = this.f64484d;
        if (unbinder != null) {
            unbinder.unbind();
        }
        if (r() && q.a.a.c.c().j(this)) {
            q.a.a.c.c().r(this);
        }
        glide.w_.a.i.a.a aVar = this.f64486f;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, com.volcengine.zeus.activity.GeneratePluginActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, com.volcengine.zeus.activity.GeneratePluginActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        q.a.a.c.c().l(new glide.w_.a.d.c());
    }

    public abstract void p();

    public abstract void q();

    public boolean r() {
        return false;
    }

    public boolean s() {
        return false;
    }

    public void t() {
        this.f64486f.b();
    }

    public void u() {
    }

    public void v(Intent intent) {
    }

    public void w() {
    }

    public void x() {
    }

    public void y(int i2) {
        glide.w_.a.i.a.a aVar = this.f64486f;
        if (aVar != null) {
            aVar.c(i2);
        }
    }

    public void z() {
        glide.w_.a.j.c.k(this);
    }
}

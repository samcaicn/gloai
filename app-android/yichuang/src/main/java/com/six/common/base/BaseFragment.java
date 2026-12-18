package com.six.common.base;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.six.common.R;
import com.trello.rxlifecycle2.components.support.RxFragment;
import glide.w_.a.b.c;
import glide.z_.a.b;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class BaseFragment extends RxFragment {
    public Handler b;
    public Unbinder c;
    public BaseActivity d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f307f;

    public <T> b<T> b() {
        return a();
    }

    public Handler c() {
        if (this.b == null) {
            this.b = new Handler(Looper.getMainLooper());
        }
        return this.b;
    }

    public abstract int d();

    public BaseActivity e() {
        BaseActivity baseActivity = this.d;
        return baseActivity == null ? (BaseActivity) c.i().j() : baseActivity;
    }

    public void f() {
        BaseActivity baseActivity = this.d;
        if (baseActivity != null) {
            baseActivity.o();
            return;
        }
        Object j = c.i().j();
        if (j instanceof BaseActivity) {
            ((BaseActivity) j).o();
        }
    }

    public abstract void g();

    public abstract void h(View view);

    public boolean i() {
        return false;
    }

    public void j() {
        BaseActivity baseActivity = this.d;
        if (baseActivity != null) {
            baseActivity.t();
        }
    }

    public void k(Bundle bundle) {
    }

    public void l(int i) {
        BaseActivity baseActivity = this.d;
        if (baseActivity != null) {
            baseActivity.y(i);
        }
    }

    public void m() {
        BaseActivity baseActivity = this.d;
        if (baseActivity != null) {
            baseActivity.B();
        }
    }

    public void n(String str) {
        BaseActivity baseActivity = this.d;
        if (baseActivity != null) {
            baseActivity.C(str);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    @l
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() instanceof BaseActivity) {
            this.d = getActivity();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            k(arguments);
        }
        if (!i() || q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.f307f == null) {
            this.f307f = layoutInflater.inflate(d(), viewGroup, false);
        }
        View view = this.f307f;
        if (view != null) {
            this.c = ButterKnife.bind(this, view);
            if (Build.VERSION.SDK_INT >= 19) {
                View findViewById = this.f307f.findViewById(R.id.view_state_bar_bg);
                this.e = findViewById;
                if (findViewById != null) {
                    findViewById.getLayoutParams().height = glide.w_.a.m.c.z();
                }
            }
        }
        return this.f307f;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        this.d = null;
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.b = null;
        }
        Unbinder unbinder = this.c;
        if (unbinder != null) {
            unbinder.unbind();
        }
        if (i() && q.a.a.c.c().j(this)) {
            q.a.a.c.c().r(this);
        }
        this.f307f = null;
        super.onDestroy();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        h(view);
        g();
    }
}

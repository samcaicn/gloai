package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfMainActivity_ViewBinding implements Unbinder {
    public ZtBfMainActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfMainActivity a;

        public a(ZtBfMainActivity_ViewBinding ztBfMainActivity_ViewBinding, ZtBfMainActivity ztBfMainActivity) {
            this.a = ztBfMainActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfMainActivity a;

        public b(ZtBfMainActivity_ViewBinding ztBfMainActivity_ViewBinding, ZtBfMainActivity ztBfMainActivity) {
            this.a = ztBfMainActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfMainActivity a;

        public c(ZtBfMainActivity_ViewBinding ztBfMainActivity_ViewBinding, ZtBfMainActivity ztBfMainActivity) {
            this.a = ztBfMainActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ZtBfMainActivity_ViewBinding(ZtBfMainActivity ztBfMainActivity, View view) {
        this.a = ztBfMainActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_help, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ztBfMainActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.fl_zt_dao_chu, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ztBfMainActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_zt_dao_ru, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ztBfMainActivity));
    }

    @CallSuper
    public void unbind() {
        if (this.a == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

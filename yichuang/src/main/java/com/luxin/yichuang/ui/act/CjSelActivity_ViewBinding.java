package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CjSelActivity_ViewBinding implements Unbinder {
    public CjSelActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ CjSelActivity a;

        public a(CjSelActivity_ViewBinding cjSelActivity_ViewBinding, CjSelActivity cjSelActivity) {
            this.a = cjSelActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ CjSelActivity a;

        public b(CjSelActivity_ViewBinding cjSelActivity_ViewBinding, CjSelActivity cjSelActivity) {
            this.a = cjSelActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public CjSelActivity_ViewBinding(CjSelActivity cjSelActivity, View view) {
        this.a = cjSelActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_gl, "field 'tvGl' and method 'onClick'");
        cjSelActivity.tvGl = (TextView) Utils.castView(findRequiredView, R.id.tv_gl, "field 'tvGl'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, cjSelActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_del, "field 'tvDel' and method 'onClick'");
        cjSelActivity.tvDel = (TextView) Utils.castView(findRequiredView2, R.id.tv_del, "field 'tvDel'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, cjSelActivity));
        cjSelActivity.rvCj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_cj, "field 'rvCj'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        CjSelActivity cjSelActivity = this.a;
        if (cjSelActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        cjSelActivity.tvGl = null;
        cjSelActivity.tvDel = null;
        cjSelActivity.rvCj = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

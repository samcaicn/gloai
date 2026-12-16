package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfDaoChuSelActivity_ViewBinding implements Unbinder {
    public ZtBfDaoChuSelActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfDaoChuSelActivity a;

        public a(ZtBfDaoChuSelActivity_ViewBinding ztBfDaoChuSelActivity_ViewBinding, ZtBfDaoChuSelActivity ztBfDaoChuSelActivity) {
            this.a = ztBfDaoChuSelActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfDaoChuSelActivity a;

        public b(ZtBfDaoChuSelActivity_ViewBinding ztBfDaoChuSelActivity_ViewBinding, ZtBfDaoChuSelActivity ztBfDaoChuSelActivity) {
            this.a = ztBfDaoChuSelActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfDaoChuSelActivity a;

        public c(ZtBfDaoChuSelActivity_ViewBinding ztBfDaoChuSelActivity_ViewBinding, ZtBfDaoChuSelActivity ztBfDaoChuSelActivity) {
            this.a = ztBfDaoChuSelActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ZtBfDaoChuSelActivity_ViewBinding(ZtBfDaoChuSelActivity ztBfDaoChuSelActivity, View view) {
        this.a = ztBfDaoChuSelActivity;
        ztBfDaoChuSelActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        ztBfDaoChuSelActivity.ivCheckbox = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_checkbox, "field 'ivCheckbox'", ImageView.class);
        ztBfDaoChuSelActivity.tvSelNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sel_num, "field 'tvSelNum'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_checkbox, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ztBfDaoChuSelActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_go, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ztBfDaoChuSelActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_me_bf, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ztBfDaoChuSelActivity));
    }

    @CallSuper
    public void unbind() {
        ZtBfDaoChuSelActivity ztBfDaoChuSelActivity = this.a;
        if (ztBfDaoChuSelActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ztBfDaoChuSelActivity.recyclerView = null;
        ztBfDaoChuSelActivity.ivCheckbox = null;
        ztBfDaoChuSelActivity.tvSelNum = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

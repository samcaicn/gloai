package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScOpenFragment_ViewBinding implements Unbinder {
    public TdScOpenFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TdScOpenFragment a;

        public a(TdScOpenFragment_ViewBinding tdScOpenFragment_ViewBinding, TdScOpenFragment tdScOpenFragment) {
            this.a = tdScOpenFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TdScOpenFragment_ViewBinding(TdScOpenFragment tdScOpenFragment, View view) {
        this.a = tdScOpenFragment;
        tdScOpenFragment.flOpenOtherType = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_open_other_type, "field 'flOpenOtherType'", FrameLayout.class);
        tdScOpenFragment.tvTdScType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_type, "field 'tvTdScType'", TextView.class);
        tdScOpenFragment.tvCanUpZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_can_up_zt_num, "field 'tvCanUpZtNum'", TextView.class);
        tdScOpenFragment.tvCanUpZtSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_can_up_zt_size, "field 'tvCanUpZtSize'", TextView.class);
        tdScOpenFragment.tvTdScTimeOut = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_time_out, "field 'tvTdScTimeOut'", TextView.class);
        tdScOpenFragment.tvXy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xy, "field 'tvXy'", TextView.class);
        tdScOpenFragment.rvOpenType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_open_type, "field 'rvOpenType'", RecyclerView.class);
        tdScOpenFragment.checkbox = (CheckBox) Utils.findRequiredViewAsType(view, 2131361977, "field 'checkbox'", CheckBox.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_open, "field 'tvOpen' and method 'onClick'");
        tdScOpenFragment.tvOpen = (TextView) Utils.castView(findRequiredView, R.id.tv_open, "field 'tvOpen'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tdScOpenFragment));
    }

    @CallSuper
    public void unbind() {
        TdScOpenFragment tdScOpenFragment = this.a;
        if (tdScOpenFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tdScOpenFragment.flOpenOtherType = null;
        tdScOpenFragment.tvTdScType = null;
        tdScOpenFragment.tvCanUpZtNum = null;
        tdScOpenFragment.tvCanUpZtSize = null;
        tdScOpenFragment.tvTdScTimeOut = null;
        tdScOpenFragment.tvXy = null;
        tdScOpenFragment.rvOpenType = null;
        tdScOpenFragment.checkbox = null;
        tdScOpenFragment.tvOpen = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

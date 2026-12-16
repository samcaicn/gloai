package com.luxin.yichuang.ui.act;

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
public class YpOpenActivity_ViewBinding implements Unbinder {
    public YpOpenActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YpOpenActivity a;

        public a(YpOpenActivity_ViewBinding ypOpenActivity_ViewBinding, YpOpenActivity ypOpenActivity) {
            this.a = ypOpenActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YpOpenActivity_ViewBinding(YpOpenActivity ypOpenActivity, View view) {
        this.a = ypOpenActivity;
        ypOpenActivity.flOpenOtherType = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_open_other_type, "field 'flOpenOtherType'", FrameLayout.class);
        ypOpenActivity.tvTdScType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_type, "field 'tvTdScType'", TextView.class);
        ypOpenActivity.tvCanUpZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_can_up_zt_num, "field 'tvCanUpZtNum'", TextView.class);
        ypOpenActivity.tvCanUpZtSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_can_up_zt_size, "field 'tvCanUpZtSize'", TextView.class);
        ypOpenActivity.tvTdScTimeOut = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_time_out, "field 'tvTdScTimeOut'", TextView.class);
        ypOpenActivity.tvXy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xy, "field 'tvXy'", TextView.class);
        ypOpenActivity.rvOpenType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_open_type, "field 'rvOpenType'", RecyclerView.class);
        ypOpenActivity.checkbox = (CheckBox) Utils.findRequiredViewAsType(view, 2131361977, "field 'checkbox'", CheckBox.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_open, "field 'tvOpen' and method 'onClick'");
        ypOpenActivity.tvOpen = (TextView) Utils.castView(findRequiredView, R.id.tv_open, "field 'tvOpen'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ypOpenActivity));
    }

    @CallSuper
    public void unbind() {
        YpOpenActivity ypOpenActivity = this.a;
        if (ypOpenActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ypOpenActivity.flOpenOtherType = null;
        ypOpenActivity.tvTdScType = null;
        ypOpenActivity.tvCanUpZtNum = null;
        ypOpenActivity.tvCanUpZtSize = null;
        ypOpenActivity.tvTdScTimeOut = null;
        ypOpenActivity.tvXy = null;
        ypOpenActivity.rvOpenType = null;
        ypOpenActivity.checkbox = null;
        ypOpenActivity.tvOpen = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

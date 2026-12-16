package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfDaoChuActivity_ViewBinding implements Unbinder {
    public ZtBfDaoChuActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfDaoChuActivity a;

        public a(ZtBfDaoChuActivity_ViewBinding ztBfDaoChuActivity_ViewBinding, ZtBfDaoChuActivity ztBfDaoChuActivity) {
            this.a = ztBfDaoChuActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfDaoChuActivity a;

        public b(ZtBfDaoChuActivity_ViewBinding ztBfDaoChuActivity_ViewBinding, ZtBfDaoChuActivity ztBfDaoChuActivity) {
            this.a = ztBfDaoChuActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfDaoChuActivity a;

        public c(ZtBfDaoChuActivity_ViewBinding ztBfDaoChuActivity_ViewBinding, ZtBfDaoChuActivity ztBfDaoChuActivity) {
            this.a = ztBfDaoChuActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfDaoChuActivity a;

        public d(ZtBfDaoChuActivity_ViewBinding ztBfDaoChuActivity_ViewBinding, ZtBfDaoChuActivity ztBfDaoChuActivity) {
            this.a = ztBfDaoChuActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ZtBfDaoChuActivity_ViewBinding(ZtBfDaoChuActivity ztBfDaoChuActivity, View view) {
        this.a = ztBfDaoChuActivity;
        ztBfDaoChuActivity.llZtBfIng = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_zt_bf_ing, "field 'llZtBfIng'", LinearLayout.class);
        ztBfDaoChuActivity.ivBfIng1 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_bf_ing1, "field 'ivBfIng1'", ImageView.class);
        ztBfDaoChuActivity.flBfIng2 = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_bf_ing2, "field 'flBfIng2'", FrameLayout.class);
        ztBfDaoChuActivity.ivBfIng2 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_bf_ing2, "field 'ivBfIng2'", ImageView.class);
        ztBfDaoChuActivity.tvBfProgress = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bf_progress, "field 'tvBfProgress'", TextView.class);
        ztBfDaoChuActivity.tvBfIngTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bf_ing_tip, "field 'tvBfIngTip'", TextView.class);
        ztBfDaoChuActivity.tvZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_zt_num, "field 'tvZtNum'", TextView.class);
        ztBfDaoChuActivity.tvZtSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_zt_size, "field 'tvZtSize'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_start_bf, "field 'tvStartBf' and method 'onClick'");
        ztBfDaoChuActivity.tvStartBf = (TextView) Utils.castView(findRequiredView, R.id.tv_start_bf, "field 'tvStartBf'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ztBfDaoChuActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_cancel_bf, "field 'tvCancelBf' and method 'onClick'");
        ztBfDaoChuActivity.tvCancelBf = (TextView) Utils.castView(findRequiredView2, R.id.tv_cancel_bf, "field 'tvCancelBf'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ztBfDaoChuActivity));
        ztBfDaoChuActivity.llBfFail = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_bf_fail, "field 'llBfFail'", LinearLayout.class);
        ztBfDaoChuActivity.llBfSuccess = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_bf_success, "field 'llBfSuccess'", LinearLayout.class);
        ztBfDaoChuActivity.tvBfFileName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bf_file_name, "field 'tvBfFileName'", TextView.class);
        ztBfDaoChuActivity.tvBfFilePath = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bf_file_path, "field 'tvBfFilePath'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_again_bf, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ztBfDaoChuActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.fl_bf_copy_path, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, ztBfDaoChuActivity));
    }

    @CallSuper
    public void unbind() {
        ZtBfDaoChuActivity ztBfDaoChuActivity = this.a;
        if (ztBfDaoChuActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ztBfDaoChuActivity.llZtBfIng = null;
        ztBfDaoChuActivity.ivBfIng1 = null;
        ztBfDaoChuActivity.flBfIng2 = null;
        ztBfDaoChuActivity.ivBfIng2 = null;
        ztBfDaoChuActivity.tvBfProgress = null;
        ztBfDaoChuActivity.tvBfIngTip = null;
        ztBfDaoChuActivity.tvZtNum = null;
        ztBfDaoChuActivity.tvZtSize = null;
        ztBfDaoChuActivity.tvStartBf = null;
        ztBfDaoChuActivity.tvCancelBf = null;
        ztBfDaoChuActivity.llBfFail = null;
        ztBfDaoChuActivity.llBfSuccess = null;
        ztBfDaoChuActivity.tvBfFileName = null;
        ztBfDaoChuActivity.tvBfFilePath = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
    }
}

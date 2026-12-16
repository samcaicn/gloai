package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SetGcActivity_ViewBinding implements Unbinder {
    public SetGcActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SetGcActivity a;

        public a(SetGcActivity_ViewBinding setGcActivity_ViewBinding, SetGcActivity setGcActivity) {
            this.a = setGcActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SetGcActivity a;

        public b(SetGcActivity_ViewBinding setGcActivity_ViewBinding, SetGcActivity setGcActivity) {
            this.a = setGcActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SetGcActivity a;

        public c(SetGcActivity_ViewBinding setGcActivity_ViewBinding, SetGcActivity setGcActivity) {
            this.a = setGcActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SetGcActivity a;

        public d(SetGcActivity_ViewBinding setGcActivity_ViewBinding, SetGcActivity setGcActivity) {
            this.a = setGcActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SetGcActivity_ViewBinding(SetGcActivity setGcActivity, View view) {
        this.a = setGcActivity;
        setGcActivity.etSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.et_search, "field 'etSearch'", EditText.class);
        setGcActivity.tvNoDataTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_no_data_tip, "field 'tvNoDataTip'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_zt_gc, "field 'tvZtGc' and method 'onClick'");
        setGcActivity.tvZtGc = (TextView) Utils.castView(findRequiredView, R.id.tv_zt_gc, "field 'tvZtGc'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, setGcActivity));
        setGcActivity.llNoData = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_no_data, "field 'llNoData'", LinearLayout.class);
        setGcActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        setGcActivity.llSsGc = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_ss_gc, "field 'llSsGc'", LinearLayout.class);
        setGcActivity.editGc = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_gc, "field 'editGc'", EditText.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_gc_copy, "field 'ivGcCopy' and method 'onClick'");
        setGcActivity.ivGcCopy = (ImageView) Utils.castView(findRequiredView2, R.id.iv_gc_copy, "field 'ivGcCopy'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, setGcActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_complete, "field 'tvComplete' and method 'onClick'");
        setGcActivity.tvComplete = (TextView) Utils.castView(findRequiredView3, R.id.tv_complete, "field 'tvComplete'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, setGcActivity));
        setGcActivity.llZtGc = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_zt_gc, "field 'llZtGc'", LinearLayout.class);
        setGcActivity.flSsTip = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_ss_tip, "field 'flSsTip'", FrameLayout.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_search, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, setGcActivity));
    }

    @CallSuper
    public void unbind() {
        SetGcActivity setGcActivity = this.a;
        if (setGcActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        setGcActivity.etSearch = null;
        setGcActivity.tvNoDataTip = null;
        setGcActivity.tvZtGc = null;
        setGcActivity.llNoData = null;
        setGcActivity.recyclerView = null;
        setGcActivity.llSsGc = null;
        setGcActivity.editGc = null;
        setGcActivity.ivGcCopy = null;
        setGcActivity.tvComplete = null;
        setGcActivity.llZtGc = null;
        setGcActivity.flSsTip = null;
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

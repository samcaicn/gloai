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
public class PendantBatchClassifyActivity_ViewBinding implements Unbinder {
    public PendantBatchClassifyActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f120f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PendantBatchClassifyActivity a;

        public a(PendantBatchClassifyActivity_ViewBinding pendantBatchClassifyActivity_ViewBinding, PendantBatchClassifyActivity pendantBatchClassifyActivity) {
            this.a = pendantBatchClassifyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PendantBatchClassifyActivity a;

        public b(PendantBatchClassifyActivity_ViewBinding pendantBatchClassifyActivity_ViewBinding, PendantBatchClassifyActivity pendantBatchClassifyActivity) {
            this.a = pendantBatchClassifyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PendantBatchClassifyActivity a;

        public c(PendantBatchClassifyActivity_ViewBinding pendantBatchClassifyActivity_ViewBinding, PendantBatchClassifyActivity pendantBatchClassifyActivity) {
            this.a = pendantBatchClassifyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ PendantBatchClassifyActivity a;

        public d(PendantBatchClassifyActivity_ViewBinding pendantBatchClassifyActivity_ViewBinding, PendantBatchClassifyActivity pendantBatchClassifyActivity) {
            this.a = pendantBatchClassifyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ PendantBatchClassifyActivity a;

        public e(PendantBatchClassifyActivity_ViewBinding pendantBatchClassifyActivity_ViewBinding, PendantBatchClassifyActivity pendantBatchClassifyActivity) {
            this.a = pendantBatchClassifyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PendantBatchClassifyActivity_ViewBinding(PendantBatchClassifyActivity pendantBatchClassifyActivity, View view) {
        this.a = pendantBatchClassifyActivity;
        pendantBatchClassifyActivity.rvClassify = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_classify, "field 'rvClassify'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131362730, "field 'ivSelect' and method 'onClick'");
        pendantBatchClassifyActivity.ivSelect = (ImageView) Utils.castView(findRequiredView, 2131362730, "field 'ivSelect'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, pendantBatchClassifyActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_all_select, "field 'tvAllSelect' and method 'onClick'");
        pendantBatchClassifyActivity.tvAllSelect = (TextView) Utils.castView(findRequiredView2, R.id.tv_all_select, "field 'tvAllSelect'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, pendantBatchClassifyActivity));
        pendantBatchClassifyActivity.rvPendant = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_pendant, "field 'rvPendant'", RecyclerView.class);
        pendantBatchClassifyActivity.tvMovetoDesc = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_moveto_desc, "field 'tvMovetoDesc'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_btn_ok, "field 'tvBtnOk' and method 'onClick'");
        pendantBatchClassifyActivity.tvBtnOk = (TextView) Utils.castView(findRequiredView3, R.id.tv_btn_ok, "field 'tvBtnOk'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, pendantBatchClassifyActivity));
        pendantBatchClassifyActivity.tvGjOrTzText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gj_or_tz_text, "field 'tvGjOrTzText'", TextView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.fl_btn_create_classify, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, pendantBatchClassifyActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_btn_manager, "method 'onClick'");
        this.f120f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, pendantBatchClassifyActivity));
    }

    @CallSuper
    public void unbind() {
        PendantBatchClassifyActivity pendantBatchClassifyActivity = this.a;
        if (pendantBatchClassifyActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantBatchClassifyActivity.rvClassify = null;
        pendantBatchClassifyActivity.ivSelect = null;
        pendantBatchClassifyActivity.tvAllSelect = null;
        pendantBatchClassifyActivity.rvPendant = null;
        pendantBatchClassifyActivity.tvMovetoDesc = null;
        pendantBatchClassifyActivity.tvBtnOk = null;
        pendantBatchClassifyActivity.tvGjOrTzText = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f120f.setOnClickListener(null);
        this.f120f = null;
    }
}

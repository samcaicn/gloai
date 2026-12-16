package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShouQuanFragment_ViewBinding implements Unbinder {
    public ShouQuanFragment a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ShouQuanFragment a;

        public a(ShouQuanFragment_ViewBinding shouQuanFragment_ViewBinding, ShouQuanFragment shouQuanFragment) {
            this.a = shouQuanFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ShouQuanFragment a;

        public b(ShouQuanFragment_ViewBinding shouQuanFragment_ViewBinding, ShouQuanFragment shouQuanFragment) {
            this.a = shouQuanFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ShouQuanFragment a;

        public c(ShouQuanFragment_ViewBinding shouQuanFragment_ViewBinding, ShouQuanFragment shouQuanFragment) {
            this.a = shouQuanFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ShouQuanFragment a;

        public d(ShouQuanFragment_ViewBinding shouQuanFragment_ViewBinding, ShouQuanFragment shouQuanFragment) {
            this.a = shouQuanFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ShouQuanFragment_ViewBinding(ShouQuanFragment shouQuanFragment, View view) {
        this.a = shouQuanFragment;
        shouQuanFragment.rvShouQuanUser = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_shou_quan_user, "field 'rvShouQuanUser'", RecyclerView.class);
        shouQuanFragment.svNoData = (NestedScrollView) Utils.findRequiredViewAsType(view, R.id.sv_no_data, "field 'svNoData'", NestedScrollView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_look_help, "field 'tvLookHelp' and method 'onClick'");
        shouQuanFragment.tvLookHelp = (TextView) Utils.castView(findRequiredView, R.id.tv_look_help, "field 'tvLookHelp'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, shouQuanFragment));
        shouQuanFragment.llBottom = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_bottom, "field 'llBottom'", LinearLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_auth_help, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, shouQuanFragment));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_auth_down_help, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, shouQuanFragment));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_add_shou_quan_user, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, shouQuanFragment));
    }

    @CallSuper
    public void unbind() {
        ShouQuanFragment shouQuanFragment = this.a;
        if (shouQuanFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shouQuanFragment.rvShouQuanUser = null;
        shouQuanFragment.svNoData = null;
        shouQuanFragment.tvLookHelp = null;
        shouQuanFragment.llBottom = null;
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

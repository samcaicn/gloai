package com.luxin.yichuang.ui.act;

import android.view.View;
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
import com.google.android.material.appbar.AppBarLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseCjDetailsActivity_ViewBinding implements Unbinder {
    public UseCjDetailsActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f145f;
    public View g;
    public View h;
    public View i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjDetailsActivity a;

        public a(UseCjDetailsActivity_ViewBinding useCjDetailsActivity_ViewBinding, UseCjDetailsActivity useCjDetailsActivity) {
            this.a = useCjDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjDetailsActivity a;

        public b(UseCjDetailsActivity_ViewBinding useCjDetailsActivity_ViewBinding, UseCjDetailsActivity useCjDetailsActivity) {
            this.a = useCjDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjDetailsActivity a;

        public c(UseCjDetailsActivity_ViewBinding useCjDetailsActivity_ViewBinding, UseCjDetailsActivity useCjDetailsActivity) {
            this.a = useCjDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjDetailsActivity a;

        public d(UseCjDetailsActivity_ViewBinding useCjDetailsActivity_ViewBinding, UseCjDetailsActivity useCjDetailsActivity) {
            this.a = useCjDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjDetailsActivity a;

        public e(UseCjDetailsActivity_ViewBinding useCjDetailsActivity_ViewBinding, UseCjDetailsActivity useCjDetailsActivity) {
            this.a = useCjDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjDetailsActivity a;

        public f(UseCjDetailsActivity_ViewBinding useCjDetailsActivity_ViewBinding, UseCjDetailsActivity useCjDetailsActivity) {
            this.a = useCjDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjDetailsActivity a;

        public g(UseCjDetailsActivity_ViewBinding useCjDetailsActivity_ViewBinding, UseCjDetailsActivity useCjDetailsActivity) {
            this.a = useCjDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjDetailsActivity a;

        public h(UseCjDetailsActivity_ViewBinding useCjDetailsActivity_ViewBinding, UseCjDetailsActivity useCjDetailsActivity) {
            this.a = useCjDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public UseCjDetailsActivity_ViewBinding(UseCjDetailsActivity useCjDetailsActivity, View view) {
        this.a = useCjDetailsActivity;
        useCjDetailsActivity.appBarLayout = (AppBarLayout) Utils.findRequiredViewAsType(view, R.id.app_bar_layout, "field 'appBarLayout'", AppBarLayout.class);
        useCjDetailsActivity.iv_top_cover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_top_cover, "field 'iv_top_cover'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.fl_top_video_root, "field 'fl_top_video_root' and method 'onClick'");
        useCjDetailsActivity.fl_top_video_root = (FrameLayout) Utils.castView(findRequiredView, R.id.fl_top_video_root, "field 'fl_top_video_root'", FrameLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, useCjDetailsActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'iv_play_or_stop' and method 'onClick'");
        useCjDetailsActivity.iv_play_or_stop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'iv_play_or_stop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, useCjDetailsActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_qp, "field 'iv_qp' and method 'onClick'");
        useCjDetailsActivity.iv_qp = (ImageView) Utils.castView(findRequiredView3, R.id.iv_qp, "field 'iv_qp'", ImageView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, useCjDetailsActivity));
        useCjDetailsActivity.tv_title = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tv_title'", TextView.class);
        useCjDetailsActivity.rv_tag = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tag, "field 'rv_tag'", RecyclerView.class);
        useCjDetailsActivity.ll_cj_js = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_cj_js, "field 'll_cj_js'", LinearLayout.class);
        useCjDetailsActivity.tv_cj_js = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cj_js, "field 'tv_cj_js'", TextView.class);
        useCjDetailsActivity.tv_cj_js_content = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cj_js_content, "field 'tv_cj_js_content'", TextView.class);
        useCjDetailsActivity.ll_sh_rq = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_sh_rq, "field 'll_sh_rq'", LinearLayout.class);
        useCjDetailsActivity.tv_sh_rq = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sh_rq, "field 'tv_sh_rq'", TextView.class);
        useCjDetailsActivity.tv_sh_rq_content = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sh_rq_content, "field 'tv_sh_rq_content'", TextView.class);
        useCjDetailsActivity.ll_al = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_al, "field 'll_al'", LinearLayout.class);
        useCjDetailsActivity.tv_al = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_al, "field 'tv_al'", TextView.class);
        useCjDetailsActivity.rv_al = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_al, "field 'rv_al'", RecyclerView.class);
        useCjDetailsActivity.ll_sj_gn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_sj_gn, "field 'll_sj_gn'", LinearLayout.class);
        useCjDetailsActivity.tv_sj_gn = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sj_gn, "field 'tv_sj_gn'", TextView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_skip_vip, "field 'tv_skip_vip' and method 'onClick'");
        useCjDetailsActivity.tv_skip_vip = (TextView) Utils.castView(findRequiredView4, R.id.tv_skip_vip, "field 'tv_skip_vip'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, useCjDetailsActivity));
        useCjDetailsActivity.iv_sj_gn = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sj_gn, "field 'iv_sj_gn'", ImageView.class);
        useCjDetailsActivity.ll_rh_dj = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_rh_dj, "field 'll_rh_dj'", LinearLayout.class);
        useCjDetailsActivity.tv_rh_dj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_rh_dj, "field 'tv_rh_dj'", TextView.class);
        useCjDetailsActivity.ll_xg_jc = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_xg_jc, "field 'll_xg_jc'", LinearLayout.class);
        useCjDetailsActivity.tv_xg_jc = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xg_jc, "field 'tv_xg_jc'", TextView.class);
        useCjDetailsActivity.rv_xg_jc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_xg_jc, "field 'rv_xg_jc'", RecyclerView.class);
        useCjDetailsActivity.ll_zb_hs = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_zb_hs, "field 'll_zb_hs'", LinearLayout.class);
        useCjDetailsActivity.tv_zb_hs = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_zb_hs, "field 'tv_zb_hs'", TextView.class);
        useCjDetailsActivity.tv_zb_hs_content = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_zb_hs_content, "field 'tv_zb_hs_content'", TextView.class);
        useCjDetailsActivity.ll_pt_zt = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_pt_zt, "field 'll_pt_zt'", LinearLayout.class);
        useCjDetailsActivity.tv_pt_zt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pt_zt, "field 'tv_pt_zt'", TextView.class);
        useCjDetailsActivity.rv_pt_zt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_pt_zt, "field 'rv_pt_zt'", RecyclerView.class);
        useCjDetailsActivity.tv_vip_wa = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_wa, "field 'tv_vip_wa'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_vip_skip, "field 'tv_vip_skip' and method 'onClick'");
        useCjDetailsActivity.tv_vip_skip = (TextView) Utils.castView(findRequiredView5, R.id.tv_vip_skip, "field 'tv_vip_skip'", TextView.class);
        this.f145f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, useCjDetailsActivity));
        View findRequiredView6 = Utils.findRequiredView(view, 2131362368, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, useCjDetailsActivity));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.ll_rh_dj_jc, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, useCjDetailsActivity));
        View findRequiredView8 = Utils.findRequiredView(view, R.id.tv_zb_hs_skip, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, useCjDetailsActivity));
    }

    @CallSuper
    public void unbind() {
        UseCjDetailsActivity useCjDetailsActivity = this.a;
        if (useCjDetailsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        useCjDetailsActivity.appBarLayout = null;
        useCjDetailsActivity.iv_top_cover = null;
        useCjDetailsActivity.fl_top_video_root = null;
        useCjDetailsActivity.iv_play_or_stop = null;
        useCjDetailsActivity.iv_qp = null;
        useCjDetailsActivity.tv_title = null;
        useCjDetailsActivity.rv_tag = null;
        useCjDetailsActivity.ll_cj_js = null;
        useCjDetailsActivity.tv_cj_js = null;
        useCjDetailsActivity.tv_cj_js_content = null;
        useCjDetailsActivity.ll_sh_rq = null;
        useCjDetailsActivity.tv_sh_rq = null;
        useCjDetailsActivity.tv_sh_rq_content = null;
        useCjDetailsActivity.ll_al = null;
        useCjDetailsActivity.tv_al = null;
        useCjDetailsActivity.rv_al = null;
        useCjDetailsActivity.ll_sj_gn = null;
        useCjDetailsActivity.tv_sj_gn = null;
        useCjDetailsActivity.tv_skip_vip = null;
        useCjDetailsActivity.iv_sj_gn = null;
        useCjDetailsActivity.ll_rh_dj = null;
        useCjDetailsActivity.tv_rh_dj = null;
        useCjDetailsActivity.ll_xg_jc = null;
        useCjDetailsActivity.tv_xg_jc = null;
        useCjDetailsActivity.rv_xg_jc = null;
        useCjDetailsActivity.ll_zb_hs = null;
        useCjDetailsActivity.tv_zb_hs = null;
        useCjDetailsActivity.tv_zb_hs_content = null;
        useCjDetailsActivity.ll_pt_zt = null;
        useCjDetailsActivity.tv_pt_zt = null;
        useCjDetailsActivity.rv_pt_zt = null;
        useCjDetailsActivity.tv_vip_wa = null;
        useCjDetailsActivity.tv_vip_skip = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f145f.setOnClickListener(null);
        this.f145f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
    }
}

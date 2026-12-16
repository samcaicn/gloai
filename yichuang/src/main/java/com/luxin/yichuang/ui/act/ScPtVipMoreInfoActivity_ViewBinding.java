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
public class ScPtVipMoreInfoActivity_ViewBinding implements Unbinder {
    public ScPtVipMoreInfoActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f128f;
    public View g;
    public View h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipMoreInfoActivity a;

        public a(ScPtVipMoreInfoActivity_ViewBinding scPtVipMoreInfoActivity_ViewBinding, ScPtVipMoreInfoActivity scPtVipMoreInfoActivity) {
            this.a = scPtVipMoreInfoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipMoreInfoActivity a;

        public b(ScPtVipMoreInfoActivity_ViewBinding scPtVipMoreInfoActivity_ViewBinding, ScPtVipMoreInfoActivity scPtVipMoreInfoActivity) {
            this.a = scPtVipMoreInfoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipMoreInfoActivity a;

        public c(ScPtVipMoreInfoActivity_ViewBinding scPtVipMoreInfoActivity_ViewBinding, ScPtVipMoreInfoActivity scPtVipMoreInfoActivity) {
            this.a = scPtVipMoreInfoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipMoreInfoActivity a;

        public d(ScPtVipMoreInfoActivity_ViewBinding scPtVipMoreInfoActivity_ViewBinding, ScPtVipMoreInfoActivity scPtVipMoreInfoActivity) {
            this.a = scPtVipMoreInfoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipMoreInfoActivity a;

        public e(ScPtVipMoreInfoActivity_ViewBinding scPtVipMoreInfoActivity_ViewBinding, ScPtVipMoreInfoActivity scPtVipMoreInfoActivity) {
            this.a = scPtVipMoreInfoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipMoreInfoActivity a;

        public f(ScPtVipMoreInfoActivity_ViewBinding scPtVipMoreInfoActivity_ViewBinding, ScPtVipMoreInfoActivity scPtVipMoreInfoActivity) {
            this.a = scPtVipMoreInfoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipMoreInfoActivity a;

        public g(ScPtVipMoreInfoActivity_ViewBinding scPtVipMoreInfoActivity_ViewBinding, ScPtVipMoreInfoActivity scPtVipMoreInfoActivity) {
            this.a = scPtVipMoreInfoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScPtVipMoreInfoActivity_ViewBinding(ScPtVipMoreInfoActivity scPtVipMoreInfoActivity, View view) {
        this.a = scPtVipMoreInfoActivity;
        scPtVipMoreInfoActivity.tv_jhm = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jhm, "field 'tv_jhm'", TextView.class);
        scPtVipMoreInfoActivity.tv_tag = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tag, "field 'tv_tag'", TextView.class);
        scPtVipMoreInfoActivity.tv_time = (TextView) Utils.findRequiredViewAsType(view, 2131365518, "field 'tv_time'", TextView.class);
        scPtVipMoreInfoActivity.tv_jh_num = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jh_num, "field 'tv_jh_num'", TextView.class);
        scPtVipMoreInfoActivity.tv_jh_num_same_day = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jh_num_same_day, "field 'tv_jh_num_same_day'", TextView.class);
        scPtVipMoreInfoActivity.tv_jh_num_yesterday = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jh_num_yesterday, "field 'tv_jh_num_yesterday'", TextView.class);
        scPtVipMoreInfoActivity.tv_jh_num_7day = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jh_num_7day, "field 'tv_jh_num_7day'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_all_jh_cunt, "field 'tv_all_jh_cunt' and method 'onClick'");
        scPtVipMoreInfoActivity.tv_all_jh_cunt = (TextView) Utils.castView(findRequiredView, R.id.tv_all_jh_cunt, "field 'tv_all_jh_cunt'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scPtVipMoreInfoActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_user_pt_vip_count, "field 'tv_user_pt_vip_count' and method 'onClick'");
        scPtVipMoreInfoActivity.tv_user_pt_vip_count = (TextView) Utils.castView(findRequiredView2, R.id.tv_user_pt_vip_count, "field 'tv_user_pt_vip_count'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scPtVipMoreInfoActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_user_jp_vip_count, "field 'tv_user_jp_vip_count' and method 'onClick'");
        scPtVipMoreInfoActivity.tv_user_jp_vip_count = (TextView) Utils.castView(findRequiredView3, R.id.tv_user_jp_vip_count, "field 'tv_user_jp_vip_count'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scPtVipMoreInfoActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_user_yj_vip_count, "field 'tv_user_yj_vip_count' and method 'onClick'");
        scPtVipMoreInfoActivity.tv_user_yj_vip_count = (TextView) Utils.castView(findRequiredView4, R.id.tv_user_yj_vip_count, "field 'tv_user_yj_vip_count'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scPtVipMoreInfoActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_user_nk_vip_count, "field 'tv_user_nk_vip_count' and method 'onClick'");
        scPtVipMoreInfoActivity.tv_user_nk_vip_count = (TextView) Utils.castView(findRequiredView5, R.id.tv_user_nk_vip_count, "field 'tv_user_nk_vip_count'", TextView.class);
        this.f128f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, scPtVipMoreInfoActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_user_yk_vip_count, "field 'tv_user_yk_vip_count' and method 'onClick'");
        scPtVipMoreInfoActivity.tv_user_yk_vip_count = (TextView) Utils.castView(findRequiredView6, R.id.tv_user_yk_vip_count, "field 'tv_user_yk_vip_count'", TextView.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, scPtVipMoreInfoActivity));
        scPtVipMoreInfoActivity.rv_jh_user_info = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_jh_user_info, "field 'rv_jh_user_info'", RecyclerView.class);
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_copy, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, scPtVipMoreInfoActivity));
    }

    @CallSuper
    public void unbind() {
        ScPtVipMoreInfoActivity scPtVipMoreInfoActivity = this.a;
        if (scPtVipMoreInfoActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scPtVipMoreInfoActivity.tv_jhm = null;
        scPtVipMoreInfoActivity.tv_tag = null;
        scPtVipMoreInfoActivity.tv_time = null;
        scPtVipMoreInfoActivity.tv_jh_num = null;
        scPtVipMoreInfoActivity.tv_jh_num_same_day = null;
        scPtVipMoreInfoActivity.tv_jh_num_yesterday = null;
        scPtVipMoreInfoActivity.tv_jh_num_7day = null;
        scPtVipMoreInfoActivity.tv_all_jh_cunt = null;
        scPtVipMoreInfoActivity.tv_user_pt_vip_count = null;
        scPtVipMoreInfoActivity.tv_user_jp_vip_count = null;
        scPtVipMoreInfoActivity.tv_user_yj_vip_count = null;
        scPtVipMoreInfoActivity.tv_user_nk_vip_count = null;
        scPtVipMoreInfoActivity.tv_user_yk_vip_count = null;
        scPtVipMoreInfoActivity.rv_jh_user_info = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f128f.setOnClickListener(null);
        this.f128f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
    }
}

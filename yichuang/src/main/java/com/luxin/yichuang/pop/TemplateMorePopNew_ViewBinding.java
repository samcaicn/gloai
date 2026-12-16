package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.NiceImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateMorePopNew_ViewBinding implements Unbinder {
    public TemplateMorePopNew a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f76f;
    public View g;
    public View h;
    public View i;
    public View j;
    public View k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public a(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public b(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public c(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public d(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public e(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public f(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public g(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public h(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public i(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateMorePopNew a;

        public j(TemplateMorePopNew_ViewBinding templateMorePopNew_ViewBinding, TemplateMorePopNew templateMorePopNew) {
            this.a = templateMorePopNew;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TemplateMorePopNew_ViewBinding(TemplateMorePopNew templateMorePopNew, View view) {
        this.a = templateMorePopNew;
        View findRequiredView = Utils.findRequiredView(view, R.id.fl_btn_close, "field 'flBtnClose' and method 'onClick'");
        templateMorePopNew.flBtnClose = (FrameLayout) Utils.castView(findRequiredView, R.id.fl_btn_close, "field 'flBtnClose'", FrameLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new b(this, templateMorePopNew));
        templateMorePopNew.ivImg1 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img1, "field 'ivImg1'", NiceImageView.class);
        templateMorePopNew.ivImg2 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img2, "field 'ivImg2'", NiceImageView.class);
        templateMorePopNew.ivImg3 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img3, "field 'ivImg3'", NiceImageView.class);
        templateMorePopNew.ivImg4 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img4, "field 'ivImg4'", NiceImageView.class);
        templateMorePopNew.tvThemeName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_theme_name, "field 'tvThemeName'", TextView.class);
        templateMorePopNew.tvBgCountsDesc = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bg_counts_desc, "field 'tvBgCountsDesc'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_btn_rename, "field 'tvBtnRename' and method 'onClick'");
        templateMorePopNew.tvBtnRename = (TextView) Utils.castView(findRequiredView2, R.id.tv_btn_rename, "field 'tvBtnRename'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new c(this, templateMorePopNew));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_btn_change_sort, "field 'tvBtnChangeSort' and method 'onClick'");
        templateMorePopNew.tvBtnChangeSort = (TextView) Utils.castView(findRequiredView3, R.id.tv_btn_change_sort, "field 'tvBtnChangeSort'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new d(this, templateMorePopNew));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_btn_delete_theme, "field 'tvBtnDeleteTheme' and method 'onClick'");
        templateMorePopNew.tvBtnDeleteTheme = (TextView) Utils.castView(findRequiredView4, R.id.tv_btn_delete_theme, "field 'tvBtnDeleteTheme'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new e(this, templateMorePopNew));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_btn_update_theme, "field 'tvBtnUpdateTheme' and method 'onClick'");
        templateMorePopNew.tvBtnUpdateTheme = (TextView) Utils.castView(findRequiredView5, R.id.tv_btn_update_theme, "field 'tvBtnUpdateTheme'", TextView.class);
        this.f76f = findRequiredView5;
        findRequiredView5.setOnClickListener(new f(this, templateMorePopNew));
        templateMorePopNew.tvYp = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yp, "field 'tvYp'", TextView.class);
        templateMorePopNew.tvThemeAutoPlayState = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_theme_auto_play_state, "field 'tvThemeAutoPlayState'", TextView.class);
        templateMorePopNew.switchThemeAutoPlay = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_theme_auto_play, "field 'switchThemeAutoPlay'", Switch.class);
        templateMorePopNew.tvLoopTypeTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_loop_type_time, "field 'tvLoopTypeTime'", TextView.class);
        templateMorePopNew.ivLoopVipTag = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loop_vip_tag, "field 'ivLoopVipTag'", ImageView.class);
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_btn_share, "field 'tvBtnShare' and method 'onClick'");
        templateMorePopNew.tvBtnShare = (TextView) Utils.castView(findRequiredView6, R.id.tv_btn_share, "field 'tvBtnShare'", TextView.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new g(this, templateMorePopNew));
        templateMorePopNew.viewZw = Utils.findRequiredView(view, R.id.view_zw, "field 'viewZw'");
        View findRequiredView7 = Utils.findRequiredView(view, R.id.rl_cover, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new h(this, templateMorePopNew));
        View findRequiredView8 = Utils.findRequiredView(view, R.id.tv_btn_add_bg, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new i(this, templateMorePopNew));
        View findRequiredView9 = Utils.findRequiredView(view, R.id.tv_loop_type_time_set, "method 'onClick'");
        this.j = findRequiredView9;
        findRequiredView9.setOnClickListener(new j(this, templateMorePopNew));
        View findRequiredView10 = Utils.findRequiredView(view, R.id.tv_btn_copy_cjz, "method 'onClick'");
        this.k = findRequiredView10;
        findRequiredView10.setOnClickListener(new a(this, templateMorePopNew));
    }

    @CallSuper
    public void unbind() {
        TemplateMorePopNew templateMorePopNew = this.a;
        if (templateMorePopNew == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        templateMorePopNew.flBtnClose = null;
        templateMorePopNew.ivImg1 = null;
        templateMorePopNew.ivImg2 = null;
        templateMorePopNew.ivImg3 = null;
        templateMorePopNew.ivImg4 = null;
        templateMorePopNew.tvThemeName = null;
        templateMorePopNew.tvBgCountsDesc = null;
        templateMorePopNew.tvBtnRename = null;
        templateMorePopNew.tvBtnChangeSort = null;
        templateMorePopNew.tvBtnDeleteTheme = null;
        templateMorePopNew.tvBtnUpdateTheme = null;
        templateMorePopNew.tvYp = null;
        templateMorePopNew.tvThemeAutoPlayState = null;
        templateMorePopNew.switchThemeAutoPlay = null;
        templateMorePopNew.tvLoopTypeTime = null;
        templateMorePopNew.ivLoopVipTag = null;
        templateMorePopNew.tvBtnShare = null;
        templateMorePopNew.viewZw = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f76f.setOnClickListener(null);
        this.f76f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
        this.j.setOnClickListener(null);
        this.j = null;
        this.k.setOnClickListener(null);
        this.k = null;
    }
}

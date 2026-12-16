package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.NiceImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpSetPop_ViewBinding implements Unbinder {
    public YpSetPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f88f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetPop a;

        public a(YpSetPop_ViewBinding ypSetPop_ViewBinding, YpSetPop ypSetPop) {
            this.a = ypSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetPop a;

        public b(YpSetPop_ViewBinding ypSetPop_ViewBinding, YpSetPop ypSetPop) {
            this.a = ypSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetPop a;

        public c(YpSetPop_ViewBinding ypSetPop_ViewBinding, YpSetPop ypSetPop) {
            this.a = ypSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetPop a;

        public d(YpSetPop_ViewBinding ypSetPop_ViewBinding, YpSetPop ypSetPop) {
            this.a = ypSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetPop a;

        public e(YpSetPop_ViewBinding ypSetPop_ViewBinding, YpSetPop ypSetPop) {
            this.a = ypSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetPop a;

        public f(YpSetPop_ViewBinding ypSetPop_ViewBinding, YpSetPop ypSetPop) {
            this.a = ypSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YpSetPop_ViewBinding(YpSetPop ypSetPop, View view) {
        this.a = ypSetPop;
        ypSetPop.ivImg1 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img1, "field 'ivImg1'", NiceImageView.class);
        ypSetPop.ivImg2 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img2, "field 'ivImg2'", NiceImageView.class);
        ypSetPop.ivImg3 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img3, "field 'ivImg3'", NiceImageView.class);
        ypSetPop.ivImg4 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img4, "field 'ivImg4'", NiceImageView.class);
        ypSetPop.tvThemeName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_theme_name, "field 'tvThemeName'", TextView.class);
        ypSetPop.tvBgCountsDesc = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bg_counts_desc, "field 'tvBgCountsDesc'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_hide_show, "field 'tvHideShow' and method 'onClick'");
        ypSetPop.tvHideShow = (TextView) Utils.castView(findRequiredView, R.id.tv_hide_show, "field 'tvHideShow'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ypSetPop));
        ypSetPop.tvHideState = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_hide_state, "field 'tvHideState'", TextView.class);
        ypSetPop.tvSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_size, "field 'tvSize'", TextView.class);
        ypSetPop.ivJp = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_jp, "field 'ivJp'", ImageView.class);
        ypSetPop.ivGj = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_gj, "field 'ivGj'", ImageView.class);
        ypSetPop.tvXzType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xz_type, "field 'tvXzType'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.fl_btn_close, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ypSetPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_delete, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ypSetPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_xz_qx, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, ypSetPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_change_index, "method 'onClick'");
        this.f88f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, ypSetPop));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_bh_set, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, ypSetPop));
    }

    @CallSuper
    public void unbind() {
        YpSetPop ypSetPop = this.a;
        if (ypSetPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ypSetPop.ivImg1 = null;
        ypSetPop.ivImg2 = null;
        ypSetPop.ivImg3 = null;
        ypSetPop.ivImg4 = null;
        ypSetPop.tvThemeName = null;
        ypSetPop.tvBgCountsDesc = null;
        ypSetPop.tvHideShow = null;
        ypSetPop.tvHideState = null;
        ypSetPop.tvSize = null;
        ypSetPop.ivJp = null;
        ypSetPop.ivGj = null;
        ypSetPop.tvXzType = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f88f.setOnClickListener(null);
        this.f88f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}

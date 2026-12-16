package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PmdPop_ViewBinding implements Unbinder {
    public PmdPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f59f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PmdPop a;

        public a(PmdPop_ViewBinding pmdPop_ViewBinding, PmdPop pmdPop) {
            this.a = pmdPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PmdPop a;

        public b(PmdPop_ViewBinding pmdPop_ViewBinding, PmdPop pmdPop) {
            this.a = pmdPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PmdPop a;

        public c(PmdPop_ViewBinding pmdPop_ViewBinding, PmdPop pmdPop) {
            this.a = pmdPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ PmdPop a;

        public d(PmdPop_ViewBinding pmdPop_ViewBinding, PmdPop pmdPop) {
            this.a = pmdPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ PmdPop a;

        public e(PmdPop_ViewBinding pmdPop_ViewBinding, PmdPop pmdPop) {
            this.a = pmdPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ PmdPop a;

        public f(PmdPop_ViewBinding pmdPop_ViewBinding, PmdPop pmdPop) {
            this.a = pmdPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PmdPop_ViewBinding(PmdPop pmdPop, View view) {
        this.a = pmdPop;
        pmdPop.llZbSettingMarquee = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_zb_setting_marquee, "field 'llZbSettingMarquee'", LinearLayout.class);
        pmdPop.llMarqueeTemplateContainer = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_marquee_template_container, "field 'llMarqueeTemplateContainer'", LinearLayout.class);
        pmdPop.rvMarqueeTemplate = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_marquee_template, "field 'rvMarqueeTemplate'", RecyclerView.class);
        pmdPop.switchMarquee = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_marquee, "field 'switchMarquee'", Switch.class);
        pmdPop.llMarqueeSettingContainer = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_marquee_setting_container, "field 'llMarqueeSettingContainer'", LinearLayout.class);
        pmdPop.switchBgAlpha = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_bg_alpha, "field 'switchBgAlpha'", Switch.class);
        pmdPop.rvBgColor = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_bg_color, "field 'rvBgColor'", RecyclerView.class);
        pmdPop.rvTextColor = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_text_color, "field 'rvTextColor'", RecyclerView.class);
        pmdPop.tvTextSizeNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_text_size_num, "field 'tvTextSizeNum'", TextView.class);
        pmdPop.seekBarTextSize = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_text_size, "field 'seekBarTextSize'", SeekBar.class);
        pmdPop.tvBgAlphaNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bg_alpha_num, "field 'tvBgAlphaNum'", TextView.class);
        pmdPop.seekBarBgAlpha = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_bg_alpha, "field 'seekBarBgAlpha'", SeekBar.class);
        pmdPop.tvTextSpeedNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_text_speed_num, "field 'tvTextSpeedNum'", TextView.class);
        pmdPop.seekBarTextSpeed = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_text_speed, "field 'seekBarTextSpeed'", SeekBar.class);
        pmdPop.tvZmName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_zm_name, "field 'tvZmName'", TextView.class);
        pmdPop.rgZmType = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_zm_type, "field 'rgZmType'", RadioGroup.class);
        pmdPop.llSpeed = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_speed, "field 'llSpeed'", LinearLayout.class);
        pmdPop.tvOpenOrClose = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_open_or_close, "field 'tvOpenOrClose'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, pmdPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_setting_close, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, pmdPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_btn_add_marquee_template, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, pmdPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.ll_marquee_init, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, pmdPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_help, "method 'onClick'");
        this.f59f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, pmdPop));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_init, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, pmdPop));
    }

    @CallSuper
    public void unbind() {
        PmdPop pmdPop = this.a;
        if (pmdPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pmdPop.llZbSettingMarquee = null;
        pmdPop.llMarqueeTemplateContainer = null;
        pmdPop.rvMarqueeTemplate = null;
        pmdPop.switchMarquee = null;
        pmdPop.llMarqueeSettingContainer = null;
        pmdPop.switchBgAlpha = null;
        pmdPop.rvBgColor = null;
        pmdPop.rvTextColor = null;
        pmdPop.tvTextSizeNum = null;
        pmdPop.seekBarTextSize = null;
        pmdPop.tvBgAlphaNum = null;
        pmdPop.seekBarBgAlpha = null;
        pmdPop.tvTextSpeedNum = null;
        pmdPop.seekBarTextSpeed = null;
        pmdPop.tvZmName = null;
        pmdPop.rgZmType = null;
        pmdPop.llSpeed = null;
        pmdPop.tvOpenOrClose = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f59f.setOnClickListener(null);
        this.f59f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}

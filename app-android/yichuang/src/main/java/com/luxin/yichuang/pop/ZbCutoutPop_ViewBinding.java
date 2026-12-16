package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbCutoutPop_ViewBinding implements Unbinder {
    public ZbCutoutPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZbCutoutPop a;

        public a(ZbCutoutPop_ViewBinding zbCutoutPop_ViewBinding, ZbCutoutPop zbCutoutPop) {
            this.a = zbCutoutPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ZbCutoutPop a;

        public b(ZbCutoutPop_ViewBinding zbCutoutPop_ViewBinding, ZbCutoutPop zbCutoutPop) {
            this.a = zbCutoutPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ZbCutoutPop_ViewBinding(ZbCutoutPop zbCutoutPop, View view) {
        this.a = zbCutoutPop;
        zbCutoutPop.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
        zbCutoutPop.tvKtQdTz = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_kt_qd_tz, "field 'tvKtQdTz'", TextView.class);
        zbCutoutPop.tvKtStrengthNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_kt_strength_num, "field 'tvKtStrengthNum'", TextView.class);
        zbCutoutPop.seekBarKtStrength = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_kt_strength, "field 'seekBarKtStrength'", SeekBar.class);
        zbCutoutPop.tvKtScTz = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_kt_sc_tz, "field 'tvKtScTz'", TextView.class);
        zbCutoutPop.tvLmLatitude = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_lm_latitude, "field 'tvLmLatitude'", TextView.class);
        zbCutoutPop.seekBarLmLatitude = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_lm_latitude, "field 'seekBarLmLatitude'", SeekBar.class);
        zbCutoutPop.tvLmLatitudeTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_lm_latitude_tip, "field 'tvLmLatitudeTip'", TextView.class);
        zbCutoutPop.rbDpi720p = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dpi_720p, "field 'rbDpi720p'", RadioButton.class);
        zbCutoutPop.rbDpi540p = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dpi_540p, "field 'rbDpi540p'", RadioButton.class);
        zbCutoutPop.rbDpi360p = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dpi_360p, "field 'rbDpi360p'", RadioButton.class);
        zbCutoutPop.rgDpi = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_dpi, "field 'rgDpi'", RadioGroup.class);
        zbCutoutPop.ll_djw_dpi = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_djw_dpi, "field 'll_djw_dpi'", LinearLayout.class);
        zbCutoutPop.kl_adjust = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.kl_adjust, "field 'kl_adjust'", LinearLayout.class);
        zbCutoutPop.rg_kt_sel = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_kt_sel, "field 'rg_kt_sel'", RadioGroup.class);
        zbCutoutPop.rg_kt_color = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_kt_color, "field 'rg_kt_color'", RadioGroup.class);
        View findRequiredView = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, zbCutoutPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_setting_init, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, zbCutoutPop));
    }

    @CallSuper
    public void unbind() {
        ZbCutoutPop zbCutoutPop = this.a;
        if (zbCutoutPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        zbCutoutPop.tvTitle = null;
        zbCutoutPop.tvKtQdTz = null;
        zbCutoutPop.tvKtStrengthNum = null;
        zbCutoutPop.seekBarKtStrength = null;
        zbCutoutPop.tvKtScTz = null;
        zbCutoutPop.tvLmLatitude = null;
        zbCutoutPop.seekBarLmLatitude = null;
        zbCutoutPop.tvLmLatitudeTip = null;
        zbCutoutPop.rbDpi720p = null;
        zbCutoutPop.rbDpi540p = null;
        zbCutoutPop.rbDpi360p = null;
        zbCutoutPop.rgDpi = null;
        zbCutoutPop.ll_djw_dpi = null;
        zbCutoutPop.kl_adjust = null;
        zbCutoutPop.rg_kt_sel = null;
        zbCutoutPop.rg_kt_color = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

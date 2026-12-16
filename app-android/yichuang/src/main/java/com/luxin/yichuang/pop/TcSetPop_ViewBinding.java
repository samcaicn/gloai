package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TcSetPop_ViewBinding implements Unbinder {
    public TcSetPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TcSetPop a;

        public a(TcSetPop_ViewBinding tcSetPop_ViewBinding, TcSetPop tcSetPop) {
            this.a = tcSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TcSetPop a;

        public b(TcSetPop_ViewBinding tcSetPop_ViewBinding, TcSetPop tcSetPop) {
            this.a = tcSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TcSetPop_ViewBinding(TcSetPop tcSetPop, View view) {
        this.a = tcSetPop;
        tcSetPop.llRootView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_root_view, "field 'llRootView'", LinearLayout.class);
        tcSetPop.tvTcTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tc_title, "field 'tvTcTitle'", TextView.class);
        tcSetPop.rgTcType = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_tc_type, "field 'rgTcType'", RadioGroup.class);
        tcSetPop.llSpeed = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_speed, "field 'llSpeed'", LinearLayout.class);
        tcSetPop.tvTextSpeedNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_text_speed_num, "field 'tvTextSpeedNum'", TextView.class);
        tcSetPop.sbTextSpeed = (SeekBar) Utils.findRequiredViewAsType(view, R.id.sb_text_speed, "field 'sbTextSpeed'", SeekBar.class);
        tcSetPop.tvTextSizeNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_text_size_num, "field 'tvTextSizeNum'", TextView.class);
        tcSetPop.sbTextSize = (SeekBar) Utils.findRequiredViewAsType(view, R.id.sb_text_size, "field 'sbTextSize'", SeekBar.class);
        tcSetPop.tvTextLineSpacingNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_text_line_spacing_num, "field 'tvTextLineSpacingNum'", TextView.class);
        tcSetPop.sbTextLineSpacing = (SeekBar) Utils.findRequiredViewAsType(view, R.id.sb_text_line_spacing, "field 'sbTextLineSpacing'", SeekBar.class);
        tcSetPop.rvTextColor = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_text_color, "field 'rvTextColor'", RecyclerView.class);
        tcSetPop.rvBgColor = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_bg_color, "field 'rvBgColor'", RecyclerView.class);
        tcSetPop.tvBgAlphaNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bg_alpha_num, "field 'tvBgAlphaNum'", TextView.class);
        tcSetPop.sbBgAlpha = (SeekBar) Utils.findRequiredViewAsType(view, R.id.sb_bg_alpha, "field 'sbBgAlpha'", SeekBar.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tcSetPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_init_tc_set, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tcSetPop));
    }

    @CallSuper
    public void unbind() {
        TcSetPop tcSetPop = this.a;
        if (tcSetPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tcSetPop.llRootView = null;
        tcSetPop.tvTcTitle = null;
        tcSetPop.rgTcType = null;
        tcSetPop.llSpeed = null;
        tcSetPop.tvTextSpeedNum = null;
        tcSetPop.sbTextSpeed = null;
        tcSetPop.tvTextSizeNum = null;
        tcSetPop.sbTextSize = null;
        tcSetPop.tvTextLineSpacingNum = null;
        tcSetPop.sbTextLineSpacing = null;
        tcSetPop.rvTextColor = null;
        tcSetPop.rvBgColor = null;
        tcSetPop.tvBgAlphaNum = null;
        tcSetPop.sbBgAlpha = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

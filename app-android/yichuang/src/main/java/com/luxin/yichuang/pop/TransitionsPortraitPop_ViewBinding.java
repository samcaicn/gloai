package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
public class TransitionsPortraitPop_ViewBinding implements Unbinder {
    public TransitionsPortraitPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TransitionsPortraitPop a;

        public a(TransitionsPortraitPop_ViewBinding transitionsPortraitPop_ViewBinding, TransitionsPortraitPop transitionsPortraitPop) {
            this.a = transitionsPortraitPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TransitionsPortraitPop a;

        public b(TransitionsPortraitPop_ViewBinding transitionsPortraitPop_ViewBinding, TransitionsPortraitPop transitionsPortraitPop) {
            this.a = transitionsPortraitPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TransitionsPortraitPop a;

        public c(TransitionsPortraitPop_ViewBinding transitionsPortraitPop_ViewBinding, TransitionsPortraitPop transitionsPortraitPop) {
            this.a = transitionsPortraitPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ TransitionsPortraitPop a;

        public d(TransitionsPortraitPop_ViewBinding transitionsPortraitPop_ViewBinding, TransitionsPortraitPop transitionsPortraitPop) {
            this.a = transitionsPortraitPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TransitionsPortraitPop_ViewBinding(TransitionsPortraitPop transitionsPortraitPop, View view) {
        this.a = transitionsPortraitPop;
        transitionsPortraitPop.tvTime = (TextView) Utils.findRequiredViewAsType(view, 2131365518, "field 'tvTime'", TextView.class);
        transitionsPortraitPop.sbTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.sb_time, "field 'sbTime'", SeekBar.class);
        transitionsPortraitPop.rvAnimation = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_animation, "field 'rvAnimation'", RecyclerView.class);
        transitionsPortraitPop.tvBgTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bg_time, "field 'tvBgTime'", TextView.class);
        transitionsPortraitPop.sbBgTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.sb_bg_time, "field 'sbBgTime'", SeekBar.class);
        transitionsPortraitPop.rvBgAnimation = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_bg_animation, "field 'rvBgAnimation'", RecyclerView.class);
        transitionsPortraitPop.tvAlpha = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_alpha, "field 'tvAlpha'", TextView.class);
        transitionsPortraitPop.sbAlpha = (SeekBar) Utils.findRequiredViewAsType(view, R.id.sb_alpha, "field 'sbAlpha'", SeekBar.class);
        transitionsPortraitPop.tvDelayedShowTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_delayed_show_time, "field 'tvDelayedShowTime'", TextView.class);
        transitionsPortraitPop.ivDelayedShowVipTag = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_delayed_show_vip_tag, "field 'ivDelayedShowVipTag'", ImageView.class);
        transitionsPortraitPop.ivAlphaVipTag = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_alpha_vip_tag, "field 'ivAlphaVipTag'", ImageView.class);
        transitionsPortraitPop.sbDelayedShowTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.sb_delayed_show_time, "field 'sbDelayedShowTime'", SeekBar.class);
        transitionsPortraitPop.llRxAnimTime = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_rx_anim_time, "field 'llRxAnimTime'", LinearLayout.class);
        transitionsPortraitPop.rvFenShen = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_fen_shen, "field 'rvFenShen'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_btn_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, transitionsPortraitPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_delayed_show_time_set, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, transitionsPortraitPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_anim_time_set, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, transitionsPortraitPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_skip_fen_shen_set, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, transitionsPortraitPop));
    }

    @CallSuper
    public void unbind() {
        TransitionsPortraitPop transitionsPortraitPop = this.a;
        if (transitionsPortraitPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        transitionsPortraitPop.tvTime = null;
        transitionsPortraitPop.sbTime = null;
        transitionsPortraitPop.rvAnimation = null;
        transitionsPortraitPop.tvBgTime = null;
        transitionsPortraitPop.sbBgTime = null;
        transitionsPortraitPop.rvBgAnimation = null;
        transitionsPortraitPop.tvAlpha = null;
        transitionsPortraitPop.sbAlpha = null;
        transitionsPortraitPop.tvDelayedShowTime = null;
        transitionsPortraitPop.ivDelayedShowVipTag = null;
        transitionsPortraitPop.ivAlphaVipTag = null;
        transitionsPortraitPop.sbDelayedShowTime = null;
        transitionsPortraitPop.llRxAnimTime = null;
        transitionsPortraitPop.rvFenShen = null;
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

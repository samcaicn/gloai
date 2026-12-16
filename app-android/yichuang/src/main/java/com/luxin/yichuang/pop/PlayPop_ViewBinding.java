package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PlayPop_ViewBinding implements Unbinder {
    public PlayPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PlayPop a;

        public a(PlayPop_ViewBinding playPop_ViewBinding, PlayPop playPop) {
            this.a = playPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PlayPop a;

        public b(PlayPop_ViewBinding playPop_ViewBinding, PlayPop playPop) {
            this.a = playPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PlayPop a;

        public c(PlayPop_ViewBinding playPop_ViewBinding, PlayPop playPop) {
            this.a = playPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public PlayPop_ViewBinding(PlayPop playPop, View view) {
        this.a = playPop;
        playPop.tvPlayTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_play_title, "field 'tvPlayTitle'", TextView.class);
        playPop.tvOfferNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_Offer_num, "field 'tvOfferNum'", TextView.class);
        playPop.tvYetSelZfb = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yet_sel_zfb, "field 'tvYetSelZfb'", TextView.class);
        playPop.ivSelZfb = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_zfb, "field 'ivSelZfb'", ImageView.class);
        playPop.tvYetSelWx = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yet_sel_wx, "field 'tvYetSelWx'", TextView.class);
        playPop.ivSelWx = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_wx, "field 'ivSelWx'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_sel_zfb_pay, "field 'llSelZfbPay' and method 'onViewClicked'");
        playPop.llSelZfbPay = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_sel_zfb_pay, "field 'llSelZfbPay'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, playPop));
        playPop.viewLine = Utils.findRequiredView(view, 2131365774, "field 'viewLine'");
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_sel_wx_pay, "field 'llSelWxPay' and method 'onViewClicked'");
        playPop.llSelWxPay = (LinearLayout) Utils.castView(findRequiredView2, R.id.ll_sel_wx_pay, "field 'llSelWxPay'", LinearLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, playPop));
        playPop.tvPayNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pay_num, "field 'tvPayNum'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_pay, "method 'onViewClicked'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, playPop));
    }

    @CallSuper
    public void unbind() {
        PlayPop playPop = this.a;
        if (playPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        playPop.tvPlayTitle = null;
        playPop.tvOfferNum = null;
        playPop.tvYetSelZfb = null;
        playPop.ivSelZfb = null;
        playPop.tvYetSelWx = null;
        playPop.ivSelWx = null;
        playPop.llSelZfbPay = null;
        playPop.viewLine = null;
        playPop.llSelWxPay = null;
        playPop.tvPayNum = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgBuyActivity_ViewBinding implements Unbinder {
    public ScTgBuyActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f137f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgBuyActivity a;

        public a(ScTgBuyActivity_ViewBinding scTgBuyActivity_ViewBinding, ScTgBuyActivity scTgBuyActivity) {
            this.a = scTgBuyActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgBuyActivity a;

        public b(ScTgBuyActivity_ViewBinding scTgBuyActivity_ViewBinding, ScTgBuyActivity scTgBuyActivity) {
            this.a = scTgBuyActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgBuyActivity a;

        public c(ScTgBuyActivity_ViewBinding scTgBuyActivity_ViewBinding, ScTgBuyActivity scTgBuyActivity) {
            this.a = scTgBuyActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgBuyActivity a;

        public d(ScTgBuyActivity_ViewBinding scTgBuyActivity_ViewBinding, ScTgBuyActivity scTgBuyActivity) {
            this.a = scTgBuyActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgBuyActivity a;

        public e(ScTgBuyActivity_ViewBinding scTgBuyActivity_ViewBinding, ScTgBuyActivity scTgBuyActivity) {
            this.a = scTgBuyActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgBuyActivity a;

        public f(ScTgBuyActivity_ViewBinding scTgBuyActivity_ViewBinding, ScTgBuyActivity scTgBuyActivity) {
            this.a = scTgBuyActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public ScTgBuyActivity_ViewBinding(ScTgBuyActivity scTgBuyActivity, View view) {
        this.a = scTgBuyActivity;
        scTgBuyActivity.cardView = (CardView) Utils.findRequiredViewAsType(view, R.id.card_view, "field 'cardView'", CardView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onViewClicked'");
        scTgBuyActivity.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scTgBuyActivity));
        scTgBuyActivity.ivCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover, "field 'ivCover'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onViewClicked'");
        scTgBuyActivity.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scTgBuyActivity));
        scTgBuyActivity.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        scTgBuyActivity.tvVideoTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_video_time, "field 'tvVideoTime'", TextView.class);
        scTgBuyActivity.flUpUserInfo = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_up_user_info, "field 'flUpUserInfo'", FrameLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_tg_user_head, "field 'ivTgUserHead' and method 'onViewClicked'");
        scTgBuyActivity.ivTgUserHead = (ImageView) Utils.castView(findRequiredView3, R.id.iv_tg_user_head, "field 'ivTgUserHead'", ImageView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scTgBuyActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_tg_user_name, "field 'tvTgUserName' and method 'onViewClicked'");
        scTgBuyActivity.tvTgUserName = (TextView) Utils.castView(findRequiredView4, R.id.tv_tg_user_name, "field 'tvTgUserName'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scTgBuyActivity));
        scTgBuyActivity.tvTgTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_time, "field 'tvTgTime'", TextView.class);
        scTgBuyActivity.tvTgScName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_name, "field 'tvTgScName'", TextView.class);
        scTgBuyActivity.tvTgScType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_type, "field 'tvTgScType'", TextView.class);
        scTgBuyActivity.tvTgScSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_size, "field 'tvTgScSize'", TextView.class);
        scTgBuyActivity.tvTimeSizeText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_time_size_text, "field 'tvTimeSizeText'", TextView.class);
        scTgBuyActivity.tvTgScTimeSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_time_size, "field 'tvTgScTimeSize'", TextView.class);
        scTgBuyActivity.llTgScPrice = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_tg_sc_price, "field 'llTgScPrice'", LinearLayout.class);
        scTgBuyActivity.tvTgScPrice = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_price, "field 'tvTgScPrice'", TextView.class);
        scTgBuyActivity.tvTgScMsType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_ms_type, "field 'tvTgScMsType'", TextView.class);
        scTgBuyActivity.tvTgScMs = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_ms, "field 'tvTgScMs'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_buy, "field 'tvBuy' and method 'onViewClicked'");
        scTgBuyActivity.tvBuy = (TextView) Utils.castView(findRequiredView5, R.id.tv_buy, "field 'tvBuy'", TextView.class);
        this.f137f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, scTgBuyActivity));
        scTgBuyActivity.tvBuyEndTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_end_tip, "field 'tvBuyEndTip'", TextView.class);
        scTgBuyActivity.ivShuiYin = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_shui_yin, "field 'ivShuiYin'", ImageView.class);
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_ts, "method 'onViewClicked'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, scTgBuyActivity));
    }

    @CallSuper
    public void unbind() {
        ScTgBuyActivity scTgBuyActivity = this.a;
        if (scTgBuyActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgBuyActivity.cardView = null;
        scTgBuyActivity.rlSurface = null;
        scTgBuyActivity.ivCover = null;
        scTgBuyActivity.ivPlayOrStop = null;
        scTgBuyActivity.seekBarTime = null;
        scTgBuyActivity.tvVideoTime = null;
        scTgBuyActivity.flUpUserInfo = null;
        scTgBuyActivity.ivTgUserHead = null;
        scTgBuyActivity.tvTgUserName = null;
        scTgBuyActivity.tvTgTime = null;
        scTgBuyActivity.tvTgScName = null;
        scTgBuyActivity.tvTgScType = null;
        scTgBuyActivity.tvTgScSize = null;
        scTgBuyActivity.tvTimeSizeText = null;
        scTgBuyActivity.tvTgScTimeSize = null;
        scTgBuyActivity.llTgScPrice = null;
        scTgBuyActivity.tvTgScPrice = null;
        scTgBuyActivity.tvTgScMsType = null;
        scTgBuyActivity.tvTgScMs = null;
        scTgBuyActivity.tvBuy = null;
        scTgBuyActivity.tvBuyEndTip = null;
        scTgBuyActivity.ivShuiYin = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f137f.setOnClickListener(null);
        this.f137f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}

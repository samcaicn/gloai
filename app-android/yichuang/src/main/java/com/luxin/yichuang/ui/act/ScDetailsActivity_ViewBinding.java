package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScDetailsActivity_ViewBinding implements Unbinder {
    public ScDetailsActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScDetailsActivity a;

        public a(ScDetailsActivity_ViewBinding scDetailsActivity_ViewBinding, ScDetailsActivity scDetailsActivity) {
            this.a = scDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScDetailsActivity a;

        public b(ScDetailsActivity_ViewBinding scDetailsActivity_ViewBinding, ScDetailsActivity scDetailsActivity) {
            this.a = scDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScDetailsActivity a;

        public c(ScDetailsActivity_ViewBinding scDetailsActivity_ViewBinding, ScDetailsActivity scDetailsActivity) {
            this.a = scDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public ScDetailsActivity_ViewBinding(ScDetailsActivity scDetailsActivity, View view) {
        this.a = scDetailsActivity;
        scDetailsActivity.cardView = (CardView) Utils.findRequiredViewAsType(view, R.id.card_view, "field 'cardView'", CardView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onViewClicked'");
        scDetailsActivity.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scDetailsActivity));
        scDetailsActivity.ivCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover, "field 'ivCover'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onViewClicked'");
        scDetailsActivity.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scDetailsActivity));
        scDetailsActivity.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, 2131363684, "field 'progressBar'", ProgressBar.class);
        scDetailsActivity.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        scDetailsActivity.tvVideoTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_video_time, "field 'tvVideoTime'", TextView.class);
        scDetailsActivity.tvTgScName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_name, "field 'tvTgScName'", TextView.class);
        scDetailsActivity.tvTgScType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_type, "field 'tvTgScType'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_buy, "field 'tvBuy' and method 'onViewClicked'");
        scDetailsActivity.tvBuy = (TextView) Utils.castView(findRequiredView3, R.id.tv_buy, "field 'tvBuy'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scDetailsActivity));
        scDetailsActivity.tvTgScSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_size, "field 'tvTgScSize'", TextView.class);
        scDetailsActivity.tvTimeSizeText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_time_size_text, "field 'tvTimeSizeText'", TextView.class);
        scDetailsActivity.tvTgScTimeSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_time_size, "field 'tvTgScTimeSize'", TextView.class);
        scDetailsActivity.tvTgScMsType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_ms_type, "field 'tvTgScMsType'", TextView.class);
        scDetailsActivity.tvTgScMs = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_ms, "field 'tvTgScMs'", TextView.class);
        scDetailsActivity.llSeekBar = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_seekBar, "field 'llSeekBar'", LinearLayout.class);
        scDetailsActivity.rvBg = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_bg, "field 'rvBg'", RecyclerView.class);
        scDetailsActivity.ivVipMark = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_mark, "field 'ivVipMark'", ImageView.class);
        scDetailsActivity.tvBuyEndTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_end_tip, "field 'tvBuyEndTip'", TextView.class);
        scDetailsActivity.llScFenLei = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_sc_fen_lei, "field 'llScFenLei'", LinearLayout.class);
        scDetailsActivity.tvScFenLei = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sc_fen_lei, "field 'tvScFenLei'", TextView.class);
        scDetailsActivity.tvScVipType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sc_vip_type, "field 'tvScVipType'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        ScDetailsActivity scDetailsActivity = this.a;
        if (scDetailsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scDetailsActivity.cardView = null;
        scDetailsActivity.rlSurface = null;
        scDetailsActivity.ivCover = null;
        scDetailsActivity.ivPlayOrStop = null;
        scDetailsActivity.progressBar = null;
        scDetailsActivity.seekBarTime = null;
        scDetailsActivity.tvVideoTime = null;
        scDetailsActivity.tvTgScName = null;
        scDetailsActivity.tvTgScType = null;
        scDetailsActivity.tvBuy = null;
        scDetailsActivity.tvTgScSize = null;
        scDetailsActivity.tvTimeSizeText = null;
        scDetailsActivity.tvTgScTimeSize = null;
        scDetailsActivity.tvTgScMsType = null;
        scDetailsActivity.tvTgScMs = null;
        scDetailsActivity.llSeekBar = null;
        scDetailsActivity.rvBg = null;
        scDetailsActivity.ivVipMark = null;
        scDetailsActivity.tvBuyEndTip = null;
        scDetailsActivity.llScFenLei = null;
        scDetailsActivity.tvScFenLei = null;
        scDetailsActivity.tvScVipType = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

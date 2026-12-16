package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.MyScrollView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HelpPlayActivity_ViewBinding implements Unbinder {
    public HelpPlayActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ HelpPlayActivity a;

        public a(HelpPlayActivity_ViewBinding helpPlayActivity_ViewBinding, HelpPlayActivity helpPlayActivity) {
            this.a = helpPlayActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ HelpPlayActivity a;

        public b(HelpPlayActivity_ViewBinding helpPlayActivity_ViewBinding, HelpPlayActivity helpPlayActivity) {
            this.a = helpPlayActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ HelpPlayActivity a;

        public c(HelpPlayActivity_ViewBinding helpPlayActivity_ViewBinding, HelpPlayActivity helpPlayActivity) {
            this.a = helpPlayActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public HelpPlayActivity_ViewBinding(HelpPlayActivity helpPlayActivity, View view) {
        this.a = helpPlayActivity;
        helpPlayActivity.scrollView = (MyScrollView) Utils.findRequiredViewAsType(view, R.id.myScrollView_help_img, "field 'scrollView'", MyScrollView.class);
        helpPlayActivity.ivHelpImg = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_help_img, "field 'ivHelpImg'", ImageView.class);
        helpPlayActivity.rlVideo = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_video, "field 'rlVideo'", RelativeLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onClick'");
        helpPlayActivity.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, helpPlayActivity));
        helpPlayActivity.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        helpPlayActivity.tvInitTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_init_time, "field 'tvInitTime'", TextView.class);
        helpPlayActivity.tvEndTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_end_time, "field 'tvEndTime'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        helpPlayActivity.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, helpPlayActivity));
        helpPlayActivity.llBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_btn, "field 'llBtn'", LinearLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_btn_second_level_share_award_detail, "field 'tvBtnSecondLevelShareAwardDetail' and method 'onClick'");
        helpPlayActivity.tvBtnSecondLevelShareAwardDetail = (TextView) Utils.castView(findRequiredView3, R.id.tv_btn_second_level_share_award_detail, "field 'tvBtnSecondLevelShareAwardDetail'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, helpPlayActivity));
        helpPlayActivity.clarity = (TextView) Utils.findRequiredViewAsType(view, 2131361984, "field 'clarity'", TextView.class);
        helpPlayActivity.fullScreen = (ImageView) Utils.findRequiredViewAsType(view, 2131362315, "field 'fullScreen'", ImageView.class);
    }

    @CallSuper
    public void unbind() {
        HelpPlayActivity helpPlayActivity = this.a;
        if (helpPlayActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        helpPlayActivity.scrollView = null;
        helpPlayActivity.ivHelpImg = null;
        helpPlayActivity.rlVideo = null;
        helpPlayActivity.rlSurface = null;
        helpPlayActivity.seekBarTime = null;
        helpPlayActivity.tvInitTime = null;
        helpPlayActivity.tvEndTime = null;
        helpPlayActivity.ivPlayOrStop = null;
        helpPlayActivity.llBtn = null;
        helpPlayActivity.tvBtnSecondLevelShareAwardDetail = null;
        helpPlayActivity.clarity = null;
        helpPlayActivity.fullScreen = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

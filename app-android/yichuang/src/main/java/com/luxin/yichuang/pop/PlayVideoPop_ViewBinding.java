package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
public class PlayVideoPop_ViewBinding implements Unbinder {
    public PlayVideoPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f58f;
    public View g;
    public View h;
    public View i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PlayVideoPop a;

        public a(PlayVideoPop_ViewBinding playVideoPop_ViewBinding, PlayVideoPop playVideoPop) {
            this.a = playVideoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PlayVideoPop a;

        public b(PlayVideoPop_ViewBinding playVideoPop_ViewBinding, PlayVideoPop playVideoPop) {
            this.a = playVideoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PlayVideoPop a;

        public c(PlayVideoPop_ViewBinding playVideoPop_ViewBinding, PlayVideoPop playVideoPop) {
            this.a = playVideoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ PlayVideoPop a;

        public d(PlayVideoPop_ViewBinding playVideoPop_ViewBinding, PlayVideoPop playVideoPop) {
            this.a = playVideoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ PlayVideoPop a;

        public e(PlayVideoPop_ViewBinding playVideoPop_ViewBinding, PlayVideoPop playVideoPop) {
            this.a = playVideoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ PlayVideoPop a;

        public f(PlayVideoPop_ViewBinding playVideoPop_ViewBinding, PlayVideoPop playVideoPop) {
            this.a = playVideoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ PlayVideoPop a;

        public g(PlayVideoPop_ViewBinding playVideoPop_ViewBinding, PlayVideoPop playVideoPop) {
            this.a = playVideoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ PlayVideoPop a;

        public h(PlayVideoPop_ViewBinding playVideoPop_ViewBinding, PlayVideoPop playVideoPop) {
            this.a = playVideoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PlayVideoPop_ViewBinding(PlayVideoPop playVideoPop, View view) {
        this.a = playVideoPop;
        playVideoPop.rlRootView = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_root_view, "field 'rlRootView'", RelativeLayout.class);
        playVideoPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onClick'");
        playVideoPop.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, playVideoPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        playVideoPop.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, playVideoPop));
        playVideoPop.tvInitTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_init_time, "field 'tvInitTime'", TextView.class);
        playVideoPop.tvEndTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_end_time, "field 'tvEndTime'", TextView.class);
        playVideoPop.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        playVideoPop.llBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_btn, "field 'llBtn'", LinearLayout.class);
        playVideoPop.rlVideo = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_video, "field 'rlVideo'", RelativeLayout.class);
        playVideoPop.tvTip = (TextView) Utils.findRequiredViewAsType(view, 2131365523, "field 'tvTip'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_screen_state, "field 'tvScreenState' and method 'onClick'");
        playVideoPop.tvScreenState = (TextView) Utils.castView(findRequiredView3, R.id.tv_screen_state, "field 'tvScreenState'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, playVideoPop));
        playVideoPop.viewPlaceHolder = Utils.findRequiredView(view, R.id.view_placeholder, "field 'viewPlaceHolder'");
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_full_play, "field 'tvFullPlay' and method 'onClick'");
        playVideoPop.tvFullPlay = (TextView) Utils.castView(findRequiredView4, R.id.tv_full_play, "field 'tvFullPlay'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, playVideoPop));
        playVideoPop.llVideoInfo = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_video_info, "field 'llVideoInfo'", LinearLayout.class);
        playVideoPop.llRelatedCourse = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_related_course, "field 'llRelatedCourse'", LinearLayout.class);
        playVideoPop.rlRelatedCourse = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'rlRelatedCourse'", RecyclerView.class);
        View findRequiredView5 = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.f58f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, playVideoPop));
        View findRequiredView6 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, playVideoPop));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_share_course, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, playVideoPop));
        View findRequiredView8 = Utils.findRequiredView(view, R.id.tv_to_h5_course, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, playVideoPop));
    }

    @CallSuper
    public void unbind() {
        PlayVideoPop playVideoPop = this.a;
        if (playVideoPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        playVideoPop.rlRootView = null;
        playVideoPop.tvTipTitle = null;
        playVideoPop.rlSurface = null;
        playVideoPop.ivPlayOrStop = null;
        playVideoPop.tvInitTime = null;
        playVideoPop.tvEndTime = null;
        playVideoPop.seekBarTime = null;
        playVideoPop.llBtn = null;
        playVideoPop.rlVideo = null;
        playVideoPop.tvTip = null;
        playVideoPop.tvScreenState = null;
        playVideoPop.viewPlaceHolder = null;
        playVideoPop.tvFullPlay = null;
        playVideoPop.llVideoInfo = null;
        playVideoPop.llRelatedCourse = null;
        playVideoPop.rlRelatedCourse = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f58f.setOnClickListener(null);
        this.f58f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
    }
}

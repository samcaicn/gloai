package com.luxin.yichuang.view;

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

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyVideoView_ViewBinding implements Unbinder {
    public MyVideoView a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MyVideoView a;

        public a(MyVideoView_ViewBinding myVideoView_ViewBinding, MyVideoView myVideoView) {
            this.a = myVideoView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MyVideoView a;

        public b(MyVideoView_ViewBinding myVideoView_ViewBinding, MyVideoView myVideoView) {
            this.a = myVideoView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ MyVideoView a;

        public c(MyVideoView_ViewBinding myVideoView_ViewBinding, MyVideoView myVideoView) {
            this.a = myVideoView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MyVideoView_ViewBinding(MyVideoView myVideoView, View view) {
        this.a = myVideoView;
        myVideoView.rlVideo = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_video, "field 'rlVideo'", RelativeLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onClick'");
        myVideoView.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, myVideoView));
        myVideoView.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        myVideoView.tvInitTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_init_time, "field 'tvInitTime'", TextView.class);
        myVideoView.tvEndTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_end_time, "field 'tvEndTime'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        myVideoView.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, myVideoView));
        myVideoView.llBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_btn, "field 'llBtn'", LinearLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_init_play, "field 'ivInitPlay' and method 'onClick'");
        myVideoView.ivInitPlay = (ImageView) Utils.castView(findRequiredView3, R.id.iv_init_play, "field 'ivInitPlay'", ImageView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, myVideoView));
    }

    @CallSuper
    public void unbind() {
        MyVideoView myVideoView = this.a;
        if (myVideoView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        myVideoView.rlVideo = null;
        myVideoView.rlSurface = null;
        myVideoView.seekBarTime = null;
        myVideoView.tvInitTime = null;
        myVideoView.tvEndTime = null;
        myVideoView.ivPlayOrStop = null;
        myVideoView.llBtn = null;
        myVideoView.ivInitPlay = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

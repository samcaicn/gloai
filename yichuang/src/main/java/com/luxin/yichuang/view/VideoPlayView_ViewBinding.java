package com.luxin.yichuang.view;

import android.view.SurfaceView;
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
public class VideoPlayView_ViewBinding implements Unbinder {
    public VideoPlayView a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ VideoPlayView a;

        public a(VideoPlayView_ViewBinding videoPlayView_ViewBinding, VideoPlayView videoPlayView) {
            this.a = videoPlayView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ VideoPlayView a;

        public b(VideoPlayView_ViewBinding videoPlayView_ViewBinding, VideoPlayView videoPlayView) {
            this.a = videoPlayView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ VideoPlayView a;

        public c(VideoPlayView_ViewBinding videoPlayView_ViewBinding, VideoPlayView videoPlayView) {
            this.a = videoPlayView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public VideoPlayView_ViewBinding(VideoPlayView videoPlayView, View view) {
        this.a = videoPlayView;
        videoPlayView.rlSurface = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        videoPlayView.surfaceView = (SurfaceView) Utils.findRequiredViewAsType(view, R.id.surface_view, "field 'surfaceView'", SurfaceView.class);
        videoPlayView.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        videoPlayView.tvInitTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_init_time, "field 'tvInitTime'", TextView.class);
        videoPlayView.tvEndTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_end_time, "field 'tvEndTime'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        videoPlayView.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, videoPlayView));
        videoPlayView.llBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_btn, "field 'llBtn'", LinearLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_chong_bo, "field 'ivChongBo' and method 'onClick'");
        videoPlayView.ivChongBo = (ImageView) Utils.castView(findRequiredView2, R.id.iv_chong_bo, "field 'ivChongBo'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, videoPlayView));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.rl_root_view, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, videoPlayView));
    }

    @CallSuper
    public void unbind() {
        VideoPlayView videoPlayView = this.a;
        if (videoPlayView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        videoPlayView.rlSurface = null;
        videoPlayView.surfaceView = null;
        videoPlayView.seekBarTime = null;
        videoPlayView.tvInitTime = null;
        videoPlayView.tvEndTime = null;
        videoPlayView.ivPlayOrStop = null;
        videoPlayView.llBtn = null;
        videoPlayView.ivChongBo = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

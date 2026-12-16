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
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoPlayView2_ViewBinding implements Unbinder {
    public VideoPlayView2 a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ VideoPlayView2 a;

        public a(VideoPlayView2_ViewBinding videoPlayView2_ViewBinding, VideoPlayView2 videoPlayView2) {
            this.a = videoPlayView2;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public VideoPlayView2_ViewBinding(VideoPlayView2 videoPlayView2, View view) {
        this.a = videoPlayView2;
        videoPlayView2.ivPreview = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_preview, "field 'ivPreview'", ImageView.class);
        videoPlayView2.ivVideoForeground = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_video_foreground, "field 'ivVideoForeground'", ImageView.class);
        videoPlayView2.rlSurface = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        videoPlayView2.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        videoPlayView2.tvInitTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_init_time, "field 'tvInitTime'", TextView.class);
        videoPlayView2.tvEndTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_end_time, "field 'tvEndTime'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        videoPlayView2.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, videoPlayView2));
        videoPlayView2.llBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_btn, "field 'llBtn'", LinearLayout.class);
        videoPlayView2.bannerPreview = (MyImgVideoBannerView) Utils.findRequiredViewAsType(view, R.id.banner_preview, "field 'bannerPreview'", MyImgVideoBannerView.class);
    }

    @CallSuper
    public void unbind() {
        VideoPlayView2 videoPlayView2 = this.a;
        if (videoPlayView2 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        videoPlayView2.ivPreview = null;
        videoPlayView2.ivVideoForeground = null;
        videoPlayView2.rlSurface = null;
        videoPlayView2.seekBarTime = null;
        videoPlayView2.tvInitTime = null;
        videoPlayView2.tvEndTime = null;
        videoPlayView2.ivPlayOrStop = null;
        videoPlayView2.llBtn = null;
        videoPlayView2.bannerPreview = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

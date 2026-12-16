package com.luxin.yichuang.view;

import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoPlayView3_ViewBinding implements Unbinder {
    public VideoPlayView3 a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ VideoPlayView3 a;

        public a(VideoPlayView3_ViewBinding videoPlayView3_ViewBinding, VideoPlayView3 videoPlayView3) {
            this.a = videoPlayView3;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ VideoPlayView3 a;

        public b(VideoPlayView3_ViewBinding videoPlayView3_ViewBinding, VideoPlayView3 videoPlayView3) {
            this.a = videoPlayView3;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public VideoPlayView3_ViewBinding(VideoPlayView3 videoPlayView3, View view) {
        this.a = videoPlayView3;
        videoPlayView3.surfaceView = (SurfaceView) Utils.findRequiredViewAsType(view, R.id.surface_view, "field 'surfaceView'", SurfaceView.class);
        videoPlayView3.ivCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover, "field 'ivCover'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onClick'");
        videoPlayView3.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, videoPlayView3));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        videoPlayView3.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, videoPlayView3));
    }

    @CallSuper
    public void unbind() {
        VideoPlayView3 videoPlayView3 = this.a;
        if (videoPlayView3 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        videoPlayView3.surfaceView = null;
        videoPlayView3.ivCover = null;
        videoPlayView3.rlSurface = null;
        videoPlayView3.ivPlayOrStop = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

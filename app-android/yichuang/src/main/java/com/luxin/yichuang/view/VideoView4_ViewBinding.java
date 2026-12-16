package com.luxin.yichuang.view;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoView4_ViewBinding implements Unbinder {
    public VideoView4 a;

    @UiThread
    public VideoView4_ViewBinding(VideoView4 videoView4, View view) {
        this.a = videoView4;
        videoView4.rlSurface = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
    }

    @CallSuper
    public void unbind() {
        VideoView4 videoView4 = this.a;
        if (videoView4 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        videoView4.rlSurface = null;
    }
}

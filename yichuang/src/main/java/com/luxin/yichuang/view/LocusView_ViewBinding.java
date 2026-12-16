package com.luxin.yichuang.view;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusView_ViewBinding implements Unbinder {
    public LocusView a;

    @UiThread
    public LocusView_ViewBinding(LocusView locusView, View view) {
        this.a = locusView;
        locusView.tvLocusIndex = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_locus_index, "field 'tvLocusIndex'", TextView.class);
        locusView.flLocusCir = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_locus_cir, "field 'flLocusCir'", FrameLayout.class);
        locusView.tvLocusWidth = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_locus_width, "field 'tvLocusWidth'", TextView.class);
        locusView.tvLocusHeight = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_locus_height, "field 'tvLocusHeight'", TextView.class);
        locusView.tvLocusTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_locus_time, "field 'tvLocusTime'", TextView.class);
        locusView.tvLocusTime2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_locus_time2, "field 'tvLocusTime2'", TextView.class);
        locusView.llWh = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_wh, "field 'llWh'", LinearLayout.class);
        locusView.tvLocusRotate = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_locus_rotate, "field 'tvLocusRotate'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        LocusView locusView = this.a;
        if (locusView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        locusView.tvLocusIndex = null;
        locusView.flLocusCir = null;
        locusView.tvLocusWidth = null;
        locusView.tvLocusHeight = null;
        locusView.tvLocusTime = null;
        locusView.tvLocusTime2 = null;
        locusView.llWh = null;
        locusView.tvLocusRotate = null;
    }
}

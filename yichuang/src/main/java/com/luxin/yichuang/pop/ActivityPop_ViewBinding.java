package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.UiThread;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivityPop_ViewBinding extends CustomBasePop_ViewBinding {
    public ActivityPop d;

    @UiThread
    public ActivityPop_ViewBinding(ActivityPop activityPop, View view) {
        super(activityPop, view);
        this.d = activityPop;
        activityPop.tvContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_content, "field 'tvContent'", TextView.class);
    }

    @Override // com.luxin.yichuang.pop.CustomBasePop_ViewBinding
    public void unbind() {
        ActivityPop activityPop = this.d;
        if (activityPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.d = null;
        activityPop.tvContent = null;
        super.unbind();
    }
}

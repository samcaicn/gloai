package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseTipsActivity_ViewBinding implements Unbinder {
    public UseTipsActivity a;

    @UiThread
    public UseTipsActivity_ViewBinding(UseTipsActivity useTipsActivity, View view) {
        this.a = useTipsActivity;
        useTipsActivity.ivUseTips = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_use_tips, "field 'ivUseTips'", ImageView.class);
    }

    @CallSuper
    public void unbind() {
        UseTipsActivity useTipsActivity = this.a;
        if (useTipsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        useTipsActivity.ivUseTips = null;
    }
}

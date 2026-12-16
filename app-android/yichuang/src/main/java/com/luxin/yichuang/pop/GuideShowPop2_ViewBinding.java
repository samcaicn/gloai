package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideShowPop2_ViewBinding implements Unbinder {
    public GuideShowPop2 a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ GuideShowPop2 a;

        public a(GuideShowPop2_ViewBinding guideShowPop2_ViewBinding, GuideShowPop2 guideShowPop2) {
            this.a = guideShowPop2;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public GuideShowPop2_ViewBinding(GuideShowPop2 guideShowPop2, View view) {
        this.a = guideShowPop2;
        guideShowPop2.viewZw = Utils.findRequiredView(view, R.id.view_zw, "field 'viewZw'");
        guideShowPop2.ivShowZt = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_show_zt, "field 'ivShowZt'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_me_zd, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, guideShowPop2));
    }

    @CallSuper
    public void unbind() {
        GuideShowPop2 guideShowPop2 = this.a;
        if (guideShowPop2 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        guideShowPop2.viewZw = null;
        guideShowPop2.ivShowZt = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

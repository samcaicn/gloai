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
public class GuideShowPop3_ViewBinding implements Unbinder {
    public GuideShowPop3 a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ GuideShowPop3 a;

        public a(GuideShowPop3_ViewBinding guideShowPop3_ViewBinding, GuideShowPop3 guideShowPop3) {
            this.a = guideShowPop3;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public GuideShowPop3_ViewBinding(GuideShowPop3 guideShowPop3, View view) {
        this.a = guideShowPop3;
        guideShowPop3.ivCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover, "field 'ivCover'", ImageView.class);
        guideShowPop3.ivMoveJt = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_move_jt, "field 'ivMoveJt'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_me_zd, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, guideShowPop3));
    }

    @CallSuper
    public void unbind() {
        GuideShowPop3 guideShowPop3 = this.a;
        if (guideShowPop3 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        guideShowPop3.ivCover = null;
        guideShowPop3.ivMoveJt = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

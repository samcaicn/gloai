package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideShowPop4_ViewBinding implements Unbinder {
    public GuideShowPop4 a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ GuideShowPop4 a;

        public a(GuideShowPop4_ViewBinding guideShowPop4_ViewBinding, GuideShowPop4 guideShowPop4) {
            this.a = guideShowPop4;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ GuideShowPop4 a;

        public b(GuideShowPop4_ViewBinding guideShowPop4_ViewBinding, GuideShowPop4 guideShowPop4) {
            this.a = guideShowPop4;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public GuideShowPop4_ViewBinding(GuideShowPop4 guideShowPop4, View view) {
        this.a = guideShowPop4;
        guideShowPop4.ivCjCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cj_cover, "field 'ivCjCover'", ImageView.class);
        guideShowPop4.tvCjName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cj_name, "field 'tvCjName'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_zd, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, guideShowPop4));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.fl_frame, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, guideShowPop4));
    }

    @CallSuper
    public void unbind() {
        GuideShowPop4 guideShowPop4 = this.a;
        if (guideShowPop4 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        guideShowPop4.ivCjCover = null;
        guideShowPop4.tvCjName = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

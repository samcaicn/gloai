package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BeautyPop_ViewBinding implements Unbinder {
    public BeautyPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ BeautyPop a;

        public a(BeautyPop_ViewBinding beautyPop_ViewBinding, BeautyPop beautyPop) {
            this.a = beautyPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ BeautyPop a;

        public b(BeautyPop_ViewBinding beautyPop_ViewBinding, BeautyPop beautyPop) {
            this.a = beautyPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public BeautyPop_ViewBinding(BeautyPop beautyPop, View view) {
        this.a = beautyPop;
        beautyPop.flRoot = (FrameLayout) Utils.findRequiredViewAsType(view, 2131362243, "field 'flRoot'", FrameLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onViewClicked'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, beautyPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_help, "method 'onViewClicked'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, beautyPop));
    }

    @CallSuper
    public void unbind() {
        BeautyPop beautyPop = this.a;
        if (beautyPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        beautyPop.flRoot = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

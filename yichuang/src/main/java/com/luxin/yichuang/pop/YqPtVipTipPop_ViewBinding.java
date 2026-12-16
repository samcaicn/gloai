package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YqPtVipTipPop_ViewBinding implements Unbinder {
    public YqPtVipTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YqPtVipTipPop a;

        public a(YqPtVipTipPop_ViewBinding yqPtVipTipPop_ViewBinding, YqPtVipTipPop yqPtVipTipPop) {
            this.a = yqPtVipTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ YqPtVipTipPop a;

        public b(YqPtVipTipPop_ViewBinding yqPtVipTipPop_ViewBinding, YqPtVipTipPop yqPtVipTipPop) {
            this.a = yqPtVipTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YqPtVipTipPop_ViewBinding(YqPtVipTipPop yqPtVipTipPop, View view) {
        this.a = yqPtVipTipPop;
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, yqPtVipTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, yqPtVipTipPop));
    }

    @CallSuper
    public void unbind() {
        if (this.a == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

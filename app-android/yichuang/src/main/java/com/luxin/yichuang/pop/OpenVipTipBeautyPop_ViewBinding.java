package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class OpenVipTipBeautyPop_ViewBinding implements Unbinder {
    public OpenVipTipBeautyPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ OpenVipTipBeautyPop a;

        public a(OpenVipTipBeautyPop_ViewBinding openVipTipBeautyPop_ViewBinding, OpenVipTipBeautyPop openVipTipBeautyPop) {
            this.a = openVipTipBeautyPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ OpenVipTipBeautyPop a;

        public b(OpenVipTipBeautyPop_ViewBinding openVipTipBeautyPop_ViewBinding, OpenVipTipBeautyPop openVipTipBeautyPop) {
            this.a = openVipTipBeautyPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ OpenVipTipBeautyPop a;

        public c(OpenVipTipBeautyPop_ViewBinding openVipTipBeautyPop_ViewBinding, OpenVipTipBeautyPop openVipTipBeautyPop) {
            this.a = openVipTipBeautyPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public OpenVipTipBeautyPop_ViewBinding(OpenVipTipBeautyPop openVipTipBeautyPop, View view) {
        this.a = openVipTipBeautyPop;
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onViewClicked'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, openVipTipBeautyPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onViewClicked'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, openVipTipBeautyPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_activation, "method 'onViewClicked'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, openVipTipBeautyPop));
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
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

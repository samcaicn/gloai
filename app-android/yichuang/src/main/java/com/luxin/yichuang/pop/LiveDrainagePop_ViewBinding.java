package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveDrainagePop_ViewBinding implements Unbinder {
    public LiveDrainagePop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LiveDrainagePop a;

        public a(LiveDrainagePop_ViewBinding liveDrainagePop_ViewBinding, LiveDrainagePop liveDrainagePop) {
            this.a = liveDrainagePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LiveDrainagePop a;

        public b(LiveDrainagePop_ViewBinding liveDrainagePop_ViewBinding, LiveDrainagePop liveDrainagePop) {
            this.a = liveDrainagePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ LiveDrainagePop a;

        public c(LiveDrainagePop_ViewBinding liveDrainagePop_ViewBinding, LiveDrainagePop liveDrainagePop) {
            this.a = liveDrainagePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public LiveDrainagePop_ViewBinding(LiveDrainagePop liveDrainagePop, View view) {
        this.a = liveDrainagePop;
        liveDrainagePop.tvFirstContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_first_content, "field 'tvFirstContent'", TextView.class);
        liveDrainagePop.tvTwoContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_two_content, "field 'tvTwoContent'", TextView.class);
        liveDrainagePop.tvThreeContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_three_content, "field 'tvThreeContent'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "field 'tvCancel' and method 'onViewClicked'");
        liveDrainagePop.tvCancel = (TextView) Utils.castView(findRequiredView, 2131364579, "field 'tvCancel'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, liveDrainagePop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onViewClicked'");
        liveDrainagePop.tvAffirm = (TextView) Utils.castView(findRequiredView2, 2131364299, "field 'tvAffirm'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, liveDrainagePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_ok, "field 'tvOk' and method 'onViewClicked'");
        liveDrainagePop.tvOk = (TextView) Utils.castView(findRequiredView3, R.id.tv_ok, "field 'tvOk'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, liveDrainagePop));
    }

    @CallSuper
    public void unbind() {
        LiveDrainagePop liveDrainagePop = this.a;
        if (liveDrainagePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        liveDrainagePop.tvFirstContent = null;
        liveDrainagePop.tvTwoContent = null;
        liveDrainagePop.tvThreeContent = null;
        liveDrainagePop.tvCancel = null;
        liveDrainagePop.tvAffirm = null;
        liveDrainagePop.tvOk = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

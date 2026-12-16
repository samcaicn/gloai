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
public class LocusSaveTipPop_ViewBinding implements Unbinder {
    public LocusSaveTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LocusSaveTipPop a;

        public a(LocusSaveTipPop_ViewBinding locusSaveTipPop_ViewBinding, LocusSaveTipPop locusSaveTipPop) {
            this.a = locusSaveTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LocusSaveTipPop a;

        public b(LocusSaveTipPop_ViewBinding locusSaveTipPop_ViewBinding, LocusSaveTipPop locusSaveTipPop) {
            this.a = locusSaveTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LocusSaveTipPop_ViewBinding(LocusSaveTipPop locusSaveTipPop, View view) {
        this.a = locusSaveTipPop;
        locusSaveTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_use_to_cj, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, locusSaveTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_no_use_to_cj, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, locusSaveTipPop));
    }

    @CallSuper
    public void unbind() {
        LocusSaveTipPop locusSaveTipPop = this.a;
        if (locusSaveTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        locusSaveTipPop.tvTipContent = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveTaibenRemovePop_ViewBinding implements Unbinder {
    public LiveTaibenRemovePop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LiveTaibenRemovePop a;

        public a(LiveTaibenRemovePop_ViewBinding liveTaibenRemovePop_ViewBinding, LiveTaibenRemovePop liveTaibenRemovePop) {
            this.a = liveTaibenRemovePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LiveTaibenRemovePop a;

        public b(LiveTaibenRemovePop_ViewBinding liveTaibenRemovePop_ViewBinding, LiveTaibenRemovePop liveTaibenRemovePop) {
            this.a = liveTaibenRemovePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ LiveTaibenRemovePop a;

        public c(LiveTaibenRemovePop_ViewBinding liveTaibenRemovePop_ViewBinding, LiveTaibenRemovePop liveTaibenRemovePop) {
            this.a = liveTaibenRemovePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LiveTaibenRemovePop_ViewBinding(LiveTaibenRemovePop liveTaibenRemovePop, View view) {
        this.a = liveTaibenRemovePop;
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, liveTaibenRemovePop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_remove, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, liveTaibenRemovePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_edit, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, liveTaibenRemovePop));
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

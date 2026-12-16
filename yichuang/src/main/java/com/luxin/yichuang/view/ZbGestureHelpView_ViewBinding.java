package com.luxin.yichuang.view;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbGestureHelpView_ViewBinding implements Unbinder {
    public ZbGestureHelpView a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZbGestureHelpView a;

        public a(ZbGestureHelpView_ViewBinding zbGestureHelpView_ViewBinding, ZbGestureHelpView zbGestureHelpView) {
            this.a = zbGestureHelpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ZbGestureHelpView a;

        public b(ZbGestureHelpView_ViewBinding zbGestureHelpView_ViewBinding, ZbGestureHelpView zbGestureHelpView) {
            this.a = zbGestureHelpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ZbGestureHelpView_ViewBinding(ZbGestureHelpView zbGestureHelpView, View view) {
        this.a = zbGestureHelpView;
        zbGestureHelpView.viewState = Utils.findRequiredView(view, R.id.view_state, "field 'viewState'");
        zbGestureHelpView.tvForeground = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_foreground, "field 'tvForeground'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_help, "field 'tvHelp' and method 'onClick'");
        zbGestureHelpView.tvHelp = (TextView) Utils.castView(findRequiredView, R.id.tv_help, "field 'tvHelp'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, zbGestureHelpView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_know, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, zbGestureHelpView));
    }

    @CallSuper
    public void unbind() {
        ZbGestureHelpView zbGestureHelpView = this.a;
        if (zbGestureHelpView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        zbGestureHelpView.viewState = null;
        zbGestureHelpView.tvForeground = null;
        zbGestureHelpView.tvHelp = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

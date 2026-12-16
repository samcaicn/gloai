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
public class CopyTkLinkTipPop_ViewBinding implements Unbinder {
    public CopyTkLinkTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ CopyTkLinkTipPop a;

        public a(CopyTkLinkTipPop_ViewBinding copyTkLinkTipPop_ViewBinding, CopyTkLinkTipPop copyTkLinkTipPop) {
            this.a = copyTkLinkTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ CopyTkLinkTipPop a;

        public b(CopyTkLinkTipPop_ViewBinding copyTkLinkTipPop_ViewBinding, CopyTkLinkTipPop copyTkLinkTipPop) {
            this.a = copyTkLinkTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public CopyTkLinkTipPop_ViewBinding(CopyTkLinkTipPop copyTkLinkTipPop, View view) {
        this.a = copyTkLinkTipPop;
        copyTkLinkTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        copyTkLinkTipPop.tvTkContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tk_content, "field 'tvTkContent'", TextView.class);
        copyTkLinkTipPop.tvTkTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tk_time, "field 'tvTkTime'", TextView.class);
        copyTkLinkTipPop.tvTkLink = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tk_link, "field 'tvTkLink'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, copyTkLinkTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362658, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, copyTkLinkTipPop));
    }

    @CallSuper
    public void unbind() {
        CopyTkLinkTipPop copyTkLinkTipPop = this.a;
        if (copyTkLinkTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        copyTkLinkTipPop.tvTipTitle = null;
        copyTkLinkTipPop.tvTkContent = null;
        copyTkLinkTipPop.tvTkTime = null;
        copyTkLinkTipPop.tvTkLink = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

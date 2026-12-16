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
public class CopyLinkPop_ViewBinding implements Unbinder {
    public CopyLinkPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ CopyLinkPop a;

        public a(CopyLinkPop_ViewBinding copyLinkPop_ViewBinding, CopyLinkPop copyLinkPop) {
            this.a = copyLinkPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public CopyLinkPop_ViewBinding(CopyLinkPop copyLinkPop, View view) {
        this.a = copyLinkPop;
        copyLinkPop.tvLink = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_link, "field 'tvLink'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_copy, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, copyLinkPop));
    }

    @CallSuper
    public void unbind() {
        CopyLinkPop copyLinkPop = this.a;
        if (copyLinkPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        copyLinkPop.tvLink = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

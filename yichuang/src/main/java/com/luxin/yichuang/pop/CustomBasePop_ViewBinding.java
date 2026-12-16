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
public class CustomBasePop_ViewBinding implements Unbinder {
    public CustomBasePop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ CustomBasePop a;

        public a(CustomBasePop_ViewBinding customBasePop_ViewBinding, CustomBasePop customBasePop) {
            this.a = customBasePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ CustomBasePop a;

        public b(CustomBasePop_ViewBinding customBasePop_ViewBinding, CustomBasePop customBasePop) {
            this.a = customBasePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public CustomBasePop_ViewBinding(CustomBasePop customBasePop, View view) {
        this.a = customBasePop;
        customBasePop.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
        customBasePop.ivPic = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_pic, "field 'ivPic'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvBtn' and method 'onViewClicked'");
        customBasePop.tvBtn = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvBtn'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, customBasePop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onViewClicked'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, customBasePop));
    }

    @CallSuper
    public void unbind() {
        CustomBasePop customBasePop = this.a;
        if (customBasePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        customBasePop.tvTitle = null;
        customBasePop.ivPic = null;
        customBasePop.tvBtn = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

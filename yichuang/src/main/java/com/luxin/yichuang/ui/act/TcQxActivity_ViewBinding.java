package com.luxin.yichuang.ui.act;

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
public class TcQxActivity_ViewBinding implements Unbinder {
    public TcQxActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TcQxActivity a;

        public a(TcQxActivity_ViewBinding tcQxActivity_ViewBinding, TcQxActivity tcQxActivity) {
            this.a = tcQxActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TcQxActivity a;

        public b(TcQxActivity_ViewBinding tcQxActivity_ViewBinding, TcQxActivity tcQxActivity) {
            this.a = tcQxActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TcQxActivity a;

        public c(TcQxActivity_ViewBinding tcQxActivity_ViewBinding, TcQxActivity tcQxActivity) {
            this.a = tcQxActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TcQxActivity_ViewBinding(TcQxActivity tcQxActivity, View view) {
        this.a = tcQxActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_xf_qx, "field 'tvXfQx' and method 'onClick'");
        tcQxActivity.tvXfQx = (TextView) Utils.castView(findRequiredView, R.id.tv_xf_qx, "field 'tvXfQx'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tcQxActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_ly_qx, "field 'tvLyQx' and method 'onClick'");
        tcQxActivity.tvLyQx = (TextView) Utils.castView(findRequiredView2, R.id.tv_ly_qx, "field 'tvLyQx'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tcQxActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_fz_qx, "field 'tvFzQx' and method 'onClick'");
        tcQxActivity.tvFzQx = (TextView) Utils.castView(findRequiredView3, R.id.tv_fz_qx, "field 'tvFzQx'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, tcQxActivity));
        tcQxActivity.ivHelp = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_help, "field 'ivHelp'", ImageView.class);
    }

    @CallSuper
    public void unbind() {
        TcQxActivity tcQxActivity = this.a;
        if (tcQxActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tcQxActivity.tvXfQx = null;
        tcQxActivity.tvLyQx = null;
        tcQxActivity.tvFzQx = null;
        tcQxActivity.ivHelp = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

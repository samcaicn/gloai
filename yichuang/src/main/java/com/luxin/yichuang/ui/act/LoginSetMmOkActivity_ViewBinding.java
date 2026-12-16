package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginSetMmOkActivity_ViewBinding implements Unbinder {
    public LoginSetMmOkActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LoginSetMmOkActivity a;

        public a(LoginSetMmOkActivity_ViewBinding loginSetMmOkActivity_ViewBinding, LoginSetMmOkActivity loginSetMmOkActivity) {
            this.a = loginSetMmOkActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LoginSetMmOkActivity_ViewBinding(LoginSetMmOkActivity loginSetMmOkActivity, View view) {
        this.a = loginSetMmOkActivity;
        loginSetMmOkActivity.tvPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_phone, "field 'tvPhone'", TextView.class);
        loginSetMmOkActivity.tvMm = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_mm, "field 'tvMm'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_use_mm, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, loginSetMmOkActivity));
    }

    @CallSuper
    public void unbind() {
        LoginSetMmOkActivity loginSetMmOkActivity = this.a;
        if (loginSetMmOkActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        loginSetMmOkActivity.tvPhone = null;
        loginSetMmOkActivity.tvMm = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

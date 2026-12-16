package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginSetMmActivity_ViewBinding implements Unbinder {
    public LoginSetMmActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LoginSetMmActivity a;

        public a(LoginSetMmActivity_ViewBinding loginSetMmActivity_ViewBinding, LoginSetMmActivity loginSetMmActivity) {
            this.a = loginSetMmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LoginSetMmActivity a;

        public b(LoginSetMmActivity_ViewBinding loginSetMmActivity_ViewBinding, LoginSetMmActivity loginSetMmActivity) {
            this.a = loginSetMmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LoginSetMmActivity_ViewBinding(LoginSetMmActivity loginSetMmActivity, View view) {
        this.a = loginSetMmActivity;
        loginSetMmActivity.tvPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_phone, "field 'tvPhone'", TextView.class);
        loginSetMmActivity.etNewMm = (EditText) Utils.findRequiredViewAsType(view, R.id.et_new_mm, "field 'etNewMm'", EditText.class);
        loginSetMmActivity.etConfirmNewMm = (EditText) Utils.findRequiredViewAsType(view, R.id.et_confirm_new_mm, "field 'etConfirmNewMm'", EditText.class);
        loginSetMmActivity.tvMmNoYz = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_mm_no_yz, "field 'tvMmNoYz'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_use_mm, "field 'tvUseMm' and method 'onClick'");
        loginSetMmActivity.tvUseMm = (TextView) Utils.castView(findRequiredView, R.id.tv_use_mm, "field 'tvUseMm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, loginSetMmActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_after_set, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, loginSetMmActivity));
    }

    @CallSuper
    public void unbind() {
        LoginSetMmActivity loginSetMmActivity = this.a;
        if (loginSetMmActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        loginSetMmActivity.tvPhone = null;
        loginSetMmActivity.etNewMm = null;
        loginSetMmActivity.etConfirmNewMm = null;
        loginSetMmActivity.tvMmNoYz = null;
        loginSetMmActivity.tvUseMm = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

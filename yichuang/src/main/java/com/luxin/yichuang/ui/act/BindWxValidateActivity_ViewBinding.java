package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BindWxValidateActivity_ViewBinding implements Unbinder {
    public BindWxValidateActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ BindWxValidateActivity a;

        public a(BindWxValidateActivity_ViewBinding bindWxValidateActivity_ViewBinding, BindWxValidateActivity bindWxValidateActivity) {
            this.a = bindWxValidateActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ BindWxValidateActivity a;

        public b(BindWxValidateActivity_ViewBinding bindWxValidateActivity_ViewBinding, BindWxValidateActivity bindWxValidateActivity) {
            this.a = bindWxValidateActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ BindWxValidateActivity a;

        public c(BindWxValidateActivity_ViewBinding bindWxValidateActivity_ViewBinding, BindWxValidateActivity bindWxValidateActivity) {
            this.a = bindWxValidateActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public BindWxValidateActivity_ViewBinding(BindWxValidateActivity bindWxValidateActivity, View view) {
        this.a = bindWxValidateActivity;
        bindWxValidateActivity.llValidateSuccess = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_validate_success, "field 'llValidateSuccess'", LinearLayout.class);
        bindWxValidateActivity.tvPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_phone, "field 'tvPhone'", TextView.class);
        bindWxValidateActivity.etCode = (EditText) Utils.findRequiredViewAsType(view, R.id.et_code, "field 'etCode'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_get_code, "field 'tvGetCode' and method 'onClick'");
        bindWxValidateActivity.tvGetCode = (TextView) Utils.castView(findRequiredView, R.id.tv_get_code, "field 'tvGetCode'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, bindWxValidateActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_go_bind, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, bindWxValidateActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_validate, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, bindWxValidateActivity));
    }

    @CallSuper
    public void unbind() {
        BindWxValidateActivity bindWxValidateActivity = this.a;
        if (bindWxValidateActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        bindWxValidateActivity.llValidateSuccess = null;
        bindWxValidateActivity.tvPhone = null;
        bindWxValidateActivity.etCode = null;
        bindWxValidateActivity.tvGetCode = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

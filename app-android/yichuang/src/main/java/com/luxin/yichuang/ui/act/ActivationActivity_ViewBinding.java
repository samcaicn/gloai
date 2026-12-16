package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.NiceImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivationActivity_ViewBinding implements Unbinder {
    public ActivationActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ActivationActivity a;

        public a(ActivationActivity_ViewBinding activationActivity_ViewBinding, ActivationActivity activationActivity) {
            this.a = activationActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ActivationActivity a;

        public b(ActivationActivity_ViewBinding activationActivity_ViewBinding, ActivationActivity activationActivity) {
            this.a = activationActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ActivationActivity a;

        public c(ActivationActivity_ViewBinding activationActivity_ViewBinding, ActivationActivity activationActivity) {
            this.a = activationActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ActivationActivity_ViewBinding(ActivationActivity activationActivity, View view) {
        this.a = activationActivity;
        activationActivity.ivUserHead = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUserHead'", NiceImageView.class);
        activationActivity.tvUserName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_name, "field 'tvUserName'", TextView.class);
        activationActivity.ivVipType = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_vip_type, "field 'ivVipType'", ImageView.class);
        activationActivity.tvActivityonTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_activition_tip, "field 'tvActivityonTip'", TextView.class);
        activationActivity.tvJhPhoneTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jh_phone_tip, "field 'tvJhPhoneTip'", TextView.class);
        activationActivity.etInvitation = (EditText) Utils.findRequiredViewAsType(view, R.id.et_invitation, "field 'etInvitation'", EditText.class);
        activationActivity.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        activationActivity.tvJhVipJhmTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jh_vip_jhm_tip, "field 'tvJhVipJhmTip'", TextView.class);
        activationActivity.ivJhVipDdhTip = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_jh_vip_ddh_tip, "field 'ivJhVipDdhTip'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_help, "field 'tvHelp' and method 'onClick'");
        activationActivity.tvHelp = (TextView) Utils.castView(findRequiredView, R.id.tv_help, "field 'tvHelp'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, activationActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_now_invitation, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, activationActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_paste, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, activationActivity));
    }

    @CallSuper
    public void unbind() {
        ActivationActivity activationActivity = this.a;
        if (activationActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        activationActivity.ivUserHead = null;
        activationActivity.tvUserName = null;
        activationActivity.ivVipType = null;
        activationActivity.tvActivityonTip = null;
        activationActivity.tvJhPhoneTip = null;
        activationActivity.etInvitation = null;
        activationActivity.tvTipTitle = null;
        activationActivity.tvJhVipJhmTip = null;
        activationActivity.ivJhVipDdhTip = null;
        activationActivity.tvHelp = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

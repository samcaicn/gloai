package com.luxin.yichuang.pop;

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

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class InvitationCodeFillPop_ViewBinding implements Unbinder {
    public InvitationCodeFillPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ InvitationCodeFillPop a;

        public a(InvitationCodeFillPop_ViewBinding invitationCodeFillPop_ViewBinding, InvitationCodeFillPop invitationCodeFillPop) {
            this.a = invitationCodeFillPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ InvitationCodeFillPop a;

        public b(InvitationCodeFillPop_ViewBinding invitationCodeFillPop_ViewBinding, InvitationCodeFillPop invitationCodeFillPop) {
            this.a = invitationCodeFillPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ InvitationCodeFillPop a;

        public c(InvitationCodeFillPop_ViewBinding invitationCodeFillPop_ViewBinding, InvitationCodeFillPop invitationCodeFillPop) {
            this.a = invitationCodeFillPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public InvitationCodeFillPop_ViewBinding(InvitationCodeFillPop invitationCodeFillPop, View view) {
        this.a = invitationCodeFillPop;
        invitationCodeFillPop.editInvitation = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_invitation, "field 'editInvitation'", EditText.class);
        invitationCodeFillPop.ivBg = (ImageView) Utils.findRequiredViewAsType(view, 2131362373, "field 'ivBg'", ImageView.class);
        invitationCodeFillPop.tvTip = (TextView) Utils.findRequiredViewAsType(view, 2131365523, "field 'tvTip'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_ctrl, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, invitationCodeFillPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_invitation, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, invitationCodeFillPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, invitationCodeFillPop));
    }

    @CallSuper
    public void unbind() {
        InvitationCodeFillPop invitationCodeFillPop = this.a;
        if (invitationCodeFillPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        invitationCodeFillPop.editInvitation = null;
        invitationCodeFillPop.ivBg = null;
        invitationCodeFillPop.tvTip = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.luxin.yichuang.R;
import com.six.common.app.CommonApp;
import glide.t_.a.f;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginAgreementPop extends BasePopupWindow {
    public glide.w_.a.i.b.a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LoginAgreementPop.this.f();
            if (LoginAgreementPop.this.k != null) {
                LoginAgreementPop.this.k.cancel();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LoginAgreementPop.this.f();
            if (LoginAgreementPop.this.k != null) {
                LoginAgreementPop.this.k.affirm();
            }
        }
    }

    public LoginAgreementPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_login_agreement_tips);
        TextView textView = (TextView) e.findViewById(2131365643);
        TextView textView2 = (TextView) e.findViewById(2131365581);
        TextView textView3 = (TextView) e.findViewById(2131364632);
        TextView textView4 = (TextView) e.findViewById(2131365069);
        String l = c.l();
        glide.b("showAgreementTips:APP_NAME:" + l);
        textView.setText(String.format("欢迎您使用“%s”", l));
        String str = glide.w_.a.f.g_.a.a;
        String str2 = glide.w_.a.f.g_.a.b;
        SpannableString spannableString = new SpannableString("我们非常重视您的个人信息和隐私保护。在您使用“易创相机”服务之前，请仔细阅读《用户协议》和《隐私政策》我们将严格按照经您同意的各项条款使用您的个人信息，以便为您提供更好的服务。");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(CommonApp.e().getResources().getColor(2131099838));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(CommonApp.e().getResources().getColor(2131099838));
        spannableString.setSpan(foregroundColorSpan, 38, 44, 17);
        spannableString.setSpan(foregroundColorSpan2, 45, 51, 17);
        spannableString.setSpan(new glide.w_.a.k.a(i(), "用户协议", str), 38, 44, 17);
        spannableString.setSpan(new glide.w_.a.k.a(i(), "隐私政策", str2), 45, 51, 17);
        textView2.setHighlightColor(CommonApp.e().getResources().getColor(2131099961));
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setText(spannableString);
        textView4.setOnClickListener(new a());
        textView3.setOnClickListener(new b());
        return e;
    }

    public void f0(glide.w_.a.i.b.a aVar) {
        this.k = aVar;
    }
}

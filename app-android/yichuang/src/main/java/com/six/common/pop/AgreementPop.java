package com.six.common.pop;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.six.common.R;
import com.six.common.app.CommonApp;
import glide.t_.a.f;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AgreementPop extends BasePopupWindow {
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public long o;
    public glide.w_.a.i.b.a p;
    public boolean q;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!AgreementPop.this.q) {
                AgreementPop.this.f();
            } else {
                if (System.currentTimeMillis() - AgreementPop.this.o <= 2000) {
                    AgreementPop.this.i().finish();
                    return;
                }
                AgreementPop.this.o = System.currentTimeMillis();
                glide.w_.a.m.b.f("再按一次退出应用");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            glide.w_.a.b.b.E();
            AgreementPop.this.f();
            if (AgreementPop.this.p != null) {
                AgreementPop.this.p.affirm();
            }
        }
    }

    public AgreementPop(Context context) {
        super(context);
        this.q = true;
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(R.color.black_40));
    }

    public View b() {
        View e = e(R.layout.pop_agreement_tips);
        this.k = (TextView) e.findViewById(R.id.tv_welcome_usage);
        this.l = (TextView) e.findViewById(R.id.tv_user_agreement_and_privacy_policy);
        this.m = (TextView) e.findViewById(R.id.tv_no_consent);
        this.n = (TextView) e.findViewById(R.id.tv_consent);
        try {
            String l = c.l();
            glide.b("showAgreementTips:APP_NAME:" + l);
            this.k.setText(String.format("欢迎您使用“%s”软件及相关服务!", l));
            String str = glide.w_.a.f.g_.a.a;
            String str2 = glide.w_.a.f.g_.a.b;
            SpannableString spannableString = new SpannableString("在您使用本软件前，请您认真阅读并了解《用户协议》和《隐私政策》，以了解我们的服务内容和我们在收集和使用您相关个人信息时的处理规则。我们将严格按照服务协议和隐私政策为您提供服务，保护您的个人信息。");
            Resources resources = CommonApp.e().getResources();
            int i = R.color.color_36A0FD;
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(resources.getColor(i));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(CommonApp.e().getResources().getColor(i));
            spannableString.setSpan(foregroundColorSpan, 18, 24, 17);
            spannableString.setSpan(foregroundColorSpan2, 25, 31, 17);
            spannableString.setSpan(new glide.w_.a.k.a(i(), "用户协议", str), 18, 24, 17);
            spannableString.setSpan(new glide.w_.a.k.a(i(), "隐私政策", str2), 25, 31, 17);
            this.l.setHighlightColor(CommonApp.e().getResources().getColor(R.color.transparent));
            this.l.setMovementMethod(LinkMovementMethod.getInstance());
            this.l.setText(spannableString);
            this.m.setOnClickListener(new a());
            this.n.setOnClickListener(new b());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return e;
    }

    public void i0(glide.w_.a.i.b.a aVar) {
        this.p = aVar;
    }

    public void j0(boolean z) {
        this.q = z;
    }
}

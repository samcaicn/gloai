package com.yunke.helper.dialog;
public final class LaunchAgreementDialog$getdisAgreementSpannableString$2 extends android.text.style.ClickableSpan {
    final synthetic com.yunke.helper.dialog.LaunchAgreementDialog a;

    LaunchAgreementDialog$getdisAgreementSpannableString$2(com.yunke.helper.dialog.LaunchAgreementDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "widget");
        ((android.widget.TextView) p3).setHighlightColor(androidx.core.content.ContextCompat.getColor(this.a.getContext(), 2131099987));
        com.yunke.common.module.web.WebActivity.P(this.a.getContext(), com.yunke.common.net.d.e(), "隐私政策");
        return;
    }

    public void updateDrawState(android.text.TextPaint p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ds");
        p2.setUnderlineText(0);
        return;
    }
}

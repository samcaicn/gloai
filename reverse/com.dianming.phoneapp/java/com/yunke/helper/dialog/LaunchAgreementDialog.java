package com.yunke.helper.dialog;
public final class LaunchAgreementDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int A = 8;
    private final com.yunke.helper.dialog.LaunchAgreementDialog$LaunchAgreementDialogListener w;
    private int x;
    private com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding y;
    private final android.view.View$OnClickListener z;

    static LaunchAgreementDialog()
    {
        return;
    }

    public LaunchAgreementDialog(android.content.Context p2, com.yunke.helper.dialog.LaunchAgreementDialog$LaunchAgreementDialogListener p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "listener");
        super(p2);
        super.w = p3;
        super.z = new com.yunke.helper.dialog.d1(super);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.LaunchAgreementDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.LaunchAgreementDialog.Y(p0, p1);
        return;
    }

    private final void W()
    {
        android.widget.TextView v0_0 = this.y;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v3_0;
        if (this.x != 0) {
            v3_0 = "温馨提示";
        } else {
            v3_0 = "个人信息保护提示";
        }
        v0_0.tvTitle.setText(v3_0);
        android.widget.TextView v0_1 = this.y;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        String v3_2;
        android.widget.TextView v0_2 = v0_1.tvContent;
        if (this.x != 0) {
            v3_2 = this.getdisAgreementSpannableString();
        } else {
            v3_2 = this.getAgreementSpannableString();
        }
        v0_2.setText(v3_2);
        android.widget.TextView v0_3 = this.y;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvContent.setMovementMethod(android.text.method.ScrollingMovementMethod.getInstance());
        android.widget.TextView v0_5 = this.y;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvContent.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
        android.widget.TextView v0_7 = this.y;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        String v3_6;
        if (this.x != 0) {
            v3_6 = "同意并继续";
        } else {
            v3_6 = "同意";
        }
        v0_7.tvAgree.setText(v3_6);
        android.widget.TextView v0_9 = this.y;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v1_2;
        if (this.x != 0) {
            v1_2 = "放弃使用";
        } else {
            v1_2 = "不同意";
        }
        v1_0.tvDisagree.setText(v1_2);
        return;
    }

    private final void X()
    {
        this.W();
        android.widget.TextView v0_0 = this.y;
        android.view.View$OnClickListener v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvAgree.setOnClickListener(this.z);
        android.widget.TextView v0_1 = this.y;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvDisagree.setOnClickListener(this.z);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.LaunchAgreementDialog p4, android.view.View p5)
    {
        int v5_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_1 = 0;
        if (p5 == 0) {
            v5_4 = 0;
        } else {
            v5_4 = Integer.valueOf(p5.getId());
        }
        com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding v1_0 = p4.y;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding v1_2 = v1_0.tvAgree.getId();
        if ((v5_4 == 0) || (v5_4.intValue() != v1_2)) {
            com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding v1_3 = p4.y;
            if (v1_3 != null) {
                v0_1 = v1_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            int v0_3 = v0_1.tvDisagree.getId();
            if ((v5_4 != 0) && (v5_4.intValue() == v0_3)) {
                if (p4.x != 0) {
                    p4.t();
                    p4.w.b();
                } else {
                    p4.x = 1;
                    p4.W();
                    return;
                }
            }
            return;
        } else {
            p4.w.a();
            p4.t();
            return;
        }
    }

    private final android.text.SpannableString getAgreementSpannableString()
    {
        android.text.SpannableString v0_0 = this.y;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.text.SpannableString v0_4 = v0_0.tvContentTitle;
        com.yunke.helper.dialog.LaunchAgreementDialog$getAgreementSpannableString$2 v1_11 = com.blankj.utilcode.util.h.l();
        int v2_7 = new StringBuilder();
        v2_7.append("欢迎使用");
        v2_7.append(v1_11);
        v2_7.append("！");
        v0_4.setText(v2_7.toString());
        android.text.SpannableString v0_3 = new android.text.SpannableString("我们将通过《用户协议》和《隐私政策》，帮助您了解我们为您提供的服务、我们如何处理个人信息以及您享有的权利。我们会严格按照相关法律法规要求，采取各种安全措施来保护您的个人信息。\n点击“同意”按钮，表示您已知情并同意以上协议和以下约定。\n1.为了保障软件的安全运行和账户安全，帮助实现用户一键登录行为、统计分析、推送信息，以及支持微信分享和微信支付，我们会申请收集您的设备识别信息(含设备标识符、IP地址、MAC地址、Android ID、GUID、互联网服务提供商及网络状态)、IMSI、安装的应用信息或运行中的进程信息、浏览器、会话启动/停止时间。\n2.上传或拍摄图片、视频，需要使用您的存储、相机、麦克风权限。\n3.我们可能会申请位置权限，用于为您推荐您可能感兴趣的内容。\n4.为了帮助您发现更多朋友，我们会申请通讯录权限。\n5.为了帮助您执行一些自动化操作，我们会申请无障碍权限。\n6.我们尊重您的选择权，您可以访问、修改、删除您的个人信息并管理您的授权，我们也为您提供注销、投诉渠道。");
        v0_3.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099987)), 5, 11, 17);
        v0_3.setSpan(new com.yunke.helper.dialog.LaunchAgreementDialog$getAgreementSpannableString$1(this), 5, 11, 17);
        v0_3.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099987)), 12, 18, 17);
        v0_3.setSpan(new com.yunke.helper.dialog.LaunchAgreementDialog$getAgreementSpannableString$2(this), 12, 18, 17);
        return v0_3;
    }

    private final android.text.SpannableString getdisAgreementSpannableString()
    {
        android.text.SpannableString v0_0 = this.y;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvContentTitle.setText("");
        android.text.SpannableString v0_1 = new android.text.SpannableString("如果您不同意《用户协议》和《隐私政策》，很遗憾我们将无法为您提供服务。\n您需要同意以上协议后，才能使用小红书。\n我们将严格按照相关法律法规要求，坚决保障您的个人隐私和信息安全。");
        v0_1.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099987)), 6, 12, 17);
        v0_1.setSpan(new com.yunke.helper.dialog.LaunchAgreementDialog$getdisAgreementSpannableString$1(this), 6, 12, 17);
        v0_1.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099987)), 13, 19, 17);
        v0_1.setSpan(new com.yunke.helper.dialog.LaunchAgreementDialog$getdisAgreementSpannableString$2(this), 13, 19, 17);
        return v0_1;
    }

    protected void J()
    {
        super.J();
        com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding v0_1 = com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(popupImplView)");
        this.y = v0_1;
        this.X();
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559110;
    }
}

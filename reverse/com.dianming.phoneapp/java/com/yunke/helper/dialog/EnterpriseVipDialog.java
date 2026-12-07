package com.yunke.helper.dialog;
public final class EnterpriseVipDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private int y;

    static EnterpriseVipDialog()
    {
        return;
    }

    public EnterpriseVipDialog(android.content.Context p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = p3;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.EnterpriseVipDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.EnterpriseVipDialog.X(p0, p1);
        return;
    }

    private static final void X(com.yunke.helper.dialog.EnterpriseVipDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        com.yunke.helper.dialog.o0 v1_0;
        super.J();
        com.lihang.ShadowLayout v0_0 = this.y;
        switch (v0_0) {
            case 7:
                v1_0 = "该功能仅限企业高级版使用\n您当前所在企业为标准版\n请联系管理员升级后使用";
                break;
            case 8:
                v1_0 = "该功能仅限企业智能托管旗舰版使用\n您当前所在企业为标准版\n请联系管理员升级后使用";
                break;
            case 9:
                v1_0 = "该功能仅限企业智能托管旗舰版使用\n您当前所在企业为高级版\n请联系管理员升级后使用";
                break;
            case 10:
                v1_0 = "该 AI 功能现已向您的版本开放。\n首次使用前，请联系客户成功完成服务配置并充值 AI 点数。";
                break;
            case 11:
                v1_0 = "当前 AI 点数余额不足，请联系客户成功充值 AI 点数。";
                break;
            case 12:
                v1_0 = "暂时无法使用，请稍后再试。\n如持续无法使用，请联系客户成功处理。";
                break;
            case 13:
                v1_0 = "该功能仅限企业高级版/旗舰版使用\n您当前所在企业为标准版\n请联系客户成功升级后使用";
                break;
            default:
                v1_0 = "该功能仅限SVIP会员使用\n请升级后使用";
        }
        if (v0_0 == 11) {
            ((android.widget.TextView) this.findViewById(2131366050)).setText("AI 点数不足");
        }
        ((android.widget.TextView) this.findViewById(2131365517)).setText(v1_0);
        ((com.lihang.ShadowLayout) this.findViewById(2131364582)).setOnClickListener(new com.yunke.helper.dialog.o0(this));
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559102;
    }

    protected int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}

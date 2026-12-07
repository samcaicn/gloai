package com.yunke.helper.dialog;
public final class AiPointReminderDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int A = 8;
    private com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener y;
    private int z;

    static AiPointReminderDialog()
    {
        return;
    }

    public AiPointReminderDialog(android.content.Context p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.z = p3;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AiPointReminderDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AiPointReminderDialog.Z(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.AiPointReminderDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AiPointReminderDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.AiPointReminderDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.onClick();
        }
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.AiPointReminderDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        com.yunke.helper.dialog.o v1_0;
        super.J();
        String v0_0 = this.z;
        switch (v0_0) {
            case 1:
                v1_0 = "今日的AI点数使用已经到达企业分配上限，如需继续使用，请联系管理员操作";
                break;
            case 2:
                v1_0 = "今日的AI点数使用已经到达设置上限，如需继续使用，可在设置中修改限额";
                break;
            case 3:
                v1_0 = "点数已用光，请充值后继续使用";
                break;
            case 4:
                v1_0 = "企业点数已经用光\n请联系管理员充值，充值后继续使用";
                break;
            case 5:
                v1_0 = "点数即将用光，请及时联系管理员进行\n充值，以免影响使用";
                break;
            case 6:
                v1_0 = "此功能针对SVIP开放";
                break;
            case 7:
                v1_0 = "此功能针对VIP会员开放";
                break;
            default:
                v1_0 = "该功能仅限SVIP会员使用\n请升级后使用";
        }
        String v0_1;
        if (v0_0 != 3) {
            if ((v0_0 != 6) && (v0_0 != 7)) {
                v0_1 = "继续";
            } else {
                v0_1 = "去升级";
            }
        } else {
            v0_1 = "去充值";
        }
        ((android.widget.TextView) this.findViewById(2131365801)).setText(v0_1);
        ((android.widget.TextView) this.findViewById(2131365517)).setText(v1_0);
        ((com.lihang.ShadowLayout) this.findViewById(2131364635)).setOnClickListener(new com.yunke.helper.dialog.n(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364613)).setOnClickListener(new com.yunke.helper.dialog.o(this));
        return;
    }

    public final com.yunke.helper.dialog.AiPointReminderDialog a0(com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559082;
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

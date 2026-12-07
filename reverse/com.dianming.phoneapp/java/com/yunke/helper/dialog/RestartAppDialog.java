package com.yunke.helper.dialog;
public final class RestartAppDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int C = 8;
    private kotlin.jvm.functions.Function0 A;
    private android.widget.TextView B;
    private final int y;
    private android.os.CountDownTimer z;

    static RestartAppDialog()
    {
        return;
    }

    public RestartAppDialog(android.content.Context p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = p3;
        return;
    }

    public static final synthetic android.widget.TextView W(com.yunke.helper.dialog.RestartAppDialog p0)
    {
        return p0.B;
    }

    public static final synthetic kotlin.jvm.functions.Function0 X(com.yunke.helper.dialog.RestartAppDialog p0)
    {
        return p0.A;
    }

    private final void Y()
    {
        this.z = new com.yunke.helper.dialog.RestartAppDialog$startCountdown$1(this, ((long) (this.y * 1000))).start();
        return;
    }

    protected void J()
    {
        super.J();
        android.widget.TextView v0_1 = this.findViewById(2131365574);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "findViewById(R.id.tv_msg)");
        this.B = ((android.widget.TextView) v0_1);
        this.Y();
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559129;
    }

    public final void setRestartListener(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.A = p2;
        return;
    }

    public void t()
    {
        android.os.CountDownTimer v0 = this.z;
        if (v0 != null) {
            v0.cancel();
        }
        super.t();
        return;
    }
}

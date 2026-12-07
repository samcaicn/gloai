package com.yunke.helper.dialog.loading;
public final class WebViewLoadingDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int A = 8;
    private android.widget.ImageView y;
    private boolean z;

    static WebViewLoadingDialog()
    {
        return;
    }

    public WebViewLoadingDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.loading.WebViewLoadingDialog p0)
    {
        com.yunke.helper.dialog.loading.WebViewLoadingDialog.c0(p0);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.loading.WebViewLoadingDialog p0, android.widget.ImageView p1)
    {
        com.yunke.helper.dialog.loading.WebViewLoadingDialog.b0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.loading.WebViewLoadingDialog p0)
    {
        com.yunke.helper.dialog.loading.WebViewLoadingDialog.Z(p0);
        return;
    }

    private static final void Z(com.yunke.helper.dialog.loading.WebViewLoadingDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.a0();
        return;
    }

    private final void a0()
    {
        android.view.ViewPropertyAnimator v0_0 = this.y;
        if ((v0_0 != null) && ((v0_0.isAttachedToWindow()) && (!this.z))) {
            this.z = 1;
            v0_0.animate().rotationBy(1135869952).setDuration(1000).setInterpolator(new android.view.animation.LinearInterpolator()).withEndAction(new com.yunke.helper.dialog.loading.b(this, v0_0)).start();
        }
        return;
    }

    private static final void b0(com.yunke.helper.dialog.loading.WebViewLoadingDialog p2, android.widget.ImageView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$view");
        if ((!p2.z) || (!p3.isAttachedToWindow())) {
            p2.z = 0;
            return;
        } else {
            p3.setRotation(0);
            p3.animate().rotationBy(1135869952).setDuration(1000).setInterpolator(new android.view.animation.LinearInterpolator()).withEndAction(new com.yunke.helper.dialog.loading.a(p2)).start();
            return;
        }
    }

    private static final void c0(com.yunke.helper.dialog.loading.WebViewLoadingDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.a0();
        return;
    }

    private final void d0()
    {
        this.z = 0;
        android.widget.ImageView v0_1 = this.y;
        if ((v0_1 != null) && (v0_1.isAttachedToWindow())) {
            v0_1.animate().cancel();
            v0_1.clearAnimation();
            v0_1.setRotation(0);
        }
        return;
    }

    protected void J()
    {
        super.J();
        android.widget.ImageView v0_2 = ((android.widget.ImageView) this.findViewById(2131363459));
        this.y = v0_2;
        if (v0_2 != null) {
            v0_2.post(new com.yunke.helper.dialog.loading.c(this));
        }
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131560497;
    }

    public void t()
    {
        this.d0();
        super.t();
        return;
    }
}

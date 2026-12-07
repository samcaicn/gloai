package com.yunke.base.widget;
public final class a implements t.b {
    public final android.content.Context a;
    public com.yunke.base.widget.CommonLoadingDialog b;

    public a(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        this.a = p2;
        return;
    }

    public final com.yunke.base.widget.CommonLoadingDialog a(android.content.Context p1, boolean p2)
    {
        this = new com.yunke.base.widget.CommonLoadingDialog;
        this(p1);
        this.setCanceledOnTouchOutside(0);
        if (p2) {
            this.show();
        }
        return this;
    }

    public final void b()
    {
        if (this.b == null) {
            this.b = this.a(this.a, 0);
        }
        return;
    }

    public void dismissLoadingDialog()
    {
        boolean v0_0 = this.b;
        if (v0_0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.isShowing()) {
                com.yunke.base.widget.CommonLoadingDialog v1_1 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                v1_1.dismiss();
            }
        }
        return;
    }

    public void dismissLoadingDialog(long p1, j4.a p3)
    {
        this = new UnsupportedOperationException;
        super("the method should be implemented by implementer of LoadingView");
        throw super;
    }

    public boolean isLoadingDialogShowing()
    {
        int v0_1 = this.b;
        if (v0_1 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            if (v0_1.isShowing()) {
                return 1;
            }
        }
        return 0;
    }

    public void showLoadingDialog()
    {
        this.showLoadingDialog(1);
        return;
    }

    public void showLoadingDialog(int p2, boolean p3)
    {
        CharSequence v2_1 = this.a.getText(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getText(...)");
        this.showLoadingDialog(v2_1, p3);
        return;
    }

    public void showLoadingDialog(CharSequence p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        this.b();
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.base.widget.CommonLoadingDialog v0_3 = this.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            v0_3.setMessage(p2);
        } else {
            com.yunke.base.widget.CommonLoadingDialog v2_2 = this.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
            v2_2.setMessage("");
        }
        com.yunke.base.widget.CommonLoadingDialog v2_1 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        v2_1.setCancelable(p3);
        com.yunke.base.widget.CommonLoadingDialog v1_1 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        v1_1.show();
        return;
    }

    public void showLoadingDialog(boolean p2)
    {
        this.showLoadingDialog("", p2);
        return;
    }

    public void showMessage(int p2)
    {
        CharSequence v2_1 = this.a.getText(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getText(...)");
        this.showMessage(v2_1);
        return;
    }

    public void showMessage(CharSequence p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        com.android.lib.base.utils.l.a.d(this.a, p2);
        return;
    }
}

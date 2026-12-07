package com.yunke.home.ui.dialog;
public final class ShowChangeDialogFragment extends com.lxj.xpopup.core.BottomPopupView {
    public String A;
    public com.yunke.home.ui.dialog.ShowChangeDialogFragment$a w;
    public final int x;
    public final int y;
    public final int z;

    public ShowChangeDialogFragment(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = 1;
        super.z = 2;
        super.A = "";
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.ShowChangeDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment.S(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.ShowChangeDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment.R(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.ShowChangeDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment.Q(p0, p1);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.ShowChangeDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        com.yunke.home.ui.dialog.ShowChangeDialogFragment$a v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.a(p0.x);
        }
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.ShowChangeDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        com.yunke.home.ui.dialog.ShowChangeDialogFragment$a v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.a(p0.y);
        }
        return;
    }

    public static final void S(com.yunke.home.ui.dialog.ShowChangeDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        com.yunke.home.ui.dialog.ShowChangeDialogFragment$a v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.a(p0.z);
        }
        return;
    }

    public void D()
    {
        super.D();
        if (!android.text.TextUtils.isEmpty(this.A)) {
            ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_del)).setText(this.A);
        }
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_change_name)).setOnClickListener(new com.yunke.home.ui.dialog.g1(this));
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_del)).setOnClickListener(new com.yunke.home.ui.dialog.h1(this));
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_cancel)).setOnClickListener(new com.yunke.home.ui.dialog.i1(this));
        return;
    }

    public final com.yunke.home.ui.dialog.ShowChangeDialogFragment T(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.A = p2;
        return this;
    }

    public final com.yunke.home.ui.dialog.ShowChangeDialogFragment U(com.yunke.home.ui.dialog.ShowChangeDialogFragment$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_show_video_change;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }
}

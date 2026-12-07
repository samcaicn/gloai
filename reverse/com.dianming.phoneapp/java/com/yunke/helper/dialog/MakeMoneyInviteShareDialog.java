package com.yunke.helper.dialog;
public final class MakeMoneyInviteShareDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int B = 8;
    private String A;
    private com.yunke.helper.dialog.MakeMoneyInviteShareDialog$OnClickListener y;
    private String z;

    static MakeMoneyInviteShareDialog()
    {
        return;
    }

    public MakeMoneyInviteShareDialog(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "newNul");
        super(p2);
        super.z = p3;
        super.A = p4;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MakeMoneyInviteShareDialog.f0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MakeMoneyInviteShareDialog.h0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MakeMoneyInviteShareDialog.g0(p0, p1);
        return;
    }

    public static synthetic void Z(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MakeMoneyInviteShareDialog.i0(p0, p1);
        return;
    }

    public static synthetic void a0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MakeMoneyInviteShareDialog.j0(p0, p1);
        return;
    }

    public static final synthetic String b0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0)
    {
        return p0.z;
    }

    public static final synthetic void c0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, String p1)
    {
        p0.A = p1;
        return;
    }

    public static final synthetic void d0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, String p1)
    {
        p0.z = p1;
        return;
    }

    private static final void f0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.MakeMoneyInviteShareDialog$OnClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.c();
        }
        p0.t();
        return;
    }

    private static final void g0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.MakeMoneyInviteShareDialog$OnClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    private static final void h0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.MakeMoneyInviteShareDialog$OnClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void i0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Context v3_4 = p2.A;
        String v0_2 = com.yunke.common.i.d().getUserId();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v3_4);
        v1_1.append("?inviterId=");
        v1_1.append(v0_2);
        com.blankj.utilcode.util.v.b(v1_1.toString());
        com.yunke.common.util.a.b(p2.getContext(), "链接已复制");
        p2.t();
        return;
    }

    private static final void j0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365770)).setText(com.yunke.login.l0.C().name);
        android.widget.ImageView v0_5 = ((com.yunke.common.widget.CircleImageView) this.findViewById(2131363571));
        com.yunke.helper.dialog.k1 v1_5 = com.yunke.common.utils.b0.h("key_wechat_head_url", "");
        if (android.text.TextUtils.isEmpty(v1_5)) {
            v1_5 = com.yunke.login.l0.C().headUrl;
        }
        if (!android.text.TextUtils.isEmpty(v1_5)) {
            com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545))).O(com.yunke.material.tools.photo.a.a(v1_5)).p1(v0_5);
        }
        if (!android.text.TextUtils.isEmpty(this.z)) {
            android.widget.ImageView v0_12 = ((android.widget.ImageView) this.findViewById(2131363702));
            com.yunke.helper.dialog.k1 v1_10 = com.bumptech.glide.b.F(this.getContext());
            android.graphics.Bitmap v2_6 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "context");
            v1_10.I(this.e0(v2_6)).p1(v0_12);
        } else {
            this.getShareUrl();
        }
        ((android.widget.TextView) this.findViewById(2131365207)).setText(this.getContentText());
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362627)).setOnClickListener(new com.yunke.helper.dialog.g1(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362626)).setOnClickListener(new com.yunke.helper.dialog.h1(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362543)).setOnClickListener(new com.yunke.helper.dialog.i1(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362330)).setOnClickListener(new com.yunke.helper.dialog.j1(this));
        ((android.widget.ImageView) this.findViewById(2131363490)).setOnClickListener(new com.yunke.helper.dialog.k1(this));
        return;
    }

    public final android.graphics.Bitmap e0(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        int v1 = com.yunke.helper.ui.DpUtil.a(p5, 65);
        android.graphics.Bitmap v5_2 = com.yunke.helper.ui.DpUtil.a(p5, 65);
        String v0_5 = this.z;
        String v2_0 = com.yunke.common.i.d().getUserId();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append(v0_5);
        v3_1.append("?inviterId=");
        v3_1.append(v2_0);
        android.graphics.Bitmap v5_1 = com.yunke.helper.vip.b.a(v3_1.toString(), v1, v5_2);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_1, "null cannot be cast to non-null type android.graphics.Bitmap");
        return v5_1;
    }

    public final android.text.SpannableString getContentText()
    {
        android.text.SpannableString v0_1 = new android.text.SpannableString("邀你使用「微小助」并赠送你7天VIP会员");
        v0_1.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099999)), 4, 9, 17);
        return v0_1;
    }

    protected int getImplLayoutId()
    {
        return 2131559117;
    }

    protected int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    public final void getShareUrl()
    {
        com.yunke.common.net.d.witchNewWxz().t().enqueue(new com.yunke.helper.dialog.MakeMoneyInviteShareDialog$getShareUrl$1(this));
        return;
    }

    public final com.yunke.helper.dialog.MakeMoneyInviteShareDialog k0(com.yunke.helper.dialog.MakeMoneyInviteShareDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }
}

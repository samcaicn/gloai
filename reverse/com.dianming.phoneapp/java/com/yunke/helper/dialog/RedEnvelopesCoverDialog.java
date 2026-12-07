package com.yunke.helper.dialog;
public final class RedEnvelopesCoverDialog extends androidx.fragment.app.DialogFragment {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding a;
    private int b;
    private boolean c;
    private com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity d;
    private String e;
    private String f;

    static RedEnvelopesCoverDialog()
    {
        return;
    }

    public RedEnvelopesCoverDialog()
    {
        this.e = "";
        this.f = "";
        return;
    }

    public static synthetic void m(com.yunke.helper.dialog.RedEnvelopesCoverDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.RedEnvelopesCoverDialog.s(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.dialog.RedEnvelopesCoverDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.RedEnvelopesCoverDialog.t(p0, p1);
        return;
    }

    public static final synthetic int o(com.yunke.helper.dialog.RedEnvelopesCoverDialog p0)
    {
        return p0.b;
    }

    public static final synthetic String p(com.yunke.helper.dialog.RedEnvelopesCoverDialog p0)
    {
        return p0.e;
    }

    private final void q()
    {
        com.yunke.common.net.d.witchNewWxz().h(new com.yunke.common.net.request.redenvelopes.RedEnvelopesAddCoverBody().setUrl(this.e)).enqueue(new com.yunke.helper.dialog.RedEnvelopesCoverDialog$addRedEnvelopesCover$1(this));
        return;
    }

    private final void r()
    {
        android.view.Window v0_0 = this.getDialog();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        android.view.Window v0_1 = v0_0.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
        v0_1.setBackgroundDrawableResource(2131100678);
        android.view.WindowManager$LayoutParams v1_2 = new android.view.WindowManager$LayoutParams();
        v1_2.width = -1;
        v1_2.height = -1;
        v0_1.setGravity(17);
        v0_1.setAttributes(v1_2);
        return;
    }

    private static final void s(com.yunke.helper.dialog.RedEnvelopesCoverDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.app.Dialog v0_1 = p0.getDialog();
        if (v0_1 != null) {
            v0_1.dismiss();
        }
        return;
    }

    private static final void t(com.yunke.helper.dialog.RedEnvelopesCoverDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (!p1.c) {
            org.greenrobot.eventbus.EventBus.getDefault().postSticky(new com.yunke.common.event.RedEnvelopesConverEvent().setType(p1.b).setCover(p1.d));
            android.app.Dialog v2_2 = p1.getDialog();
            if (v2_2 != null) {
                v2_2.dismiss();
            }
            p1.requireActivity().finish();
            return;
        } else {
            p1.q();
            return;
        }
    }

    public void onActivityCreated(android.os.Bundle p4)
    {
        super.onActivityCreated(p4);
        this.r();
        if (this.getArguments() != null) {
            android.widget.TextView v4_16 = this.getArguments();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_16);
            this.c = v4_16.getBoolean("iscreate", 0);
            android.widget.TextView v4_2 = this.getArguments();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
            this.b = v4_2.getInt("type");
            android.widget.TextView v4_4 = this.getArguments();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
            android.widget.TextView v4_5 = v4_4.getString("url", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "arguments!!.getString(\"url\", \"\")");
            this.e = v4_5;
            android.widget.TextView v4_7 = this.getArguments();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
            android.widget.TextView v4_8 = v4_7.getString("localPath", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "arguments!!.getString(\"localPath\", \"\")");
            this.f = v4_8;
            java.util.Objects.toString(this.d);
        }
        com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding v1_1 = 0;
        if (!this.c) {
            com.yunke.helper.widget.RoundCornerImageView v2_3;
            android.widget.TextView v4_11 = this.getArguments();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_11);
            android.widget.TextView v4_12 = v4_11.getSerializable("data");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_12, "null cannot be cast to non-null type com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity");
            this.d = ((com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity) v4_12);
            android.widget.TextView v4_15 = com.bumptech.glide.b.I(this.requireActivity());
            com.yunke.helper.widget.RoundCornerImageView v2_2 = this.d;
            if (v2_2 == null) {
                v2_3 = 0;
            } else {
                v2_3 = v2_2.getUrl();
            }
            android.widget.TextView v4_17 = v4_15.O(v2_3);
            com.yunke.helper.widget.RoundCornerImageView v2_4 = this.a;
            if (v2_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_4 = 0;
            }
            v4_17.p1(v2_4.ivCover);
        } else {
            android.widget.TextView v4_20 = com.bumptech.glide.b.I(this.requireActivity()).O(this.e);
            com.yunke.helper.widget.RoundCornerImageView v2_7 = this.a;
            if (v2_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_7 = 0;
            }
            v4_20.p1(v2_7.ivCover);
        }
        android.widget.TextView v4_21 = this.a;
        if (v4_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_21 = 0;
        }
        v4_21.ivClose.setOnClickListener(new com.yunke.helper.dialog.u2(this));
        android.widget.TextView v4_23 = this.a;
        if (v4_23 != null) {
            v1_1 = v4_23;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.tvConfirm.setOnClickListener(new com.yunke.helper.dialog.v2(this));
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }
}

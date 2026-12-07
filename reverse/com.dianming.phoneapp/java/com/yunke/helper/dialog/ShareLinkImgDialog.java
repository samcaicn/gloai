package com.yunke.helper.dialog;
public final class ShareLinkImgDialog extends androidx.fragment.app.DialogFragment implements android.view.View$OnClickListener {
    public static final com.yunke.helper.dialog.ShareLinkImgDialog$Companion b;
    public static final int c;
    private com.yunke.helper.dialog.ShareLinkImgDialog$ShareListener a;

    static ShareLinkImgDialog()
    {
        com.yunke.helper.dialog.ShareLinkImgDialog.b = new com.yunke.helper.dialog.ShareLinkImgDialog$Companion(0);
        com.yunke.helper.dialog.ShareLinkImgDialog.c = 8;
        return;
    }

    public ShareLinkImgDialog()
    {
        return;
    }

    public final void m(com.yunke.helper.dialog.ShareLinkImgDialog$ShareListener p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        switch (p2.getId()) {
            case 2131362394:
                com.yunke.helper.dialog.ShareLinkImgDialog$ShareListener v2_2 = this.a;
                if (v2_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
                    v2_2.b();
                }
                this.dismiss();
                return;
            case 2131362401:
                com.yunke.helper.dialog.ShareLinkImgDialog$ShareListener v2_1 = this.a;
                if (v2_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                    v2_1.c();
                }
                this.dismiss();
                return;
            case 2131362751:
                com.yunke.helper.dialog.ShareLinkImgDialog$ShareListener v2_4 = this.a;
                if (v2_4 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                    v2_4.a();
                }
                this.dismiss();
                return;
            case 2131365114:
                this.dismiss();
                return;
            default:
                return;
        }
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_5 = v5_1.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
        v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.LayoutInflater.from(this.getActivity()).inflate(2131559182, 0, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_4 = v5_1.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
        int v1_3 = v0_4.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v0_4.setAttributes(v1_3);
        v0_4.setGravity(80);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p2, android.view.ViewGroup p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        android.view.View v2_1 = p2.inflate(2131559178, p3, 0);
        v2_1.findViewById(2131362394).setOnClickListener(this);
        v2_1.findViewById(2131362751).setOnClickListener(this);
        v2_1.findViewById(2131365114).setOnClickListener(this);
        return v2_1;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view1");
        super.onViewCreated(p2, p3);
        return;
    }
}

package com.yunke.helper.dialog;
public class ShareLinkDialog extends androidx.fragment.app.DialogFragment implements android.view.View$OnClickListener {
    private static android.app.Activity c;
    private android.view.View a;
    private com.yunke.helper.dialog.ShareLinkDialog$a b;

    public ShareLinkDialog()
    {
        return;
    }

    public static com.yunke.helper.dialog.ShareLinkDialog m(android.app.Activity p1)
    {
        com.yunke.helper.dialog.ShareLinkDialog.c = p1;
        android.os.Bundle v1_2 = new android.os.Bundle();
        com.yunke.helper.dialog.ShareLinkDialog v0_1 = new com.yunke.helper.dialog.ShareLinkDialog();
        v0_1.setArguments(v1_2);
        return v0_1;
    }

    public void n(com.yunke.helper.dialog.ShareLinkDialog$a p1)
    {
        this.b = p1;
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.helper.dialog.ShareLinkDialog$a v2_1 = p2.getId();
        if (v2_1 == 2131362394) {
            com.yunke.helper.dialog.ShareLinkDialog$a v2_3 = this.b;
            if (v2_3 != null) {
                v2_3.b();
            }
            this.dismiss();
            return;
        } else {
            if (v2_1 == 2131362751) {
                com.yunke.helper.dialog.ShareLinkDialog$a v2_2 = this.b;
                if (v2_2 != null) {
                    v2_2.a();
                }
                this.dismiss();
                return;
            } else {
                return;
            }
        }
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        v5_1.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.LayoutInflater.from(this.getActivity()).inflate(2131559182, 0, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_2 = v5_1.getWindow();
        int v1_3 = v0_2.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v0_2.setAttributes(v1_3);
        v0_2.setGravity(80);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p2, android.view.ViewGroup p3, android.os.Bundle p4)
    {
        android.view.View v2_3 = p2.inflate(2131559182, p3, 0);
        this.a = v2_3;
        v2_3.findViewById(2131362394).setOnClickListener(this);
        this.a.findViewById(2131362751).setOnClickListener(this);
        return this.a;
    }

    public void onViewCreated(android.view.View p1, android.os.Bundle p2)
    {
        super.onViewCreated(p1, p2);
        return;
    }
}

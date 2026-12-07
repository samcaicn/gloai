package com.yunke.helper.dialog;
public class PermissionAlertDialogFragment extends androidx.fragment.app.DialogFragment {
    private static android.app.Activity b;
    private android.view.View a;

    public PermissionAlertDialogFragment()
    {
        return;
    }

    public static synthetic void m(android.view.View p0)
    {
        com.yunke.helper.accessibility.n.I0(com.yunke.helper.dialog.PermissionAlertDialogFragment.b);
        return;
    }

    public static synthetic void n(com.yunke.helper.dialog.PermissionAlertDialogFragment p0, android.view.View p1)
    {
        p0.r("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        return;
    }

    public static synthetic void o(com.yunke.helper.dialog.PermissionAlertDialogFragment p0, android.view.View p1)
    {
        p0.r("android.settings.APPLICATION_DETAILS_SETTINGS");
        return;
    }

    private String p(boolean p1, boolean p2, boolean p3)
    {
        String v1_1 = (p1 ^ 1);
        if (!p2) {
            v1_1++;
        }
        if (!p3) {
            v1_1++;
        }
        return String.valueOf(v1_1);
    }

    public static com.yunke.helper.dialog.PermissionAlertDialogFragment q(android.app.Activity p1)
    {
        com.yunke.helper.dialog.PermissionAlertDialogFragment.b = p1;
        android.os.Bundle v1_2 = new android.os.Bundle();
        com.yunke.helper.dialog.PermissionAlertDialogFragment v0_1 = new com.yunke.helper.dialog.PermissionAlertDialogFragment();
        v0_1.setArguments(v1_2);
        return v0_1;
    }

    private void r(String p4)
    {
        android.net.Uri v1_3 = new StringBuilder();
        v1_3.append("package:");
        v1_3.append(com.yunke.helper.dialog.PermissionAlertDialogFragment.b.getPackageName());
        this.startActivity(new android.content.Intent(p4, android.net.Uri.parse(v1_3.toString())));
        return;
    }

    public void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        v5_1.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.LayoutInflater.from(this.getActivity()).inflate(2131559202, 0, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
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
        android.view.View v2_1 = p2.inflate(2131559202, p3, 0);
        this.a = v2_1;
        return v2_1;
    }

    public void onResume()
    {
        super.onResume();
        android.view.View v0_0 = this.a;
        if (v0_0 != null) {
            android.view.View v0_2 = ((android.widget.TextView) v0_0.findViewById(2131366050));
            int v1_1 = ((android.widget.TextView) this.a.findViewById(2131365865));
            int v2_2 = ((android.widget.TextView) this.a.findViewById(2131366170));
            int v3_3 = ((android.widget.TextView) this.a.findViewById(2131365633));
            v1_1.setOnClickListener(new com.yunke.helper.dialog.h2());
            v2_2.setOnClickListener(new com.yunke.helper.dialog.i2(this));
            v3_3.setOnClickListener(new com.yunke.helper.dialog.j2(this));
            boolean v4_8 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
            int v5 = (v4_8 ^ 1);
            boolean v6_1 = com.yunke.helper.y0.b(com.yunke.helper.dialog.PermissionAlertDialogFragment.b);
            boolean v7_1 = com.yunke.helper.y0.a(com.yunke.helper.dialog.PermissionAlertDialogFragment.b);
            if ((v4_8) || ((!v6_1) || (!v7_1))) {
                int v3_4;
                String v8_1 = new StringBuilder();
                v8_1.append("需要开启以下");
                v8_1.append(this.p(v5, v6_1, v7_1));
                v8_1.append("个权限");
                v0_2.setText(v8_1.toString());
                this.s(v6_1, v2_2);
                this.s(v5, v1_1);
                this.s(v7_1, v3_3);
                android.view.View vtmp14 = this.a.findViewById(2131363297);
                int v1_4 = 0;
                if (v4_8) {
                    v3_4 = 0;
                } else {
                    v3_4 = 8;
                }
                int v3_6;
                vtmp14.setVisibility(v3_4);
                android.view.View vtmp15 = this.a.findViewById(2131363308);
                if (!v6_1) {
                    v3_6 = 0;
                } else {
                    v3_6 = 8;
                }
                vtmp15.setVisibility(v3_6);
                android.view.View vtmp16 = this.a.findViewById(2131363288);
                if (v7_1) {
                    v1_4 = 8;
                }
                vtmp16.setVisibility(v1_4);
            } else {
                this.dismiss();
                return;
            }
        }
        return;
    }

    public void onViewCreated(android.view.View p1, android.os.Bundle p2)
    {
        super.onViewCreated(p1, p2);
        return;
    }

    void s(boolean p2, android.widget.TextView p3)
    {
        String v0;
        if (!p2) {
            v0 = "去开启";
        } else {
            v0 = "已开启";
        }
        p3.setText(v0);
        p3.setSelected(p2);
        return;
    }
}

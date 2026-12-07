package com.yunke.material;
public class a1 extends android.app.Dialog implements android.view.View$OnClickListener {
    private static final String f = "extra_mass_send_material_list";
    private android.app.Activity a;
    private android.view.WindowManager$LayoutParams b;
    private java.util.List c;
    private int d;
    private String e;

    public a1(android.app.Activity p2, java.util.List p3, int p4, String p5)
    {
        super(p2, com.yunke.helper.material.R$style.CustomDialog);
        super.a = p2;
        super.c = p3;
        super.d = p4;
        super.e = p5;
        android.view.View v3_1 = android.view.LayoutInflater.from(p2).inflate(com.yunke.helper.material.R$layout.widget_dialog_material_group_type, 0);
        super.setContentView(v3_1);
        int v4_2 = super.getWindow().getAttributes();
        super.b = v4_2;
        v4_2.gravity = 80;
        v4_2.width = -1;
        v4_2.height = ((com.yunke.common.utils.e0.b(p2) * 3) / 4);
        super.b.dimAmount = 1053609165;
        super.getWindow().setAttributes(super.b);
        super.getWindow().setSoftInputMode(18);
        v3_1.findViewById(com.yunke.helper.material.R$id.send_group).setOnClickListener(super);
        v3_1.findViewById(com.yunke.helper.material.R$id.send_friend).setOnClickListener(super);
        v3_1.findViewById(com.yunke.helper.material.R$id.main).setOnClickListener(super);
        return;
    }

    private void a(int p4, String p5)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setClassName(this.a.getPackageName(), "com.yunke.helper.ui.SeniorMassSendFriendSettingActivity");
        v0_1.putExtra("extra_mass_send_material_list", new com.google.gson.Gson().toJson(this.c));
        v0_1.putExtra("type", p4);
        v0_1.putExtra("id", p5);
        this.a.startActivity(v0_1);
        return;
    }

    private void b(int p4, String p5)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setClassName(this.a.getPackageName(), "com.yunke.helper.ui.MassSendGroupSettingActivity");
        v0_1.putExtra("extra_mass_send_material_list", new com.google.gson.Gson().toJson(this.c));
        v0_1.putExtra("type", p4);
        v0_1.putExtra("id", p5);
        this.a.startActivity(v0_1);
        return;
    }

    public void onClick(android.view.View p2)
    {
        int v2_1 = p2.getId();
        if (v2_1 != com.yunke.helper.material.R$id.send_friend) {
            if (v2_1 != com.yunke.helper.material.R$id.send_group) {
                if (v2_1 == com.yunke.helper.material.R$id.main) {
                    this.dismiss();
                }
                return;
            } else {
                this.b(this.d, this.e);
                this.dismiss();
                return;
            }
        } else {
            this.a(this.d, this.e);
            this.dismiss();
            return;
        }
    }
}

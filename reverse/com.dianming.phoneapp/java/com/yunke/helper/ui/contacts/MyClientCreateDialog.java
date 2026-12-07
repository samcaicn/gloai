package com.yunke.helper.ui.contacts;
public class MyClientCreateDialog extends android.app.Dialog implements android.view.View$OnClickListener {
    private android.app.Activity a;
    private final android.view.ViewGroup b;
    private android.view.WindowManager$LayoutParams c;
    private java.util.List d;

    public MyClientCreateDialog(android.app.Activity p3, java.util.List p4)
    {
        super(p3, 2132082974);
        super.a = p3;
        super.d = p4;
        com.yunke.helper.ui.contacts.j v4_1 = ((android.view.ViewGroup) android.view.LayoutInflater.from(p3).inflate(2131559099, 0));
        super.b = v4_1;
        super.setContentView(v4_1);
        com.yunke.helper.ui.contacts.i v0_2 = super.getWindow().getAttributes();
        super.c = v0_2;
        v0_2.gravity = 80;
        v0_2.width = -1;
        v0_2.height = ((com.yunke.common.utils.e0.b(p3) * 3) / 8);
        super.c.dimAmount = 1053609165;
        super.getWindow().setAttributes(super.c);
        super.getWindow().setSoftInputMode(18);
        super.h(((androidx.constraintlayout.widget.Group) v4_1.findViewById(2131363273)), new com.yunke.helper.ui.contacts.g(super));
        super.h(((androidx.constraintlayout.widget.Group) v4_1.findViewById(2131363275)), new com.yunke.helper.ui.contacts.h(super));
        super.h(((androidx.constraintlayout.widget.Group) v4_1.findViewById(2131363274)), new com.yunke.helper.ui.contacts.i(super));
        v4_1.findViewById(2131365114).setOnClickListener(new com.yunke.helper.ui.contacts.j(super));
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.contacts.MyClientCreateDialog p0, android.view.View p1)
    {
        p0.g();
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.contacts.MyClientCreateDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.contacts.MyClientCreateDialog p0, android.view.View p1)
    {
        p0.e();
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.contacts.MyClientCreateDialog p0, android.view.View p1)
    {
        p0.f();
        return;
    }

    private void e()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a, com.yunke.helper.ui.contacts.MyClientCreateGroupActivity);
        v0_1.putExtra("data", ((java.util.ArrayList) this.d));
        this.dismiss();
        this.a.startActivity(v0_1);
        return;
    }

    private void f()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a, com.yunke.helper.ui.contacts.BatchCreateLabelActivity);
        v0_1.putExtra("data", ((java.util.ArrayList) this.d));
        this.dismiss();
        this.a.startActivity(v0_1);
        return;
    }

    private void g()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a, com.yunke.helper.ui.contacts.BatchMessageSendFriendActivity);
        v0_1.putExtra("data", ((java.util.ArrayList) this.d));
        this.dismiss();
        this.a.startActivity(v0_1);
        return;
    }

    void h(androidx.constraintlayout.widget.Group p5, android.view.View$OnClickListener p6)
    {
        int[] v5_1 = p5.getReferencedIds();
        int v0 = v5_1.length;
        int v1 = 0;
        while (v1 < v0) {
            this.b.findViewById(v5_1[v1]).setOnClickListener(p6);
            v1++;
        }
        return;
    }

    public void onClick(android.view.View p1)
    {
        return;
    }
}

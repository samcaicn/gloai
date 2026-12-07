package com.yunke.helper.ui;
public class SelectSpreadMessageDialog extends androidx.appcompat.app.AlertDialog$Builder implements android.view.View$OnClickListener {
    private com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private java.util.List e;
    private androidx.appcompat.app.AlertDialog f;

    public SelectSpreadMessageDialog(android.content.Context p1, String p2)
    {
        super(p1);
        super.b(p1, p2);
        return;
    }

    private void a()
    {
        androidx.appcompat.app.AlertDialog v0 = this.f;
        if (v0 != null) {
            v0.dismiss();
        }
        return;
    }

    private void b(android.content.Context p3, String p4)
    {
        android.widget.TextView v3_12 = android.view.LayoutInflater.from(p3).inflate(2131559133, 0);
        this.setView(v3_12);
        v3_12.findViewById(2131361979).setOnClickListener(this);
        this.b = ((android.widget.TextView) v3_12.findViewById(2131364948));
        this.c = ((android.widget.TextView) v3_12.findViewById(2131364950));
        this.d = ((android.widget.TextView) v3_12.findViewById(2131364951));
        android.widget.TextView v3_5 = new java.util.ArrayList();
        this.e = v3_5;
        v3_5.add(this.b);
        this.e.add(this.c);
        this.e.add(this.d);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        android.widget.TextView v3_11 = this.d;
        int v0_12 = new StringBuilder();
        v0_12.append("很多人问我的人脉是怎么积攒，推荐提升效率、事半功倍的");
        v0_12.append(com.blankj.utilcode.util.h.l());
        v0_12.append("App，智能清理死粉、添加群成员、点赞、评论等等…省力！省时！省钱！");
        v3_11.setText(v0_12.toString());
        if (!this.b.getText().equals(p4)) {
            if (!this.c.getText().equals(p4)) {
                if (this.d.getText().equals(p4)) {
                    this.d.setSelected(1);
                }
                return;
            } else {
                this.c.setSelected(1);
                return;
            }
        } else {
            this.b.setSelected(1);
            return;
        }
    }

    public com.yunke.helper.ui.SelectSpreadMessageDialog c(com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener p1)
    {
        this.a = p1;
        return this;
    }

    public void onClick(android.view.View p3)
    {
        switch (p3.getId()) {
            case 2131361979:
                com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener v3_10 = this.e.iterator();
                while (v3_10.hasNext()) {
                    String v0_3 = ((android.widget.TextView) v3_10.next());
                    if (v0_3.isSelected()) {
                        com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener v3_13 = this.a;
                        if (v3_13 != null) {
                            v3_13.a(v0_3.getText().toString());
                        }
                        this.a();
                        return;
                    }
                }
                com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener v3_12 = this.a;
                if (v3_12 != null) {
                    v3_12.onSelectCancel();
                }
                this.a();
                return;
            case 2131364948:
                com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener v3_6 = this.b;
                v3_6.setSelected((v3_6.isSelected() ^ 1));
                this.c.setSelected(0);
                this.d.setSelected(0);
                return;
            case 2131364950:
                com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener v3_3 = this.c;
                v3_3.setSelected((v3_3.isSelected() ^ 1));
                this.b.setSelected(0);
                this.d.setSelected(0);
                return;
            case 2131364951:
                com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener v3_11 = this.d;
                v3_11.setSelected((v3_11.isSelected() ^ 1));
                this.c.setSelected(0);
                this.b.setSelected(0);
                return;
            default:
                return;
        }
    }

    public androidx.appcompat.app.AlertDialog show()
    {
        androidx.appcompat.app.AlertDialog v0 = super.show();
        this.f = v0;
        return v0;
    }
}

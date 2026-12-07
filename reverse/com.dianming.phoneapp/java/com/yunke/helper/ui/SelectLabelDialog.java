package com.yunke.helper.ui;
public class SelectLabelDialog extends androidx.appcompat.app.AlertDialog$Builder {
    private final String a;
    private final String b;
    private com.yunke.helper.ui.SelectLabelDialog$OnSelectLabelBtnClickListener c;
    private boolean[] d;

    public SelectLabelDialog(String p1, String p2, android.content.Context p3, java.util.Set p4, java.util.Set p5)
    {
        super(p3);
        super.a = p1;
        super.b = p2;
        CharSequence[] v1_2 = new CharSequence[p5.size()];
        super.c(p3, p4, ((CharSequence[]) p5.toArray(v1_2)));
        return;
    }

    static bridge synthetic boolean[] a(com.yunke.helper.ui.SelectLabelDialog p0)
    {
        return p0.d;
    }

    static bridge synthetic com.yunke.helper.ui.SelectLabelDialog$OnSelectLabelBtnClickListener b(com.yunke.helper.ui.SelectLabelDialog p0)
    {
        return p0.c;
    }

    private void c(android.content.Context p4, java.util.Set p5, CharSequence[] p6)
    {
        if (!android.text.TextUtils.isEmpty(this.a)) {
            this.setTitle(this.a);
        }
        int v4_4 = new boolean[p6.length];
        this.d = v4_4;
        int v0_0 = 0;
        while (v0_0 < p6.length) {
            if (p5.contains(p6[v0_0].toString())) {
                this.d[v0_0] = 1;
            }
            v0_0++;
        }
        this.setMultiChoiceItems(p6, this.d, new com.yunke.helper.ui.SelectLabelDialog$1(this));
        this.setPositiveButton("确定", new com.yunke.helper.ui.SelectLabelDialog$2(this, p6));
        this.setNegativeButton("取消", new com.yunke.helper.ui.SelectLabelDialog$3(this));
        if (!android.text.TextUtils.isEmpty(this.b)) {
            this.setNeutralButton(this.b, new com.yunke.helper.ui.SelectLabelDialog$4(this));
        }
        this.setCancelable(0);
        return;
    }

    public com.yunke.helper.ui.SelectLabelDialog d(com.yunke.helper.ui.SelectLabelDialog$OnSelectLabelBtnClickListener p1)
    {
        this.c = p1;
        return this;
    }
}

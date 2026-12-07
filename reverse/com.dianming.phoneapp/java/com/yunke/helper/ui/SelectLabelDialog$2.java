package com.yunke.helper.ui;
 class SelectLabelDialog$2 implements android.content.DialogInterface$OnClickListener {
    final synthetic CharSequence[] a;
    final synthetic com.yunke.helper.ui.SelectLabelDialog b;

    SelectLabelDialog$2(com.yunke.helper.ui.SelectLabelDialog p1, CharSequence[] p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.content.DialogInterface p3, int p4)
    {
        if (com.yunke.helper.ui.SelectLabelDialog.b(this.b) != null) {
            com.yunke.helper.ui.SelectLabelDialog$OnSelectLabelBtnClickListener v3_6 = new StringBuilder();
            com.yunke.helper.ui.SelectLabelDialog$OnSelectLabelBtnClickListener v0_3 = 0;
            while (v0_3 < com.yunke.helper.ui.SelectLabelDialog.a(this.b).length) {
                if (com.yunke.helper.ui.SelectLabelDialog.a(this.b)[v0_3]) {
                    v3_6.append(this.a[v0_3]);
                    v3_6.append(",");
                }
                v0_3++;
            }
            if (android.text.TextUtils.isEmpty(v3_6)) {
                com.yunke.helper.ui.SelectLabelDialog.b(this.b).onSelectCancel();
            } else {
                com.yunke.helper.ui.SelectLabelDialog.b(this.b).a(v3_6.substring(0, (v3_6.length() - 1)));
                return;
            }
        }
        return;
    }
}

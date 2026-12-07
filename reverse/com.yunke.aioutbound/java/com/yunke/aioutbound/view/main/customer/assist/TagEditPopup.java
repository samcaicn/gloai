package com.yunke.aioutbound.view.main.customer.assist;
public final class TagEditPopup extends com.lxj.xpopup.core.CenterPopupView {
    public static final synthetic int u;
    public final String s;
    public final dx0 t;

    public TagEditPopup(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p1, String p2, dx0 p3)
    {
        super(p1);
        super.s = p2;
        super.t = p3;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_tag_edit;
    }

    public final void k()
    {
        String v4_0;
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(jo3.et_tag_name));
        android.view.View v1_6 = ((android.widget.TextView) this.findViewById(jo3.tv_count));
        android.view.View vtmp3 = this.findViewById(jo3.tv_title);
        int v3_0 = this.s;
        if (v3_0 != 0) {
            v4_0 = "编辑标签";
        } else {
            v4_0 = "新建标签";
        }
        dt1 v2_2;
        ((android.widget.TextView) vtmp3).setText(v4_0);
        if (v3_0 != 0) {
            v2_2 = "请输入标签名称";
        } else {
            v2_2 = "请输入标签";
        }
        v0_2.setHint(v2_2);
        v0_2.addTextChangedListener(new a9(v1_6, this));
        if (v3_0 == 0) {
            v3_0 = "";
        }
        v0_2.setText(v3_0);
        v0_2.setSelection(v0_2.getText().length());
        dt1 v2_8 = v0_2.getText().length();
        int v3_2 = new StringBuilder("<font color=\'#1D7FFF\'>");
        v3_2.append(v2_8);
        v3_2.append("</font>/15");
        dt1 v2_11 = android.text.Html.fromHtml(v3_2.toString(), 63);
        v2_11.getClass();
        v1_6.setText(v2_11);
        this.findViewById(jo3.btn_cancel).setOnClickListener(new t01(this, 25));
        this.findViewById(jo3.btn_save).setOnClickListener(new dt1(17, v0_2, this));
        return;
    }
}

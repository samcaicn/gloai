package com.yunke.yunxiaozhi.widget;
public class CompanySelectDialog extends android.app.Dialog {
    private final org.json.JSONArray identities;
    private final com.yunke.yunxiaozhi.widget.CompanySelectDialog$Listener listener;

    public CompanySelectDialog(android.content.Context p2, org.json.JSONArray p3, com.yunke.yunxiaozhi.widget.CompanySelectDialog$Listener p4)
    {
        super(p2, com.yunke.yunxiaozhi.R$style.CenterDialog);
        super.identities = p3;
        super.listener = p4;
        return;
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-widget-CompanySelectDialog(org.json.JSONObject p1, android.view.View p2)
    {
        this.dismiss();
        p2 = this.listener;
        if (p2 != null) {
            p2.onSelect(p1);
        }
        return;
    }

    synthetic void lambda$onCreate$1$com-yunke-yunxiaozhi-widget-CompanySelectDialog(android.view.View p1)
    {
        this.dismiss();
        p1 = this.listener;
        if (p1 != null) {
            p1.onCancel();
        }
        return;
    }

    protected void onCreate(android.os.Bundle p9)
    {
        super.onCreate(p9);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.dialog_company_select);
        this.setCancelable(0);
        this.setCanceledOnTouchOutside(0);
        com.yunke.yunxiaozhi.widget.CompanySelectDialog$$ExternalSyntheticLambda1 v0_5 = this.getWindow();
        if (v0_5 != null) {
            v0_5.setGravity(17);
            android.view.LayoutInflater v1_0 = v0_5.getAttributes();
            v1_0.width = ((int) (((double) this.getContext().getResources().getDisplayMetrics().widthPixels) * 4605561122934164029));
            v0_5.setAttributes(v1_0);
        }
        com.yunke.yunxiaozhi.widget.CompanySelectDialog$$ExternalSyntheticLambda1 v0_2 = ((android.widget.LinearLayout) this.findViewById(com.yunke.yunxiaozhi.R$id.ll_company_list));
        android.view.LayoutInflater v1_2 = android.view.LayoutInflater.from(this.getContext());
        int v2_7 = 0;
        while (v2_7 < this.identities.length()) {
            org.json.JSONObject v3_3 = this.identities.optJSONObject(v2_7);
            if (v3_3 != null) {
                com.yunke.yunxiaozhi.widget.CompanySelectDialog$$ExternalSyntheticLambda0 v4_2 = v3_3.optString("company");
                if (android.text.TextUtils.isEmpty(v4_2)) {
                    v4_2 = this.getContext().getString(com.yunke.yunxiaozhi.R$string.login_personal_identity);
                }
                android.view.View v5_3 = v1_2.inflate(com.yunke.yunxiaozhi.R$layout.item_company, v0_2, 0);
                android.widget.TextView v6_2 = ((android.widget.TextView) v5_3.findViewById(com.yunke.yunxiaozhi.R$id.tv_company_name));
                android.view.View v7_1 = v5_3.findViewById(com.yunke.yunxiaozhi.R$id.view_divider);
                v6_2.setText(v4_2);
                if (v2_7 == (this.identities.length() - 1)) {
                    v7_1.setVisibility(8);
                }
                v6_2.setOnClickListener(new com.yunke.yunxiaozhi.widget.CompanySelectDialog$$ExternalSyntheticLambda0(this, v3_3));
                v0_2.addView(v5_3);
            }
            v2_7++;
        }
        this.findViewById(com.yunke.yunxiaozhi.R$id.tv_cancel).setOnClickListener(new com.yunke.yunxiaozhi.widget.CompanySelectDialog$$ExternalSyntheticLambda1(this));
        return;
    }
}

package com.yunke.material;
 class PublishMaterialActivity$b implements android.content.DialogInterface$OnClickListener {
    final synthetic android.widget.EditText a;
    final synthetic com.yunke.material.PublishMaterialActivity b;

    PublishMaterialActivity$b(com.yunke.material.PublishMaterialActivity p1, android.widget.EditText p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.content.DialogInterface p3, int p4)
    {
        com.yunke.common.net.entity.material.MaterialEntity v3_10 = this.a.getText().toString();
        if (!android.text.TextUtils.isEmpty(v3_10)) {
            com.yunke.material.PublishMaterialActivity.T(this.b, v3_10);
            com.yunke.material.PublishMaterialActivity.R(this.b).setText(com.yunke.material.PublishMaterialActivity.P(this.b));
            String v4_2 = this.b;
            com.yunke.common.h.a().l(v4_2, "", com.yunke.material.PublishMaterialActivity.N(v4_2));
            if (com.yunke.material.PublishMaterialActivity.O(this.b) != null) {
                com.yunke.material.PublishMaterialActivity.O(this.b).setContent(com.yunke.material.PublishMaterialActivity.P(this.b));
            }
            return;
        } else {
            com.yunke.material.f1.b("请输入链接地址");
            return;
        }
    }
}

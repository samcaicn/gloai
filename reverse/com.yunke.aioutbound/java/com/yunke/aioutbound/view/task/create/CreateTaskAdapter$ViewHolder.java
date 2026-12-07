package com.yunke.aioutbound.view.task.create;
public final class CreateTaskAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemCreateTaskBinding b;

    public CreateTaskAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCreateTaskBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void a(android.widget.TextView p10, android.widget.EditText p11, String p12, int p13)
    {
        if (p11 != 0) {
            p11.setMaxLines(1);
        }
        String v0_2 = new android.text.InputFilter[1];
        v0_2[0] = new android.text.InputFilter$LengthFilter(p13);
        if (p11 != 0) {
            p11.setFilters(v0_2);
        }
        int v11_2 = new StringBuilder();
        v11_2.append(p12);
        v11_2.append("/");
        v11_2.append(p13);
        android.content.Context v9_1 = this.a;
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(p10, v11_2.toString(), String.valueOf(p12), fn0.a(v9_1.getContext(), com.yunke.lib_common.R$color.color_95A3B8), fn0.a(v9_1.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        String v1_0;
        ((com.yunke.aioutbound.bean.CreateTaskBean) p7).getClass();
        android.widget.EditText v8_0 = this.b;
        v8_0.tvTitle.setText(((com.yunke.aioutbound.bean.CreateTaskBean) p7).getTitle());
        if (!((com.yunke.aioutbound.bean.CreateTaskBean) p7).isMust()) {
            v1_0 = 8;
        } else {
            v1_0 = 0;
        }
        v8_0.tvMust.setVisibility(v1_0);
        String v1_1 = v8_0.etLayout;
        if (!((com.yunke.aioutbound.bean.CreateTaskBean) p7).isEditText()) {
            v1_1.setVisibility(8);
            v8_0.tvLayout.setVisibility(0);
            v8_0.tvName.setText(((com.yunke.aioutbound.bean.CreateTaskBean) p7).getContent());
        } else {
            v1_1.setVisibility(0);
            v8_0.tvLayout.setVisibility(8);
            v8_0.etName.setHint(((com.yunke.aioutbound.bean.CreateTaskBean) p7).getContent());
            com.yunke.aioutbound.view.task.create.c v0_6 = v8_0.tvCount;
            v0_6.getClass();
            String v1_4 = v8_0.etName;
            v1_4.getClass();
            this.a(v0_6, v1_4, "0", ((com.yunke.aioutbound.bean.CreateTaskBean) p7).getMax());
            v8_0.etName.addTextChangedListener(new com.yunke.aioutbound.view.task.create.b(this, ((com.yunke.aioutbound.bean.CreateTaskBean) p7)));
        }
        String v1_7 = this.a;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.aioutbound.bean.CreateTaskBean) p7).getTitle(), v1_7.getContext().getString(com.yunke.lib_common.R$string.number_source))) || (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.aioutbound.bean.CreateTaskBean) p7).getContent(), v1_7.getContext().getString(com.yunke.lib_common.R$string.manually_create)))) {
            ((com.yunke.aioutbound.bean.CreateTaskBean) p7).setPhone("");
            v8_0.inputLayout.setVisibility(8);
            return;
        } else {
            v8_0.inputLayout.setVisibility(0);
            v8_0.etPhone.addTextChangedListener(new com.yunke.aioutbound.view.task.create.c(this, ((com.yunke.aioutbound.bean.CreateTaskBean) p7)));
            return;
        }
    }
}

package com.yunke.material;
public class h0 extends android.app.Dialog implements android.view.View$OnClickListener {
    private final androidx.recyclerview.widget.RecyclerView a;
    private final com.yunke.material.MaterialLableBaseRecyclerAdapter b;
    private final android.view.View c;
    private final android.view.View d;
    private final android.widget.EditText e;
    private final android.widget.TextView f;
    private final android.view.View g;
    private final int h;
    private android.app.Activity i;
    private android.view.WindowManager$LayoutParams j;
    private final android.view.ViewGroup k;

    public h0(android.app.Activity p8, java.util.List p9, int p10)
    {
        super(p8, com.yunke.helper.material.R$style.CustomDialog);
        super.i = p8;
        super.h = p10;
        android.view.ViewGroup v10_1 = ((android.view.ViewGroup) android.view.LayoutInflater.from(p8).inflate(com.yunke.helper.material.R$layout.widget_dialog_material_lable_create, 0));
        super.k = v10_1;
        super.setContentView(v10_1);
        android.view.View v0_2 = super.getWindow().getAttributes();
        super.j = v0_2;
        v0_2.gravity = 80;
        v0_2.width = -1;
        v0_2.height = ((com.yunke.common.utils.e0.b(p8) * 3) / 4);
        super.j.dimAmount = 1053609165;
        super.getWindow().setAttributes(super.j);
        super.getWindow().setSoftInputMode(18);
        org.greenrobot.eventbus.EventBus v8_9 = ((androidx.recyclerview.widget.RecyclerView) v10_1.findViewById(com.yunke.helper.material.R$id.rv));
        super.a = v8_9;
        super.c = v10_1.findViewById(com.yunke.helper.material.R$id.ll_lable_all);
        android.view.View v0_9 = v10_1.findViewById(com.yunke.helper.material.R$id.iv_lable_search_cancel);
        super.d = v0_9;
        android.widget.EditText v1_4 = ((android.widget.EditText) v10_1.findViewById(com.yunke.helper.material.R$id.et_search));
        super.e = v1_4;
        android.widget.TextView v2_2 = ((android.widget.TextView) v10_1.findViewById(com.yunke.helper.material.R$id.tv_create_lable));
        super.f = v2_2;
        super.g = v10_1.findViewById(com.yunke.helper.material.R$id.tv_all_lable);
        v8_9.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(super.getContext(), 1, 0));
        com.yunke.material.h0$a v3_5 = new com.yunke.material.h0$a(super, super.getContext());
        super.b = v3_5;
        v3_5.h(p9);
        v8_9.setAdapter(v3_5);
        v2_2.setOnClickListener(super);
        v10_1.findViewById(com.yunke.helper.material.R$id.rl_dismiss).setOnClickListener(super);
        v0_9.setOnClickListener(super);
        v1_4.addTextChangedListener(new com.yunke.material.h0$b(super));
        org.greenrobot.eventbus.EventBus.getDefault().register(super);
        return;
    }

    static bridge synthetic android.app.Activity a(com.yunke.material.h0 p0)
    {
        return p0.i;
    }

    static bridge synthetic void b(com.yunke.material.h0 p0)
    {
        p0.e();
        return;
    }

    static bridge synthetic void c(com.yunke.material.h0 p0, com.yunke.common.net.entity.PublishLabelGroupEntity p1)
    {
        p0.g(p1);
        return;
    }

    static bridge synthetic void d(com.yunke.material.h0 p0, String p1)
    {
        p0.h(p1);
        return;
    }

    private void e()
    {
        this.d.setVisibility(4);
        android.widget.TextView v0_6 = new androidx.transition.AutoTransition();
        v0_6.setDuration(200);
        v0_6.setOrdering(1);
        androidx.transition.TransitionManager.beginDelayedTransition(this.k, v0_6);
        this.b.g();
        this.b.notifyDataSetChanged();
        this.g.setVisibility(0);
        this.f.setVisibility(8);
        return;
    }

    private java.util.ArrayList f()
    {
        return this.b.b();
    }

    private void g(com.yunke.common.net.entity.PublishLabelGroupEntity p4)
    {
        org.greenrobot.eventbus.EventBus v0_1 = new androidx.transition.AutoTransition();
        v0_1.setDuration(200);
        v0_1.setOrdering(1);
        androidx.transition.TransitionManager.beginDelayedTransition(this.k, v0_1);
        org.greenrobot.eventbus.EventBus v0_5 = new java.util.ArrayList();
        p4.setSelected(1);
        v0_5.add(p4);
        this.b.b().add(0, p4);
        this.f.setVisibility(8);
        this.b.f(v0_5);
        this.b.notifyDataSetChanged();
        org.greenrobot.eventbus.EventBus.getDefault().post(p4);
        return;
    }

    private void h(String p8)
    {
        int v1 = 0;
        this.d.setVisibility(0);
        java.util.ArrayList v0_4 = new androidx.transition.AutoTransition();
        v0_4.setDuration(200);
        v0_4.setOrdering(1);
        androidx.transition.TransitionManager.beginDelayedTransition(this.k, v0_4);
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        String v3_1 = this.f().iterator();
        int v4 = 0;
        while (v3_1.hasNext()) {
            boolean v5_2 = ((com.yunke.common.net.entity.PublishLabelGroupEntity) v3_1.next());
            if ((!android.text.TextUtils.isEmpty(v5_2.getContent())) && (v5_2.getContent().contains(p8))) {
                v0_2.add(v5_2);
                if (android.text.TextUtils.equals(v5_2.getContent(), p8)) {
                    v4 = 1;
                }
            }
        }
        this.f.setText(String.format("创建\"%s\"分组", new Object[] {p8})));
        if (v4 != 0) {
            v1 = 8;
        }
        this.f.setVisibility(v1);
        this.b.f(v0_2);
        this.b.notifyDataSetChanged();
        this.g.setVisibility(8);
        return;
    }

    public void onClick(android.view.View p3)
    {
        android.widget.EditText v3_1 = p3.getId();
        if (v3_1 != com.yunke.helper.material.R$id.rl_dismiss) {
            if (v3_1 != com.yunke.helper.material.R$id.tv_create_lable) {
                if (v3_1 == com.yunke.helper.material.R$id.iv_lable_search_cancel) {
                    this.e.setText(0);
                }
                return;
            } else {
                com.yunke.common.utils.f.c(this.i);
                com.yunke.common.net.d.with().N(new com.yunke.common.net.request.material.LableBody().content(this.e.getText().toString().trim())).enqueue(new com.yunke.material.h0$c(this));
                return;
            }
        } else {
            this.dismiss();
            return;
        }
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onGroupSelect(com.yunke.common.net.entity.PublishLabelGroupEntity p1)
    {
        this.dismiss();
        return;
    }
}

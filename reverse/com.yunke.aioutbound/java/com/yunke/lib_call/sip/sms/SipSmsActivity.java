package com.yunke.lib_call.sip.sms;
public final class SipSmsActivity extends android.app.Activity {
    public static final synthetic int e;
    public q52 a;
    public pa4 b;
    public androidx.recyclerview.widget.RecyclerView c;
    public android.view.View d;

    public SipSmsActivity()
    {
        return;
    }

    public final void a()
    {
        int v0_0 = this.a;
        String v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
            v0_0 = 0;
        }
        int v0_6 = v0_0.a;
        v0_6.getClass();
        try {
            int v0_2 = kotlin.collections.CollectionsKt.sortedWith(jg4.Y(v0_6), new wr(25));
            java.util.ArrayList v2_0 = this.b;
        } catch (android.view.View v5_1) {
            throw v5_1;
        }
        if (v2_0 != null) {
            v1 = v2_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        v1.getClass();
        v0_2.getClass();
        java.util.ArrayList v2_2 = v1.a;
        v2_2.clear();
        v2_2.addAll(((java.util.Collection) v0_2));
        v1.notifyDataSetChanged();
        android.view.View v5_2 = this.d;
        if (v5_2 != null) {
            int v0_5;
            if (!v0_2.isEmpty()) {
                v0_5 = 8;
            } else {
                v0_5 = 0;
            }
            v5_2.setVisibility(v0_5);
        }
        return;
    }

    public final void onCreate(android.os.Bundle p5)
    {
        super.onCreate(p5);
        this.setContentView(com.yunke.module_call.R$layout.activity_sip_sms);
        this.a = q52.I.j(this);
        this.findViewById(com.yunke.module_call.R$id.ivBack).setOnClickListener(new ma4(this, 0));
        this.findViewById(com.yunke.module_call.R$id.btnCompose).setOnClickListener(new ma4(this, 1));
        this.d = this.findViewById(com.yunke.module_call.R$id.emptyView);
        this.c = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.module_call.R$id.recyclerView));
        this.b = new pa4();
        int v5_12 = this.c;
        if (v5_12 != 0) {
            v5_12.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        }
        int v5_13 = this.c;
        q52 v0_6 = 0;
        if (v5_13 != 0) {
            int v1_2 = this.b;
            if (v1_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                v1_2 = 0;
            }
            v5_13.setAdapter(v1_2);
        }
        int v5_14 = this.a;
        if (v5_14 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
            v5_14 = 0;
        }
        v5_14.H = new eb3(this, 15);
        this.a();
        q52 v4_1 = this.a;
        if (v4_1 != null) {
            v0_6 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
        }
        v0_6.t();
        return;
    }

    public final void onDestroy()
    {
        super.onDestroy();
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
            v1_1 = 0;
        }
        v1_1.H = 0;
        return;
    }
}

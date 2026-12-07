package com.yunke.guitask;
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    public com.google.android.material.textfield.TextInputEditText a;
    public com.google.android.material.button.MaterialButton b;

    public MainActivity()
    {
        return;
    }

    public static synthetic void m(com.yunke.guitask.MainActivity p0, android.view.View p1)
    {
        com.yunke.guitask.MainActivity.p(p0, p1);
        return;
    }

    private final void n()
    {
        com.google.android.material.button.MaterialButton v0_2 = this.findViewById(com.yunke.guitask.R$id.etTaskDescription);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "findViewById(...)");
        this.a = ((com.google.android.material.textfield.TextInputEditText) v0_2);
        com.google.android.material.button.MaterialButton v0_5 = this.findViewById(com.yunke.guitask.R$id.btnProcessTask);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "findViewById(...)");
        this.b = ((com.google.android.material.button.MaterialButton) v0_5);
        return;
    }

    public static final void p(com.yunke.guitask.MainActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.widget.Toast v4_4 = p3.a;
        String v0_0 = 0;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etTaskDescription");
            v4_4 = 0;
        }
        android.widget.Toast v4_7 = v4_4.getText();
        if (v4_7 != null) {
            android.widget.Toast v4_1 = v4_7.toString();
            if (v4_1 != null) {
                v0_0 = kotlin.text.StringsKt__StringsKt.T0(v4_1).toString();
            }
        }
        if ((v0_0 != null) && (v0_0.length() != 0)) {
            android.content.Intent v1_2 = new android.content.Intent(p3, com.yunke.guitask.service.NewGuiTaskService);
            v1_2.setAction("com.yunke.guitask.START_TASK");
            v1_2.putExtra("task_description", v0_0);
            v1_2.putExtra("show_floating_window", 1);
            p3.startForegroundService(v1_2);
            android.widget.Toast.makeText(p3, "任务已启动", 0).show();
            p3.finish();
            return;
        } else {
            android.widget.Toast.makeText(p3, "请输入任务描述", 0).show();
            return;
        }
    }

    public final void o()
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("btnProcessTask");
            v0_0 = 0;
        }
        v0_0.setOnClickListener(new m2.a(this));
        return;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(com.yunke.guitask.R$layout.activity_guitask_main);
        this.n();
        this.o();
        return;
    }
}

package com.yunke.helper.ui.notificationAuto.view;
public final class AnswerLabelView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding a;
    private com.yunke.helper.ui.notificationAuto.view.AnswerLabelView$OnClickListener b;
    private final android.app.Activity c;

    static AnswerLabelView()
    {
        return;
    }

    public AnswerLabelView(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        super(p2);
        super.c = p2;
        super.initView();
        return;
    }

    public static synthetic boolean b(com.yunke.helper.ui.notificationAuto.view.AnswerLabelView p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.helper.ui.notificationAuto.view.AnswerLabelView.e(p0, p1, p2, p3);
    }

    public static synthetic void c(com.yunke.helper.ui.notificationAuto.view.AnswerLabelView p0, android.view.View p1)
    {
        com.yunke.helper.ui.notificationAuto.view.AnswerLabelView.d(p0, p1);
        return;
    }

    private static final void d(com.yunke.helper.ui.notificationAuto.view.AnswerLabelView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.ui.notificationAuto.view.AnswerLabelView$OnClickListener v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.onDelete();
        }
        return;
    }

    private static final boolean e(com.yunke.helper.ui.notificationAuto.view.AnswerLabelView p4, android.widget.TextView p5, int p6, android.view.KeyEvent p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (p6 != 4) {
            return 0;
        } else {
            android.widget.EditText v5_1 = p4.a;
            com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding v0 = 0;
            if (v5_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_1 = 0;
            }
            android.widget.EditText v5_4 = v5_1.tvAdd.getText().toString();
            if (!android.text.TextUtils.isEmpty(v5_4)) {
                String v2_1 = new StringBuilder();
                v2_1.append("inputContent:");
                v2_1.append(v5_4);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                android.os.IBinder v1_2 = p4.b;
                if (v1_2 != null) {
                    v1_2.a(v5_4);
                }
            }
            android.widget.EditText v5_7 = p4.getContext().getSystemService("input_method");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_7, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            android.widget.EditText v5_8 = ((android.view.inputmethod.InputMethodManager) v5_7);
            android.os.IBinder v1_5 = p4.a;
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            v5_8.hideSoftInputFromWindow(v1_5.tvAdd.getWindowToken(), 0);
            android.widget.EditText v5_9 = p4.a;
            if (v5_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_9 = 0;
            }
            v5_9.tvAdd.setText(0);
            int v4_1 = p4.a;
            if (v4_1 != 0) {
                v0 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.tvAdd.clearFocus();
            return 1;
        }
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding v0_2 = com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public final com.yunke.helper.ui.notificationAuto.view.AnswerLabelView f(com.yunke.helper.ui.notificationAuto.view.AnswerLabelView$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return this;
    }

    public final void setDate(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "string");
        f3.b v0_2 = this.a;
        com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding v1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        int v4_1;
        int v5 = 8;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "添加关键词")) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        v0_2.tvAdd.setVisibility(v4_1);
        f3.b v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "添加关键词")) {
            v5 = 0;
        }
        v0_1.clItem.setVisibility(v5);
        f3.b v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvName.setText(p8);
        android.widget.EditText v8_1 = this.a;
        if (v8_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        v8_1.ivDelete.setOnClickListener(new f3.a(this));
        android.widget.EditText v8_3 = this.a;
        if (v8_3 != null) {
            v1 = v8_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvAdd.setOnEditorActionListener(new f3.b(this));
        return;
    }
}

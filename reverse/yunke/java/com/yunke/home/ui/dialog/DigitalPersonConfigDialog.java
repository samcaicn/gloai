package com.yunke.home.ui.dialog;
public final class DigitalPersonConfigDialog extends com.lxj.xpopup.core.CenterPopupView {
    public final j4.p A;
    public com.yunke.home.databinding.DialogDigitalPersonConfigBinding B;
    public final String y;
    public final j4.p z;

    public DigitalPersonConfigDialog(android.content.Context p2, String p3, j4.p p4, j4.p p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onConfigSaved");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onQRScanRequested");
        super(p2);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.DigitalPersonConfigDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.DigitalPersonConfigDialog.T(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.DigitalPersonConfigDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.DigitalPersonConfigDialog.U(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.databinding.DialogDigitalPersonConfigBinding Q(com.yunke.home.ui.dialog.DigitalPersonConfigDialog p0)
    {
        return p0.B;
    }

    public static final synthetic void R(com.yunke.home.ui.dialog.DigitalPersonConfigDialog p0)
    {
        p0.X();
        return;
    }

    private final void S()
    {
        android.widget.EditText v0_0 = this.B;
        com.yunke.home.ui.dialog.DigitalPersonConfigDialog$a v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivClose.setOnClickListener(new com.yunke.home.ui.dialog.l0(this));
        android.widget.EditText v0_1 = this.B;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.slScan.setOnClickListener(new com.yunke.home.ui.dialog.m0(this));
        android.widget.EditText v0_3 = this.B;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.etUk.addTextChangedListener(new com.yunke.home.ui.dialog.DigitalPersonConfigDialog$a(this));
        return;
    }

    public static final void T(com.yunke.home.ui.dialog.DigitalPersonConfigDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void U(com.yunke.home.ui.dialog.DigitalPersonConfigDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        j4.p v3_5 = p2.B;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt__StringsKt.T0(v3_5.etUk.getText().toString()).toString())) {
            p2.W();
            return;
        } else {
            p2.A.invoke(com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField.UK, new com.yunke.home.ui.dialog.DigitalPersonConfigDialog$initListeners$2$1(p2));
            return;
        }
    }

    private final void V()
    {
        android.widget.EditText v0_0 = this.B;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.etUk.setText(this.y);
        this.X();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogDigitalPersonConfigBinding v0_1 = com.yunke.home.databinding.DialogDigitalPersonConfigBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.B = v0_1;
        this.V();
        this.S();
        return;
    }

    public final void W()
    {
        com.android.lib.base.utils.l v0_0 = this.B;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.android.lib.base.utils.l v0_2 = kotlin.text.StringsKt__StringsKt.T0(v0_0.etUk.getText().toString()).toString();
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            try {
                this.z.invoke(this, v0_2);
                return;
            } catch (com.android.lib.base.utils.l v0_4) {
                Object[] v3_1 = new Object[0];
                timber.log.Timber.a.f(v0_4, "保存配置失败", v3_1);
                android.content.Context v5_1 = this.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v5_1, "保存配置失败");
                return;
            }
        } else {
            android.content.Context v5_2 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v5_2, "请输入UK");
            return;
        }
    }

    public final void X()
    {
        String v0_0 = this.B;
        com.yunke.home.databinding.DialogDigitalPersonConfigBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_3 = kotlin.text.StringsKt__StringsKt.T0(v0_0.etUk.getText().toString()).toString();
        android.widget.TextView v3_1 = this.B;
        if (v3_1 != null) {
            v1 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v0_5;
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            v0_5 = "绑定";
        } else {
            v0_5 = "扫码";
        }
        v1.tvScanText.setText(v0_5);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_digital_person_config;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }
}

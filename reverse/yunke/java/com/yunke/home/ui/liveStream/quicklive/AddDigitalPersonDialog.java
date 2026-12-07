package com.yunke.home.ui.liveStream.quicklive;
public final class AddDigitalPersonDialog extends com.lxj.xpopup.core.BottomPopupView {
    public android.widget.TextView A;
    public android.widget.Button B;
    public android.widget.ImageView C;
    public android.widget.ImageView D;
    public final String w;
    public final j4.l x;
    public final j4.l y;
    public android.widget.EditText z;

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.W(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.X(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.Y(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.Z(p0, p1);
        return;
    }

    public static final synthetic android.widget.EditText R(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p0)
    {
        return p0.z;
    }

    public static final synthetic void S(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p0)
    {
        p0.U();
        return;
    }

    public static final synthetic void T(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p0, boolean p1)
    {
        p0.d0(p1);
        return;
    }

    public static final void W(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void X(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_4 = p1.z;
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etStreamUrl");
            v2_4 = 0;
        }
        String v2_3 = kotlin.text.StringsKt__StringsKt.T0(v2_4.getText().toString()).toString();
        if (p1.e0(v2_3)) {
            p1.x.invoke(v2_3);
            p1.p();
        }
        return;
    }

    public static final void Y(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.z;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etStreamUrl");
            v2_1 = 0;
        }
        v2_1.setText("");
        p1.U();
        return;
    }

    public static final void Z(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.y.invoke(new com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog$initListeners$4$1(p1));
        return;
    }

    private final void a0()
    {
        int v0_6 = this.findViewById(com.yunke.home.R$id.et_stream_url);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "findViewById(...)");
        this.z = ((android.widget.EditText) v0_6);
        int v0_19 = this.findViewById(com.yunke.home.R$id.tv_error);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "findViewById(...)");
        this.A = ((android.widget.TextView) v0_19);
        int v0_3 = this.findViewById(com.yunke.home.R$id.btn_confirm);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "findViewById(...)");
        this.B = ((android.widget.Button) v0_3);
        int v0_7 = this.findViewById(com.yunke.home.R$id.iv_clear);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "findViewById(...)");
        this.C = ((android.widget.ImageView) v0_7);
        int v0_10 = this.findViewById(com.yunke.home.R$id.iv_qr_scan);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "findViewById(...)");
        this.D = ((android.widget.ImageView) v0_10);
        int v0_12 = this.z;
        if (v0_12 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etStreamUrl");
            v0_12 = 0;
        }
        int v0_16;
        v0_12.setText(this.w);
        if (this.w.length() <= 0) {
            v0_16 = 0;
        } else {
            v0_16 = 1;
        }
        this.d0(v0_16);
        return;
    }

    public void D()
    {
        super.D();
        this.a0();
        this.V();
        return;
    }

    public final void U()
    {
        int v0_1 = this.A;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvError");
            v0_1 = 0;
        }
        x.c.e(v0_1);
        return;
    }

    public final void V()
    {
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.a(this));
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog$a v0_2 = this.B;
        String v1_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("btnConfirm");
            v0_2 = 0;
        }
        v0_2.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.b(this));
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog$a v0_3 = this.C;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivClear");
            v0_3 = 0;
        }
        v0_3.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.c(this));
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog$a v0_6 = this.D;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivQRScan");
            v0_6 = 0;
        }
        v0_6.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.d(this));
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog$a v0_9 = this.z;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etStreamUrl");
        }
        v1_0.addTextChangedListener(new com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog$a(this));
        return;
    }

    public final boolean b0(String p4)
    {
        if ((!android.util.Patterns.WEB_URL.matcher(p4).matches()) && ((!kotlin.text.t.F(p4, "rtmp://", 0, 2, 0)) && ((!kotlin.text.t.F(p4, "rtmps://", 0, 2, 0)) && ((!kotlin.text.t.F(p4, "http://", 0, 2, 0)) && (!kotlin.text.t.F(p4, "https://", 0, 2, 0)))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void c0(String p4)
    {
        int v0 = this.A;
        android.widget.TextView v1 = 0;
        if (v0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvError");
            v0 = 0;
        }
        v0.setText(p4);
        android.widget.TextView v3_1 = this.A;
        if (v3_1 != null) {
            v1 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvError");
        }
        x.c.r(v1);
        return;
    }

    public final void d0(boolean p3)
    {
        android.widget.ImageView v0 = 0;
        if (!p3) {
            android.widget.ImageView v2_1 = this.C;
            if (v2_1 != null) {
                v0 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivClear");
            }
            x.c.e(v0);
            return;
        } else {
            android.widget.ImageView v2_2 = this.C;
            if (v2_2 != null) {
                v0 = v2_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivClear");
            }
            x.c.r(v0);
            return;
        }
    }

    public final boolean e0(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (this.b0(p3)) {
                this.U();
                return 1;
            } else {
                this.c0("请输入正确的直播流地址");
                return 0;
            }
        } else {
            this.U();
            return 1;
        }
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_add_digital_person;
    }
}

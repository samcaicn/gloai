package com.yunke.home.ui.dialog;
public final class DeviceInfoDialog extends com.lxj.xpopup.core.CenterPopupView {
    public final String A;
    public com.yunke.home.databinding.DialogDeviceInfoBinding B;
    public final String y;
    public final String z;

    public DeviceInfoDialog(android.content.Context p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "companyCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imei");
        super(p2);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.DeviceInfoDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.DeviceInfoDialog.P(p0, p1);
        return;
    }

    public static final void P(com.yunke.home.ui.dialog.DeviceInfoDialog p4, android.view.View p5)
    {
        com.android.lib.base.utils.l v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.android.lib.base.utils.l v5_4 = p4.getContext().getSystemService("clipboard");
        if (!(v5_4 instanceof android.content.ClipboardManager)) {
            v5_1 = 0;
        } else {
            v5_1 = ((android.content.ClipboardManager) v5_4);
        }
        if (v5_1 != null) {
            v5_1.setPrimaryClip(android.content.ClipData.newPlainText("设备信息", com.yunke.home.ui.dialog.j0.a.a(p4.y, p4.z, p4.A)));
        }
        android.content.Context v4_1 = p4.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getContext(...)");
        com.android.lib.base.utils.l.a.d(v4_1, "已复制到剪贴板");
        return;
    }

    public void D()
    {
        super.D();
        android.widget.ImageView v0_0 = com.yunke.home.databinding.DialogDeviceInfoBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "bind(...)");
        this.B = v0_0;
        com.yunke.home.ui.dialog.k0 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v3_0 = this.y;
        String v5 = "-";
        if (kotlin.text.StringsKt__StringsKt.W(v3_0)) {
            v3_0 = "-";
        }
        v0_0.tvUserId.setText(v3_0);
        android.widget.ImageView v0_3 = this.B;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        String v3_1 = this.z;
        if (kotlin.text.StringsKt__StringsKt.W(v3_1)) {
            v3_1 = "-";
        }
        v0_3.tvCompanyCode.setText(v3_1);
        android.widget.ImageView v0_5 = this.B;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        String v3_2 = this.A;
        if (!kotlin.text.StringsKt__StringsKt.W(v3_2)) {
            v5 = v3_2;
        }
        v0_5.tvImei.setText(v5);
        android.widget.ImageView v0_7 = this.B;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivCopy.setOnClickListener(new com.yunke.home.ui.dialog.k0(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_device_info;
    }
}

package com.yunke.helper.ui.materialHome;
public final class PersonalInformationActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding a;

    static PersonalInformationActivity()
    {
        return;
    }

    public PersonalInformationActivity()
    {
        return;
    }

    private final void J(String p4)
    {
        com.yunke.common.widget.CircleImageView v0_3 = com.yunke.common.utils.b0.h("key_wechat_head_url", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            p4 = v0_3;
        }
        com.bumptech.glide.request.i v1_1 = new StringBuilder();
        v1_1.append("wechatUrl: ");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.bumptech.glide.l v4_1 = com.bumptech.glide.b.I(this).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545))).O(p4);
            com.yunke.common.widget.CircleImageView v0_5 = this.a;
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v4_1.p1(v0_5.ivAvatar);
        }
        return;
    }

    protected void initView()
    {
        String v0_0 = this.a;
        android.widget.TextView v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "个人信息");
        String v0_1 = com.yunke.login.l0.C();
        com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding v3_0 = v0_1.headUrl;
        String v4 = "";
        if (v3_0 == null) {
            v3_0 = "";
        }
        this.J(v3_0);
        com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        String v5 = v0_1.name;
        if (v5 == null) {
            v5 = "";
        }
        v3_1.tvName.setText(v5);
        com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding v3_3 = this.a;
        if (v3_3 != null) {
            v1_0 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v0_2 = v0_1.phone;
        if (v0_2 != null) {
            v4 = v0_2;
        }
        v1_0.tvPhone.setText(v4);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…onalInformationActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}

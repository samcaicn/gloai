package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$1(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.APPUser p6)
    {
        com.yunke.common.widget.CircleImageView v0_3 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
        com.yunke.helper.ui.databinding.FragmentHomeMineBinding v1 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.bumptech.glide.request.i v3_1;
        com.bumptech.glide.request.i v3_10 = p6.name;
        if ((v3_10 != null) && (!kotlin.text.StringsKt.isBlank(v3_10))) {
            v3_1 = p6.name;
        } else {
            v3_1 = p6.phone;
        }
        v0_3.tvName.setText(v3_1);
        com.yunke.util.GsonUtils.a.d(p6);
        com.yunke.common.widget.CircleImageView v0_4 = com.yunke.common.utils.b0.h("key_wechat_head_url", "");
        if (android.text.TextUtils.isEmpty(v0_4)) {
            v0_4 = com.yunke.material.tools.photo.a.a(p6.headUrl);
        }
        com.bumptech.glide.request.i v3_5 = new StringBuilder();
        v3_5.append("wechatUrl: ");
        v3_5.append(v0_4);
        com.yunke.util.LogUtils.a.c(v3_5.toString());
        if (android.text.TextUtils.isEmpty(v0_4)) {
            com.yunke.common.widget.CircleImageView v6_5 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v6_5 != null) {
                v1 = v6_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.ivAvatar.setImageResource(2131232545);
            return;
        } else {
            com.yunke.common.widget.CircleImageView v6_11 = com.bumptech.glide.b.I(this.a.requireActivity()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545))).O(v0_4);
            com.yunke.common.widget.CircleImageView v0_6 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v0_6 != null) {
                v1 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v6_11.p1(v1.ivAvatar);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.APPUser) p1));
        return kotlin.Unit.INSTANCE;
    }
}

package com.yunke.helper.ui.materialHome.aiWork.view;
public final class ReplyContentView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ViewReplyContentBinding a;

    static ReplyContentView()
    {
        return;
    }

    public ReplyContentView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ViewReplyContentBinding v0_2 = com.yunke.helper.ui.databinding.ViewReplyContentBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public final void b()
    {
        android.widget.ImageView v0_3 = com.yunke.common.utils.b0.h("key_wechat_head_url", "");
        com.yunke.helper.ui.databinding.ViewReplyContentBinding v2 = 0;
        if (android.text.TextUtils.isEmpty(v0_3)) {
            android.widget.ImageView v0_1 = this.a;
            if (v0_1 != null) {
                v2 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.ivHead.setImageResource(2131232627);
            return;
        } else {
            android.widget.ImageView v0_4 = com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232627))).O(v0_3);
            android.widget.ImageView v1_4 = this.a;
            if (v1_4 != null) {
                v2 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_4.p1(v2.ivHead);
            return;
        }
    }

    public final void setData(com.yunke.common.net.entity.AutoReplyMsgsEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvContent.setText(p2.getContent());
        this.b();
        return;
    }
}

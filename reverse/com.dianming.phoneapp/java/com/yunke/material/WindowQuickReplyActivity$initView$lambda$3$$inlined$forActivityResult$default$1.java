package com.yunke.material;
public final class WindowQuickReplyActivity$initView$lambda$3$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic String a;
    final synthetic com.yunke.material.WindowQuickReplyActivity b;

    public WindowQuickReplyActivity$initView$lambda$3$$inlined$forActivityResult$default$1(String p1, com.yunke.material.WindowQuickReplyActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p5)
    {
        com.yunke.common.net.entity.material.MaterialEntity v5_2;
        com.yunke.common.net.entity.material.MaterialEntity v5_1 = p5.getData();
        if (v5_1 == null) {
            v5_2 = 0;
        } else {
            v5_2 = v5_1.getSerializableExtra("entity");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2, "null cannot be cast to non-null type com.yunke.common.net.entity.material.MaterialEntity");
        com.yunke.common.net.entity.material.MaterialEntity v5_3 = ((com.yunke.common.net.entity.material.MaterialEntity) v5_2);
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, "4")) {
            com.yunke.material.WindowQuickStartTaskUtils.a.a(this.b, v5_3);
            return;
        } else {
            com.yunke.material.WindowQuickStartTaskUtils v0_3 = com.yunke.common.net.d.with();
            com.yunke.material.WindowQuickReplyActivity v1_3 = new com.yunke.common.net.request.MaterialInfoBody();
            com.yunke.material.WindowQuickReplyActivity v2_0 = v5_3.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "entity.id");
            v0_3.m(v1_3.setId(Integer.parseInt(v2_0))).enqueue(new com.yunke.material.WindowQuickReplyActivity$initView$2$1$1(this.b, v5_3));
            return;
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}

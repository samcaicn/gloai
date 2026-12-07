package com.yunke.material.frag;
public final class WindowQuickReplyFragment$onItemClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.material.frag.WindowQuickReplyFragment a;

    WindowQuickReplyFragment$onItemClickListener$1(com.yunke.material.frag.WindowQuickReplyFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.common.net.entity.material.MaterialEntity v3_1 = com.yunke.material.frag.WindowQuickReplyFragment.w(this.a);
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        com.yunke.common.net.entity.material.MaterialEntity v3_4 = ((com.yunke.common.net.entity.material.MaterialEntity) v3_1.getData().get(p5));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.material.frag.WindowQuickReplyFragment.z(this.a).b(), "4")) {
            retrofit2.Call v4_5 = com.yunke.common.net.d.with();
            com.yunke.material.frag.WindowQuickReplyFragment$onItemClickListener$1$onItemClick$1 v5_3 = new com.yunke.common.net.request.MaterialInfoBody();
            com.yunke.material.frag.WindowQuickReplyFragment v0_1 = v3_4.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "entity.id");
            v4_5.m(v5_3.setId(Integer.parseInt(v0_1))).enqueue(new com.yunke.material.frag.WindowQuickReplyFragment$onItemClickListener$1$onItemClick$1(this.a, v3_4));
            return;
        } else {
            com.yunke.material.frag.WindowQuickReplyFragment$onItemClickListener$1$onItemClick$1 v5_8 = this.a.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "requireActivity()");
            com.yunke.material.WindowQuickStartTaskUtils.a.a(v5_8, v3_4);
            return;
        }
    }
}

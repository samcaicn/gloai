package com.yunke.material;
public final class WindowQuickReplySearchActivity$onItemClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.material.WindowQuickReplySearchActivity a;

    WindowQuickReplySearchActivity$onItemClickListener$1(com.yunke.material.WindowQuickReplySearchActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        kotlin.Pair[] v2_1 = com.yunke.material.WindowQuickReplySearchActivity.O(this.a);
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_1 = 0;
        }
        com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("entity", ((com.yunke.common.net.entity.material.MaterialEntity) v2_1.getData().get(p4)))}));
        return;
    }
}

package com.yunke.helper.dialog;
public final class SnsTaskCommentContentDialog$onItemChildClickListener$1 implements com.chad.library.adapter.base.listener.OnItemChildClickListener {
    final synthetic com.yunke.helper.dialog.SnsTaskCommentContentDialog a;

    SnsTaskCommentContentDialog$onItemChildClickListener$1(com.yunke.helper.dialog.SnsTaskCommentContentDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        if (p4.getId() == 2131364598) {
            com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter v3_1 = com.yunke.helper.dialog.SnsTaskCommentContentDialog.W(this.a);
            com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter v4_1 = 0;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_1 = 0;
            }
            if (v3_1.getData().size() != 1) {
                com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter v3_6 = com.yunke.helper.dialog.SnsTaskCommentContentDialog.W(this.a);
                if (v3_6 != null) {
                    v4_1 = v3_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v4_1.removeAt(p5);
            } else {
                com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter v3_8 = com.yunke.helper.dialog.SnsTaskCommentContentDialog.W(this.a);
                if (v3_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_8 = 0;
                }
                ((com.yunke.helper.dialog.adapter.CommentItem) v3_8.getData().get(0)).h("");
                com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter v3_13 = com.yunke.helper.dialog.SnsTaskCommentContentDialog.W(this.a);
                if (v3_13 != null) {
                    v4_1 = v3_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v4_1.notifyItemChanged(0);
                return;
            }
        }
        return;
    }
}

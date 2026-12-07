package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentDetailsActivity$Companion {

    private AddInteractionCommentDetailsActivity$Companion()
    {
        return;
    }

    public synthetic AddInteractionCommentDetailsActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent build$default(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity$Companion p1, android.content.Context p2, com.yunke.home.model.db.table.InteractionMaterialEntity p3, com.yunke.home.model.vo.GroupVO p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        return p1.build(p2, p3, p4);
    }

    public static synthetic android.content.Intent build2$default(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity$Companion p0, android.content.Context p1, com.yunke.home.model.db.table.CommentMaterialEntity p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.build2(p1, p2);
    }

    public final android.content.Intent build(android.content.Context p2, com.yunke.home.model.db.table.InteractionMaterialEntity p3, com.yunke.home.model.vo.GroupVO p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity);
        v1_1.putExtra("DATA", p3);
        v1_1.putExtra("group_vo", p4);
        return v1_1;
    }

    public final android.content.Intent build2(android.content.Context p2, com.yunke.home.model.db.table.CommentMaterialEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity);
        v1_1.putExtra("DATA", p3);
        return v1_1;
    }
}

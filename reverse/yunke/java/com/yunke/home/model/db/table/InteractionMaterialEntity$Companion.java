package com.yunke.home.model.db.table;
public final class InteractionMaterialEntity$Companion {

    private InteractionMaterialEntity$Companion()
    {
        return;
    }

    public synthetic InteractionMaterialEntity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final String typeToString(int p1)
    {
        switch (p1) {
            case 0:
                return "入场";
            case 1:
                return "点赞";
            case 2:
                return "关注";
            case 3:
                return "评论";
            case 4:
                return "定时互动";
            case 5:
                return "关播前互动";
            case 6:
                return "送礼";
            default:
                return "未知";
        }
    }
}

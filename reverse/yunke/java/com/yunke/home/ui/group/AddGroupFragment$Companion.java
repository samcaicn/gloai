package com.yunke.home.ui.group;
public final class AddGroupFragment$Companion {

    private AddGroupFragment$Companion()
    {
        return;
    }

    public synthetic AddGroupFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.home.ui.group.AddGroupFragment edit$default(com.yunke.home.ui.group.AddGroupFragment$Companion p0, com.yunke.home.model.vo.GroupVO p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.edit(p1);
    }

    public final com.yunke.home.ui.group.AddGroupFragment edit(com.yunke.home.model.vo.GroupVO p3)
    {
        this = new com.yunke.home.ui.group.AddGroupFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putParcelable("group_vo", p3);
        this.setArguments(v0_1);
        return this;
    }
}

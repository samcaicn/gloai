package com.yunke.home.model.vo;
public final class TreeGroupVO {
    private final int count;
    private final long duration;
    private final boolean hasChild;
    private final String id;
    private final boolean isGroup;
    private boolean isSelected;
    private com.yunke.home.model.vo.MaterialPlatformItem materialItem;
    private String name;
    private final Object payload;

    public TreeGroupVO(String p2, String p3, boolean p4, int p5, boolean p6, long p7, Object p9, com.yunke.home.model.vo.MaterialPlatformItem p10, boolean p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "materialItem");
        this.id = p2;
        this.name = p3;
        this.isGroup = p4;
        this.count = p5;
        this.hasChild = p6;
        this.duration = p7;
        this.payload = p9;
        this.materialItem = p10;
        this.isSelected = p11;
        return;
    }

    public synthetic TreeGroupVO(String p14, String p15, boolean p16, int p17, boolean p18, long p19, Object p21, com.yunke.home.model.vo.MaterialPlatformItem p22, boolean p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        Object v10;
        if ((p24 & 64) == 0) {
            v10 = p21;
        } else {
            v10 = 0;
        }
        com.yunke.home.model.vo.MaterialPlatformItem v11;
        if ((p24 & 128) == 0) {
            v11 = p22;
        } else {
            v11 = new com.yunke.home.model.vo.MaterialPlatformItem(com.yunke.home.view.MaterialState.INIT, 0, com.yunke.home.R$drawable.icon_download, android.graphics.Color.parseColor("#0270F5"), 2, 0);
        }
        boolean v12;
        if ((p24 & 256) == 0) {
            v12 = p23;
        } else {
            v12 = 0;
        }
        this(p14, p15, p16, p17, p18, p19, v10, v11, v12);
        return;
    }

    public final void addOrUpdateProgress(com.yunke.home.view.MaterialState p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        this.materialItem.setState(p2);
        this.materialItem.setDownloadProgress(p3);
        return;
    }

    public final void addOrUpdateState(com.yunke.home.view.MaterialState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        this.materialItem.setState(p2);
        return;
    }

    public final int getCount()
    {
        return this.count;
    }

    public final int getDownloadProgress()
    {
        if (this.materialItem.getState() != com.yunke.home.view.MaterialState.DOWNLOAD) {
            return this.materialItem.getDownloadProgress();
        } else {
            return 100;
        }
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final boolean getHasChild()
    {
        return this.hasChild;
    }

    public final String getId()
    {
        return this.id;
    }

    public final com.yunke.home.model.vo.MaterialPlatformItem getMaterialItem()
    {
        return this.materialItem;
    }

    public final String getName()
    {
        return this.name;
    }

    public final Object getPayload()
    {
        return this.payload;
    }

    public final boolean isGroup()
    {
        return this.isGroup;
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setMaterialItem(com.yunke.home.model.vo.MaterialPlatformItem p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.materialItem = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }
}

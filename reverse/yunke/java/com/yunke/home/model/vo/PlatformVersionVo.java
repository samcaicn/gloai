package com.yunke.home.model.vo;
public final class PlatformVersionVo {
    private boolean isSelected;
    private final String name;
    private final String packageName;

    public PlatformVersionVo(String p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "packageName");
        this.name = p2;
        this.packageName = p3;
        this.isSelected = p4;
        return;
    }

    public synthetic PlatformVersionVo(String p1, String p2, boolean p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }
}

package com.yunke.common.net.entity;
public final class WindowFunctionListEntity implements x2.b {
    private String funcId;
    private int funcSource;
    private String groupCode;
    private String icon;
    private int id;
    private String jumpUrl;
    private String name;
    private boolean newIcon;
    private int status;
    private String variables;

    public WindowFunctionListEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public WindowFunctionListEntity(int p2, String p3, String p4, String p5, String p6, String p7, int p8, int p9, boolean p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "funcId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "jumpUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "variables");
        this.id = p2;
        this.funcId = p3;
        this.groupCode = p4;
        this.name = p5;
        this.icon = p6;
        this.jumpUrl = p7;
        this.status = p8;
        this.funcSource = p9;
        this.newIcon = p10;
        this.variables = p11;
        return;
    }

    public synthetic WindowFunctionListEntity(int p3, String p4, String p5, String p6, String p7, String p8, int p9, int p10, boolean p11, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p3 = 0;
        }
        if ((p13 & 2) != 0) {
            p4 = "";
        }
        if ((p13 & 4) != 0) {
            p5 = "";
        }
        if ((p13 & 8) != 0) {
            p6 = "";
        }
        if ((p13 & 16) != 0) {
            p7 = "";
        }
        if ((p13 & 32) != 0) {
            p8 = "";
        }
        if ((p13 & 64) != 0) {
            p9 = 0;
        }
        if ((p13 & 128) != 0) {
            p10 = 0;
        }
        if ((p13 & 256) != 0) {
            p11 = 0;
        }
        String v13_2;
        if ((p13 & 512) == 0) {
            v13_2 = p12;
        } else {
            v13_2 = "";
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, v13_2);
        return;
    }

    public final String getFuncId()
    {
        return this.funcId;
    }

    public final int getFuncSource()
    {
        return this.funcSource;
    }

    public final String getGroupCode()
    {
        return this.groupCode;
    }

    public final String getIcon()
    {
        return this.icon;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getJumpUrl()
    {
        return this.jumpUrl;
    }

    public final String getName()
    {
        return this.name;
    }

    public final boolean getNewIcon()
    {
        return this.newIcon;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getVariables()
    {
        return this.variables;
    }

    public final void setFuncId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.funcId = p2;
        return;
    }

    public final void setFuncSource(int p1)
    {
        this.funcSource = p1;
        return;
    }

    public final void setGroupCode(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupCode = p2;
        return;
    }

    public final void setIcon(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.icon = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setJumpUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.jumpUrl = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setNewIcon(boolean p1)
    {
        this.newIcon = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setVariables(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.variables = p2;
        return;
    }
}

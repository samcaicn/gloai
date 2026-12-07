package com.yunke.common.net.entity;
public final class WindowFunctionAllEntity implements x2.b {
    private int drawableId;
    private String funcId;
    private int funcSource;
    private String groupCode;
    private String icon;
    private int id;
    private String jumpUrl;
    private String name;
    private Boolean newIcon;
    private int status;
    private int value;
    private String variables;

    public WindowFunctionAllEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public WindowFunctionAllEntity(int p2, String p3, String p4, String p5, String p6, String p7, int p8, int p9, String p10, int p11, int p12, Boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "funcId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "jumpUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "variables");
        this.id = p2;
        this.funcId = p3;
        this.groupCode = p4;
        this.name = p5;
        this.icon = p6;
        this.jumpUrl = p7;
        this.status = p8;
        this.funcSource = p9;
        this.variables = p10;
        this.value = p11;
        this.drawableId = p12;
        this.newIcon = p13;
        return;
    }

    public synthetic WindowFunctionAllEntity(int p12, String p13, String p14, String p15, String p16, String p17, int p18, int p19, String p20, int p21, int p22, Boolean p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        int v2 = 0;
        if ((p24 & 1) != 0) {
            p12 = 0;
        }
        String v3 = "";
        if ((p24 & 2) != 0) {
            p13 = "";
        }
        String v1_1;
        if ((p24 & 4) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = "";
        }
        String v4_1;
        if ((p24 & 8) == 0) {
            v4_1 = p15;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p24 & 16) == 0) {
            v5_1 = p16;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p24 & 32) == 0) {
            v6_1 = p17;
        } else {
            v6_1 = "";
        }
        int v7_1;
        if ((p24 & 64) == 0) {
            v7_1 = p18;
        } else {
            v7_1 = 0;
        }
        int v8_1;
        if ((p24 & 128) == 0) {
            v8_1 = p19;
        } else {
            v8_1 = 0;
        }
        if ((p24 & 256) == 0) {
            v3 = p20;
        }
        int v9_2;
        if ((p24 & 512) == 0) {
            v9_2 = p21;
        } else {
            v9_2 = 0;
        }
        if ((p24 & 1024) == 0) {
            v2 = p22;
        }
        Boolean v24_1;
        if ((p24 & 2048) == 0) {
            v24_1 = p23;
        } else {
            v24_1 = 0;
        }
        this(p12, p13, v1_1, v4_1, v5_1, v6_1, v7_1, v8_1, v3, v9_2, v2, v24_1);
        return;
    }

    public final int getDrawableId()
    {
        return this.drawableId;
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

    public final Boolean getNewIcon()
    {
        return this.newIcon;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final int getValue()
    {
        return this.value;
    }

    public final String getVariables()
    {
        return this.variables;
    }

    public final void setDrawableId(int p1)
    {
        this.drawableId = p1;
        return;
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

    public final void setNewIcon(Boolean p1)
    {
        this.newIcon = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setValue(int p1)
    {
        this.value = p1;
        return;
    }

    public final void setVariables(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.variables = p2;
        return;
    }
}

package com.yunke.repository.db.table;
public final class TokerTiktokLabelModel {
    private String chooseType;
    private int id;
    private int isAuth;
    private boolean isChoose;
    private int isDefault;
    private int isDelete;
    private int isSort;
    private int materialCount;
    private String name;
    private int type;

    public TokerTiktokLabelModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public TokerTiktokLabelModel(int p2, String p3, int p4, int p5, int p6, int p7, int p8, int p9, boolean p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "chooseType");
        this.id = p2;
        this.name = p3;
        this.isAuth = p4;
        this.isDefault = p5;
        this.type = p6;
        this.isDelete = p7;
        this.isSort = p8;
        this.materialCount = p9;
        this.isChoose = p10;
        this.chooseType = p11;
        return;
    }

    public synthetic TokerTiktokLabelModel(int p3, String p4, int p5, int p6, int p7, int p8, int p9, int p10, boolean p11, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p3 = 0;
        }
        if ((p13 & 2) != 0) {
            p4 = "";
        }
        if ((p13 & 4) != 0) {
            p5 = 1;
        }
        if ((p13 & 8) != 0) {
            p6 = 1;
        }
        if ((p13 & 16) != 0) {
            p7 = 1;
        }
        if ((p13 & 32) != 0) {
            p8 = 1;
        }
        if ((p13 & 64) != 0) {
            p9 = 1;
        }
        if ((p13 & 128) != 0) {
            p10 = 1;
        }
        if ((p13 & 256) != 0) {
            p11 = 0;
        }
        if ((p13 & 512) != 0) {
            p12 = "1";
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public final String getChooseType()
    {
        return this.chooseType;
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getMaterialCount()
    {
        return this.materialCount;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getType()
    {
        return this.type;
    }

    public final int isAuth()
    {
        return this.isAuth;
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final int isDefault()
    {
        return this.isDefault;
    }

    public final int isDelete()
    {
        return this.isDelete;
    }

    public final int isSort()
    {
        return this.isSort;
    }

    public final void setAuth(int p1)
    {
        this.isAuth = p1;
        return;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public final void setChooseType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.chooseType = p2;
        return;
    }

    public final void setDefault(int p1)
    {
        this.isDefault = p1;
        return;
    }

    public final void setDelete(int p1)
    {
        this.isDelete = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setMaterialCount(int p1)
    {
        this.materialCount = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setSort(int p1)
    {
        this.isSort = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }
}

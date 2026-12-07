package com.yunke.repository.model;
public final class GetNumberChooseReplyModel {
    private boolean isChoose;
    private int logo;
    private String name;
    private com.yunke.repository.model.MsgReplyConfigsEntity replySetting;
    private String type;

    public GetNumberChooseReplyModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public GetNumberChooseReplyModel(String p2, int p3, String p4, boolean p5, com.yunke.repository.model.MsgReplyConfigsEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        this.name = p2;
        this.logo = p3;
        this.type = p4;
        this.isChoose = p5;
        this.replySetting = p6;
        return;
    }

    public synthetic GetNumberChooseReplyModel(String p3, int p4, String p5, boolean p6, com.yunke.repository.model.MsgReplyConfigsEntity p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p3 = "";
        }
        if ((p8 & 2) != 0) {
            p4 = 0;
        }
        if ((p8 & 4) != 0) {
            p5 = "";
        }
        if ((p8 & 8) != 0) {
            p6 = 0;
        }
        if ((p8 & 16) != 0) {
            p7 = 0;
        }
        this(p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.repository.model.GetNumberChooseReplyModel copy$default(com.yunke.repository.model.GetNumberChooseReplyModel p0, String p1, int p2, String p3, boolean p4, com.yunke.repository.model.MsgReplyConfigsEntity p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.logo;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.isChoose;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.replySetting;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.name;
    }

    public final int component2()
    {
        return this.logo;
    }

    public final String component3()
    {
        return this.type;
    }

    public final boolean component4()
    {
        return this.isChoose;
    }

    public final com.yunke.repository.model.MsgReplyConfigsEntity component5()
    {
        return this.replySetting;
    }

    public final com.yunke.repository.model.GetNumberChooseReplyModel copy(String p8, int p9, String p10, boolean p11, com.yunke.repository.model.MsgReplyConfigsEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        return new com.yunke.repository.model.GetNumberChooseReplyModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetNumberChooseReplyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.GetNumberChooseReplyModel) p5).name)) {
                    if (this.logo == ((com.yunke.repository.model.GetNumberChooseReplyModel) p5).logo) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.GetNumberChooseReplyModel) p5).type)) {
                            if (this.isChoose == ((com.yunke.repository.model.GetNumberChooseReplyModel) p5).isChoose) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replySetting, ((com.yunke.repository.model.GetNumberChooseReplyModel) p5).replySetting)) {
                                    return 1;
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getLogo()
    {
        return this.logo;
    }

    public final String getName()
    {
        return this.name;
    }

    public final com.yunke.repository.model.MsgReplyConfigsEntity getReplySetting()
    {
        return this.replySetting;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.name.hashCode() * 31) + Integer.hashCode(this.logo)) * 31) + this.type.hashCode());
        int v1_1 = this.isChoose;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        int v1_3;
        int v0_4 = (((v0_1 * 31) + v1_1) * 31);
        int v1_2 = this.replySetting;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        return (v0_4 + v1_3);
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public final void setLogo(int p1)
    {
        this.logo = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setReplySetting(com.yunke.repository.model.MsgReplyConfigsEntity p1)
    {
        this.replySetting = p1;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        int v1 = this.logo;
        String v2 = this.type;
        boolean v3 = this.isChoose;
        com.yunke.repository.model.MsgReplyConfigsEntity v4 = this.replySetting;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("GetNumberChooseReplyModel(name=");
        v5_1.append(v0_0);
        v5_1.append(", logo=");
        v5_1.append(v1);
        v5_1.append(", type=");
        v5_1.append(v2);
        v5_1.append(", isChoose=");
        v5_1.append(v3);
        v5_1.append(", replySetting=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}

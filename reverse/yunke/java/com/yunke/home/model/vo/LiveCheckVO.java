package com.yunke.home.model.vo;
public final class LiveCheckVO {
    public static final com.yunke.home.model.vo.LiveCheckVO$Companion Companion;
    private int code;
    private final int id;
    private int state;
    private String stateMessage;

    static LiveCheckVO()
    {
        com.yunke.home.model.vo.LiveCheckVO.Companion = new com.yunke.home.model.vo.LiveCheckVO$Companion(0);
        return;
    }

    public LiveCheckVO(int p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "stateMessage");
        this.id = p2;
        this.stateMessage = p3;
        this.state = p4;
        this.code = p5;
        return;
    }

    public synthetic LiveCheckVO(int p1, String p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.LiveCheckVO copy$default(com.yunke.home.model.vo.LiveCheckVO p0, int p1, String p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.stateMessage;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.state;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.code;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.stateMessage;
    }

    public final int component3()
    {
        return this.state;
    }

    public final int component4()
    {
        return this.code;
    }

    public final com.yunke.home.model.vo.LiveCheckVO copy(int p1, String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "stateMessage");
        com.yunke.home.model.vo.LiveCheckVO v0_1 = new com.yunke.home.model.vo.LiveCheckVO;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            String v1_1;
            if (p4 == 0) {
                v1_1 = 0;
            } else {
                v1_1 = p4.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.model.vo.LiveCheckVO, v1_1)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p4, "null cannot be cast to non-null type com.yunke.home.model.vo.LiveCheckVO");
                if (this.id != ((com.yunke.home.model.vo.LiveCheckVO) p4).id) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getCode()
    {
        return this.code;
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getState()
    {
        return this.state;
    }

    public final String getStateMessage()
    {
        return this.stateMessage;
    }

    public int hashCode()
    {
        return this.id;
    }

    public final boolean isError()
    {
        if (this.state != 2) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isLoading()
    {
        if (this.state != 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isSuccess()
    {
        if (this.state != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void setCode(int p1)
    {
        this.code = p1;
        return;
    }

    public final void setState(int p1)
    {
        this.state = p1;
        return;
    }

    public final void setStateMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.stateMessage = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.stateMessage;
        int v2 = this.state;
        String v5_3 = this.code;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("LiveCheckVO(id=");
        v3_1.append(v0_0);
        v3_1.append(", stateMessage=");
        v3_1.append(v1);
        v3_1.append(", state=");
        v3_1.append(v2);
        v3_1.append(", code=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public final void updateErrorState(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        this.state = 2;
        this.stateMessage = p2;
        return;
    }

    public final void updateSuccessState(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        this.state = 1;
        this.stateMessage = p2;
        return;
    }
}

package com.yunke.home.model.info;
public final class LiveStreamingCheckBtn {
    private boolean check;
    private String message;
    private String name;
    private boolean result;

    public LiveStreamingCheckBtn()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public LiveStreamingCheckBtn(String p2, boolean p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        this.name = p2;
        this.check = p3;
        this.result = p4;
        this.message = p5;
        return;
    }

    public synthetic LiveStreamingCheckBtn(String p3, boolean p4, boolean p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p3 = "";
        }
        if ((p7 & 2) != 0) {
            p4 = 0;
        }
        if ((p7 & 4) != 0) {
            p5 = 0;
        }
        if ((p7 & 8) != 0) {
            p6 = "";
        }
        this(p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.home.model.info.LiveStreamingCheckBtn copy$default(com.yunke.home.model.info.LiveStreamingCheckBtn p0, String p1, boolean p2, boolean p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.check;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.result;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.message;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.name;
    }

    public final boolean component2()
    {
        return this.check;
    }

    public final boolean component3()
    {
        return this.result;
    }

    public final String component4()
    {
        return this.message;
    }

    public final com.yunke.home.model.info.LiveStreamingCheckBtn copy(String p1, boolean p2, boolean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        com.yunke.home.model.info.LiveStreamingCheckBtn v0_2 = new com.yunke.home.model.info.LiveStreamingCheckBtn;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.info.LiveStreamingCheckBtn)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.info.LiveStreamingCheckBtn) p5).name)) {
                    if (this.check == ((com.yunke.home.model.info.LiveStreamingCheckBtn) p5).check) {
                        if (this.result == ((com.yunke.home.model.info.LiveStreamingCheckBtn) p5).result) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.home.model.info.LiveStreamingCheckBtn) p5).message)) {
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
            return 1;
        }
    }

    public final boolean getCheck()
    {
        return this.check;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getName()
    {
        return this.name;
    }

    public final boolean getResult()
    {
        return this.result;
    }

    public int hashCode()
    {
        return ((((((this.name.hashCode() * 31) + Boolean.hashCode(this.check)) * 31) + Boolean.hashCode(this.result)) * 31) + this.message.hashCode());
    }

    public final void setCheck(boolean p1)
    {
        this.check = p1;
        return;
    }

    public final void setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.message = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setResult(boolean p1)
    {
        this.result = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        boolean v1 = this.check;
        boolean v2 = this.result;
        String v5_3 = this.message;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("LiveStreamingCheckBtn(name=");
        v3_1.append(v0_0);
        v3_1.append(", check=");
        v3_1.append(v1);
        v3_1.append(", result=");
        v3_1.append(v2);
        v3_1.append(", message=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}

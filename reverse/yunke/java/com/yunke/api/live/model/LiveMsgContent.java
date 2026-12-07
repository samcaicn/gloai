package com.yunke.api.live.model;
public final class LiveMsgContent implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String answer;
    private Integer answer_type;

    static LiveMsgContent()
    {
        com.yunke.api.live.model.LiveMsgContent.CREATOR = new com.yunke.api.live.model.LiveMsgContent$Creator();
        return;
    }

    public LiveMsgContent()
    {
        this(0, 0, 3, 0);
        return;
    }

    public LiveMsgContent(String p1, Integer p2)
    {
        this.answer = p1;
        this.answer_type = p2;
        return;
    }

    public synthetic LiveMsgContent(String p1, Integer p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = Integer.valueOf(0);
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveMsgContent copy$default(com.yunke.api.live.model.LiveMsgContent p0, String p1, Integer p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.answer;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.answer_type;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.answer;
    }

    public final Integer component2()
    {
        return this.answer_type;
    }

    public final com.yunke.api.live.model.LiveMsgContent copy(String p1, Integer p2)
    {
        this = new com.yunke.api.live.model.LiveMsgContent;
        this(p1, p2);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LiveMsgContent)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer, ((com.yunke.api.live.model.LiveMsgContent) p5).answer)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer_type, ((com.yunke.api.live.model.LiveMsgContent) p5).answer_type)) {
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
            return 1;
        }
    }

    public final String getAnswer()
    {
        return this.answer;
    }

    public final Integer getAnswer_type()
    {
        return this.answer_type;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.answer;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        Integer v2_1 = this.answer_type;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public final void setAnswer(String p1)
    {
        this.answer = p1;
        return;
    }

    public final void setAnswer_type(Integer p1)
    {
        this.answer_type = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.answer;
        String v3_1 = this.answer_type;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("LiveMsgContent(answer=");
        v1_1.append(v0_0);
        v1_1.append(", answer_type=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.answer);
        int v0_2 = this.answer_type;
        if (v0_2 != 0) {
            p1.writeInt(1);
            v0_1 = v0_2.intValue();
        } else {
            v0_1 = 0;
        }
        p1.writeInt(v0_1);
        return;
    }
}

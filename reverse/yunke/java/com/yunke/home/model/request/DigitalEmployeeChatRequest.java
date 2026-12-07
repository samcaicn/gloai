package com.yunke.home.model.request;
public final class DigitalEmployeeChatRequest {
    private final int id;
    private final String input;
    private final String previousResponseId;

    public DigitalEmployeeChatRequest(int p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "input");
        this.id = p2;
        this.input = p3;
        this.previousResponseId = p4;
        return;
    }

    public synthetic DigitalEmployeeChatRequest(int p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.request.DigitalEmployeeChatRequest copy$default(com.yunke.home.model.request.DigitalEmployeeChatRequest p0, int p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.input;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.previousResponseId;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.input;
    }

    public final String component3()
    {
        return this.previousResponseId;
    }

    public final com.yunke.home.model.request.DigitalEmployeeChatRequest copy(int p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "input");
        com.yunke.home.model.request.DigitalEmployeeChatRequest v0_1 = new com.yunke.home.model.request.DigitalEmployeeChatRequest;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.DigitalEmployeeChatRequest)) {
                if (this.id == ((com.yunke.home.model.request.DigitalEmployeeChatRequest) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.input, ((com.yunke.home.model.request.DigitalEmployeeChatRequest) p5).input)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.previousResponseId, ((com.yunke.home.model.request.DigitalEmployeeChatRequest) p5).previousResponseId)) {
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
            return 1;
        }
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getInput()
    {
        return this.input;
    }

    public final String getPreviousResponseId()
    {
        return this.previousResponseId;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_5 = (((Integer.hashCode(this.id) * 31) + this.input.hashCode()) * 31);
        int v2_2 = this.previousResponseId;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.input;
        String v4_3 = this.previousResponseId;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("DigitalEmployeeChatRequest(id=");
        v2_1.append(v0_0);
        v2_1.append(", input=");
        v2_1.append(v1);
        v2_1.append(", previousResponseId=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}

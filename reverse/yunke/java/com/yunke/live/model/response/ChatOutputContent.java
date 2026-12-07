package com.yunke.live.model.response;
public final class ChatOutputContent {
    private final String text;
    private final String type;

    public ChatOutputContent()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ChatOutputContent(String p1, String p2)
    {
        this.type = p1;
        this.text = p2;
        return;
    }

    public synthetic ChatOutputContent(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.live.model.response.ChatOutputContent copy$default(com.yunke.live.model.response.ChatOutputContent p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.text;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.text;
    }

    public final com.yunke.live.model.response.ChatOutputContent copy(String p1, String p2)
    {
        this = new com.yunke.live.model.response.ChatOutputContent;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.response.ChatOutputContent)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.live.model.response.ChatOutputContent) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.live.model.response.ChatOutputContent) p5).text)) {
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

    public final String getText()
    {
        return this.text;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.type;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.text;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v3_1 = this.text;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ChatOutputContent(type=");
        v1_1.append(v0_0);
        v1_1.append(", text=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}

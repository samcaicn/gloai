package com.yunke.common.net.entity;
public final class AiAutoLogHistoryItem {
    private final String name;
    private final String value;

    public AiAutoLogHistoryItem()
    {
        this(0, 0, 3, 0);
        return;
    }

    public AiAutoLogHistoryItem(String p1, String p2)
    {
        this.name = p1;
        this.value = p2;
        return;
    }

    public synthetic AiAutoLogHistoryItem(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.common.net.entity.AiAutoLogHistoryItem copy$default(com.yunke.common.net.entity.AiAutoLogHistoryItem p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.value;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.value;
    }

    public final com.yunke.common.net.entity.AiAutoLogHistoryItem copy(String p2, String p3)
    {
        return new com.yunke.common.net.entity.AiAutoLogHistoryItem(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.AiAutoLogHistoryItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.net.entity.AiAutoLogHistoryItem) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.common.net.entity.AiAutoLogHistoryItem) p5).value)) {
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

    public final String getName()
    {
        return this.name;
    }

    public final String getValue()
    {
        return this.value;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.name;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2 = this.value;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AiAutoLogHistoryItem(name=");
        v0_1.append(this.name);
        v0_1.append(", value=");
        v0_1.append(this.value);
        v0_1.append(41);
        return v0_1.toString();
    }
}

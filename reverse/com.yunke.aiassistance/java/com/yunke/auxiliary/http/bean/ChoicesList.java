package com.yunke.auxiliary.http.bean;
public final class ChoicesList implements java.io.Serializable {
    private final int index;
    private final com.yunke.auxiliary.http.bean.StreamResponse message;

    public ChoicesList(int p1, com.yunke.auxiliary.http.bean.StreamResponse p2)
    {
        this.index = p1;
        this.message = p2;
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.ChoicesList copy$default(com.yunke.auxiliary.http.bean.ChoicesList p0, int p1, com.yunke.auxiliary.http.bean.StreamResponse p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.index;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.message;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.index;
    }

    public final com.yunke.auxiliary.http.bean.StreamResponse component2()
    {
        return this.message;
    }

    public final com.yunke.auxiliary.http.bean.ChoicesList copy(int p2, com.yunke.auxiliary.http.bean.StreamResponse p3)
    {
        return new com.yunke.auxiliary.http.bean.ChoicesList(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.http.bean.ChoicesList)) {
                if (this.index == ((com.yunke.auxiliary.http.bean.ChoicesList) p5).index) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.auxiliary.http.bean.ChoicesList) p5).message)) {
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

    public final int getIndex()
    {
        return this.index;
    }

    public final com.yunke.auxiliary.http.bean.StreamResponse getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_2 = (Integer.hashCode(this.index) * 31);
        int v1_0 = this.message;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (v0_2 + v1_1);
    }

    public String toString()
    {
        return new StringBuilder("ChoicesList(index=").append(this.index).append(", message=").append(this.message).append(")").toString();
    }
}

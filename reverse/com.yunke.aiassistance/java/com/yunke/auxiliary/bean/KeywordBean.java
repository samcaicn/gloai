package com.yunke.auxiliary.bean;
public final class KeywordBean implements java.io.Serializable {
    public static final com.yunke.auxiliary.bean.KeywordBean$Companion Companion = None;
    private static final long serialVersionUID = 1;
    private final int end;
    private final String keyword;
    private final int start;

    static KeywordBean()
    {
        com.yunke.auxiliary.bean.KeywordBean.Companion = new com.yunke.auxiliary.bean.KeywordBean$Companion(0);
        return;
    }

    public KeywordBean(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyword");
        this.keyword = p2;
        this.start = p3;
        this.end = p4;
        return;
    }

    public static synthetic com.yunke.auxiliary.bean.KeywordBean copy$default(com.yunke.auxiliary.bean.KeywordBean p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.keyword;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.start;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.end;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.keyword;
    }

    public final int component2()
    {
        return this.start;
    }

    public final int component3()
    {
        return this.end;
    }

    public final com.yunke.auxiliary.bean.KeywordBean copy(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyword");
        return new com.yunke.auxiliary.bean.KeywordBean(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.bean.KeywordBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.auxiliary.bean.KeywordBean) p5).keyword)) {
                    if (this.start == ((com.yunke.auxiliary.bean.KeywordBean) p5).start) {
                        if (this.end == ((com.yunke.auxiliary.bean.KeywordBean) p5).end) {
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

    public final int getEnd()
    {
        return this.end;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final int getStart()
    {
        return this.start;
    }

    public int hashCode()
    {
        return ((((this.keyword.hashCode() * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.end));
    }

    public String toString()
    {
        return new StringBuilder("KeywordBean(keyword=").append(this.keyword).append(", start=").append(this.start).append(", end=").append(this.end).append(")").toString();
    }
}

package com.yunke.module_api.bean;
public final class KeywordBean implements java.io.Serializable {
    private final Long id;
    private final String keyword;

    public KeywordBean(Long p1, String p2)
    {
        this.id = p1;
        this.keyword = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.KeywordBean copy$default(com.yunke.module_api.bean.KeywordBean p0, Long p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.keyword;
        }
        return p0.copy(p1, p2);
    }

    public final Long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.keyword;
    }

    public final com.yunke.module_api.bean.KeywordBean copy(Long p1, String p2)
    {
        this = new com.yunke.module_api.bean.KeywordBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.KeywordBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.KeywordBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.module_api.bean.KeywordBean) p5).keyword)) {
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

    public final Long getId()
    {
        return this.id;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.keyword;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v3_1 = this.keyword;
        StringBuilder v1_1 = new StringBuilder("KeywordBean(id=");
        v1_1.append(v0_0);
        v1_1.append(", keyword=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}

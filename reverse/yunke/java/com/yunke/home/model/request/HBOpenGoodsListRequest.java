package com.yunke.home.model.request;
public final class HBOpenGoodsListRequest {
    private final int page;
    private final int rn;

    public HBOpenGoodsListRequest()
    {
        this(0, 0, 3, 0);
        return;
    }

    public HBOpenGoodsListRequest(int p1, int p2)
    {
        this.page = p1;
        this.rn = p2;
        return;
    }

    public synthetic HBOpenGoodsListRequest(int p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 20;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.home.model.request.HBOpenGoodsListRequest copy$default(com.yunke.home.model.request.HBOpenGoodsListRequest p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.page;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.rn;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.page;
    }

    public final int component2()
    {
        return this.rn;
    }

    public final com.yunke.home.model.request.HBOpenGoodsListRequest copy(int p1, int p2)
    {
        this = new com.yunke.home.model.request.HBOpenGoodsListRequest;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.HBOpenGoodsListRequest)) {
                if (this.page == ((com.yunke.home.model.request.HBOpenGoodsListRequest) p5).page) {
                    if (this.rn == ((com.yunke.home.model.request.HBOpenGoodsListRequest) p5).rn) {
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

    public final int getPage()
    {
        return this.page;
    }

    public final int getRn()
    {
        return this.rn;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.page) * 31) + Integer.hashCode(this.rn));
    }

    public String toString()
    {
        String v0_0 = this.page;
        String v3_1 = this.rn;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("HBOpenGoodsListRequest(page=");
        v1_1.append(v0_0);
        v1_1.append(", rn=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}

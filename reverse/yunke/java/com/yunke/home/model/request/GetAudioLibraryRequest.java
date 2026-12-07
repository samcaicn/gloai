package com.yunke.home.model.request;
public final class GetAudioLibraryRequest {
    private final String name;
    private final int pageNum;
    private final int pageSize;
    private final String source;

    public GetAudioLibraryRequest(int p2, int p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "source");
        this.pageNum = p2;
        this.pageSize = p3;
        this.source = p4;
        this.name = p5;
        return;
    }

    public synthetic GetAudioLibraryRequest(int p1, int p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 4) != 0) {
            p3 = "1";
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetAudioLibraryRequest copy$default(com.yunke.home.model.request.GetAudioLibraryRequest p0, int p1, int p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pageSize;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.source;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.name;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.pageNum;
    }

    public final int component2()
    {
        return this.pageSize;
    }

    public final String component3()
    {
        return this.source;
    }

    public final String component4()
    {
        return this.name;
    }

    public final com.yunke.home.model.request.GetAudioLibraryRequest copy(int p1, int p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "source");
        com.yunke.home.model.request.GetAudioLibraryRequest v0_1 = new com.yunke.home.model.request.GetAudioLibraryRequest;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetAudioLibraryRequest)) {
                if (this.pageNum == ((com.yunke.home.model.request.GetAudioLibraryRequest) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.home.model.request.GetAudioLibraryRequest) p5).pageSize) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.home.model.request.GetAudioLibraryRequest) p5).source)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.GetAudioLibraryRequest) p5).name)) {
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

    public final String getName()
    {
        return this.name;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final String getSource()
    {
        return this.source;
    }

    public int hashCode()
    {
        int v2_2;
        int v0_2 = (((((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31) + this.source.hashCode()) * 31);
        int v2_1 = this.name;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_2 + v2_2);
    }

    public String toString()
    {
        String v0_0 = this.pageNum;
        int v1 = this.pageSize;
        String v2 = this.source;
        String v5_3 = this.name;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetAudioLibraryRequest(pageNum=");
        v3_1.append(v0_0);
        v3_1.append(", pageSize=");
        v3_1.append(v1);
        v3_1.append(", source=");
        v3_1.append(v2);
        v3_1.append(", name=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}

package com.yunke.home.model.vo;
public final class PostAiFileDetails {
    private String company_code;
    private String file_id;

    public PostAiFileDetails()
    {
        this(0, 0, 3, 0);
        return;
    }

    public PostAiFileDetails(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "file_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        this.file_id = p2;
        this.company_code = p3;
        return;
    }

    public synthetic PostAiFileDetails(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic com.yunke.home.model.vo.PostAiFileDetails copy$default(com.yunke.home.model.vo.PostAiFileDetails p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.file_id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.company_code;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.file_id;
    }

    public final String component2()
    {
        return this.company_code;
    }

    public final com.yunke.home.model.vo.PostAiFileDetails copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "file_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        com.yunke.home.model.vo.PostAiFileDetails v0_2 = new com.yunke.home.model.vo.PostAiFileDetails;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.PostAiFileDetails)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.file_id, ((com.yunke.home.model.vo.PostAiFileDetails) p5).file_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.home.model.vo.PostAiFileDetails) p5).company_code)) {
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

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getFile_id()
    {
        return this.file_id;
    }

    public int hashCode()
    {
        return ((this.file_id.hashCode() * 31) + this.company_code.hashCode());
    }

    public final void setCompany_code(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.company_code = p2;
        return;
    }

    public final void setFile_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.file_id = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.file_id;
        String v3_1 = this.company_code;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("PostAiFileDetails(file_id=");
        v1_1.append(v0_0);
        v1_1.append(", company_code=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}

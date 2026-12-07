package com.yunke.repository.model;
public final class AiVisionImageUrlModel {
    private final String url;

    public AiVisionImageUrlModel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        this.url = p2;
        return;
    }

    public static synthetic com.yunke.repository.model.AiVisionImageUrlModel copy$default(com.yunke.repository.model.AiVisionImageUrlModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.url;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.url;
    }

    public final com.yunke.repository.model.AiVisionImageUrlModel copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        return new com.yunke.repository.model.AiVisionImageUrlModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.AiVisionImageUrlModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.repository.model.AiVisionImageUrlModel) p4).url)) {
                    return 1;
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

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return this.url.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.url;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("AiVisionImageUrlModel(url=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}

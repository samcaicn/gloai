package com.yunke.guitask.api;
public final class ImageUrl {
    private final String url;

    public ImageUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        this.url = p2;
        return;
    }

    public static synthetic com.yunke.guitask.api.ImageUrl copy$default(com.yunke.guitask.api.ImageUrl p0, String p1, int p2, Object p3)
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

    public final com.yunke.guitask.api.ImageUrl copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "url");
        com.yunke.guitask.api.ImageUrl v0_1 = new com.yunke.guitask.api.ImageUrl;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.guitask.api.ImageUrl)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.guitask.api.ImageUrl) p4).url)) {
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
        return "ImageUrl(url=\'***\')";
    }
}

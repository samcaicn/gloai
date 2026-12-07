package com.yunke.repository.model;
public final class WebViewJcUrlModel {
    private final String content;
    private final String id;
    private final String name;
    private final String url;

    public WebViewJcUrlModel(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        this.id = p2;
        this.name = p3;
        this.content = p4;
        this.url = p5;
        return;
    }

    public static synthetic com.yunke.repository.model.WebViewJcUrlModel copy$default(com.yunke.repository.model.WebViewJcUrlModel p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.content;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.url;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.content;
    }

    public final String component4()
    {
        return this.url;
    }

    public final com.yunke.repository.model.WebViewJcUrlModel copy(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        return new com.yunke.repository.model.WebViewJcUrlModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WebViewJcUrlModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.WebViewJcUrlModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.WebViewJcUrlModel) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.WebViewJcUrlModel) p5).content)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.repository.model.WebViewJcUrlModel) p5).url)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.content.hashCode()) * 31) + this.url.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.content;
        String v3 = this.url;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("WebViewJcUrlModel(id=");
        v4_1.append(v0_0);
        v4_1.append(", name=");
        v4_1.append(v1);
        v4_1.append(", content=");
        v4_1.append(v2);
        v4_1.append(", url=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}

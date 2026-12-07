package com.yunke.home.model.response;
public final class Document implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String content_type;
    private final String created_at;
    private final String dataset_id;
    private final String id;
    private final String status;
    private final java.util.List tags;
    private final String title;
    private final String updated_at;
    private final String url;

    static Document()
    {
        com.yunke.home.model.response.Document.CREATOR = new com.yunke.home.model.response.Document$Creator();
        return;
    }

    public Document(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "created_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "updated_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "tags");
        this.id = p2;
        this.content_type = p3;
        this.dataset_id = p4;
        this.title = p5;
        this.status = p6;
        this.url = p7;
        this.created_at = p8;
        this.updated_at = p9;
        this.tags = p10;
        return;
    }

    public static synthetic com.yunke.home.model.response.Document copy$default(com.yunke.home.model.response.Document p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, java.util.List p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.content_type;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.dataset_id;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.title;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.status;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.url;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.created_at;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.updated_at;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.tags;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.content_type;
    }

    public final String component3()
    {
        return this.dataset_id;
    }

    public final String component4()
    {
        return this.title;
    }

    public final String component5()
    {
        return this.status;
    }

    public final String component6()
    {
        return this.url;
    }

    public final String component7()
    {
        return this.created_at;
    }

    public final String component8()
    {
        return this.updated_at;
    }

    public final java.util.List component9()
    {
        return this.tags;
    }

    public final com.yunke.home.model.response.Document copy(String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, java.util.List p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "content_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "created_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "updated_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "tags");
        return new com.yunke.home.model.response.Document(p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.Document)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.Document) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content_type, ((com.yunke.home.model.response.Document) p5).content_type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.home.model.response.Document) p5).dataset_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.home.model.response.Document) p5).title)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.home.model.response.Document) p5).status)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.home.model.response.Document) p5).url)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.created_at, ((com.yunke.home.model.response.Document) p5).created_at)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updated_at, ((com.yunke.home.model.response.Document) p5).updated_at)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tags, ((com.yunke.home.model.response.Document) p5).tags)) {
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

    public final String getContent_type()
    {
        return this.content_type;
    }

    public final String getCreated_at()
    {
        return this.created_at;
    }

    public final String getDataset_id()
    {
        return this.dataset_id;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final java.util.List getTags()
    {
        return this.tags;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getUpdated_at()
    {
        return this.updated_at;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return ((((((((((((((((this.id.hashCode() * 31) + this.content_type.hashCode()) * 31) + this.dataset_id.hashCode()) * 31) + this.title.hashCode()) * 31) + this.status.hashCode()) * 31) + this.url.hashCode()) * 31) + this.created_at.hashCode()) * 31) + this.updated_at.hashCode()) * 31) + this.tags.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.content_type;
        String v2 = this.dataset_id;
        String v3 = this.title;
        String v4 = this.status;
        String v5 = this.url;
        String v6 = this.created_at;
        String v7 = this.updated_at;
        String v10_3 = this.tags;
        StringBuilder v8_0 = new StringBuilder();
        v8_0.append("Document(id=");
        v8_0.append(v0_0);
        v8_0.append(", content_type=");
        v8_0.append(v1);
        v8_0.append(", dataset_id=");
        v8_0.append(v2);
        v8_0.append(", title=");
        v8_0.append(v3);
        v8_0.append(", status=");
        v8_0.append(v4);
        v8_0.append(", url=");
        v8_0.append(v5);
        v8_0.append(", created_at=");
        v8_0.append(v6);
        v8_0.append(", updated_at=");
        v8_0.append(v7);
        v8_0.append(", tags=");
        v8_0.append(v10_3);
        v8_0.append(")");
        return v8_0.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.id);
        p1.writeString(this.content_type);
        p1.writeString(this.dataset_id);
        p1.writeString(this.title);
        p1.writeString(this.status);
        p1.writeString(this.url);
        p1.writeString(this.created_at);
        p1.writeString(this.updated_at);
        p1.writeStringList(this.tags);
        return;
    }
}

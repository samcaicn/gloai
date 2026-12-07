package com.yunke.module_auxiliary.http.bean;
public final class VoyahOpeningRequest implements java.io.Serializable {
    private final java.util.List messages;
    private final com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata metadata;
    private final boolean opening_only;

    public VoyahOpeningRequest(boolean p2, java.util.List p3, com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "metadata");
        this.opening_only = p2;
        this.messages = p3;
        this.metadata = p4;
        return;
    }

    public synthetic VoyahOpeningRequest(boolean p1, java.util.List p2, com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 1;
        }
        if ((p4 & 2) != 0) {
            p2 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest copy$default(com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest p0, boolean p1, java.util.List p2, com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.opening_only;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.messages;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.metadata;
        }
        return p0.copy(p1, p2, p3);
    }

    public final boolean component1()
    {
        return this.opening_only;
    }

    public final java.util.List component2()
    {
        return this.messages;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata component3()
    {
        return this.metadata;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest copy(boolean p2, java.util.List p3, com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "metadata");
        return new com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest)) {
                if (this.opening_only == ((com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest) p5).opening_only) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest) p5).messages)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest) p5).metadata)) {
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

    public final java.util.List getMessages()
    {
        return this.messages;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata getMetadata()
    {
        return this.metadata;
    }

    public final boolean getOpening_only()
    {
        return this.opening_only;
    }

    public int hashCode()
    {
        return (this.metadata.hashCode() + ((this.messages.hashCode() + (Boolean.hashCode(this.opening_only) * 31)) * 31));
    }

    public String toString()
    {
        String v0_0 = this.opening_only;
        java.util.List v1 = this.messages;
        com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata v2 = this.metadata;
        StringBuilder v3_1 = new StringBuilder("VoyahOpeningRequest(opening_only=");
        v3_1.append(v0_0);
        v3_1.append(", messages=");
        v3_1.append(v1);
        v3_1.append(", metadata=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}

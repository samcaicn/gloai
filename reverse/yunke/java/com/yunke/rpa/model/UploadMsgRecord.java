package com.yunke.rpa.model;
public final class UploadMsgRecord {
    private final Long id;
    private final String uuid;

    public UploadMsgRecord()
    {
        this(0, 0, 3, 0);
        return;
    }

    public UploadMsgRecord(Long p1, String p2)
    {
        this.id = p1;
        this.uuid = p2;
        return;
    }

    public synthetic UploadMsgRecord(Long p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.rpa.model.UploadMsgRecord copy$default(com.yunke.rpa.model.UploadMsgRecord p0, Long p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.uuid;
        }
        return p0.copy(p1, p2);
    }

    public final Long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.uuid;
    }

    public final com.yunke.rpa.model.UploadMsgRecord copy(Long p1, String p2)
    {
        this = new com.yunke.rpa.model.UploadMsgRecord;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.UploadMsgRecord)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.rpa.model.UploadMsgRecord) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.uuid, ((com.yunke.rpa.model.UploadMsgRecord) p5).uuid)) {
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

    public final String getUuid()
    {
        return this.uuid;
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
        String v2_1 = this.uuid;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v3_1 = this.uuid;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("UploadMsgRecord(id=");
        v1_1.append(v0_0);
        v1_1.append(", uuid=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}

package com.yunke.repository.db.table;
public final class AutoReplySelectModel {
    private String accurateWords;
    private String fuzzyWords;
    private int id;
    private String message;
    private String pid;

    public AutoReplySelectModel(int p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fuzzyWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "accurateWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "pid");
        this.id = p2;
        this.fuzzyWords = p3;
        this.accurateWords = p4;
        this.message = p5;
        this.pid = p6;
        return;
    }

    public static synthetic com.yunke.repository.db.table.AutoReplySelectModel copy$default(com.yunke.repository.db.table.AutoReplySelectModel p0, int p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.fuzzyWords;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.accurateWords;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.message;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.pid;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.fuzzyWords;
    }

    public final String component3()
    {
        return this.accurateWords;
    }

    public final String component4()
    {
        return this.message;
    }

    public final String component5()
    {
        return this.pid;
    }

    public final com.yunke.repository.db.table.AutoReplySelectModel copy(int p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "fuzzyWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "accurateWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "pid");
        return new com.yunke.repository.db.table.AutoReplySelectModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.AutoReplySelectModel)) {
                if (this.id == ((com.yunke.repository.db.table.AutoReplySelectModel) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fuzzyWords, ((com.yunke.repository.db.table.AutoReplySelectModel) p5).fuzzyWords)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.accurateWords, ((com.yunke.repository.db.table.AutoReplySelectModel) p5).accurateWords)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.repository.db.table.AutoReplySelectModel) p5).message)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pid, ((com.yunke.repository.db.table.AutoReplySelectModel) p5).pid)) {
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
            return 1;
        }
    }

    public final String getAccurateWords()
    {
        return this.accurateWords;
    }

    public final String getFuzzyWords()
    {
        return this.fuzzyWords;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getPid()
    {
        return this.pid;
    }

    public int hashCode()
    {
        return ((((((((Integer.hashCode(this.id) * 31) + this.fuzzyWords.hashCode()) * 31) + this.accurateWords.hashCode()) * 31) + this.message.hashCode()) * 31) + this.pid.hashCode());
    }

    public final void setAccurateWords(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.accurateWords = p2;
        return;
    }

    public final void setFuzzyWords(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fuzzyWords = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.message = p2;
        return;
    }

    public final void setPid(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.pid = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.fuzzyWords;
        String v2 = this.accurateWords;
        String v3 = this.message;
        String v4 = this.pid;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("AutoReplySelectModel(id=");
        v5_1.append(v0_0);
        v5_1.append(", fuzzyWords=");
        v5_1.append(v1);
        v5_1.append(", accurateWords=");
        v5_1.append(v2);
        v5_1.append(", message=");
        v5_1.append(v3);
        v5_1.append(", pid=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}

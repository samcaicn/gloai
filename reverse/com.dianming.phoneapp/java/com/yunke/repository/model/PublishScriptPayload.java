package com.yunke.repository.model;
public final class PublishScriptPayload {
    private final int count;
    private final String mediaUrlToDownload;
    private final String sendContent;
    private final String taskConfigJson;
    private final String taskKey;

    public PublishScriptPayload(String p2, String p3, String p4, int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskConfigJson");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "sendContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mediaUrlToDownload");
        this.taskKey = p2;
        this.taskConfigJson = p3;
        this.sendContent = p4;
        this.count = p5;
        this.mediaUrlToDownload = p6;
        return;
    }

    public static synthetic com.yunke.repository.model.PublishScriptPayload copy$default(com.yunke.repository.model.PublishScriptPayload p0, String p1, String p2, String p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.taskKey;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.taskConfigJson;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.sendContent;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.count;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.mediaUrlToDownload;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.taskKey;
    }

    public final String component2()
    {
        return this.taskConfigJson;
    }

    public final String component3()
    {
        return this.sendContent;
    }

    public final int component4()
    {
        return this.count;
    }

    public final String component5()
    {
        return this.mediaUrlToDownload;
    }

    public final com.yunke.repository.model.PublishScriptPayload copy(String p8, String p9, String p10, int p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskConfigJson");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "sendContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "mediaUrlToDownload");
        return new com.yunke.repository.model.PublishScriptPayload(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.PublishScriptPayload)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.model.PublishScriptPayload) p5).taskKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskConfigJson, ((com.yunke.repository.model.PublishScriptPayload) p5).taskConfigJson)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendContent, ((com.yunke.repository.model.PublishScriptPayload) p5).sendContent)) {
                            if (this.count == ((com.yunke.repository.model.PublishScriptPayload) p5).count) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.mediaUrlToDownload, ((com.yunke.repository.model.PublishScriptPayload) p5).mediaUrlToDownload)) {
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

    public final int getCount()
    {
        return this.count;
    }

    public final String getMediaUrlToDownload()
    {
        return this.mediaUrlToDownload;
    }

    public final String getSendContent()
    {
        return this.sendContent;
    }

    public final String getTaskConfigJson()
    {
        return this.taskConfigJson;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public int hashCode()
    {
        return ((((((((this.taskKey.hashCode() * 31) + this.taskConfigJson.hashCode()) * 31) + this.sendContent.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.mediaUrlToDownload.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.taskKey;
        String v1 = this.taskConfigJson;
        String v2 = this.sendContent;
        int v3 = this.count;
        String v4 = this.mediaUrlToDownload;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("PublishScriptPayload(taskKey=");
        v5_1.append(v0_0);
        v5_1.append(", taskConfigJson=");
        v5_1.append(v1);
        v5_1.append(", sendContent=");
        v5_1.append(v2);
        v5_1.append(", count=");
        v5_1.append(v3);
        v5_1.append(", mediaUrlToDownload=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}

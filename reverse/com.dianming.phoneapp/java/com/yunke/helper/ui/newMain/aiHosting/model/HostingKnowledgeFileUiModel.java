package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingKnowledgeFileUiModel {
    public static final int i;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final boolean f;
    private final boolean g;
    private final String h;

    static HostingKnowledgeFileUiModel()
    {
        return;
    }

    public HostingKnowledgeFileUiModel(String p2, String p3, String p4, String p5, String p6, boolean p7, boolean p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fileId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "documentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "chooseDatasetId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "localPath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "errorMsg");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        return;
    }

    public synthetic HostingKnowledgeFileUiModel(String p3, String p4, String p5, String p6, String p7, boolean p8, boolean p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 2) != 0) {
            p4 = "";
        }
        if ((p11 & 4) != 0) {
            p5 = "";
        }
        if ((p11 & 8) != 0) {
            p6 = "";
        }
        if ((p11 & 16) != 0) {
            p7 = "";
        }
        if ((p11 & 32) != 0) {
            p8 = 0;
        }
        if ((p11 & 64) != 0) {
            p9 = 0;
        }
        String v11_2;
        if ((p11 & 128) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = "";
        }
        this(p3, p4, p5, p6, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel j(com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel p0, String p1, String p2, String p3, String p4, String p5, boolean p6, boolean p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.h;
        }
        return p0.i(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p5).f) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p5).g) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p5).h)) {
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
            return 1;
        }
    }

    public final boolean f()
    {
        return this.f;
    }

    public final boolean g()
    {
        return this.g;
    }

    public final String h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v0_6 = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
        int v1_5 = this.f;
        boolean v2 = 1;
        if (v1_5 != 0) {
            v1_5 = 1;
        }
        int v1_6 = this.g;
        if (v1_6 == 0) {
            v2 = v1_6;
        }
        return ((((((v0_6 * 31) + v1_5) * 31) + v2) * 31) + this.h.hashCode());
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel i(String p11, String p12, String p13, String p14, String p15, boolean p16, boolean p17, String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "fileId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "documentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "chooseDatasetId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "localPath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "errorMsg");
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public final String k()
    {
        return this.d;
    }

    public final String l()
    {
        return this.c;
    }

    public final String m()
    {
        return this.h;
    }

    public final String n()
    {
        return this.b;
    }

    public final String o()
    {
        return this.a;
    }

    public final String p()
    {
        return this.e;
    }

    public final boolean q()
    {
        return this.f;
    }

    public final boolean r()
    {
        return this.g;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        boolean v5 = this.f;
        boolean v6 = this.g;
        String v7 = this.h;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("HostingKnowledgeFileUiModel(fileName=");
        v8_1.append(v0_0);
        v8_1.append(", fileId=");
        v8_1.append(v1);
        v8_1.append(", documentId=");
        v8_1.append(v2);
        v8_1.append(", chooseDatasetId=");
        v8_1.append(v3);
        v8_1.append(", localPath=");
        v8_1.append(v4);
        v8_1.append(", uploading=");
        v8_1.append(v5);
        v8_1.append(", isError=");
        v8_1.append(v6);
        v8_1.append(", errorMsg=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}

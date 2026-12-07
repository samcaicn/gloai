package com.yunke.home.model.response;
public final class DigitalPersonDialogDisplay {
    private final String detail;
    private final int iconRes;
    private final com.yunke.home.model.response.DigitalPersonAction leftAction;
    private final String leftText;
    private final kotlin.Pair progress;
    private final com.yunke.home.model.response.DigitalPersonAction rightAction;
    private final String rightText;
    private final com.yunke.home.model.response.DigitalPersonDialogStatus status;
    private final int stepIndex;
    private final String title;

    public DigitalPersonDialogDisplay(com.yunke.home.model.response.DigitalPersonDialogStatus p2, String p3, String p4, int p5, int p6, String p7, com.yunke.home.model.response.DigitalPersonAction p8, String p9, com.yunke.home.model.response.DigitalPersonAction p10, kotlin.Pair p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "detail");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "rightText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "rightAction");
        this.status = p2;
        this.title = p3;
        this.detail = p4;
        this.iconRes = p5;
        this.stepIndex = p6;
        this.rightText = p7;
        this.rightAction = p8;
        this.leftText = p9;
        this.leftAction = p10;
        this.progress = p11;
        return;
    }

    public synthetic DigitalPersonDialogDisplay(com.yunke.home.model.response.DigitalPersonDialogStatus p2, String p3, String p4, int p5, int p6, String p7, com.yunke.home.model.response.DigitalPersonAction p8, String p9, com.yunke.home.model.response.DigitalPersonAction p10, kotlin.Pair p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 128) != 0) {
            p9 = 0;
        }
        if ((p12 & 256) != 0) {
            p10 = 0;
        }
        if ((p12 & 512) != 0) {
            p11 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.home.model.response.DigitalPersonDialogDisplay copy$default(com.yunke.home.model.response.DigitalPersonDialogDisplay p0, com.yunke.home.model.response.DigitalPersonDialogStatus p1, String p2, String p3, int p4, int p5, String p6, com.yunke.home.model.response.DigitalPersonAction p7, String p8, com.yunke.home.model.response.DigitalPersonAction p9, kotlin.Pair p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.status;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.title;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.detail;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.iconRes;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.stepIndex;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.rightText;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.rightAction;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.leftText;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.leftAction;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.progress;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final com.yunke.home.model.response.DigitalPersonDialogStatus component1()
    {
        return this.status;
    }

    public final kotlin.Pair component10()
    {
        return this.progress;
    }

    public final String component2()
    {
        return this.title;
    }

    public final String component3()
    {
        return this.detail;
    }

    public final int component4()
    {
        return this.iconRes;
    }

    public final int component5()
    {
        return this.stepIndex;
    }

    public final String component6()
    {
        return this.rightText;
    }

    public final com.yunke.home.model.response.DigitalPersonAction component7()
    {
        return this.rightAction;
    }

    public final String component8()
    {
        return this.leftText;
    }

    public final com.yunke.home.model.response.DigitalPersonAction component9()
    {
        return this.leftAction;
    }

    public final com.yunke.home.model.response.DigitalPersonDialogDisplay copy(com.yunke.home.model.response.DigitalPersonDialogStatus p12, String p13, String p14, int p15, int p16, String p17, com.yunke.home.model.response.DigitalPersonAction p18, String p19, com.yunke.home.model.response.DigitalPersonAction p20, kotlin.Pair p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "detail");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "rightText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "rightAction");
        return new com.yunke.home.model.response.DigitalPersonDialogDisplay(p12, p13, p14, p15, p16, p17, p18, p19, p20, p21);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.DigitalPersonDialogDisplay)) {
                if (this.status == ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).status) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.detail, ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).detail)) {
                            if (this.iconRes == ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).iconRes) {
                                if (this.stepIndex == ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).stepIndex) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.rightText, ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).rightText)) {
                                        if (this.rightAction == ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).rightAction) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.leftText, ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).leftText)) {
                                                if (this.leftAction == ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).leftAction) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.progress, ((com.yunke.home.model.response.DigitalPersonDialogDisplay) p5).progress)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getDetail()
    {
        return this.detail;
    }

    public final int getIconRes()
    {
        return this.iconRes;
    }

    public final com.yunke.home.model.response.DigitalPersonAction getLeftAction()
    {
        return this.leftAction;
    }

    public final String getLeftText()
    {
        return this.leftText;
    }

    public final kotlin.Pair getProgress()
    {
        return this.progress;
    }

    public final com.yunke.home.model.response.DigitalPersonAction getRightAction()
    {
        return this.rightAction;
    }

    public final String getRightText()
    {
        return this.rightText;
    }

    public final com.yunke.home.model.response.DigitalPersonDialogStatus getStatus()
    {
        return this.status;
    }

    public final int getStepIndex()
    {
        return this.stepIndex;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v1_10;
        int v0_12 = (((((((((((((this.status.hashCode() * 31) + this.title.hashCode()) * 31) + this.detail.hashCode()) * 31) + Integer.hashCode(this.iconRes)) * 31) + Integer.hashCode(this.stepIndex)) * 31) + this.rightText.hashCode()) * 31) + this.rightAction.hashCode()) * 31);
        int v1_9 = this.leftText;
        int v2 = 0;
        if (v1_9 != 0) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_10) * 31);
        int v1_12 = this.leftAction;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v0_16 = ((v0_14 + v1_13) * 31);
        kotlin.Pair v3_1 = this.progress;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_16 + v2);
    }

    public String toString()
    {
        String v0_0 = this.status;
        String v1 = this.title;
        String v2 = this.detail;
        int v3 = this.iconRes;
        int v4 = this.stepIndex;
        String v5 = this.rightText;
        com.yunke.home.model.response.DigitalPersonAction v6 = this.rightAction;
        String v7 = this.leftText;
        com.yunke.home.model.response.DigitalPersonAction v8 = this.leftAction;
        String v11_3 = this.progress;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("DigitalPersonDialogDisplay(status=");
        v9_1.append(v0_0);
        v9_1.append(", title=");
        v9_1.append(v1);
        v9_1.append(", detail=");
        v9_1.append(v2);
        v9_1.append(", iconRes=");
        v9_1.append(v3);
        v9_1.append(", stepIndex=");
        v9_1.append(v4);
        v9_1.append(", rightText=");
        v9_1.append(v5);
        v9_1.append(", rightAction=");
        v9_1.append(v6);
        v9_1.append(", leftText=");
        v9_1.append(v7);
        v9_1.append(", leftAction=");
        v9_1.append(v8);
        v9_1.append(", progress=");
        v9_1.append(v11_3);
        v9_1.append(")");
        return v9_1.toString();
    }
}

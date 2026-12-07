package com.yunke.home.model.vo;
public final class ChooseAudioLibraryVO {
    private boolean chooseable;
    private boolean downloaded;
    private boolean isChoose;
    private com.yunke.home.model.vo.MaterialPlatformItem materialItem;
    private int order;
    private final com.yunke.home.model.response.AudioLibrary video;

    public ChooseAudioLibraryVO(boolean p2, com.yunke.home.model.response.AudioLibrary p3, int p4, com.yunke.home.model.vo.MaterialPlatformItem p5, boolean p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "video");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "materialItem");
        this.isChoose = p2;
        this.video = p3;
        this.order = p4;
        this.materialItem = p5;
        this.chooseable = p6;
        this.downloaded = p7;
        return;
    }

    public synthetic ChooseAudioLibraryVO(boolean p14, com.yunke.home.model.response.AudioLibrary p15, int p16, com.yunke.home.model.vo.MaterialPlatformItem p17, boolean p18, boolean p19, int p20, kotlin.jvm.internal.DefaultConstructorMarker p21)
    {
        boolean v3;
        if ((p20 & 1) == 0) {
            v3 = p14;
        } else {
            v3 = 0;
        }
        int v5;
        if ((p20 & 4) == 0) {
            v5 = p16;
        } else {
            v5 = 0;
        }
        com.yunke.home.model.vo.MaterialPlatformItem v6_0;
        if ((p20 & 8) == 0) {
            v6_0 = p17;
        } else {
            v6_0 = new com.yunke.home.model.vo.MaterialPlatformItem(com.yunke.home.view.MaterialState.INIT, 0, com.yunke.home.R$drawable.icon_download, android.graphics.Color.parseColor("#0270F5"), 2, 0);
        }
        boolean v7_1;
        if ((p20 & 16) == 0) {
            v7_1 = p18;
        } else {
            v7_1 = 1;
        }
        boolean v8_1;
        if ((p20 & 32) == 0) {
            v8_1 = p19;
        } else {
            v8_1 = 0;
        }
        this(v3, p15, v5, v6_0, v7_1, v8_1);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChooseAudioLibraryVO copy$default(com.yunke.home.model.vo.ChooseAudioLibraryVO p0, boolean p1, com.yunke.home.model.response.AudioLibrary p2, int p3, com.yunke.home.model.vo.MaterialPlatformItem p4, boolean p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.isChoose;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.video;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.order;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.materialItem;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.chooseable;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.downloaded;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final void addOrUpdateProgress(com.yunke.home.view.MaterialState p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        this.materialItem.setState(p2);
        this.materialItem.setDownloadProgress(p3);
        return;
    }

    public final void addOrUpdateState(com.yunke.home.view.MaterialState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        this.materialItem.setState(p2);
        return;
    }

    public final boolean component1()
    {
        return this.isChoose;
    }

    public final com.yunke.home.model.response.AudioLibrary component2()
    {
        return this.video;
    }

    public final int component3()
    {
        return this.order;
    }

    public final com.yunke.home.model.vo.MaterialPlatformItem component4()
    {
        return this.materialItem;
    }

    public final boolean component5()
    {
        return this.chooseable;
    }

    public final boolean component6()
    {
        return this.downloaded;
    }

    public final com.yunke.home.model.vo.ChooseAudioLibraryVO copy(boolean p8, com.yunke.home.model.response.AudioLibrary p9, int p10, com.yunke.home.model.vo.MaterialPlatformItem p11, boolean p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "video");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "materialItem");
        return new com.yunke.home.model.vo.ChooseAudioLibraryVO(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p3)
    {
        if (this != p3) {
            String v0_0;
            if (p3 == null) {
                v0_0 = 0;
            } else {
                v0_0 = p3.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.model.vo.ChooseAudioLibraryVO, v0_0)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p3, "null cannot be cast to non-null type com.yunke.home.model.vo.ChooseAudioLibraryVO");
                return kotlin.jvm.internal.Intrinsics.areEqual(this.video.getId(), ((com.yunke.home.model.vo.ChooseAudioLibraryVO) p3).video.getId());
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final boolean getChooseable()
    {
        return this.chooseable;
    }

    public final int getDownloadProgress()
    {
        if (this.materialItem.getState() != com.yunke.home.view.MaterialState.DOWNLOAD) {
            return this.materialItem.getDownloadProgress();
        } else {
            return 100;
        }
    }

    public final boolean getDownloaded()
    {
        return this.downloaded;
    }

    public final com.yunke.home.model.vo.MaterialPlatformItem getMaterialItem()
    {
        return this.materialItem;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final com.yunke.home.model.response.AudioLibrary getVideo()
    {
        return this.video;
    }

    public int hashCode()
    {
        return this.video.getId().hashCode();
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public final void setChooseable(boolean p1)
    {
        this.chooseable = p1;
        return;
    }

    public final void setDownloaded(boolean p1)
    {
        this.downloaded = p1;
        return;
    }

    public final void setMaterialItem(com.yunke.home.model.vo.MaterialPlatformItem p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.materialItem = p2;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.isChoose;
        com.yunke.home.model.response.AudioLibrary v1 = this.video;
        int v2 = this.order;
        com.yunke.home.model.vo.MaterialPlatformItem v3 = this.materialItem;
        boolean v4 = this.chooseable;
        String v7_3 = this.downloaded;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ChooseAudioLibraryVO(isChoose=");
        v5_1.append(v0_0);
        v5_1.append(", video=");
        v5_1.append(v1);
        v5_1.append(", order=");
        v5_1.append(v2);
        v5_1.append(", materialItem=");
        v5_1.append(v3);
        v5_1.append(", chooseable=");
        v5_1.append(v4);
        v5_1.append(", downloaded=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}

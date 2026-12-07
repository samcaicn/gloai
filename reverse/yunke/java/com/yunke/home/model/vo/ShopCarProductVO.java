package com.yunke.home.model.vo;
public final class ShopCarProductVO implements android.os.Parcelable {
    public static final String CHART_SPILT = "，";
    public static final android.os.Parcelable$Creator CREATOR;
    public static final com.yunke.home.model.vo.ShopCarProductVO$Companion Companion;
    private final com.yunke.home.model.response.AudioLibrary audio;
    private String showProductIndex;
    private final com.yunke.home.model.response.VideoLibrary video;

    static ShopCarProductVO()
    {
        com.yunke.home.model.vo.ShopCarProductVO.Companion = new com.yunke.home.model.vo.ShopCarProductVO$Companion(0);
        com.yunke.home.model.vo.ShopCarProductVO.CREATOR = new com.yunke.home.model.vo.ShopCarProductVO$Creator();
        return;
    }

    public ShopCarProductVO()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ShopCarProductVO(com.yunke.home.model.response.VideoLibrary p1, com.yunke.home.model.response.AudioLibrary p2, String p3)
    {
        this.video = p1;
        this.audio = p2;
        this.showProductIndex = p3;
        return;
    }

    public synthetic ShopCarProductVO(com.yunke.home.model.response.VideoLibrary p2, com.yunke.home.model.response.AudioLibrary p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ShopCarProductVO copy$default(com.yunke.home.model.vo.ShopCarProductVO p0, com.yunke.home.model.response.VideoLibrary p1, com.yunke.home.model.response.AudioLibrary p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.video;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.audio;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.showProductIndex;
        }
        return p0.copy(p1, p2, p3);
    }

    public final com.yunke.home.model.response.VideoLibrary component1()
    {
        return this.video;
    }

    public final com.yunke.home.model.response.AudioLibrary component2()
    {
        return this.audio;
    }

    public final String component3()
    {
        return this.showProductIndex;
    }

    public final com.yunke.home.model.vo.ShopCarProductVO copy(com.yunke.home.model.response.VideoLibrary p1, com.yunke.home.model.response.AudioLibrary p2, String p3)
    {
        this = new com.yunke.home.model.vo.ShopCarProductVO;
        this(p1, p2, p3);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ShopCarProductVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.video, ((com.yunke.home.model.vo.ShopCarProductVO) p5).video)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.audio, ((com.yunke.home.model.vo.ShopCarProductVO) p5).audio)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.showProductIndex, ((com.yunke.home.model.vo.ShopCarProductVO) p5).showProductIndex)) {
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

    public final com.yunke.home.model.response.AudioLibrary getAudio()
    {
        return this.audio;
    }

    public final String getShowProductIndex()
    {
        return this.showProductIndex;
    }

    public final com.yunke.home.model.response.VideoLibrary getVideo()
    {
        return this.video;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.video;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.audio;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.showProductIndex;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public final java.util.List index2List()
    {
        int v0_0 = this.showProductIndex;
        if ((v0_0 != 0) && (v0_0.length() != 0)) {
            String v2 = this.showProductIndex;
            if (v2 != null) {
                return kotlin.text.StringsKt__StringsKt.z0(v2, new String[] {"，"}), 0, 0, 6, 0);
            }
        }
        return 0;
    }

    public final void setShowProductIndex(String p1)
    {
        this.showProductIndex = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.video;
        com.yunke.home.model.response.AudioLibrary v1 = this.audio;
        String v4_3 = this.showProductIndex;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ShopCarProductVO(video=");
        v2_1.append(v0_0);
        v2_1.append(", audio=");
        v2_1.append(v1);
        v2_1.append(", showProductIndex=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "out");
        com.yunke.home.model.response.AudioLibrary v0_1 = this.video;
        if (v0_1 != null) {
            p4.writeInt(1);
            v0_1.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        com.yunke.home.model.response.AudioLibrary v0_2 = this.audio;
        if (v0_2 != null) {
            p4.writeInt(1);
            v0_2.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        p4.writeString(this.showProductIndex);
        return;
    }
}

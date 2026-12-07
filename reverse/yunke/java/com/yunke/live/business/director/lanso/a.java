package com.yunke.live.business.director.lanso;
public abstract class a {

    public static final com.LanSongSDK.box.LSODataSizeType a(com.yunke.api.live.model.DataSizeType p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<this>");
        kotlin.NoWhenBranchMatchedException v1_7 = com.yunke.live.business.director.lanso.a$a.b[p1.ordinal()];
        if (v1_7 == 1) {
            return com.LanSongSDK.box.LSODataSizeType.TYPE_640P;
        } else {
            if (v1_7 == 2) {
                return com.LanSongSDK.box.LSODataSizeType.TYPE_720P;
            } else {
                if (v1_7 == 3) {
                    return com.LanSongSDK.box.LSODataSizeType.TYPE_1080P;
                } else {
                    if (v1_7 != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        return com.LanSongSDK.box.LSODataSizeType.TYPE_FULL;
                    }
                }
            }
        }
    }

    public static final com.LanSongSDK.box.LSODataFormatType b(com.yunke.api.live.model.FrameDataFormatType p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<this>");
        kotlin.NoWhenBranchMatchedException v1_7 = com.yunke.live.business.director.lanso.a$a.a[p1.ordinal()];
        if (v1_7 == 1) {
            return com.LanSongSDK.box.LSODataFormatType.RGBA;
        } else {
            if (v1_7 == 2) {
                return com.LanSongSDK.box.LSODataFormatType.NV21;
            } else {
                if (v1_7 == 3) {
                    return com.LanSongSDK.box.LSODataFormatType.NV12;
                } else {
                    if (v1_7 != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        return com.LanSongSDK.box.LSODataFormatType.YUV420P;
                    }
                }
            }
        }
    }

    public static final com.LanSongSDK.box.LSOGreenMattingType c(com.yunke.api.live.model.GreenMattingType p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<this>");
        kotlin.NoWhenBranchMatchedException v1_7 = com.yunke.live.business.director.lanso.a$a.d[p1.ordinal()];
        if (v1_7 == 1) {
            return com.LanSongSDK.box.LSOGreenMattingType.NONE;
        } else {
            if (v1_7 == 2) {
                return com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING;
            } else {
                if (v1_7 == 3) {
                    return com.LanSongSDK.box.LSOGreenMattingType.BLUE_MATTING;
                } else {
                    if (v1_7 != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        return com.LanSongSDK.box.LSOGreenMattingType.RED_MATTING;
                    }
                }
            }
        }
    }
}

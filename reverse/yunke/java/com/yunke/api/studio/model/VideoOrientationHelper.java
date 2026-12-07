package com.yunke.api.studio.model;
public final class VideoOrientationHelper {
    public static final com.yunke.api.studio.model.VideoOrientationHelper INSTANCE = None;
    public static final float LANDSCAPE_ROTATION = 17076;

    static VideoOrientationHelper()
    {
        com.yunke.api.studio.model.VideoOrientationHelper.INSTANCE = new com.yunke.api.studio.model.VideoOrientationHelper();
        return;
    }

    private VideoOrientationHelper()
    {
        return;
    }

    public static synthetic void applyLandscapeOrientation$default(com.yunke.api.studio.model.VideoOrientationHelper p0, com.yunke.api.studio.model.VideoComponent p1, float p2, float p3, float p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 1119092736;
        }
        p0.applyLandscapeOrientation(p1, p2, p3, p4);
        return;
    }

    public final void applyLandscapeOrientation(com.yunke.api.studio.model.VideoComponent p4, float p5, float p6, float p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "component");
        float v3_5 = this.computeLandscapeRotatedSize(p5, p6);
        float v0_3 = ((Number) v3_5.component1()).floatValue();
        float v3_3 = ((Number) v3_5.component2()).floatValue();
        int v1 = 1;
        p4.setLandscapeOrientation(1);
        p4.setRotation(p7);
        p4.setWidth(v0_3);
        p4.setHeight(v3_3);
        p4.setX(((p5 - v0_3) / 1073741824));
        p4.setY(((p6 - v3_3) / 1073741824));
        if ((v3_3 < (p5 - 1065353216)) || (v0_3 < (p6 - 1065353216))) {
            v1 = 0;
        }
        p4.setFullScreen(v1);
        return;
    }

    public final kotlin.Pair computeLandscapeRotatedSize(float p3, float p4)
    {
        if ((p3 / p4) <= 1058013184) {
            p3 = ((1091567616 * p4) / 1098907648);
        } else {
            p4 = ((1098907648 * p3) / 1091567616);
        }
        return kotlin.f.a(Float.valueOf(p4), Float.valueOf(p3));
    }
}

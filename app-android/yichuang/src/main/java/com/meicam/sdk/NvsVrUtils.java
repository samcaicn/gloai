package com.meicam.sdk;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVrUtils {
    public static List<NvsPosition3D> mapPanoramicVerticesFromLocateToWorld(float f2, NvsPosition2D nvsPosition2D, NvsPosition2D nvsPosition2D2, List<NvsPosition2D> list) {
        return nativeMapPanoramicVerticesFromLocateToWorld(f2, nvsPosition2D, nvsPosition2D2, list);
    }

    public static List<NvsPosition2D> mapPanoramicVerticesFromWorldToLocate(float f2, NvsPosition2D nvsPosition2D, NvsPosition2D nvsPosition2D2, List<NvsPosition3D> list) {
        return nativeMapPanoramicVerticesFromWorldToLocate(f2, nvsPosition2D, nvsPosition2D2, list);
    }

    private static native List<NvsPosition3D> nativeMapPanoramicVerticesFromLocateToWorld(float f2, NvsPosition2D nvsPosition2D, NvsPosition2D nvsPosition2D2, List<NvsPosition2D> list);

    private static native List<NvsPosition2D> nativeMapPanoramicVerticesFromWorldToLocate(float f2, NvsPosition2D nvsPosition2D, NvsPosition2D nvsPosition2D2, List<NvsPosition3D> list);
}

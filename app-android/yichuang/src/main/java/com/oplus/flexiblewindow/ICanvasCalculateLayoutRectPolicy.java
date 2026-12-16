package com.oplus.flexiblewindow;

import android.content.Context;
import android.graphics.Rect;
import com.oplus.flexiblewindow.CanvasCalculateLayoutRect;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ICanvasCalculateLayoutRectPolicy {
    default int computeLayoutOrientation(List<CanvasCalculateLayoutRect.TaskData> taskDataList, int oldLayoutOrientation, int[] orientationCount, Context context) {
        return 0;
    }

    default List<Rect> twoSplitLayout(Context context, List<CanvasCalculateLayoutRect.TaskData> taskDataList, int layoutOrientation, float density) {
        return new ArrayList();
    }
}

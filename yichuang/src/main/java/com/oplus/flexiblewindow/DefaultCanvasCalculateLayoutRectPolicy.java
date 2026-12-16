package com.oplus.flexiblewindow;

import android.content.Context;
import com.oplus.flexiblewindow.CanvasCalculateLayoutRect;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DefaultCanvasCalculateLayoutRectPolicy implements ICanvasCalculateLayoutRectPolicy {
    private static final String TAG = DefaultCanvasCalculateLayoutRectPolicy.class.getSimpleName();
    private static volatile DefaultCanvasCalculateLayoutRectPolicy sInstance = null;

    private DefaultCanvasCalculateLayoutRectPolicy() {
    }

    public static DefaultCanvasCalculateLayoutRectPolicy getInstance() {
        if (sInstance == null) {
            synchronized (DefaultCanvasCalculateLayoutRectPolicy.class) {
                if (sInstance == null) {
                    sInstance = new DefaultCanvasCalculateLayoutRectPolicy();
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplus.flexiblewindow.ICanvasCalculateLayoutRectPolicy
    public int computeLayoutOrientation(List<CanvasCalculateLayoutRect.TaskData> taskDataList, int oldLayoutOrientation, int[] orientationCount, Context context) {
        int horizontalCount = 0;
        int verticalCount = 0;
        if (taskDataList.size() == 2) {
            if (taskDataList.get(0).isVertical()) {
                return 2;
            }
            return 1;
        }
        if (taskDataList.size() != 3) {
            return 0;
        }
        for (int i = 0; i < taskDataList.size(); i++) {
            if (taskDataList.get(i).isVertical()) {
                verticalCount++;
            } else {
                horizontalCount++;
            }
        }
        orientationCount[0] = horizontalCount;
        orientationCount[1] = verticalCount;
        boolean isThreeLarge = false;
        if (orientationCount[0] == 3 || orientationCount[1] == 3) {
            isThreeLarge = CanvasCalculateLayoutRect.isThreeSpacialLargeRatioRect(taskDataList);
        }
        if (isThreeLarge) {
            return 3;
        }
        if (verticalCount >= 2) {
            if (oldLayoutOrientation == 5 || oldLayoutOrientation == 4) {
                return oldLayoutOrientation;
            }
            return 5;
        }
        if (oldLayoutOrientation == 7 || oldLayoutOrientation == 6) {
            return oldLayoutOrientation;
        }
        return 7;
    }
}

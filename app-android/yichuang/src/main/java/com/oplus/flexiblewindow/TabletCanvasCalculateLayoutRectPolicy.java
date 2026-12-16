package com.oplus.flexiblewindow;

import android.content.Context;
import android.content.res.Configuration;
import com.oplus.flexiblewindow.CanvasCalculateLayoutRect;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TabletCanvasCalculateLayoutRectPolicy implements ICanvasCalculateLayoutRectPolicy {
    private static final String TAG = TabletCanvasCalculateLayoutRectPolicy.class.getSimpleName();
    private static volatile TabletCanvasCalculateLayoutRectPolicy sInstance;

    private TabletCanvasCalculateLayoutRectPolicy() {
    }

    public static TabletCanvasCalculateLayoutRectPolicy getInstance() {
        if (sInstance == null) {
            synchronized (TabletCanvasCalculateLayoutRectPolicy.class) {
                if (sInstance == null) {
                    sInstance = new TabletCanvasCalculateLayoutRectPolicy();
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplus.flexiblewindow.ICanvasCalculateLayoutRectPolicy
    public int computeLayoutOrientation(List<CanvasCalculateLayoutRect.TaskData> taskDataList, int oldLayoutOrientation, int[] orientationCount, Context context) {
        int horizontalCount = 0;
        int verticalCount = 0;
        int screenOrientation = getScreenOrientation(context.getResources().getConfiguration());
        if (taskDataList.size() == 2) {
            if (screenOrientation == 1) {
                return 1;
            }
            return 2;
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
        if (screenOrientation == 2) {
            int layoutOrientation = computeLayoutOrientationInLandscape(verticalCount, oldLayoutOrientation, taskDataList);
            return layoutOrientation;
        }
        if (screenOrientation != 1) {
            return 0;
        }
        int layoutOrientation2 = computeLayoutOrientationInPortrait(horizontalCount, oldLayoutOrientation, taskDataList);
        return layoutOrientation2;
    }

    private int computeLayoutOrientationInLandscape(int verticalCount, int oldLayoutOrientation, List<CanvasCalculateLayoutRect.TaskData> taskDataList) {
        if (verticalCount == 3) {
            return 3;
        }
        if ((verticalCount == 0 || verticalCount == 2) && oldLayoutOrientation != 4 && oldLayoutOrientation != 5) {
            if (verticalCount == 2 && !taskDataList.get(0).isVertical()) {
                return 4;
            }
            return 5;
        }
        if (verticalCount != 1 || oldLayoutOrientation == 6 || oldLayoutOrientation == 7) {
            return oldLayoutOrientation;
        }
        if (taskDataList.get(0).isVertical()) {
            return 6;
        }
        return 7;
    }

    private int computeLayoutOrientationInPortrait(int horizontalCount, int oldLayoutOrientation, List<CanvasCalculateLayoutRect.TaskData> taskDataList) {
        if (horizontalCount == 3) {
            return 3;
        }
        if ((horizontalCount == 0 || horizontalCount == 2) && oldLayoutOrientation != 6 && oldLayoutOrientation != 7) {
            if (horizontalCount == 2 && taskDataList.get(0).isVertical()) {
                return 6;
            }
            return 7;
        }
        if (horizontalCount != 1 || oldLayoutOrientation == 4 || oldLayoutOrientation == 5) {
            return oldLayoutOrientation;
        }
        if (!taskDataList.get(0).isVertical()) {
            return 4;
        }
        return 5;
    }

    public static int getScreenOrientation(Configuration configuration) {
        return configuration.screenWidthDp > configuration.screenHeightDp ? 2 : 1;
    }
}

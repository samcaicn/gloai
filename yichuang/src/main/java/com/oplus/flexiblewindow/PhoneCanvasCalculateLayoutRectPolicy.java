package com.oplus.flexiblewindow;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import com.oplus.flexiblewindow.CanvasCalculateLayoutRect;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PhoneCanvasCalculateLayoutRectPolicy implements ICanvasCalculateLayoutRectPolicy {
    public static final String KEY_FORCE_ROTATION = "KEY_FORCE_ROTATION";
    private static final String KEY_REPLACE_ANIMATION = "KEY_REPLACE_ANIMATION";
    public static final String TAG = "PhoneLayoutRectPolicy";
    private static volatile PhoneCanvasCalculateLayoutRectPolicy sInstance;

    private PhoneCanvasCalculateLayoutRectPolicy() {
    }

    public static PhoneCanvasCalculateLayoutRectPolicy getInstance() {
        if (sInstance == null) {
            synchronized (PhoneCanvasCalculateLayoutRectPolicy.class) {
                if (sInstance == null) {
                    sInstance = new PhoneCanvasCalculateLayoutRectPolicy();
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplus.flexiblewindow.ICanvasCalculateLayoutRectPolicy
    public int computeLayoutOrientation(List<CanvasCalculateLayoutRect.TaskData> taskDataList, int oldLayoutOrientation, int[] orientationCount, Context context) {
        int screenOrientation = getScreenOrientation(context.getResources().getConfiguration());
        if (taskDataList.size() != 2) {
            return 0;
        }
        if (screenOrientation == 1) {
            return 1;
        }
        return 2;
    }

    public static int getScreenOrientation(Configuration configuration) {
        return configuration.screenWidthDp > configuration.screenHeightDp ? 2 : 1;
    }

    public static boolean isFillInSplit(List<CanvasCalculateLayoutRect.TaskData> taskDataList) {
        int portCount = 0;
        int landCount = 0;
        for (CanvasCalculateLayoutRect.TaskData taskData : taskDataList) {
            if (ActivityInfo.isFixedOrientationLandscape(taskData.getOrientation()) && !taskData.isOriginalResizable()) {
                landCount++;
            } else if (!ActivityInfo.isFixedOrientationLandscape(taskData.getOrientation()) && taskData.isOriginalResizable()) {
                portCount++;
            }
        }
        return landCount == 1 && portCount == landCount;
    }

    @Override // com.oplus.flexiblewindow.ICanvasCalculateLayoutRectPolicy
    public List<Rect> twoSplitLayout(Context context, List<CanvasCalculateLayoutRect.TaskData> taskDataList, int layoutOrientation, float density) {
        boolean z;
        List<Rect> rectList = new ArrayList<>();
        if (taskDataList != null) {
            int i = 2;
            if (taskDataList.size() == 2) {
                boolean isFillInSplit = isFillInSplit(taskDataList);
                boolean z2 = false;
                taskDataList.get(0).setIfUseFillInRect(isFillInSplit);
                int i2 = 1;
                taskDataList.get(1).setIfUseFillInRect(isFillInSplit);
                int i3 = 0;
                while (i3 < taskDataList.size()) {
                    CanvasCalculateLayoutRect.TaskData taskData = taskDataList.get(i3);
                    Rect rect = new Rect(taskData.getRect());
                    taskData.setUsePredictRect(z2);
                    Rect layoutRect = new Rect();
                    int left = 0;
                    int right = 0;
                    int top = 0;
                    int bottom = 0;
                    if (i3 == 0) {
                        Rect secondRect = new Rect();
                        secondRect.set(taskDataList.get(i2).getRect());
                        if (layoutOrientation == i) {
                            bottom = 0 + Math.min(rect.height(), secondRect.height());
                            right = ((int) ((((bottom - 0) * 1.0f) / rect.height()) * rect.width())) + 0;
                        }
                        if (layoutOrientation == 1) {
                            int right2 = Math.min(rect.width(), secondRect.width()) + 0;
                            right = right2;
                            bottom = ((int) ((((right2 - 0) * 1.0f) / rect.width()) * rect.height())) + 0;
                        }
                        z = false;
                    } else if (i3 != 1) {
                        z = false;
                    } else {
                        float scale = 1.0f;
                        if (layoutOrientation == 2) {
                            z = false;
                            if (rectList.get(0).height() != rect.height()) {
                                scale = rectList.get(0).height() / rect.height();
                            }
                            left = rectList.get(0).right + ((int) (8.0f * density));
                            top = rectList.get(0).top;
                            right = left + ((int) (rect.width() * scale));
                            bottom = rectList.get(0).bottom;
                        } else {
                            z = false;
                            if (rectList.get(0).width() != rect.width()) {
                                scale = rectList.get(0).width() / rect.width();
                            }
                            left = rectList.get(0).left;
                            top = rectList.get(0).bottom + ((int) (8.0f * density));
                            right = rectList.get(0).right;
                            bottom = top + ((int) (rect.height() * scale));
                        }
                    }
                    layoutRect.set(left, top, right, bottom);
                    rectList.add(layoutRect);
                    i3++;
                    z2 = z;
                    i = 2;
                    i2 = 1;
                }
                Log.d(TAG, "twoSplitLayout rectList:" + rectList + ", taskDataList: " + taskDataList);
                return rectList;
            }
        }
        return rectList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void predictIfForceRotation(List<CanvasCalculateLayoutRect.TaskData> taskDataList, int layoutOrientation, Bundle outBundle, Context context) {
        if (outBundle != null && CanvasCalculateLayoutRect.isPhoneDisplay(context) && layoutOrientation == 1 && needInterceptOrientation(taskDataList) == 11 && outBundle.getBoolean(KEY_REPLACE_ANIMATION)) {
            for (CanvasCalculateLayoutRect.TaskData taskData : taskDataList) {
                taskData.setUsePredictRect(true);
                outBundle.putBoolean(KEY_FORCE_ROTATION, true);
            }
            CanvasCalculateLayoutRect.setAppUseMaxByStoreData(context, taskDataList);
            Log.d(TAG, "predict orientation will change to land");
        }
    }

    private static int needInterceptOrientation(List<CanvasCalculateLayoutRect.TaskData> taskDataList) {
        if (taskDataList.isEmpty() || taskDataList.size() < 2) {
            return -1;
        }
        int resizableAndFixedLandCount = 0;
        int nonResizableAndFixedLandCount = 0;
        for (int i = 0; i < taskDataList.size(); i++) {
            CanvasCalculateLayoutRect.TaskData taskData = taskDataList.get(i);
            if ((ActivityInfo.isFixedOrientationPortrait(taskData.getOrientation()) || taskData.getOrientation() == 5) && !taskData.isOriginalResizable()) {
                return taskData.getOrientation();
            }
            if (ActivityInfo.isFixedOrientationLandscape(taskData.getOrientation())) {
                if (!taskData.isOriginalResizable()) {
                    nonResizableAndFixedLandCount++;
                } else {
                    resizableAndFixedLandCount++;
                }
            }
        }
        if (nonResizableAndFixedLandCount != 2) {
            return (nonResizableAndFixedLandCount == 1 && resizableAndFixedLandCount == nonResizableAndFixedLandCount) ? 11 : -1;
        }
        return 11;
    }
}

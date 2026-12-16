package com.oplus.dynamicframerate;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.view.DisplayInfo;
import android.view.InputEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import com.oplus.dynamicframerate.OplusDynamicFrameRateConfig;
import java.io.PrintWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IDynamicFrameRateManager {
    public static final IDynamicFrameRateManager mDefault = new IDynamicFrameRateManager() { // from class: com.oplus.dynamicframerate.IDynamicFrameRateManager.1
    };

    default boolean setFrameRateViewInner(View view, int frameRate, Bundle bundle) {
        return false;
    }

    default boolean setFrameRateObjectInner(Object object, int typeId, int velocity, Bundle bundle) {
        return false;
    }

    default boolean setFrameRateWindowInner(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int typeId, int velocity, Bundle bundle) {
        return false;
    }

    default boolean setFrameRateWindowInner(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int frameRate, Bundle bundle) {
        return false;
    }

    default void onDoFrameFinish() {
    }

    default void onHandleInputEvent(InputEvent event) {
        DynamicFrameRateController.getInstance().onDeliverInputEvent(event);
    }

    default void onHandleDisplayEvent(int displayId, int event, DisplayInfo info) {
    }

    default void onViewDraw(View view) {
    }

    default void dump(PrintWriter pw, String prefix) {
    }

    default void onViewRootImplUpdate(ViewRootImpl viewRoot) {
    }

    default void initDynamicFrameRateConfig(ApplicationInfo appInfo, Context context) {
    }

    default void updateSystemFrameRateConfig(OplusDynamicFrameRateConfig.PackageItem packageItem) {
    }

    default void onHandleWindowFocusChanged(ViewRootImpl viewRoot, boolean hasFocus) {
    }

    default boolean isTypeEnableInner(int type) {
        return false;
    }
}

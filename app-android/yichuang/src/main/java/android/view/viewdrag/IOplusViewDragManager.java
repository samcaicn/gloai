package android.view.viewdrag;

import android.common.IOplusCommonFeature;
import android.common.OplusFeatureList;
import android.content.ClipData;
import android.content.Context;
import android.graphics.Point;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.viewdrag.OplusViewDragManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusViewDragManager extends IOplusCommonFeature {
    public static final IOplusViewDragManager DEFAULT = new IOplusViewDragManager() { // from class: android.view.viewdrag.IOplusViewDragManager.1
    };
    public static final String SMART_LOOP_PACKAGE_BUNDLE_KEY = "smart_loop_bundle_key";
    public static final String SMART_LOOP_SERVICE_BINDER_KEY = "smart_loop_binder_key";
    public static final String VIEW_DRAG_PACKAGE_BUNDLE_KEY = "view_drag_bundle_key";

    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusViewDragManager;
    }

    default IOplusViewDragManager getDefault() {
        return DEFAULT;
    }

    default IOplusViewDragManager newInstance() {
        return DEFAULT;
    }

    default void handlePointerEvent(MotionEvent e, Context context, View view) {
    }

    default void setDragConfig(OplusViewDragManager.PackageDragConfig config) {
    }

    default OplusViewDragManager.PackageDragConfig getDragConfig() {
        return null;
    }

    default void motionEventHandledByApp(MotionEvent event, View view) {
    }

    default View.DragShadowBuilder getDragShadowBuilderForWebView(View view, ClipData data) {
        return null;
    }

    default void init(Context context) {
    }

    default IBinder getRomBinder() {
        return null;
    }

    default void setRomBinder(IBinder romBinder) {
    }

    default void updateSetting() {
    }

    default void setOtherDragConfig(OplusViewDragManager.PackageDragConfig config) {
    }

    default ClipData getClipData() {
        return null;
    }

    default void hookDragSurfaceControl(SurfaceControl surfaceControl, View view, Point shadowSize) {
    }
}

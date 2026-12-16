package android.view.viewdrag;

import android.content.ClipData;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.viewdrag.OplusViewDragManager;
import android.widget.ImageView;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusImageViewDragProcessor extends OplusViewDragProcessor {
    private static final String[] BLACK_LIST_VIEW_NAME = {"AnimView", "SimpleDraweeView"};
    private static final String TAG = "ImageViewDragProcessor";

    @Override // android.view.viewdrag.OplusViewDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    public boolean isSupport(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        boolean isSupported = couldBeImageView(view) && !((viewInBlackList(view) && !view.isOpaque()) || isInvalidViewId(view) || (dragConfig.getDragType() & 2) == 0);
        Log.d(TAG, "For " + view + " isSupported " + isSupported);
        return isSupported;
    }

    @Override // android.view.viewdrag.OplusViewDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    public void processView(View view, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        if (!couldBeImageView(view)) {
            super.processView(view, ev, bitmapConfig, bitmapScale, dragTask);
        } else {
            super.processView(view, ev, bitmapConfig, bitmapScale, dragTask);
        }
    }

    private boolean couldBeImageView(View view) {
        return isImageView(view) || isNamedWithImageView(view);
    }

    private boolean isImageView(View view) {
        return (view instanceof ImageView) && ((ImageView) view).getDrawable() != null;
    }

    private boolean isNamedWithImageView(View view) {
        String className = view.getClass().getSimpleName();
        return !(view instanceof ImageView) && className.contains("ImageView");
    }

    private boolean viewInBlackList(View view) {
        String className = view.getClass().getSimpleName();
        for (String blackListName : BLACK_LIST_VIEW_NAME) {
            if (className.endsWith(blackListName)) {
                return true;
            }
        }
        return false;
    }
}

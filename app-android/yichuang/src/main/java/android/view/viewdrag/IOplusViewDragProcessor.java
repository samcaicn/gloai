package android.view.viewdrag;

import android.content.ClipData;
import android.view.MotionEvent;
import android.view.View;
import android.view.viewdrag.OplusViewDragManager;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusViewDragProcessor {
    default void processView(View v, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
    }

    default boolean isSupport(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        return false;
    }
}

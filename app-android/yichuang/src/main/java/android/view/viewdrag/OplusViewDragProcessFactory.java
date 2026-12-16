package android.view.viewdrag;

import android.content.ClipData;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.viewdrag.OplusViewDragManager;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewDragProcessFactory {
    private static final String TAG = "OplusViewDragProcessFactory";
    private static OplusViewDragProcessFactory sFactoryInstance;
    private IOplusViewDragProcessor mProcessor;
    private final IOplusViewDragProcessor[] mProcessors = {new OplusTextViewDragProcessor(), new OplusImageViewDragProcessor(), new OplusWebViewDragProcessor(), new OplusViewDragProcessor()};

    private OplusViewDragProcessFactory() {
    }

    public static OplusViewDragProcessFactory getInstance() {
        synchronized (OplusViewDragProcessFactory.class) {
            if (sFactoryInstance == null) {
                sFactoryInstance = new OplusViewDragProcessFactory();
            }
        }
        return sFactoryInstance;
    }

    public void processView(View view, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        if (this.mProcessor != null) {
            this.mProcessor.processView(view, ev, bitmapConfig, bitmapScale, dragTask);
        }
    }

    public boolean isSupport(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        this.mProcessor = null;
        for (IOplusViewDragProcessor processor : this.mProcessors) {
            Log.d(TAG, "Traverse process " + processor);
            if (processor.isSupport(view, dragConfig)) {
                this.mProcessor = processor;
                return true;
            }
        }
        return false;
    }
}

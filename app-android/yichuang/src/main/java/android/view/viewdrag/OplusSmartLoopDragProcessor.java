package android.view.viewdrag;

import android.content.ClipData;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.viewdrag.OplusSmartLoopDragShadowBuilder;
import android.view.viewdrag.OplusViewDragManager;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSmartLoopDragProcessor implements IOplusViewDragProcessor {
    private static final int ALPHA_8 = 1;
    private static final int ARGB_4444 = 4;
    private static final int ARGB_8888 = 5;
    private static final String[] BLACK_LIST_VIEW_NAME = {"AnimView"};
    private static final int HARDWARE = 7;
    private static final int LOWER_DEPTH_LIMIT = 5;
    private static final int RGBA_F16 = 6;
    private static final int RGB_565 = 3;
    private static final String SMARTLOOPDIR = ".com_oplus_rom";
    private static final String SUBSMARTLOOPDIR = "circlemenu";
    private static final String TAG = "OplusSmartLoopDragProcessor";

    @Override // android.view.viewdrag.IOplusViewDragProcessor
    public boolean isSupport(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        boolean isSupported = ((view instanceof ViewGroup) || view.getClass().getSimpleName().equals("View") || getViewDepth(view) <= 5 || viewInBlackList(view) || (dragConfig.getDragType() & 16) == 0) ? false : true;
        Log.d(TAG, "For " + view + " isSupported " + isSupported);
        return isSupported;
    }

    @Override // android.view.viewdrag.IOplusViewDragProcessor
    public void processView(View v, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        Bitmap viewBitmap = getBitmapFromView(v, bitmapConfig, bitmapScale);
        if (viewBitmap == null) {
            return;
        }
        ClipData data = getClipData(viewBitmap, v);
        dragTask.accept(data, new OplusSmartLoopDragShadowBuilder.SmartLoopDragBuilder(viewBitmap));
        Log.d(TAG, "processView " + v);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:60:0x020f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.ClipData getClipData(android.graphics.Bitmap r22, android.view.View r23) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.viewdrag.OplusSmartLoopDragProcessor.getClipData(android.graphics.Bitmap, android.view.View):android.content.ClipData");
    }

    private Bitmap getBitmapFromView(View view, int bitmapConfig, float bitmapScale) {
        try {
            Log.d(TAG, "getBitmapFromView " + view + " bitmapConfig=" + bitmapConfig + " bitmapScale=" + bitmapScale);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            switch (bitmapConfig) {
                case 1:
                    config = Bitmap.Config.ALPHA_8;
                    break;
                case 3:
                    config = Bitmap.Config.RGB_565;
                    break;
                case 4:
                    config = Bitmap.Config.ARGB_4444;
                    break;
                case 5:
                    config = Bitmap.Config.ARGB_8888;
                    break;
                case 6:
                    config = Bitmap.Config.RGBA_F16;
                    break;
                case 7:
                    config = Bitmap.Config.HARDWARE;
                    break;
            }
            Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), config);
            Canvas canvas = new Canvas(bitmap);
            view.draw(canvas);
            Log.d(TAG, "getBitmapFromView bitmapsize = " + getSizeByBitmap(bitmap));
            return scaleBitmap(bitmap, bitmapScale);
        } catch (Exception e) {
            Log.e(TAG, "Failed to getBitmapFromView, errorMsg = " + e.getMessage());
            return null;
        }
    }

    private Bitmap scaleBitmap(Bitmap bitmap, float bitmapScale) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(bitmapScale, bitmapScale);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    private float getSizeByBitmap(Bitmap bitmap) {
        int sieze = bitmap.getByteCount();
        return (sieze / 1024.0f) / 1024.0f;
    }

    private int getViewDepth(View view) {
        int depth = 1;
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            depth++;
        }
        Log.d(TAG, "For " + view + " depth is " + depth);
        return depth;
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

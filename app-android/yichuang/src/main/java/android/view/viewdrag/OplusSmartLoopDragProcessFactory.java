package android.view.viewdrag;

import android.content.ClipData;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.viewdrag.OplusViewDragManager;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSmartLoopDragProcessFactory {
    public static final int FILE_TYPE = 4;
    public static final int IMG_TYPE = 2;
    private static final String TAG = "OplusSmartLoopDragProcessFactory";
    public static final int TXT_TYPE = 1;
    public static final int WEB_INSTEAD_TYPE = 5;
    public static final int WEB_TYPE = 3;
    private static OplusSmartLoopDragProcessFactory sFactoryInstance;
    private IOplusViewDragProcessor mProcessor;
    private final IOplusViewDragProcessor[] mProcessors = {new OplusSmartLoopTextViewDragProcessor(), new OplusSmartLoopImageViewDragProcessor(), new OplusSmartLoopWebViewDragProcessor(), new OplusSmartLoopFileViewDragProcessor()};
    private OplusViewDragManager.ViewDragConfig mCurrentMatchViewConfig = null;

    public static OplusSmartLoopDragProcessFactory getInstance() {
        synchronized (OplusSmartLoopDragProcessFactory.class) {
            if (sFactoryInstance == null) {
                sFactoryInstance = new OplusSmartLoopDragProcessFactory();
            }
        }
        return sFactoryInstance;
    }

    public boolean isSupport(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        this.mProcessor = null;
        this.mCurrentMatchViewConfig = null;
        IOplusViewDragProcessor[] iOplusViewDragProcessorArr = this.mProcessors;
        int length = iOplusViewDragProcessorArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            IOplusViewDragProcessor processor = iOplusViewDragProcessorArr[i];
            Log.d(TAG, "Traverse process " + processor);
            if (!processor.isSupport(view, dragConfig)) {
                i++;
            } else {
                this.mProcessor = processor;
                break;
            }
        }
        if (dragConfig instanceof OplusViewDragManager.ActivityDragConfig) {
            this.mCurrentMatchViewConfig = isSmartLoopSupport(view, (OplusViewDragManager.ActivityDragConfig) dragConfig);
        }
        return this.mProcessor != null;
    }

    public OplusViewDragManager.ViewDragConfig getCurrentMatchViewConfig() {
        return this.mCurrentMatchViewConfig;
    }

    public void processView(View view, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        if (this.mProcessor != null) {
            this.mProcessor.processView(view, ev, bitmapConfig, bitmapScale, dragTask);
        }
    }

    public OplusViewDragManager.ViewDragConfig isSmartLoopSupport(View view, OplusViewDragManager.ActivityDragConfig dragConfig) {
        List<OplusViewDragManager.ViewDragConfig> viewDragConfigs = dragConfig.getViewDragConfig();
        OplusViewDragManager.ViewDragConfig config = getMatchConfig(viewDragConfigs, view);
        if ((view instanceof ImageView) && this.mProcessor == null) {
            return null;
        }
        if (config != null) {
            int type = config.getType();
            if (type == 4) {
                type = 4;
            } else if (view instanceof TextView) {
                type = 1;
            } else if (view instanceof ImageView) {
                type = 2;
            } else if (view instanceof WebView) {
                type = 3;
            }
            switch (type) {
                case 1:
                    this.mProcessor = this.mProcessors[0];
                    break;
                case 2:
                    this.mProcessor = this.mProcessors[1];
                    break;
                case 3:
                    this.mProcessor = this.mProcessors[2];
                    break;
                case 4:
                    this.mProcessor = this.mProcessors[3];
                    break;
                default:
                    this.mProcessor = null;
                    break;
            }
        }
        return config;
    }

    public static OplusViewDragManager.ViewDragConfig getMatchConfig(List<OplusViewDragManager.ViewDragConfig> list, View view) {
        if (list == null || view == null) {
            return null;
        }
        for (OplusViewDragManager.ViewDragConfig item : list) {
            if (isSelfMatch(item, view) && isParentMatch(item, view)) {
                Log.v(TAG, "match viewconfig " + item);
                return item;
            }
        }
        return null;
    }

    private static boolean isSelfMatch(OplusViewDragManager.ViewDragConfig item, View view) {
        Resources res = view.getResources();
        if (view.getClass().getName().equals(item.getViewClass())) {
            int id = view.getId();
            if (TextUtils.isEmpty(item.getViewId())) {
                return true;
            }
            try {
                if (res.getResourceEntryName(id).equals(item.getViewId())) {
                    return true;
                }
            } catch (Exception e) {
                Log.e(TAG, "self cannot getEntryName" + e.getMessage());
                return false;
            }
        }
        return false;
    }

    private static boolean isParentMatch(OplusViewDragManager.ViewDragConfig item, View view) {
        Resources res = view.getResources();
        int count = item.getCount() - 1;
        if (count < 0) {
            return true;
        }
        ViewParent parent = view.getParent();
        while (count > 0 && (parent instanceof View)) {
            parent = parent.getParent();
            count--;
        }
        if (parent != null && count == 0 && parent.getClass().getName().equals(item.getParentClass())) {
            if (TextUtils.isEmpty(item.getParentId())) {
                return true;
            }
            int id = ((View) parent).getId();
            try {
                if (res.getResourceEntryName(id).equals(item.getParentId())) {
                    return true;
                }
            } catch (Exception e) {
                Log.e(TAG, "parent cannot getEntryName" + e.getMessage());
                return false;
            }
        }
        return false;
    }
}

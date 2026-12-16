package android.view.viewdrag;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.OplusKeyEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.viewdrag.OplusSmartLoopDragShadowBuilder;
import android.view.viewdrag.OplusViewDragManager;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSmartLoopDragManager implements IOplusViewDragManager {
    private static final String DIRECT_SERVICE_MODE_KEY = "direct_text_mode";
    private static final int DIRECT_SERVICE_MODE_SINGLE_FINGER = 0;
    private static final int DIRECT_SERVICE_MODE_SINGLE_THUMB = 3;
    private static final int DIRECT_SERVICE_STATE_ENABLED = 1;
    private static final String DIRECT_SERVICE_STATE_KEY = "direct_service_field";
    public static final String KEY_SPACE_ROULETTE = "space_roulette_switch";
    private static final String TAG = "OplusSmartLoopDragManager";
    public static final int VIEW_FLAG_FILE_DRAG_VIDEO = 1;
    public static final int VIEW_FLAG_SKIP_TOUCH_AREA = 11;
    private List<OplusViewDragManager.ViewDragConfig> mBanViews;
    private ClipData mClipData;
    private OplusViewDragManager.ActivityDragConfig mCurrentActivityConfig;
    private OplusViewDragManager.PackageDragConfig mOtherPackageDragConfig;
    private OplusViewDragManager.PackageDragConfig mPackageDragConfig;
    private OplusPendingDragState mPendingDragState;
    private OplusViewDragManager mManager = null;
    private boolean mSmartLoopEnable = false;
    private boolean mShouldInquire = true;
    private IBinder mRomBinder = null;

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void init(Context context) {
        OplusSmartLoopDragShadowBuilder.init(context.getResources());
        if (this.mManager == null) {
            this.mManager = new OplusViewDragManager();
            this.mManager.setDragConfig(this.mOtherPackageDragConfig);
        }
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public ClipData getClipData() {
        if (!this.mSmartLoopEnable) {
            return this.mManager.getClipData();
        }
        return this.mClipData;
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void handlePointerEvent(MotionEvent e, Context context, View view) {
        if (view == null || !isFeatureEnabled(view)) {
            return;
        }
        if (this.mShouldInquire) {
            try {
                boolean z = true;
                if (Settings.Secure.getInt(context.getContentResolver(), KEY_SPACE_ROULETTE, 0) != 1) {
                    z = false;
                }
                this.mSmartLoopEnable = z;
            } catch (Exception er) {
                Log.e(TAG, "quary smartLoop error" + er.getMessage());
            }
            this.mShouldInquire = false;
        }
        if (!this.mSmartLoopEnable) {
            this.mManager.handlePointerEvent(e, context, view);
            return;
        }
        int action = e.getAction();
        switch (action) {
            case 0:
                handleActionDown(e);
                return;
            case 1:
            case 3:
                handleActionUp(e);
                return;
            case 2:
                handleActionMove(e, context, view);
                return;
            default:
                return;
        }
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void setDragConfig(OplusViewDragManager.PackageDragConfig config) {
        this.mOtherPackageDragConfig = config;
        Log.d(TAG, "For this package, DragConfig = " + config);
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public OplusViewDragManager.PackageDragConfig getDragConfig() {
        return this.mPackageDragConfig;
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void setOtherDragConfig(OplusViewDragManager.PackageDragConfig config) {
        this.mPackageDragConfig = config;
        Log.d(TAG, "For this package,smartloop DragConfig = " + config);
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void motionEventHandledByApp(MotionEvent event, View view) {
        if (!isFeatureEnabled(view)) {
            return;
        }
        if (!this.mSmartLoopEnable) {
            this.mManager.motionEventHandledByApp(event, view);
            return;
        }
        if (view == null || view.getContext() == null) {
            return;
        }
        String packageName = view.getContext().getPackageName();
        boolean isSkip = false;
        if (this.mPackageDragConfig != null && packageName != null && packageName.equals(this.mPackageDragConfig.getPackageName())) {
            isSkip = this.mPackageDragConfig.getSkipEventTrack() == 1;
        }
        if (!isSkip && this.mCurrentActivityConfig != null) {
            isSkip = this.mCurrentActivityConfig.getSkipEventTrack() == 1;
        }
        if (!"com.tencent.mm".equals(packageName) && !isSkip && this.mPendingDragState != null) {
            this.mPendingDragState.delayTriggerTime();
        }
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public IBinder getRomBinder() {
        return this.mRomBinder;
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void setRomBinder(IBinder romBinder) {
        Log.d(TAG, "setRomBinder = " + romBinder);
        this.mRomBinder = romBinder;
    }

    private void handleActionDown(MotionEvent e) {
        if (this.mPendingDragState == null) {
            this.mPendingDragState = new OplusPendingDragState(e);
        } else {
            this.mPendingDragState.setDownEvent(e);
        }
        this.mPendingDragState.setIsValid(true);
        this.mClipData = null;
    }

    private void handleActionMove(MotionEvent e, Context context, View view) {
        if (!shouldTriggerDrag() || e.getPointerCount() > 1) {
            return;
        }
        if (fingerLeftTargetArea(e, context)) {
            ignoreDragUntilNextDownEvent();
            return;
        }
        final View touchTargetView = findTouchTargetViewWithBfs(e, view);
        if (touchTargetView == null) {
            ignoreDragUntilNextDownEvent();
        } else {
            if (!isDirectServiceDisabled(context)) {
                return;
            }
            Log.d(TAG, "TargetView " + touchTargetView);
            OplusSmartLoopDragProcessFactory.getInstance().processView(touchTargetView, e, getBitmapConfig(), getBitmapScale(), new BiConsumer() { // from class: android.view.viewdrag.OplusSmartLoopDragManager$$ExternalSyntheticLambda0
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    OplusSmartLoopDragManager.this.lambda$handleActionMove$0(touchTargetView, (ClipData) obj, (View.DragShadowBuilder) obj2);
                }
            });
            ignoreDragUntilNextDownEvent();
        }
    }

    private boolean isValidTouchArea(int viewX, int length, int touchX) {
        if (touchX <= viewX || touchX >= viewX + length) {
            return false;
        }
        int validLeftX = ((int) Math.floor((length * 0.15d) + 0.5d)) + viewX;
        int validRightX = ((int) Math.round((length * 0.85d) + 0.5d)) + viewX;
        return touchX >= validLeftX && touchX <= validRightX;
    }

    private boolean isDirectServiceDisabled(Context context) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            int directServiceState = Settings.System.getInt(contentResolver, DIRECT_SERVICE_STATE_KEY);
            int directServiceMode = Settings.System.getInt(contentResolver, DIRECT_SERVICE_MODE_KEY);
            if (directServiceState == 1 && (directServiceMode == 0 || directServiceMode == 3)) {
                if (this.mPendingDragState != null) {
                    Log.d(TAG, "Direct Service is enabled, ignore this event");
                    ignoreDragUntilNextDownEvent();
                    return false;
                }
                return false;
            }
        } catch (Exception e) {
            Log.d(TAG, "Failed to call isDirectServiceDisabled " + e.getMessage());
        }
        return true;
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void hookDragSurfaceControl(SurfaceControl surfaceControl, View view, Point shadowSize) {
        if (!this.mSmartLoopEnable) {
            this.mManager.hookDragSurfaceControl(surfaceControl, view, shadowSize);
        }
    }

    private void ignoreDragUntilNextDownEvent() {
        this.mPendingDragState.setIsValid(false);
    }

    private boolean shouldTriggerDrag() {
        return this.mPendingDragState != null && this.mPendingDragState.shouldTriggerDragEvent();
    }

    private boolean fingerLeftTargetArea(MotionEvent e, Context context) {
        return this.mPendingDragState.eventOutOfTargetArea(e, context);
    }

    private boolean isFeatureEnabled(View view) {
        if (this.mPackageDragConfig == null) {
            return false;
        }
        List<OplusViewDragManager.ActivityDragConfig> activityDragConfigs = this.mPackageDragConfig.getActivityDragConfig();
        try {
            String currentActivityName = (String) view.getViewRootImpl().mWindowAttributes.getTitle();
            if (activityDragConfigs == null || activityDragConfigs.size() == 0) {
                this.mCurrentActivityConfig = null;
                return true;
            }
            if (!this.mShouldInquire && this.mCurrentActivityConfig != null) {
                return true;
            }
            for (int i = 0; i < activityDragConfigs.size(); i++) {
                OplusViewDragManager.ActivityDragConfig activityDragConfig = activityDragConfigs.get(i);
                String configActivityName = activityDragConfig.getActivityName();
                if (currentActivityName.contains(configActivityName)) {
                    this.mCurrentActivityConfig = activityDragConfig;
                    this.mBanViews = getBanViews(this.mCurrentActivityConfig.getViewDragConfig());
                    this.mCurrentActivityConfig.refreshFromPackageDragConfig(this.mPackageDragConfig);
                    return true;
                }
            }
            this.mCurrentActivityConfig = null;
            return false;
        } catch (Exception e) {
            Log.d(TAG, "isFeatureEnabled : Failed to getCurrentActivityName " + e.getMessage());
            return false;
        }
    }

    private List<OplusViewDragManager.ViewDragConfig> getBanViews(List<OplusViewDragManager.ViewDragConfig> list) {
        if (list == null) {
            return null;
        }
        List<OplusViewDragManager.ViewDragConfig> banList = new ArrayList<>();
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i).getType() == 0) {
                banList.add(list.get(i));
            }
        }
        return banList;
    }

    private boolean isViewInList(String viewList, String viewName) {
        try {
            String[] blackListSplit = viewList.split(",");
            for (String str : blackListSplit) {
                if (str.equals(viewName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "Failed to execute isViewInBlackList, errorMsg = " + e.getMessage());
            return false;
        }
    }

    private boolean isTargetView(String targetViews, View view) {
        if (TextUtils.isEmpty(targetViews)) {
            return false;
        }
        try {
            String[] targetViewArray = targetViews.split(",");
            for (String targetView : targetViewArray) {
                if (TextUtils.equals(targetView, view.getClass().getSimpleName()) || TextUtils.equals(targetView, view.getClass().getName())) {
                    return true;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to execute isTargetView, errorMsg = " + e.getMessage());
        }
        return false;
    }

    private void handleActionUp(MotionEvent e) {
        if (this.mPendingDragState != null) {
            this.mPendingDragState.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startDragAndDrop, reason: merged with bridge method [inline-methods] */
    public void lambda$handleActionMove$0(View view, ClipData clipData, View.DragShadowBuilder shadowBuilder) {
        try {
            Log.d(TAG, "startDragAndDrop for view : " + view);
            if (clipData != null) {
                this.mClipData = clipData;
                view.startDragAndDrop(clipData, shadowBuilder, null, OplusKeyEvent.SPRUCE_DOUBLE_CLICK_KEYCODE);
            }
        } catch (Exception e) {
            Log.d(TAG, "Failed to startDragAndDrop, view = " + view + ",clipData = " + clipData + ",errorMsg = " + e.getMessage());
        }
    }

    private void traverseViewTreeWithBfs(List<View> viewList, View rootView) {
    }

    private void traverseViewTree(List<View> viewList, View view) {
        viewList.add(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                traverseViewTree(viewList, viewGroup.getChildAt(i));
            }
        }
    }

    private View findTouchTargetViewWithBfs(MotionEvent e, View rootView) {
        OplusSmartLoopDragManager oplusSmartLoopDragManager = this;
        List<View> viewList = new ArrayList<>();
        View targetView = null;
        OplusViewDragManager.ViewDragConfig matchViewDragConfig = null;
        oplusSmartLoopDragManager.traverseViewTree(viewList, rootView);
        int bfsViewsCount = viewList.size();
        int i = bfsViewsCount - 1;
        while (true) {
            if (i < 0) {
                break;
            }
            View view = viewList.get(i);
            if (oplusSmartLoopDragManager.isValidView(view, (int) e.getX(), (int) e.getY())) {
                if (oplusSmartLoopDragManager.mCurrentActivityConfig != null) {
                    String blackList = oplusSmartLoopDragManager.mCurrentActivityConfig.getViewBlackList();
                    String viewClassName = view.getClass().getSimpleName();
                    if (!TextUtils.isEmpty(blackList) && oplusSmartLoopDragManager.isViewInList(blackList, viewClassName)) {
                        Log.d(TAG, "findTouchTargetViewWithBfs ignore blacklist view " + viewClassName);
                    } else {
                        String whiteList = oplusSmartLoopDragManager.mCurrentActivityConfig.getTargetViews();
                        if (!TextUtils.isEmpty(whiteList)) {
                            if (!oplusSmartLoopDragManager.isViewInList(whiteList, viewClassName)) {
                                continue;
                            }
                        }
                        if (oplusSmartLoopDragManager.mBanViews != null && oplusSmartLoopDragManager.mBanViews.size() > 0 && OplusSmartLoopDragProcessFactory.getMatchConfig(oplusSmartLoopDragManager.mBanViews, view) != null) {
                        }
                    }
                }
                if (OplusSmartLoopDragProcessFactory.getInstance().isSupport(view, getCurrentConfig())) {
                    targetView = view;
                    matchViewDragConfig = OplusSmartLoopDragProcessFactory.getInstance().getCurrentMatchViewConfig();
                    break;
                }
            }
            i--;
        }
        if (matchViewDragConfig != null && targetView != null && matchViewDragConfig.getFlag() == 11) {
            int[] viewLocation = new int[2];
            targetView.getLocationInWindow(viewLocation);
            int viewLocX = Math.max(viewLocation[0], 0);
            if (!oplusSmartLoopDragManager.isValidTouchArea(viewLocX, targetView.getWidth(), (int) e.getX())) {
                Log.d(TAG, "invalid view area, ignore drag");
                targetView = null;
            }
        }
        int i2 = 0;
        if (oplusSmartLoopDragManager.mCurrentActivityConfig != null) {
            int i3 = oplusSmartLoopDragManager.mCurrentActivityConfig.getSkipCovered() == 1 ? 1 : 0;
            i2 = i3;
        }
        if (i2 == 0 && targetView != null && !(targetView instanceof ViewGroup)) {
            Rect targetRect = oplusSmartLoopDragManager.getLocationOnScreen(targetView);
            int touchX = (int) e.getX();
            int touchY = (int) e.getY();
            int targetViewIndex = -1;
            int i4 = viewList.size() - 1;
            while (true) {
                if (i4 < 0) {
                    break;
                }
                View view2 = viewList.get(i4);
                if (view2 == targetView) {
                    targetViewIndex = i4;
                    break;
                }
                OplusViewDragManager.ViewDragConfig matchViewDragConfig2 = matchViewDragConfig;
                if (view2 instanceof ViewGroup) {
                    Rect viewRect = oplusSmartLoopDragManager.getLocationOnScreen(view2);
                    boolean intersect = viewRect.intersect(targetRect);
                    if (view2.isVisibleToUser() && intersect) {
                        if (viewRect.contains(touchX, touchY) && !view2.getViewWrapper().isSkipDraw() && !oplusSmartLoopDragManager.sameDepth(targetView, view2) && !oplusSmartLoopDragManager.isEmptyView(view2) && !oplusSmartLoopDragManager.isViewSuspicious(view2)) {
                            Log.d(TAG, "Target view " + targetView + " is covered by " + view2);
                            targetView = null;
                            break;
                        }
                    }
                }
                i4--;
                matchViewDragConfig = matchViewDragConfig2;
            }
            if (targetView != null && targetViewIndex != -1) {
                float targetViewZ = targetView.getZ();
                int i5 = targetViewIndex;
                while (i5 >= 0) {
                    View view3 = viewList.get(i5);
                    float viewZ = view3.getZ();
                    List<View> viewList2 = viewList;
                    if (view3 instanceof ViewGroup) {
                        Rect viewRect2 = oplusSmartLoopDragManager.getLocationOnScreen(view3);
                        boolean intersect2 = viewRect2.intersect(targetRect);
                        if (view3.isVisibleToUser() && viewZ > targetViewZ && intersect2 && viewRect2.contains(touchX, touchY) && !view3.getViewWrapper().isSkipDraw() && !oplusSmartLoopDragManager.sameDepth(targetView, view3) && !oplusSmartLoopDragManager.isEmptyView(view3) && !oplusSmartLoopDragManager.isViewSuspicious(view3)) {
                            Log.d(TAG, "Target view " + targetView + " is covered by " + view3);
                            return null;
                        }
                    }
                    i5--;
                    oplusSmartLoopDragManager = this;
                    viewList = viewList2;
                }
                return targetView;
            }
            return targetView;
        }
        return targetView;
    }

    private boolean sameDepth(View targetView, View otherView) {
        return targetView.getParent() == otherView.getParent();
    }

    private boolean isEmptyView(View view) {
        return "View".equals(view.getClass().getSimpleName());
    }

    private boolean isViewSuspicious(View view) {
        View rootView = view.getRootView();
        int rootViewHeight = rootView.getMeasuredHeight();
        int rootViewWidth = rootView.getMeasuredWidth();
        int viewHeight = view.getMeasuredHeight();
        int viewWidth = view.getMeasuredWidth();
        if (rootViewWidth == viewWidth && viewHeight / rootViewHeight > 0.7f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    private boolean isEventOutOfBoundsOfParent(int i, int i2, View view) {
        ViewParent parent = view.getParent();
        Rect locationOnScreen = getLocationOnScreen(view);
        for (View view2 = parent; view2 != 0; view2 = view2.getParent()) {
            if (view2 instanceof View) {
                locationOnScreen.intersect(getLocationOnScreen(view2));
            }
        }
        return !locationOnScreen.contains(i, i2);
    }

    private OplusViewDragManager.BaseDragConfig getCurrentConfig() {
        if (this.mCurrentActivityConfig != null) {
            return this.mCurrentActivityConfig;
        }
        return this.mPackageDragConfig;
    }

    private boolean isViewVisible(View view) {
        return view != null && view.getVisibility() == 0 && view.getWidth() > 0 && view.getHeight() > 0 && view.isVisibleToUser();
    }

    private boolean isValidView(View view, int touchPointX, int touchPointY) {
        Rect rect = getLocationOnScreen(view);
        return isViewVisible(view) && rect != null && rect.contains(touchPointX, touchPointY) && !isEventOutOfBoundsOfParent(touchPointX, touchPointY, view);
    }

    private Rect getLocationOnScreen(View view) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        int[] points = new int[2];
        view.getLocationInWindow(points);
        rect.set(points[0], points[1], points[0] + view.getWidth(), points[1] + view.getHeight());
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLongPressTimeOut() {
        if (this.mCurrentActivityConfig != null) {
            return this.mCurrentActivityConfig.getPressTimeOut();
        }
        return this.mPackageDragConfig.getPressTimeOut();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTouchSlop() {
        if (this.mCurrentActivityConfig != null) {
            return this.mCurrentActivityConfig.getTouchSlop();
        }
        return this.mPackageDragConfig.getTouchSlop();
    }

    private int getBitmapConfig() {
        if (this.mCurrentActivityConfig != null) {
            return this.mCurrentActivityConfig.getBitmapConfig();
        }
        return this.mPackageDragConfig.getBitmapConfig();
    }

    private float getBitmapScale() {
        if (this.mCurrentActivityConfig != null) {
            return this.mCurrentActivityConfig.getBitmapScale();
        }
        return this.mPackageDragConfig.getBitmapScale();
    }

    private int getDragType() {
        if (this.mCurrentActivityConfig != null) {
            return this.mCurrentActivityConfig.getDragType();
        }
        return this.mPackageDragConfig.getDragType();
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public View.DragShadowBuilder getDragShadowBuilderForWebView(View view, ClipData data) {
        if (!this.mSmartLoopEnable) {
            return null;
        }
        String content = null;
        for (int i = 0; i < data.getItemCount(); i++) {
            ClipData.Item item = data.getItemAt(i);
            if (item.getUri() != null) {
                return null;
            }
            if (!TextUtils.isEmpty(item.getText()) && !item.getText().equals("null")) {
                content = item.getText().toString();
            }
        }
        if (TextUtils.isEmpty(content)) {
            return null;
        }
        OplusViewDragManager.ViewDragConfig viewDragConfig = null;
        if (this.mCurrentActivityConfig != null) {
            viewDragConfig = OplusSmartLoopDragProcessFactory.getMatchConfig(this.mCurrentActivityConfig.getViewDragConfig(), view);
        }
        boolean configRes = false;
        if (viewDragConfig != null && (viewDragConfig.getType() == 5 || viewDragConfig.getType() == 3)) {
            configRes = true;
        }
        if ((view instanceof WebView) || view.getClass().getName().contains("WebView") || configRes) {
            return new OplusSmartLoopDragShadowBuilder.SmartLoopDragTextBuilder(content);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class OplusPendingDragState {
        private long mDownEventTime;
        private int mDownEventX;
        private int mDownEventY;
        private boolean mIsValid;
        private long mTriggerDelayTime;

        private OplusPendingDragState(MotionEvent e) {
            setDownEvent(e);
        }

        public void setIsValid(boolean valid) {
            this.mIsValid = valid;
        }

        public boolean isValid() {
            return this.mIsValid;
        }

        public final void setDownEvent(MotionEvent e) {
            this.mDownEventX = (int) e.getX();
            this.mDownEventY = (int) e.getY();
            this.mDownEventTime = SystemClock.elapsedRealtime();
            this.mTriggerDelayTime = 0L;
        }

        public void delayTriggerTime() {
            this.mTriggerDelayTime = SystemClock.elapsedRealtime() - this.mDownEventTime;
        }

        public boolean shouldTriggerDragEvent() {
            long pressDuration = SystemClock.elapsedRealtime() - this.mDownEventTime;
            int longPressTimeout = OplusSmartLoopDragManager.this.getLongPressTimeOut();
            return isValid() && pressDuration > ((long) longPressTimeout) + this.mTriggerDelayTime;
        }

        public boolean eventOutOfTargetArea(MotionEvent e, Context context) {
            int currentX = (int) e.getX();
            int currentY = (int) e.getY();
            int lastDownX = this.mDownEventX;
            int lastDownY = this.mDownEventY;
            int distanceX = Math.abs(currentX - lastDownX);
            int distanceY = Math.abs(currentY - lastDownY);
            int distance = (int) Math.sqrt(Math.pow(distanceX, 2.0d) + Math.pow(distanceY, 2.0d));
            int touchSlop = OplusSmartLoopDragManager.this.getTouchSlop();
            if (distance > touchSlop) {
                return true;
            }
            return false;
        }

        public void reset() {
            this.mDownEventX = 0;
            this.mDownEventY = 0;
            this.mDownEventTime = 0L;
            this.mTriggerDelayTime = 0L;
            this.mIsValid = false;
        }
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void updateSetting() {
        this.mShouldInquire = true;
    }
}

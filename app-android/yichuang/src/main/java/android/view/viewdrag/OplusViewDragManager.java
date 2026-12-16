package android.view.viewdrag;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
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
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewDragManager implements IOplusViewDragManager {
    private static final String DIRECT_SERVICE_MODE_KEY = "direct_text_mode";
    private static final int DIRECT_SERVICE_MODE_SINGLE_FINGER = 0;
    private static final int DIRECT_SERVICE_MODE_SINGLE_THUMB = 3;
    private static final int DIRECT_SERVICE_STATE_ENABLED = 1;
    private static final String DIRECT_SERVICE_STATE_KEY = "direct_service_field";
    public static final String FEATURE_NAME = "OPLUSDRAG";
    public static final int PROCESS_TYPE_FILE = 8;
    public static final int PROCESS_TYPE_IMAGE = 2;
    public static final int PROCESS_TYPE_NORMAL = 16;
    public static final int PROCESS_TYPE_TEXT = 1;
    public static final int PROCESS_TYPE_WEB = 4;
    private static final String TAG = "OplusViewDragManager";
    private ClipData mClipData;
    private ActivityDragConfig mCurrentActivityConfig;
    private PackageDragConfig mPackageDragConfig;
    private OplusPendingDragState mPendingDragState;

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void handlePointerEvent(MotionEvent e, Context context, View view) {
        if (view == null || !isFeatureEnabled(view)) {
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
    public void setDragConfig(PackageDragConfig config) {
        this.mPackageDragConfig = config;
        Log.d(TAG, "For this package, DragConfig = " + config);
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public PackageDragConfig getDragConfig() {
        return this.mPackageDragConfig;
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void motionEventHandledByApp(MotionEvent event, View view) {
        if (!isFeatureEnabled(view) || view == null || view.getContext() == null) {
            return;
        }
        String packageName = view.getContext().getPackageName();
        if (!"com.tencent.mm".equals(packageName) && !"com.jingdong.app.mall".equals(packageName) && !"com.ss.android.ugc.aweme".equals(packageName) && !"com.ss.android.ugc.aweme.lite".equals(packageName) && this.mPendingDragState != null) {
            this.mPendingDragState.delayTriggerTime();
        }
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
            OplusViewDragProcessFactory.getInstance().processView(touchTargetView, e, getBitmapConfig(), getBitmapScale(), new BiConsumer() { // from class: android.view.viewdrag.OplusViewDragManager$$ExternalSyntheticLambda0
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    OplusViewDragManager.this.lambda$handleActionMove$0(touchTargetView, (ClipData) obj, (View.DragShadowBuilder) obj2);
                }
            });
            ignoreDragUntilNextDownEvent();
        }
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
        List<ActivityDragConfig> activityDragConfigs = this.mPackageDragConfig.getActivityDragConfig();
        try {
            String currentActivityName = (String) view.getViewRootImpl().mWindowAttributes.getTitle();
            if (activityDragConfigs == null || activityDragConfigs.size() == 0) {
                this.mCurrentActivityConfig = null;
                return true;
            }
            for (int i = 0; i < activityDragConfigs.size(); i++) {
                ActivityDragConfig activityDragConfig = activityDragConfigs.get(i);
                String configActivityName = activityDragConfig.getActivityName();
                if (currentActivityName.contains(configActivityName)) {
                    this.mCurrentActivityConfig = activityDragConfig;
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

    @Override // android.view.viewdrag.IOplusViewDragManager
    public ClipData getClipData() {
        return this.mClipData;
    }

    @Override // android.view.viewdrag.IOplusViewDragManager
    public void hookDragSurfaceControl(SurfaceControl surfaceControl, View view, Point shadowSize) {
        if (!isFeatureEnabled(view)) {
            return;
        }
        float density = view.getResources().getDisplayMetrics().density;
        int cornerRadius = (int) (12.0f * density);
        SurfaceControl.Transaction dragTransaction = new SurfaceControl.Transaction();
        dragTransaction.setWindowCrop(surfaceControl, shadowSize.x, shadowSize.y).setCornerRadius(surfaceControl, cornerRadius).setMetadata(surfaceControl, 100, 1).setShadowRadius(surfaceControl, 20).apply();
        Log.d(TAG, "hookDragSurfaceControl, shadowRadius is 20");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startDragAndDrop, reason: merged with bridge method [inline-methods] */
    public void lambda$handleActionMove$0(View view, ClipData clipData, View.DragShadowBuilder shadowBuilder) {
        try {
            Log.d(TAG, "startDragAndDrop for view : " + view);
            if (clipData != null) {
                ClipData newClipData = assignBitmapPathIfNeeded(view, clipData);
                this.mClipData = newClipData;
                view.startDragAndDrop(newClipData, shadowBuilder, null, OplusKeyEvent.SPRUCE_DOUBLE_CLICK_KEYCODE);
            }
        } catch (Exception e) {
            Log.d(TAG, "Failed to startDragAndDrop, view = " + view + ",clipData = " + clipData + ",errorMsg = " + e.getMessage());
        }
    }

    private ClipData assignBitmapPathIfNeeded(View view, ClipData clipData) {
        int clipItemCount = clipData.getItemCount();
        int bitmapPathItemIndex = -1;
        String bitmapPathStr = "";
        int i = 0;
        while (true) {
            if (i < clipItemCount) {
                ClipData.Item item = clipData.getItemAt(i);
                if (item == null || TextUtils.isEmpty(item.getText()) || !item.getText().toString().contains(FEATURE_NAME)) {
                    i++;
                } else {
                    bitmapPathItemIndex = i;
                    bitmapPathStr = item.getText().toString();
                    break;
                }
            } else {
                break;
            }
        }
        if (bitmapPathItemIndex != -1 && !TextUtils.isEmpty(bitmapPathStr)) {
            view.getViewWrapper().setDragBitmapPathToAttachInfo(bitmapPathStr);
            return new ClipData(clipData.getDescription(), clipData.getItemAt(0));
        }
        return clipData;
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
        OplusViewDragManager oplusViewDragManager = this;
        List<View> viewList = new ArrayList<>();
        View targetView = null;
        oplusViewDragManager.traverseViewTree(viewList, rootView);
        int bfsViewsCount = viewList.size();
        int i = bfsViewsCount - 1;
        while (true) {
            if (i < 0) {
                break;
            }
            View view = viewList.get(i);
            if (oplusViewDragManager.isValidView(view, (int) e.getX(), (int) e.getY())) {
                if (oplusViewDragManager.mCurrentActivityConfig != null) {
                    String blackList = oplusViewDragManager.mCurrentActivityConfig.getViewBlackList();
                    String viewClassName = view.getClass().getSimpleName();
                    if (!TextUtils.isEmpty(blackList) && oplusViewDragManager.isViewInList(blackList, viewClassName)) {
                        Log.d(TAG, "findTouchTargetViewWithBfs ignore blacklist view " + viewClassName);
                    } else {
                        String whiteList = oplusViewDragManager.mCurrentActivityConfig.getTargetViews();
                        if (!TextUtils.isEmpty(whiteList) && !oplusViewDragManager.isViewInList(whiteList, viewClassName)) {
                        }
                    }
                }
                if (OplusViewDragProcessFactory.getInstance().isSupport(view, getCurrentConfig())) {
                    targetView = view;
                    break;
                }
            }
            i--;
        }
        if (targetView != null) {
            Rect targetRect = oplusViewDragManager.getLocationOnScreen(targetView);
            int touchX = (int) e.getX();
            int touchY = (int) e.getY();
            int targetViewIndex = -1;
            int i2 = viewList.size() - 1;
            while (true) {
                if (i2 >= 0) {
                    View view2 = viewList.get(i2);
                    if (view2 == targetView) {
                        targetViewIndex = i2;
                        break;
                    }
                    Rect viewRect = oplusViewDragManager.getLocationOnScreen(view2);
                    boolean intersect = viewRect.intersect(targetRect);
                    if (!view2.isVisibleToUser() || !intersect || !viewRect.contains(touchX, touchY) || view2.getViewWrapper().isSkipDraw() || oplusViewDragManager.sameDepth(targetView, view2) || oplusViewDragManager.isEmptyView(view2) || oplusViewDragManager.isViewSuspicious(view2)) {
                        i2--;
                    } else {
                        Log.d(TAG, "Target view " + targetView + " is covered by " + view2);
                        targetView = null;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (targetView != null && targetViewIndex != -1) {
                float targetViewZ = targetView.getZ();
                int i3 = targetViewIndex;
                while (i3 >= 0) {
                    View view3 = viewList.get(i3);
                    float viewZ = view3.getZ();
                    Rect viewRect2 = oplusViewDragManager.getLocationOnScreen(view3);
                    boolean intersect2 = viewRect2.intersect(targetRect);
                    if (!view3.isVisibleToUser() || !intersect2 || !viewRect2.contains(touchX, touchY) || view3.getViewWrapper().isSkipDraw() || oplusViewDragManager.sameDepth(targetView, view3) || oplusViewDragManager.isEmptyView(view3) || oplusViewDragManager.isViewSuspicious(view3) || viewZ <= targetViewZ) {
                        i3--;
                        oplusViewDragManager = this;
                    } else {
                        Log.d(TAG, "Target view " + targetView + " is covered by " + view3);
                        return null;
                    }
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
        if (rootViewWidth == viewWidth && viewHeight / rootViewHeight > 0.8f) {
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

    private BaseDragConfig getCurrentConfig() {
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

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class BaseDragConfig {
        private int mBitmapConfig;
        private float mBitmapScale;
        private int mDragType;
        private int mPressTimeOut;
        private int mTouchSlop;
        private int mLogState = -1;
        private int mDataTrackState = -1;

        public void setDragType(int type) {
            this.mDragType = type;
        }

        public int getDragType() {
            return this.mDragType;
        }

        public void setPressTimeOut(int timeout) {
            this.mPressTimeOut = timeout;
        }

        public int getPressTimeOut() {
            return this.mPressTimeOut;
        }

        public void setTouchSlop(int slop) {
            this.mTouchSlop = slop;
        }

        public int getTouchSlop() {
            return this.mTouchSlop;
        }

        public void setBitmapConfig(int config) {
            this.mBitmapConfig = config;
        }

        public int getBitmapConfig() {
            return this.mBitmapConfig;
        }

        public void setBitmapScale(float scale) {
            this.mBitmapScale = scale;
        }

        public float getBitmapScale() {
            return this.mBitmapScale;
        }

        public void setLogState(int logState) {
            this.mLogState = logState;
        }

        public int getLogState() {
            return this.mLogState;
        }

        public void setDataTrackState(int state) {
            this.mDataTrackState = state;
        }

        public int getDataTrackState() {
            return this.mDataTrackState;
        }

        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("DragType=" + this.mDragType).append(",PressTimeOut=" + this.mPressTimeOut).append(",TouchSlop=" + this.mTouchSlop).append(",BitmapConfig=" + this.mBitmapConfig).append(",BitmapScale=" + this.mBitmapScale).append(",LogState=" + this.mLogState).append(",DataTrackState=" + this.mDataTrackState);
            return builder.toString();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class GlobalDragConfig extends BaseDragConfig {
        private boolean mEnabled;
        private int mVersion;

        public void setVersion(int version) {
            this.mVersion = version;
        }

        public int getVersion() {
            return this.mVersion;
        }

        public void setEnabled(boolean enabled) {
            this.mEnabled = enabled;
        }

        public boolean getEnabled() {
            return this.mEnabled;
        }

        @Override // android.view.viewdrag.OplusViewDragManager.BaseDragConfig
        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("[").append(GlobalDragConfig.class.getSimpleName()).append(":").append("mVersion=" + this.mVersion).append(",mEnabled=" + this.mEnabled).append(",").append(super.toString()).append("]");
            return builder.toString();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class PackageDragConfig extends BaseDragConfig implements Parcelable {
        public static final Parcelable.Creator<PackageDragConfig> CREATOR = new Parcelable.Creator<PackageDragConfig>() { // from class: android.view.viewdrag.OplusViewDragManager.PackageDragConfig.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PackageDragConfig createFromParcel(Parcel source) {
                return new PackageDragConfig(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PackageDragConfig[] newArray(int size) {
                return new PackageDragConfig[0];
            }
        };
        private List<ActivityDragConfig> mActivityDragConfigList;
        private String mPackageName;
        private int mSkipEventTrack = 0;

        public PackageDragConfig() {
        }

        protected PackageDragConfig(Parcel in) {
            setDragType(in.readInt());
            setPressTimeOut(in.readInt());
            setTouchSlop(in.readInt());
            setBitmapConfig(in.readInt());
            setBitmapScale(in.readFloat());
            setLogState(in.readInt());
            setDataTrackState(in.readInt());
            setPackageName(in.readString());
            setSkipEventTrack(in.readInt());
            ArrayList arrayList = new ArrayList();
            in.readParcelableList(arrayList, ClassLoader.getSystemClassLoader(), ActivityDragConfig.class);
            setActivityDragConfigList(arrayList);
        }

        public final void setPackageName(String packageName) {
            this.mPackageName = packageName;
        }

        public String getPackageName() {
            return this.mPackageName;
        }

        public final void setSkipEventTrack(int skip) {
            this.mSkipEventTrack = skip;
        }

        public int getSkipEventTrack() {
            return this.mSkipEventTrack;
        }

        public final void setActivityDragConfigList(List<ActivityDragConfig> activityDragConfigList) {
            this.mActivityDragConfigList = activityDragConfigList;
        }

        public final void addActivityDragConfig(ActivityDragConfig config) {
            if (this.mActivityDragConfigList == null) {
                this.mActivityDragConfigList = new ArrayList();
            }
            this.mActivityDragConfigList.add(config);
        }

        public List<ActivityDragConfig> getActivityDragConfig() {
            return this.mActivityDragConfigList;
        }

        @Override // android.view.viewdrag.OplusViewDragManager.BaseDragConfig
        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("[").append(PackageDragConfig.class.getSimpleName()).append(":").append("mPackageName " + this.mPackageName).append(",mSkipEventTrack " + this.mSkipEventTrack);
            for (int i = 0; i < this.mActivityDragConfigList.size(); i++) {
                ActivityDragConfig activityDragConfig = this.mActivityDragConfigList.get(i);
                builder.append(",");
                builder.append(activityDragConfig.toString());
            }
            builder.append(",").append(super.toString()).append("]");
            return builder.toString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(getDragType());
            dest.writeInt(getPressTimeOut());
            dest.writeInt(getTouchSlop());
            dest.writeInt(getBitmapConfig());
            dest.writeFloat(getBitmapScale());
            dest.writeInt(getLogState());
            dest.writeInt(getDataTrackState());
            dest.writeString(getPackageName());
            dest.writeInt(getSkipEventTrack());
            dest.writeParcelableList(this.mActivityDragConfigList, flags);
        }

        public void refreshFromGlobalConfig(GlobalDragConfig globalDragConfig) {
            if (getLogState() == -1) {
                setLogState(globalDragConfig.getLogState());
            }
            if (getDataTrackState() == -1) {
                setDataTrackState(globalDragConfig.getDataTrackState());
            }
            if (getBitmapConfig() == 0) {
                setBitmapConfig(globalDragConfig.getBitmapConfig());
            }
            if (getBitmapScale() == 0.0f) {
                setBitmapScale(globalDragConfig.getBitmapScale());
            }
            if (getDragType() == 0) {
                setDragType(globalDragConfig.getDragType());
            }
            if (getPressTimeOut() == 0) {
                setPressTimeOut(globalDragConfig.getPressTimeOut());
            }
            if (getTouchSlop() == 0) {
                setTouchSlop(globalDragConfig.getTouchSlop());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class ActivityDragConfig extends BaseDragConfig implements Parcelable {
        public static final Parcelable.Creator<ActivityDragConfig> CREATOR = new Parcelable.Creator<ActivityDragConfig>() { // from class: android.view.viewdrag.OplusViewDragManager.ActivityDragConfig.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ActivityDragConfig createFromParcel(Parcel source) {
                return new ActivityDragConfig(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ActivityDragConfig[] newArray(int size) {
                return new ActivityDragConfig[0];
            }
        };
        private String mActivityName;
        private String mEvaluateJs;
        private String mTargetViews;
        private String mViewBlackList;
        private List<ViewDragConfig> mViewDragConfigList;
        private int mSkipEventTrack = 0;
        private int mSkipCovered = 0;

        public ActivityDragConfig() {
        }

        protected ActivityDragConfig(Parcel in) {
            setDragType(in.readInt());
            setPressTimeOut(in.readInt());
            setTouchSlop(in.readInt());
            setBitmapConfig(in.readInt());
            setBitmapScale(in.readFloat());
            setLogState(in.readInt());
            setDataTrackState(in.readInt());
            setActivityName(in.readString());
            addBlackListView(in.readString());
            setTargetViews(in.readString());
            setEvaluateJs(in.readString());
            setSkipCovered(in.readInt());
            setSkipEventTrack(in.readInt());
            ArrayList arrayList = new ArrayList();
            in.readParcelableList(arrayList, ClassLoader.getSystemClassLoader(), ViewDragConfig.class);
            setViewDragConfigList(arrayList);
        }

        public final void setActivityName(String name) {
            this.mActivityName = name;
        }

        public String getActivityName() {
            return this.mActivityName;
        }

        public final void addBlackListView(String viewName) {
            this.mViewBlackList = viewName;
        }

        public String getViewBlackList() {
            return this.mViewBlackList;
        }

        public String getTargetViews() {
            return this.mTargetViews;
        }

        public final void setTargetViews(String targetViews) {
            this.mTargetViews = targetViews;
        }

        public String getEvaluateJs() {
            return this.mEvaluateJs;
        }

        public final void setEvaluateJs(String evaluateJs) {
            this.mEvaluateJs = evaluateJs;
        }

        public int getSkipEventTrack() {
            return this.mSkipEventTrack;
        }

        public final void setSkipEventTrack(int skip) {
            this.mSkipEventTrack = skip;
        }

        public int getSkipCovered() {
            return this.mSkipCovered;
        }

        public final void setSkipCovered(int skip) {
            this.mSkipCovered = skip;
        }

        public final void addViewDragConfig(ViewDragConfig viewDragConfig) {
            if (this.mViewDragConfigList == null) {
                this.mViewDragConfigList = new ArrayList();
            }
            this.mViewDragConfigList.add(viewDragConfig);
        }

        public List<ViewDragConfig> getViewDragConfig() {
            return this.mViewDragConfigList;
        }

        public final void setViewDragConfigList(List<ViewDragConfig> viewDragConfigList) {
            this.mViewDragConfigList = viewDragConfigList;
        }

        @Override // android.view.viewdrag.OplusViewDragManager.BaseDragConfig
        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("[").append(ActivityDragConfig.class.getSimpleName()).append(":").append("mActivityName=" + this.mActivityName).append(",mViewBlackList=" + this.mViewBlackList).append(",mTargetViews=" + this.mTargetViews).append(",mEvaluateJs=" + this.mEvaluateJs).append(",mSkipCovered=" + this.mSkipCovered).append(",mSkipEventTrack=" + this.mSkipEventTrack).append(",").append(super.toString()).append("]");
            return builder.toString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(getDragType());
            dest.writeInt(getPressTimeOut());
            dest.writeInt(getTouchSlop());
            dest.writeInt(getBitmapConfig());
            dest.writeFloat(getBitmapScale());
            dest.writeInt(getLogState());
            dest.writeInt(getDataTrackState());
            dest.writeString(getActivityName());
            dest.writeString(getViewBlackList());
            dest.writeString(getTargetViews());
            dest.writeString(getEvaluateJs());
            dest.writeInt(getSkipCovered());
            dest.writeInt(getSkipEventTrack());
            dest.writeParcelableList(this.mViewDragConfigList, flags);
        }

        public void refreshFromPackageDragConfig(PackageDragConfig packageDragConfig) {
            if (getBitmapConfig() == 0) {
                setBitmapConfig(packageDragConfig.getBitmapConfig());
            }
            if (getBitmapScale() == 0.0f) {
                setBitmapScale(packageDragConfig.getBitmapScale());
            }
            if (getDragType() == 0) {
                setDragType(packageDragConfig.getDragType());
            }
            if (getDataTrackState() == -1) {
                setDataTrackState(packageDragConfig.getDataTrackState());
            }
            if (getLogState() == -1) {
                setLogState(packageDragConfig.getLogState());
            }
            if (getPressTimeOut() == 0) {
                setPressTimeOut(packageDragConfig.getPressTimeOut());
            }
            if (getTouchSlop() == 0) {
                setTouchSlop(packageDragConfig.getTouchSlop());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class ViewDragConfig extends BaseDragConfig implements Parcelable {
        public static final Parcelable.Creator<ViewDragConfig> CREATOR = new Parcelable.Creator<ViewDragConfig>() { // from class: android.view.viewdrag.OplusViewDragManager.ViewDragConfig.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ViewDragConfig createFromParcel(Parcel source) {
                return new ViewDragConfig(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ViewDragConfig[] newArray(int size) {
                return new ViewDragConfig[0];
            }
        };
        private int mCount;
        private String mDirectory;
        private String mExtraPathSuffix;
        private String mField;
        private int mFlag;
        private String mParentClass;
        private String mParentId;
        private String mPath;
        private String mTarget;
        private String mTargetField;
        private int mType;
        private String mViewClass;
        private String mViewId;

        public ViewDragConfig() {
        }

        protected ViewDragConfig(Parcel in) {
            setDragType(in.readInt());
            setPressTimeOut(in.readInt());
            setTouchSlop(in.readInt());
            setBitmapConfig(in.readInt());
            setBitmapScale(in.readFloat());
            setLogState(in.readInt());
            setDataTrackState(in.readInt());
            setViewClass(in.readString());
            setViewId(in.readString());
            setParentClass(in.readString());
            setParentId(in.readString());
            setCount(in.readInt());
            setType(in.readInt());
            setDirectory(in.readString());
            setExtraPathSuffix(in.readString());
            setField(in.readString());
            setFlag(in.readInt());
            setPath(in.readString());
            setTarget(in.readString());
            setTargetField(in.readString());
        }

        public String getViewClass() {
            return this.mViewClass;
        }

        public final void setViewClass(String mViewClass) {
            this.mViewClass = mViewClass;
        }

        public String getViewId() {
            return this.mViewId;
        }

        public final void setViewId(String mViewId) {
            this.mViewId = mViewId;
        }

        public String getParentClass() {
            return this.mParentClass;
        }

        public final void setParentClass(String mParentClass) {
            this.mParentClass = mParentClass;
        }

        public String getParentId() {
            return this.mParentId;
        }

        public final void setParentId(String mParentId) {
            this.mParentId = mParentId;
        }

        public int getCount() {
            return this.mCount;
        }

        public final void setCount(int mCount) {
            this.mCount = mCount;
        }

        public int getType() {
            return this.mType;
        }

        public final void setType(int mType) {
            this.mType = mType;
        }

        public String getDirectory() {
            return this.mDirectory;
        }

        public final void setDirectory(String mDirectory) {
            this.mDirectory = mDirectory;
        }

        public String getExtraPathSuffix() {
            return this.mExtraPathSuffix;
        }

        public final void setExtraPathSuffix(String mExtraPathSuffix) {
            this.mExtraPathSuffix = mExtraPathSuffix;
        }

        public String getField() {
            return this.mField;
        }

        public final void setField(String mField) {
            this.mField = mField;
        }

        public int getFlag() {
            return this.mFlag;
        }

        public final void setFlag(int mFlag) {
            this.mFlag = mFlag;
        }

        public String getPath() {
            return this.mPath;
        }

        public final void setPath(String mPath) {
            this.mPath = mPath;
        }

        public String getTarget() {
            return this.mTarget;
        }

        public final void setTarget(String mTarget) {
            this.mTarget = mTarget;
        }

        public String getTargetField() {
            return this.mTargetField;
        }

        public final void setTargetField(String mTargetField) {
            this.mTargetField = mTargetField;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(getDragType());
            dest.writeInt(getPressTimeOut());
            dest.writeInt(getTouchSlop());
            dest.writeInt(getBitmapConfig());
            dest.writeFloat(getBitmapScale());
            dest.writeInt(getLogState());
            dest.writeInt(getDataTrackState());
            dest.writeString(getViewClass());
            dest.writeString(getViewId());
            dest.writeString(getParentClass());
            dest.writeString(getParentId());
            dest.writeInt(getCount());
            dest.writeInt(getType());
            dest.writeString(getDirectory());
            dest.writeString(getExtraPathSuffix());
            dest.writeString(getField());
            dest.writeInt(getFlag());
            dest.writeString(getPath());
            dest.writeString(getTarget());
            dest.writeString(getTargetField());
        }

        @Override // android.view.viewdrag.OplusViewDragManager.BaseDragConfig
        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("[").append(ViewDragConfig.class.getSimpleName()).append(":").append("mViewClass=" + this.mViewClass).append(",mViewId=" + this.mViewId).append(",mParentClass=" + this.mParentClass).append(",mParentId=" + this.mParentId).append(",mCount=" + this.mCount).append(",mType=" + this.mType).append(",mDirectory=" + this.mDirectory).append(",mExtraPathSuffix=" + this.mExtraPathSuffix).append(",mField=" + this.mField).append(",mFlag=" + this.mFlag).append(",mPath=" + this.mPath).append(",mTarget=" + this.mTarget).append(",mTargetField=" + this.mTargetField).append(",").append(super.toString()).append("]");
            return builder.toString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }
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
            int longPressTimeout = OplusViewDragManager.this.getLongPressTimeOut();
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
            int touchSlop = OplusViewDragManager.this.getTouchSlop();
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
}

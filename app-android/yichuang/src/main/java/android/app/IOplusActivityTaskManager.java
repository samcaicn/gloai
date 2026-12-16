package android.app;

import android.app.ActivityManager;
import android.app.IActivityController;
import android.app.IAssistDataReceiver;
import android.app.IOplusActivityTaskManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ILongPressScreenshotCallback;
import android.os.IOplusKeyEventObserver;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.IRecentsAnimationController;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.window.TaskSnapshot;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.oplus.app.IOplusAppSwitchObserver;
import com.oplus.app.IOplusFreeformConfigChangedListener;
import com.oplus.app.IOplusSplitScreenObserver;
import com.oplus.app.IOplusTaskInfoChangeListener;
import com.oplus.app.IOplusZoomWindowConfigChangedListener;
import com.oplus.app.ISecurityPageController;
import com.oplus.app.OplusAppInfo;
import com.oplus.app.OplusAppSwitchConfig;
import com.oplus.bracket.IOplusBracketModeChangedListener;
import com.oplus.compactwindow.IOplusCompactWindowObserver;
import com.oplus.confinemode.IOplusConfineModeObserver;
import com.oplus.datasync.ISysStateChangeCallback;
import com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback;
import com.oplus.flexiblewindow.IFlexibleTaskListener;
import com.oplus.flexiblewindow.IFlexibleWindowObserver;
import com.oplus.flexiblewindow.IMinimizedCallback;
import com.oplus.globaldrag.IDragAndDropListener;
import com.oplus.globaldrag.OplusGlobalDragAndDropRUSConfig;
import com.oplus.lockscreen.IOplusLockScreenCallback;
import com.oplus.miragewindow.IOplusMirageDisplayObserver;
import com.oplus.miragewindow.IOplusMirageSessionCallback;
import com.oplus.miragewindow.IOplusMirageWindowObserver;
import com.oplus.miragewindow.IOplusMirageWindowSession;
import com.oplus.miragewindow.OplusMirageWindowInfo;
import com.oplus.multisearch.IOplusMultiSearchManagerSession;
import com.oplus.os.IOplusTouchNodeCallback;
import com.oplus.putt.IPuttEventObserver;
import com.oplus.putt.IPuttObserver;
import com.oplus.putt.OplusPuttEnterInfo;
import com.oplus.putt.PuttParams;
import com.oplus.quickreply.IQuickReplyCallback;
import com.oplus.splitscreen.IOplusSplitScreenSession;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplus.zoomwindow.IOplusZoomAppObserver;
import com.oplus.zoomwindow.IOplusZoomStateListener;
import com.oplus.zoomwindow.IOplusZoomTaskController;
import com.oplus.zoomwindow.IOplusZoomWindowObserver;
import com.oplus.zoomwindow.OplusZoomControlViewInfo;
import com.oplus.zoomwindow.OplusZoomFloatHandleViewInfo;
import com.oplus.zoomwindow.OplusZoomInputEventInfo;
import com.oplus.zoomwindow.OplusZoomWindowInfo;
import com.oplus.zoomwindow.OplusZoomWindowRUSConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusActivityTaskManager extends IInterface {
    public static final String DESCRIPTOR = "android.app.IOplusActivityTaskManager";

    boolean addBracketWindowConfigChangedListener(IOplusBracketModeChangedListener iOplusBracketModeChangedListener) throws RemoteException;

    boolean addFreeformConfigChangedListener(IOplusFreeformConfigChangedListener iOplusFreeformConfigChangedListener) throws RemoteException;

    boolean addZoomWindowConfigChangedListener(IOplusZoomWindowConfigChangedListener iOplusZoomWindowConfigChangedListener) throws RemoteException;

    Rect adjustEndAbsForFlexibleMinimize() throws RemoteException;

    Rect adjustEndAbsForFlexibleMinimizeIfNeed(TransitionInfo.Change change) throws RemoteException;

    void adjustWindowFrame(WindowManager.LayoutParams layoutParams, int i, Rect rect, Rect rect2) throws RemoteException;

    void adjustWindowFrameForZoom(WindowManager.LayoutParams layoutParams, int i, Rect rect, Rect rect2) throws RemoteException;

    void bindQuickReplyService(IQuickReplyCallback iQuickReplyCallback) throws RemoteException;

    List<Rect> calculateCanvasLayoutRect(List<Intent> list, int i, int i2, boolean z) throws RemoteException;

    Bundle calculateFlexibleWindowBounds(Intent intent, int i, int i2) throws RemoteException;

    List<Rect> calculateReplaceCanvasLayoutRect(List<Intent> list, int i, int i2, int i3, boolean z) throws RemoteException;

    Bundle callMethod(String str, String str2, int i, boolean z, String str3, Bundle bundle) throws RemoteException;

    void clearEmbeddedContainerTask(int[] iArr, int i) throws RemoteException;

    void clientTransactionComplete(IBinder iBinder, int i) throws RemoteException;

    int createMirageDisplay(Surface surface) throws RemoteException;

    IOplusMirageWindowSession createMirageWindowSession(IOplusMirageSessionCallback iOplusMirageSessionCallback) throws RemoteException;

    int createVirtualDisplayDevice(Bundle bundle) throws RemoteException;

    boolean dismissSplitScreenMode(int i) throws RemoteException;

    int exitCompactWindow() throws RemoteException;

    void exitFlexibleEmbeddedTask(int i) throws RemoteException;

    void expandToFullScreen() throws RemoteException;

    void feedbackUserSelection(int i, int i2, Bundle bundle) throws RemoteException;

    Bundle getActivityConfigs(IBinder iBinder, String str) throws RemoteException;

    List<OplusAppInfo> getAllTopAppInfos() throws RemoteException;

    String getAppThemeVersion(String str, boolean z) throws RemoteException;

    int getConfineMode() throws RemoteException;

    OplusZoomWindowInfo getCurrentZoomWindowState() throws RemoteException;

    List getEmbeddedChildren(int i) throws RemoteException;

    TaskSnapshot getEmbeddedChildrenSnapshot(int i, boolean z, boolean z2) throws RemoteException;

    TaskSnapshot getEmbeddedTaskSnapshot(Intent intent, WindowContainerToken windowContainerToken, boolean z, boolean z2) throws RemoteException;

    List<OplusPuttEnterInfo> getEnterPuttAppInfos() throws RemoteException;

    int getFlexibleMinimizedTaskId() throws RemoteException;

    Rect getFocusBounds(boolean z) throws RemoteException;

    ComponentName getFocusComponent(boolean z) throws RemoteException;

    int getFocusMode() throws RemoteException;

    List<String> getFreeformConfigList(int i) throws RemoteException;

    int getGetDisplayIdForPackageName(String str) throws RemoteException;

    OplusGlobalDragAndDropRUSConfig getGlobalDragAndDropConfig() throws RemoteException;

    List<Point> getLastEvent() throws RemoteException;

    Bundle getLeftRightBoundsForIme() throws RemoteException;

    Rect getMinimizedBounds(int i) throws RemoteException;

    int getMirageDisplayCastMode(int i) throws RemoteException;

    OplusMirageWindowInfo getMirageWindowInfo() throws RemoteException;

    IOplusMultiSearchManagerSession getMultiSearchSession() throws RemoteException;

    Map getPWAppInfo() throws RemoteException;

    List<String> getPauseInRecentsAnimPkgList() throws RemoteException;

    Map getPocketStudioTaskRegion(int i) throws RemoteException;

    Point getRealSize() throws RemoteException;

    List<ActivityManager.RecentTaskInfo> getRecentEmbeddedTasksForContainer(int i) throws RemoteException;

    int getRenderThreadTid(int i) throws RemoteException;

    boolean getSecurityFlagCurrentPage() throws RemoteException;

    IOplusSplitScreenSession getSplitScreenSession() throws RemoteException;

    int getSplitScreenState(Intent intent) throws RemoteException;

    Bundle getSplitScreenStatus(String str) throws RemoteException;

    String getTaskDescriptionLabel(int i) throws RemoteException;

    Bundle getTaskInfo(ComponentName componentName) throws RemoteException;

    ComponentName getTopActivityComponentName() throws RemoteException;

    ApplicationInfo getTopApplicationInfo() throws RemoteException;

    List<ActivityManager.RunningTaskInfo> getVisibleTasks(int i) throws RemoteException;

    List<String> getZoomAppConfigList(int i) throws RemoteException;

    Rect getZoomBounds(boolean z, int i) throws RemoteException;

    IOplusZoomTaskController getZoomTaskController() throws RemoteException;

    OplusZoomWindowRUSConfig getZoomWindowConfig() throws RemoteException;

    boolean handleShowCompatibilityToast(String str, int i, String str2, Bundle bundle, int i2) throws RemoteException;

    boolean hasColorSplitFeature() throws RemoteException;

    boolean hasLargeScreenFeature() throws RemoteException;

    void hideZoomWindow(int i) throws RemoteException;

    Bundle invokeSync(String str, String str2, String str3, Bundle bundle) throws RemoteException;

    boolean isClickAtPocketStudioArea(int i, int i2, int i3) throws RemoteException;

    boolean isCurrentAppSupportCompactMode() throws RemoteException;

    boolean isFlexibleTaskEnabled(int i) throws RemoteException;

    boolean isFolderInnerScreen() throws RemoteException;

    boolean isFreeformEnabled() throws RemoteException;

    boolean isInAppInnerSplitScreen(int i) throws RemoteException;

    boolean isInPocketStudio(int i) throws RemoteException;

    boolean isInPocketStudioForStandard(int i) throws RemoteException;

    boolean isInSplitScreenMode() throws RemoteException;

    boolean isLockDeviceMode() throws RemoteException;

    boolean isMinimizedPocketStudio(int i) throws RemoteException;

    boolean isMirageWindowShow() throws RemoteException;

    boolean isNeedDisableWindowLayoutInfo(ComponentName componentName) throws RemoteException;

    boolean isPowerKeyPressed() throws RemoteException;

    boolean isSupportEdgeTouchPrevent() throws RemoteException;

    boolean isSupportMirageWindowMode() throws RemoteException;

    boolean isSupportPuttMode(int i, String str, int i2, String str2, Bundle bundle) throws RemoteException;

    boolean isSupportZoomMode(String str, int i, String str2, Bundle bundle) throws RemoteException;

    boolean isSupportZoomWindowMode() throws RemoteException;

    boolean isTouchNodeSupport(int i, int i2) throws RemoteException;

    boolean isZoomSimpleModeEnable() throws RemoteException;

    boolean isZoomSupportMultiWindow(String str, ComponentName componentName) throws RemoteException;

    boolean lockRotationInGame(int i, String[] strArr) throws RemoteException;

    void moveActivityTaskToBack(int i, boolean z) throws RemoteException;

    int moveCompactWindowToLeft() throws RemoteException;

    int moveCompactWindowToRight() throws RemoteException;

    void moveTaskToDisplay(int i, int i2, boolean z) throws RemoteException;

    void notifyEmbeddedTasksChangeFocus(boolean z, int i) throws RemoteException;

    void notifyFlexibleSplitScreenStateChanged(String str, Bundle bundle, int i) throws RemoteException;

    void notifyFlexibleTaskEvent(int i, int i2, Bundle bundle) throws RemoteException;

    boolean notifyMinimizedReady(int i, Bundle bundle, IMinimizedCallback iMinimizedCallback, IRecentsAnimationController iRecentsAnimationController) throws RemoteException;

    void notifySplitScreenStateChanged(String str, Bundle bundle, boolean z) throws RemoteException;

    boolean notifyTouchNodeChange(int i, long j, int i2, int i3, int i4, String str) throws RemoteException;

    void notifyUiSwitched(String str, int i) throws RemoteException;

    void notifyZoomStateChange(String str, int i) throws RemoteException;

    void onControlViewChanged(OplusZoomControlViewInfo oplusZoomControlViewInfo) throws RemoteException;

    void onFloatHandleViewChanged(OplusZoomFloatHandleViewInfo oplusZoomFloatHandleViewInfo) throws RemoteException;

    void onInputEvent(OplusZoomInputEventInfo oplusZoomInputEventInfo) throws RemoteException;

    boolean onProtocolUpdated(String str) throws RemoteException;

    void pauseInRecentsAnim(int i) throws RemoteException;

    String readNodeFile(int i) throws RemoteException;

    String readNodeFileByDevice(int i, int i2) throws RemoteException;

    boolean rebindDisplayIfNeeded(int i, int i2) throws RemoteException;

    boolean registerAppSwitchObserver(String str, IOplusAppSwitchObserver iOplusAppSwitchObserver, OplusAppSwitchConfig oplusAppSwitchConfig) throws RemoteException;

    boolean registerCompactWindowObserver(IOplusCompactWindowObserver iOplusCompactWindowObserver) throws RemoteException;

    boolean registerConfineModeObserver(IOplusConfineModeObserver iOplusConfineModeObserver) throws RemoteException;

    void registerDragAndDropListener(String str, IDragAndDropListener iDragAndDropListener) throws RemoteException;

    void registerEmbeddedWindowContainerCallback(IEmbeddedWindowContainerCallback iEmbeddedWindowContainerCallback, int i) throws RemoteException;

    boolean registerEventCallback(IOplusTouchNodeCallback iOplusTouchNodeCallback) throws RemoteException;

    void registerFlexibleTaskListener(IFlexibleTaskListener iFlexibleTaskListener) throws RemoteException;

    boolean registerFlexibleWindowObserver(IFlexibleWindowObserver iFlexibleWindowObserver) throws RemoteException;

    boolean registerKeyEventInterceptor(String str, IOplusKeyEventObserver iOplusKeyEventObserver, Map map) throws RemoteException;

    boolean registerKeyEventObserver(String str, IOplusKeyEventObserver iOplusKeyEventObserver, int i) throws RemoteException;

    boolean registerLockScreenCallback(IOplusLockScreenCallback iOplusLockScreenCallback) throws RemoteException;

    boolean registerMirageDisplayObserver(IOplusMirageDisplayObserver iOplusMirageDisplayObserver) throws RemoteException;

    boolean registerMirageWindowObserver(IOplusMirageWindowObserver iOplusMirageWindowObserver) throws RemoteException;

    boolean registerPuttEventObserver(IPuttEventObserver iPuttEventObserver) throws RemoteException;

    boolean registerPuttObserver(IPuttObserver iPuttObserver) throws RemoteException;

    boolean registerRegionScreenshot(String str, ILongPressScreenshotCallback iLongPressScreenshotCallback) throws RemoteException;

    boolean registerSecurityPageCallback(ISecurityPageController iSecurityPageController) throws RemoteException;

    boolean registerSplitScreenObserver(int i, IOplusSplitScreenObserver iOplusSplitScreenObserver) throws RemoteException;

    boolean registerSysStateChangeObserver(String str, ISysStateChangeCallback iSysStateChangeCallback) throws RemoteException;

    boolean registerTaskInfoChangeListener(IOplusTaskInfoChangeListener iOplusTaskInfoChangeListener, int i, int i2) throws RemoteException;

    boolean registerZoomAppObserver(IOplusZoomAppObserver iOplusZoomAppObserver) throws RemoteException;

    boolean registerZoomStateListener(IOplusZoomStateListener iOplusZoomStateListener) throws RemoteException;

    boolean registerZoomWindowObserver(IOplusZoomWindowObserver iOplusZoomWindowObserver) throws RemoteException;

    boolean releaseScreenshotRegion() throws RemoteException;

    void releaseVirtualDisplayDevice(int i) throws RemoteException;

    boolean removeBracketWindowConfigChangedListener(IOplusBracketModeChangedListener iOplusBracketModeChangedListener) throws RemoteException;

    void removeEmbeddedContainerTask(int i, int i2) throws RemoteException;

    boolean removeFreeformConfigChangedListener(IOplusFreeformConfigChangedListener iOplusFreeformConfigChangedListener) throws RemoteException;

    boolean removePuttTask(int i, String str, int i2) throws RemoteException;

    boolean removeZoomWindowConfigChangedListener(IOplusZoomWindowConfigChangedListener iOplusZoomWindowConfigChangedListener) throws RemoteException;

    void reportViewExtractResult(Bundle bundle) throws RemoteException;

    void requestViewExtractData(IAssistDataReceiver iAssistDataReceiver, Bundle bundle, IBinder iBinder, int i) throws RemoteException;

    boolean resetDefaultEdgeTouchPreventParam(String str) throws RemoteException;

    void resetFlexibleTask(int i, boolean z, boolean z2) throws RemoteException;

    void resetNoReparentTask(int i) throws RemoteException;

    boolean sendMessage(PendingIntent pendingIntent, String str) throws RemoteException;

    void sendMirageEvents(int i, Bundle bundle) throws RemoteException;

    void setConfineMode(int i, boolean z, IBinder iBinder) throws RemoteException;

    void setDefaultEdgeTouchPreventParam(String str, List<String> list) throws RemoteException;

    void setEdgeTouchCallRules(String str, Map<String, List<String>> map) throws RemoteException;

    void setEmbeddedContainerTask(int i, int i2) throws RemoteException;

    void setFlexibleFrame(int i, Bundle bundle) throws RemoteException;

    void setFlexibleTaskEmbedding(int i, boolean z) throws RemoteException;

    boolean setFlexibleTaskEnabled(int i, boolean z) throws RemoteException;

    void setGimbalLaunchPkg(String str) throws RemoteException;

    void setGlobalDragAndDropConfig(OplusGlobalDragAndDropRUSConfig oplusGlobalDragAndDropRUSConfig) throws RemoteException;

    void setInputConsumerEnabled(boolean z, IRecentsAnimationController iRecentsAnimationController) throws RemoteException;

    void setIsInFocusAnimating(boolean z) throws RemoteException;

    void setMinimizedPocketStudio(boolean z, int i) throws RemoteException;

    void setMirageDisplaySurfaceById(int i, Surface surface) throws RemoteException;

    void setMirageDisplaySurfaceByMode(int i, Surface surface) throws RemoteException;

    void setMirageDisplayUserRotation(int i, int i2, Bundle bundle) throws RemoteException;

    void setMirageWindowSilent(String str) throws RemoteException;

    void setPackagesState(Map map) throws RemoteException;

    void setPermitList(int i, int i2, List<String> list, boolean z) throws RemoteException;

    void setRegionScreenshot(boolean z) throws RemoteException;

    void setSecureController(IActivityController iActivityController) throws RemoteException;

    boolean setSplitScreenObserver(IOplusSplitScreenObserver iOplusSplitScreenObserver) throws RemoteException;

    int setTaskWindowingModeSplitScreen(int i) throws RemoteException;

    void setZoomWindowConfig(OplusZoomWindowRUSConfig oplusZoomWindowRUSConfig) throws RemoteException;

    boolean shouldInterceptBackKeyForMultiSearch(IBinder iBinder, boolean z) throws RemoteException;

    boolean shouldSkipStartPocketStudio(List<Intent> list, Bundle bundle) throws RemoteException;

    boolean splitScreenForApplication(PendingIntent pendingIntent, int i) throws RemoteException;

    int splitScreenForEdgePanel(Intent intent, int i) throws RemoteException;

    boolean splitScreenForEdgePanelExt(Intent intent, boolean z, int i) throws RemoteException;

    boolean splitScreenForRecentTasks(int i) throws RemoteException;

    boolean splitScreenForTopApp(int i) throws RemoteException;

    int startActivityFromRecentsForFlexible(int i, Bundle bundle) throws RemoteException;

    void startActivityInTask(Intent intent, int i) throws RemoteException;

    int startAnyActivity(Intent intent, Bundle bundle) throws RemoteException;

    int startCompactWindow() throws RemoteException;

    boolean startFlexibleWindowForRecentTasks(int i, Rect rect) throws RemoteException;

    void startLockDeviceMode(String str, String[] strArr) throws RemoteException;

    void startLockDeviceModeWithFlag(String str, String[] strArr, int i) throws RemoteException;

    void startMiniZoomFromZoom(int i) throws RemoteException;

    int startMirageWindowMode(Intent intent, Bundle bundle) throws RemoteException;

    void startMirageWindowModeWithName(ComponentName componentName, int i, int i2, Bundle bundle) throws RemoteException;

    boolean startPutt(PuttParams puttParams) throws RemoteException;

    int startZoomWindow(Intent intent, Bundle bundle, int i, String str) throws RemoteException;

    int startZoomWindowByPendingIntent(PendingIntent pendingIntent, Bundle bundle, int i, String str) throws RemoteException;

    void stopLockDeviceMode() throws RemoteException;

    void stopMirageWindowMode(Bundle bundle) throws RemoteException;

    void stopMirageWindowModeOld() throws RemoteException;

    boolean stopPutt(String str, int i, Bundle bundle) throws RemoteException;

    SurfaceControl takeScreenshot(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl) throws RemoteException;

    boolean toggleFlexibleWindow(String str) throws RemoteException;

    boolean unRegisterRegionScreenshot(String str, boolean z) throws RemoteException;

    void unbindQuickReplyService() throws RemoteException;

    boolean unregisterAppSwitchObserver(String str, OplusAppSwitchConfig oplusAppSwitchConfig) throws RemoteException;

    boolean unregisterCompactWindowObserver(IOplusCompactWindowObserver iOplusCompactWindowObserver) throws RemoteException;

    boolean unregisterConfineModeObserver(IOplusConfineModeObserver iOplusConfineModeObserver) throws RemoteException;

    void unregisterDragAndDropListener(String str, IDragAndDropListener iDragAndDropListener) throws RemoteException;

    void unregisterEmbeddedWindowContainerCallback(IEmbeddedWindowContainerCallback iEmbeddedWindowContainerCallback, int i) throws RemoteException;

    boolean unregisterEventCallback(IOplusTouchNodeCallback iOplusTouchNodeCallback) throws RemoteException;

    void unregisterFlexibleTaskListener(IFlexibleTaskListener iFlexibleTaskListener) throws RemoteException;

    boolean unregisterFlexibleWindowObserver(IFlexibleWindowObserver iFlexibleWindowObserver) throws RemoteException;

    boolean unregisterKeyEventInterceptor(String str) throws RemoteException;

    boolean unregisterKeyEventObserver(String str) throws RemoteException;

    boolean unregisterLockScreenCallback(IOplusLockScreenCallback iOplusLockScreenCallback) throws RemoteException;

    boolean unregisterMirageDisplayObserver(IOplusMirageDisplayObserver iOplusMirageDisplayObserver) throws RemoteException;

    boolean unregisterMirageWindowObserver(IOplusMirageWindowObserver iOplusMirageWindowObserver) throws RemoteException;

    boolean unregisterPuttEventObserver(IPuttEventObserver iPuttEventObserver) throws RemoteException;

    boolean unregisterPuttObserver(IPuttObserver iPuttObserver) throws RemoteException;

    boolean unregisterSecurityPageCallback(ISecurityPageController iSecurityPageController) throws RemoteException;

    boolean unregisterSplitScreenObserver(int i, IOplusSplitScreenObserver iOplusSplitScreenObserver) throws RemoteException;

    boolean unregisterSysStateChangeObserver(String str, ISysStateChangeCallback iSysStateChangeCallback) throws RemoteException;

    boolean unregisterTaskInfoChangeListener(IOplusTaskInfoChangeListener iOplusTaskInfoChangeListener) throws RemoteException;

    boolean unregisterZoomAppObserver(IOplusZoomAppObserver iOplusZoomAppObserver) throws RemoteException;

    boolean unregisterZoomStateListener(IOplusZoomStateListener iOplusZoomStateListener) throws RemoteException;

    boolean unregisterZoomWindowObserver(IOplusZoomWindowObserver iOplusZoomWindowObserver) throws RemoteException;

    boolean updateAppData(String str, Bundle bundle) throws RemoteException;

    boolean updateCarModeMultiLaunchWhiteList(String str) throws RemoteException;

    void updateDeferStartingWindowApps(List<String> list, boolean z) throws RemoteException;

    void updateLockTaskFeatures(int i, int i2) throws RemoteException;

    void updateLockTaskPackages(int i, String[] strArr) throws RemoteException;

    boolean updateMirageWindowCastFlag(int i, Bundle bundle) throws RemoteException;

    boolean updatePrivacyProtectionList(List<String> list, boolean z) throws RemoteException;

    boolean updatePrivacyProtectionListWithBundle(List<String> list, boolean z, boolean z2, Bundle bundle) throws RemoteException;

    void updateRecordSurfaceViewState(IBinder iBinder, boolean z, boolean z2) throws RemoteException;

    void updateTaskVisibility(WindowContainerToken windowContainerToken, int i, boolean z, boolean z2, boolean z3) throws RemoteException;

    void updateUntrustedTouchConfig(String str, boolean z) throws RemoteException;

    boolean writeEdgeTouchPreventParam(String str, String str2, List<String> list) throws RemoteException;

    boolean writeNodeFile(int i, String str) throws RemoteException;

    boolean writeNodeFileByDevice(int i, int i2, String str) throws RemoteException;

    boolean writeNodeFileFromBt(int i, int i2, String str) throws RemoteException;

    void writeNodeFileOneWay(int i, int i2, String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusActivityTaskManager {
        @Override // android.app.IOplusActivityTaskManager
        public void setSecureController(IActivityController controller) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public ComponentName getTopActivityComponentName() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public ApplicationInfo getTopApplicationInfo() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int getSplitScreenState(Intent intent) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<OplusAppInfo> getAllTopAppInfos() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<String> getFreeformConfigList(int type) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isFreeformEnabled() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean addFreeformConfigChangedListener(IOplusFreeformConfigChangedListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean removeFreeformConfigChangedListener(IOplusFreeformConfigChangedListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerAppSwitchObserver(String pkgName, IOplusAppSwitchObserver observer, OplusAppSwitchConfig config) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterAppSwitchObserver(String pkgName, OplusAppSwitchConfig config) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void registerDragAndDropListener(String pkgName, IDragAndDropListener listener) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void unregisterDragAndDropListener(String pkgName, IDragAndDropListener listener) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public int startZoomWindow(Intent intent, Bundle options, int userId, String callPkg) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int startZoomWindowByPendingIntent(PendingIntent pendingIntent, Bundle options, int userId, String callPkg) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerZoomWindowObserver(IOplusZoomWindowObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterZoomWindowObserver(IOplusZoomWindowObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public OplusZoomWindowInfo getCurrentZoomWindowState() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void hideZoomWindow(int flag) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<String> getZoomAppConfigList(int type) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isSupportZoomMode(String target, int userId, String callPkg, Bundle extension) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean handleShowCompatibilityToast(String target, int userId, String callPkg, Bundle extension, int type) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void startMiniZoomFromZoom(int startWay) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void notifyZoomStateChange(String packageName, int action) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void onInputEvent(OplusZoomInputEventInfo inputEventInfo) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void onControlViewChanged(OplusZoomControlViewInfo cvInfo) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerZoomAppObserver(IOplusZoomAppObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterZoomAppObserver(IOplusZoomAppObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerSecurityPageCallback(ISecurityPageController observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterSecurityPageCallback(ISecurityPageController observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean getSecurityFlagCurrentPage() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void updateDeferStartingWindowApps(List<String> packages, boolean removeImmdiately) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void onFloatHandleViewChanged(OplusZoomFloatHandleViewInfo floatHandleInfo) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isSupportZoomWindowMode() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public OplusZoomWindowRUSConfig getZoomWindowConfig() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setZoomWindowConfig(OplusZoomWindowRUSConfig config) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean addZoomWindowConfigChangedListener(IOplusZoomWindowConfigChangedListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean removeZoomWindowConfigChangedListener(IOplusZoomWindowConfigChangedListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void startLockDeviceMode(String rootPkg, String[] packages) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void stopLockDeviceMode() throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isLockDeviceMode() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void startLockDeviceModeWithFlag(String rootPkg, String[] packages, int flag) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isZoomSimpleModeEnable() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean writeEdgeTouchPreventParam(String callPkg, String scenePkg, List<String> paramCmdList) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setDefaultEdgeTouchPreventParam(String callPkg, List<String> paramCmdList) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean resetDefaultEdgeTouchPreventParam(String callPkg) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isSupportEdgeTouchPrevent() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setEdgeTouchCallRules(String callPkg, Map<String, List<String>> rulesMap) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public int splitScreenForEdgePanel(Intent intent, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setConfineMode(int mode, boolean on, IBinder token) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public int getConfineMode() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setPermitList(int mode, int type, List<String> permits, boolean isMultiApp) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerKeyEventObserver(String observerFingerPrint, IOplusKeyEventObserver observer, int listenFlag) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterKeyEventObserver(String observerFingerPrint) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isPowerKeyPressed() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setRegionScreenshot(boolean following) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean releaseScreenshotRegion() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<Point> getLastEvent() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerRegionScreenshot(String interceptorFingerPrint, ILongPressScreenshotCallback observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unRegisterRegionScreenshot(String interceptorFingerPrint, boolean isBinderDied) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean updateAppData(String module, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerSysStateChangeObserver(String module, ISysStateChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterSysStateChangeObserver(String module, ISysStateChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setGimbalLaunchPkg(String pkgName) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setPackagesState(Map packageMap) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerLockScreenCallback(IOplusLockScreenCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterLockScreenCallback(IOplusLockScreenCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void notifySplitScreenStateChanged(String event, Bundle bundle, boolean broadcast) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean setSplitScreenObserver(IOplusSplitScreenObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isInSplitScreenMode() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean dismissSplitScreenMode(int type) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerSplitScreenObserver(int observerId, IOplusSplitScreenObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterSplitScreenObserver(int observerId, IOplusSplitScreenObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Bundle getSplitScreenStatus(String event) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean splitScreenForTopApp(int type) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean splitScreenForRecentTasks(int taskId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int setTaskWindowingModeSplitScreen(int taskId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean splitScreenForEdgePanelExt(Intent intent, boolean launchToPrimary, int launchArea) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean hasLargeScreenFeature() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isFolderInnerScreen() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Rect getMinimizedBounds(int dockedSide) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public IOplusSplitScreenSession getSplitScreenSession() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean splitScreenForApplication(PendingIntent intent, int position) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Bundle getLeftRightBoundsForIme() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean hasColorSplitFeature() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerKeyEventInterceptor(String interceptorFingerPrint, IOplusKeyEventObserver observer, Map configs) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterKeyEventInterceptor(String interceptorFingerPrint) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public OplusGlobalDragAndDropRUSConfig getGlobalDragAndDropConfig() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setGlobalDragAndDropConfig(OplusGlobalDragAndDropRUSConfig config) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerMirageWindowObserver(IOplusMirageWindowObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterMirageWindowObserver(IOplusMirageWindowObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerMirageDisplayObserver(IOplusMirageDisplayObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterMirageDisplayObserver(IOplusMirageDisplayObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int createMirageDisplay(Surface surface) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Bundle getTaskInfo(ComponentName name) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void startMirageWindowModeWithName(ComponentName cpnName, int taskId, int flags, Bundle options) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public int startMirageWindowMode(Intent intent, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isMirageWindowShow() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void stopMirageWindowModeOld() throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void stopMirageWindowMode(Bundle options) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setMirageDisplaySurfaceById(int displyId, Surface surface) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setMirageDisplaySurfaceByMode(int mode, Surface surface) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public int getMirageDisplayCastMode(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void expandToFullScreen() throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setMirageWindowSilent(String pkgName) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isSupportMirageWindowMode() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public OplusMirageWindowInfo getMirageWindowInfo() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean updateMirageWindowCastFlag(int castFlag, Bundle options) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean updatePrivacyProtectionList(List<String> name, boolean append) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean updatePrivacyProtectionListWithBundle(List<String> name, boolean append, boolean isDefault, Bundle options) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public IOplusMirageWindowSession createMirageWindowSession(IOplusMirageSessionCallback callback) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int getGetDisplayIdForPackageName(String packageName) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void feedbackUserSelection(int eventId, int selection, Bundle extension) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean updateCarModeMultiLaunchWhiteList(String list) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean rebindDisplayIfNeeded(int castDisplayId, int mirageDisplayId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerConfineModeObserver(IOplusConfineModeObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterConfineModeObserver(IOplusConfineModeObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public String readNodeFile(int nodeFlag) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public String readNodeFileByDevice(int deviceId, int nodeFlag) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean writeNodeFile(int nodeFlag, String info) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean writeNodeFileByDevice(int deviceId, int nodeFlag, String info) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isTouchNodeSupport(int deviceId, int nodeFlag) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean writeNodeFileFromBt(int deviceId, int nodeFlag, String info) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void writeNodeFileOneWay(int deviceId, int nodeFlag, String info) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean notifyTouchNodeChange(int clientFlag, long time, int deviceId, int nodeFlag, int data, String info) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerEventCallback(IOplusTouchNodeCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterEventCallback(IOplusTouchNodeCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void clientTransactionComplete(IBinder token, int seq) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void updateUntrustedTouchConfig(String configData, boolean isRus) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public String getAppThemeVersion(String pkgName, boolean change) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean lockRotationInGame(int state, String[] packages) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int startCompactWindow() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int exitCompactWindow() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isCurrentAppSupportCompactMode() throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int moveCompactWindowToLeft() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int moveCompactWindowToRight() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerCompactWindowObserver(IOplusCompactWindowObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterCompactWindowObserver(IOplusCompactWindowObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Map getPWAppInfo() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean onProtocolUpdated(String content) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int getFocusMode() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Rect getFocusBounds(boolean isPrimary) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public ComponentName getFocusComponent(boolean isPrimary) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Point getRealSize() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Bundle callMethod(String method, String packageName, int param1, boolean param2, String param3, Bundle object) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Bundle invokeSync(String packageName, String method, String params, Bundle objects) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean addBracketWindowConfigChangedListener(IOplusBracketModeChangedListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean removeBracketWindowConfigChangedListener(IOplusBracketModeChangedListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isNeedDisableWindowLayoutInfo(ComponentName componentName) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void bindQuickReplyService(IQuickReplyCallback callback) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void unbindQuickReplyService() throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean sendMessage(PendingIntent weChatIntent, String message) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean shouldInterceptBackKeyForMultiSearch(IBinder activityToken, boolean down) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public IOplusMultiSearchManagerSession getMultiSearchSession() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public SurfaceControl takeScreenshot(WindowContainerToken windowContainerToken, SurfaceControl outSurfaceControl) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public IOplusZoomTaskController getZoomTaskController() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int getRenderThreadTid(int pid) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setInputConsumerEnabled(boolean enabled, IRecentsAnimationController controller) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void adjustWindowFrameForZoom(WindowManager.LayoutParams attrs, int windowingMode, Rect outDisplayFrame, Rect outParentFrame) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isZoomSupportMultiWindow(String packageName, ComponentName componentName) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void notifyUiSwitched(String uiInfo, int status) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void pauseInRecentsAnim(int taskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<String> getPauseInRecentsAnimPkgList() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerPuttObserver(IPuttObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterPuttObserver(IPuttObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerPuttEventObserver(IPuttEventObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterPuttEventObserver(IPuttEventObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean stopPutt(String puttHash, int action, Bundle options) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean startPutt(PuttParams params) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<OplusPuttEnterInfo> getEnterPuttAppInfos() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean removePuttTask(int action, String pkg, int puttTaskId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isSupportPuttMode(int type, String target, int userId, String callPkg, Bundle options) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerFlexibleWindowObserver(IFlexibleWindowObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterFlexibleWindowObserver(IFlexibleWindowObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Bundle calculateFlexibleWindowBounds(Intent intent, int appOrientation, int displayId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isInPocketStudio(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isInPocketStudioForStandard(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Map getPocketStudioTaskRegion(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setMinimizedPocketStudio(boolean minimized, int displayId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isMinimizedPocketStudio(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setFlexibleFrame(int taskId, Bundle bundle) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setIsInFocusAnimating(boolean isInFocusAnimating) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setEmbeddedContainerTask(int embeddedTaskId, int containerTaskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void removeEmbeddedContainerTask(int embeddedTaskId, int containerTaskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void exitFlexibleEmbeddedTask(int embeddedTaskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setFlexibleTaskEmbedding(int taskId, boolean state) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void resetFlexibleTask(int embeddedTaskId, boolean needResize, boolean doAnimation) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void clearEmbeddedContainerTask(int[] embeddedTaskIdList, int containerTaskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<ActivityManager.RecentTaskInfo> getRecentEmbeddedTasksForContainer(int containerTaskId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void startActivityInTask(Intent intent, int taskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public int startAnyActivity(Intent intent, Bundle bundle) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean startFlexibleWindowForRecentTasks(int taskId, Rect rect) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isClickAtPocketStudioArea(int displayId, int rowX, int rowY) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<Rect> calculateCanvasLayoutRect(List<Intent> intentList, int focusIndex, int layoutOrientation, boolean panoramaMode) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<Rect> calculateReplaceCanvasLayoutRect(List<Intent> intentList, int focusIndex, int replace, int displayId, boolean panoramaMode) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean notifyMinimizedReady(int taskId, Bundle bundle, IMinimizedCallback callback, IRecentsAnimationController recentsController) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isInAppInnerSplitScreen(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void notifyEmbeddedTasksChangeFocus(boolean isStateSteady, int containerTaskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void notifyFlexibleSplitScreenStateChanged(String event, Bundle bundle, int containerTaskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void registerEmbeddedWindowContainerCallback(IEmbeddedWindowContainerCallback callback, int containerTaskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void unregisterEmbeddedWindowContainerCallback(IEmbeddedWindowContainerCallback callback, int containerTaskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void resetNoReparentTask(int taskId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public Bundle getActivityConfigs(IBinder token, String packageName) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void adjustWindowFrame(WindowManager.LayoutParams attrs, int windowingMode, Rect outDisplayFrame, Rect outParentFrame) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void updateRecordSurfaceViewState(IBinder token, boolean surfaceState, boolean attachedToWindow) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void reportViewExtractResult(Bundle bundle) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void requestViewExtractData(IAssistDataReceiver receiver, Bundle receiverExtras, IBinder activityToken, int flags) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void updateTaskVisibility(WindowContainerToken windowContainerToken, int containerTaskId, boolean visible, boolean skipBackToPrevTask, boolean force) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean shouldSkipStartPocketStudio(List<Intent> intentList, Bundle canvasExtra) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int createVirtualDisplayDevice(Bundle bundle) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void releaseVirtualDisplayDevice(int displayId) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void moveTaskToDisplay(int taskId, int displayId, boolean top) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean isFlexibleTaskEnabled(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean setFlexibleTaskEnabled(int displayId, boolean enabled) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int startActivityFromRecentsForFlexible(int taskId, Bundle bOptions) throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public List getEmbeddedChildren(int containerTaskId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public TaskSnapshot getEmbeddedChildrenSnapshot(int taskId, boolean isLowResolution, boolean takeSnapshotIfNeeded) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Rect adjustEndAbsForFlexibleMinimizeIfNeed(TransitionInfo.Change change) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public Rect adjustEndAbsForFlexibleMinimize() throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public int getFlexibleMinimizedTaskId() throws RemoteException {
            return 0;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void notifyFlexibleTaskEvent(int taskId, int event, Bundle extra) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerZoomStateListener(IOplusZoomStateListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterZoomStateListener(IOplusZoomStateListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public List<ActivityManager.RunningTaskInfo> getVisibleTasks(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean registerTaskInfoChangeListener(IOplusTaskInfoChangeListener listener, int type, int displayId) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean unregisterTaskInfoChangeListener(IOplusTaskInfoChangeListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public boolean toggleFlexibleWindow(String toType) throws RemoteException {
            return false;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void sendMirageEvents(int eventId, Bundle options) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void setMirageDisplayUserRotation(int displayId, int userRotation, Bundle options) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public Rect getZoomBounds(boolean landApp, int type) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void updateLockTaskFeatures(int userId, int flags) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void updateLockTaskPackages(int userId, String[] packages) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public TaskSnapshot getEmbeddedTaskSnapshot(Intent intent, WindowContainerToken windowContainerToken, boolean useCache, boolean updateCache) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusActivityTaskManager
        public void registerFlexibleTaskListener(IFlexibleTaskListener listener) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void unregisterFlexibleTaskListener(IFlexibleTaskListener listener) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public void moveActivityTaskToBack(int taskId, boolean cancleAnim) throws RemoteException {
        }

        @Override // android.app.IOplusActivityTaskManager
        public String getTaskDescriptionLabel(int taskId) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusActivityTaskManager {
        static final int TRANSACTION_addBracketWindowConfigChangedListener = 147;
        static final int TRANSACTION_addFreeformConfigChangedListener = 8;
        static final int TRANSACTION_addZoomWindowConfigChangedListener = 37;
        static final int TRANSACTION_adjustEndAbsForFlexibleMinimize = 219;
        static final int TRANSACTION_adjustEndAbsForFlexibleMinimizeIfNeed = 218;
        static final int TRANSACTION_adjustWindowFrame = 204;
        static final int TRANSACTION_adjustWindowFrameForZoom = 159;
        static final int TRANSACTION_bindQuickReplyService = 150;
        static final int TRANSACTION_calculateCanvasLayoutRect = 194;
        static final int TRANSACTION_calculateFlexibleWindowBounds = 175;
        static final int TRANSACTION_calculateReplaceCanvasLayoutRect = 195;
        static final int TRANSACTION_callMethod = 145;
        static final int TRANSACTION_clearEmbeddedContainerTask = 188;
        static final int TRANSACTION_clientTransactionComplete = 128;
        static final int TRANSACTION_createMirageDisplay = 94;
        static final int TRANSACTION_createMirageWindowSession = 111;
        static final int TRANSACTION_createVirtualDisplayDevice = 210;
        static final int TRANSACTION_dismissSplitScreenMode = 71;
        static final int TRANSACTION_exitCompactWindow = 133;
        static final int TRANSACTION_exitFlexibleEmbeddedTask = 185;
        static final int TRANSACTION_expandToFullScreen = 104;
        static final int TRANSACTION_feedbackUserSelection = 113;
        static final int TRANSACTION_getActivityConfigs = 203;
        static final int TRANSACTION_getAllTopAppInfos = 5;
        static final int TRANSACTION_getAppThemeVersion = 130;
        static final int TRANSACTION_getConfineMode = 51;
        static final int TRANSACTION_getCurrentZoomWindowState = 18;
        static final int TRANSACTION_getEmbeddedChildren = 216;
        static final int TRANSACTION_getEmbeddedChildrenSnapshot = 217;
        static final int TRANSACTION_getEmbeddedTaskSnapshot = 233;
        static final int TRANSACTION_getEnterPuttAppInfos = 170;
        static final int TRANSACTION_getFlexibleMinimizedTaskId = 220;
        static final int TRANSACTION_getFocusBounds = 142;
        static final int TRANSACTION_getFocusComponent = 143;
        static final int TRANSACTION_getFocusMode = 141;
        static final int TRANSACTION_getFreeformConfigList = 6;
        static final int TRANSACTION_getGetDisplayIdForPackageName = 112;
        static final int TRANSACTION_getGlobalDragAndDropConfig = 88;
        static final int TRANSACTION_getLastEvent = 58;
        static final int TRANSACTION_getLeftRightBoundsForIme = 84;
        static final int TRANSACTION_getMinimizedBounds = 81;
        static final int TRANSACTION_getMirageDisplayCastMode = 103;
        static final int TRANSACTION_getMirageWindowInfo = 107;
        static final int TRANSACTION_getMultiSearchSession = 154;
        static final int TRANSACTION_getPWAppInfo = 139;
        static final int TRANSACTION_getPauseInRecentsAnimPkgList = 163;
        static final int TRANSACTION_getPocketStudioTaskRegion = 178;
        static final int TRANSACTION_getRealSize = 144;
        static final int TRANSACTION_getRecentEmbeddedTasksForContainer = 189;
        static final int TRANSACTION_getRenderThreadTid = 157;
        static final int TRANSACTION_getSecurityFlagCurrentPage = 31;
        static final int TRANSACTION_getSplitScreenSession = 82;
        static final int TRANSACTION_getSplitScreenState = 4;
        static final int TRANSACTION_getSplitScreenStatus = 74;
        static final int TRANSACTION_getTaskDescriptionLabel = 237;
        static final int TRANSACTION_getTaskInfo = 95;
        static final int TRANSACTION_getTopActivityComponentName = 2;
        static final int TRANSACTION_getTopApplicationInfo = 3;
        static final int TRANSACTION_getVisibleTasks = 224;
        static final int TRANSACTION_getZoomAppConfigList = 20;
        static final int TRANSACTION_getZoomBounds = 230;
        static final int TRANSACTION_getZoomTaskController = 156;
        static final int TRANSACTION_getZoomWindowConfig = 35;
        static final int TRANSACTION_handleShowCompatibilityToast = 22;
        static final int TRANSACTION_hasColorSplitFeature = 85;
        static final int TRANSACTION_hasLargeScreenFeature = 79;
        static final int TRANSACTION_hideZoomWindow = 19;
        static final int TRANSACTION_invokeSync = 146;
        static final int TRANSACTION_isClickAtPocketStudioArea = 193;
        static final int TRANSACTION_isCurrentAppSupportCompactMode = 134;
        static final int TRANSACTION_isFlexibleTaskEnabled = 213;
        static final int TRANSACTION_isFolderInnerScreen = 80;
        static final int TRANSACTION_isFreeformEnabled = 7;
        static final int TRANSACTION_isInAppInnerSplitScreen = 197;
        static final int TRANSACTION_isInPocketStudio = 176;
        static final int TRANSACTION_isInPocketStudioForStandard = 177;
        static final int TRANSACTION_isInSplitScreenMode = 70;
        static final int TRANSACTION_isLockDeviceMode = 41;
        static final int TRANSACTION_isMinimizedPocketStudio = 180;
        static final int TRANSACTION_isMirageWindowShow = 98;
        static final int TRANSACTION_isNeedDisableWindowLayoutInfo = 149;
        static final int TRANSACTION_isPowerKeyPressed = 55;
        static final int TRANSACTION_isSupportEdgeTouchPrevent = 47;
        static final int TRANSACTION_isSupportMirageWindowMode = 106;
        static final int TRANSACTION_isSupportPuttMode = 172;
        static final int TRANSACTION_isSupportZoomMode = 21;
        static final int TRANSACTION_isSupportZoomWindowMode = 34;
        static final int TRANSACTION_isTouchNodeSupport = 122;
        static final int TRANSACTION_isZoomSimpleModeEnable = 43;
        static final int TRANSACTION_isZoomSupportMultiWindow = 160;
        static final int TRANSACTION_lockRotationInGame = 131;
        static final int TRANSACTION_moveActivityTaskToBack = 236;
        static final int TRANSACTION_moveCompactWindowToLeft = 135;
        static final int TRANSACTION_moveCompactWindowToRight = 136;
        static final int TRANSACTION_moveTaskToDisplay = 212;
        static final int TRANSACTION_notifyEmbeddedTasksChangeFocus = 198;
        static final int TRANSACTION_notifyFlexibleSplitScreenStateChanged = 199;
        static final int TRANSACTION_notifyFlexibleTaskEvent = 221;
        static final int TRANSACTION_notifyMinimizedReady = 196;
        static final int TRANSACTION_notifySplitScreenStateChanged = 68;
        static final int TRANSACTION_notifyTouchNodeChange = 125;
        static final int TRANSACTION_notifyUiSwitched = 161;
        static final int TRANSACTION_notifyZoomStateChange = 24;
        static final int TRANSACTION_onControlViewChanged = 26;
        static final int TRANSACTION_onFloatHandleViewChanged = 33;
        static final int TRANSACTION_onInputEvent = 25;
        static final int TRANSACTION_onProtocolUpdated = 140;
        static final int TRANSACTION_pauseInRecentsAnim = 162;
        static final int TRANSACTION_readNodeFile = 118;
        static final int TRANSACTION_readNodeFileByDevice = 119;
        static final int TRANSACTION_rebindDisplayIfNeeded = 115;
        static final int TRANSACTION_registerAppSwitchObserver = 10;
        static final int TRANSACTION_registerCompactWindowObserver = 137;
        static final int TRANSACTION_registerConfineModeObserver = 116;
        static final int TRANSACTION_registerDragAndDropListener = 12;
        static final int TRANSACTION_registerEmbeddedWindowContainerCallback = 200;
        static final int TRANSACTION_registerEventCallback = 126;
        static final int TRANSACTION_registerFlexibleTaskListener = 234;
        static final int TRANSACTION_registerFlexibleWindowObserver = 173;
        static final int TRANSACTION_registerKeyEventInterceptor = 86;
        static final int TRANSACTION_registerKeyEventObserver = 53;
        static final int TRANSACTION_registerLockScreenCallback = 66;
        static final int TRANSACTION_registerMirageDisplayObserver = 92;
        static final int TRANSACTION_registerMirageWindowObserver = 90;
        static final int TRANSACTION_registerPuttEventObserver = 166;
        static final int TRANSACTION_registerPuttObserver = 164;
        static final int TRANSACTION_registerRegionScreenshot = 59;
        static final int TRANSACTION_registerSecurityPageCallback = 29;
        static final int TRANSACTION_registerSplitScreenObserver = 72;
        static final int TRANSACTION_registerSysStateChangeObserver = 62;
        static final int TRANSACTION_registerTaskInfoChangeListener = 225;
        static final int TRANSACTION_registerZoomAppObserver = 27;
        static final int TRANSACTION_registerZoomStateListener = 222;
        static final int TRANSACTION_registerZoomWindowObserver = 16;
        static final int TRANSACTION_releaseScreenshotRegion = 57;
        static final int TRANSACTION_releaseVirtualDisplayDevice = 211;
        static final int TRANSACTION_removeBracketWindowConfigChangedListener = 148;
        static final int TRANSACTION_removeEmbeddedContainerTask = 184;
        static final int TRANSACTION_removeFreeformConfigChangedListener = 9;
        static final int TRANSACTION_removePuttTask = 171;
        static final int TRANSACTION_removeZoomWindowConfigChangedListener = 38;
        static final int TRANSACTION_reportViewExtractResult = 206;
        static final int TRANSACTION_requestViewExtractData = 207;
        static final int TRANSACTION_resetDefaultEdgeTouchPreventParam = 46;
        static final int TRANSACTION_resetFlexibleTask = 187;
        static final int TRANSACTION_resetNoReparentTask = 202;
        static final int TRANSACTION_sendMessage = 152;
        static final int TRANSACTION_sendMirageEvents = 228;
        static final int TRANSACTION_setConfineMode = 50;
        static final int TRANSACTION_setDefaultEdgeTouchPreventParam = 45;
        static final int TRANSACTION_setEdgeTouchCallRules = 48;
        static final int TRANSACTION_setEmbeddedContainerTask = 183;
        static final int TRANSACTION_setFlexibleFrame = 181;
        static final int TRANSACTION_setFlexibleTaskEmbedding = 186;
        static final int TRANSACTION_setFlexibleTaskEnabled = 214;
        static final int TRANSACTION_setGimbalLaunchPkg = 64;
        static final int TRANSACTION_setGlobalDragAndDropConfig = 89;
        static final int TRANSACTION_setInputConsumerEnabled = 158;
        static final int TRANSACTION_setIsInFocusAnimating = 182;
        static final int TRANSACTION_setMinimizedPocketStudio = 179;
        static final int TRANSACTION_setMirageDisplaySurfaceById = 101;
        static final int TRANSACTION_setMirageDisplaySurfaceByMode = 102;
        static final int TRANSACTION_setMirageDisplayUserRotation = 229;
        static final int TRANSACTION_setMirageWindowSilent = 105;
        static final int TRANSACTION_setPackagesState = 65;
        static final int TRANSACTION_setPermitList = 52;
        static final int TRANSACTION_setRegionScreenshot = 56;
        static final int TRANSACTION_setSecureController = 1;
        static final int TRANSACTION_setSplitScreenObserver = 69;
        static final int TRANSACTION_setTaskWindowingModeSplitScreen = 77;
        static final int TRANSACTION_setZoomWindowConfig = 36;
        static final int TRANSACTION_shouldInterceptBackKeyForMultiSearch = 153;
        static final int TRANSACTION_shouldSkipStartPocketStudio = 209;
        static final int TRANSACTION_splitScreenForApplication = 83;
        static final int TRANSACTION_splitScreenForEdgePanel = 49;
        static final int TRANSACTION_splitScreenForEdgePanelExt = 78;
        static final int TRANSACTION_splitScreenForRecentTasks = 76;
        static final int TRANSACTION_splitScreenForTopApp = 75;
        static final int TRANSACTION_startActivityFromRecentsForFlexible = 215;
        static final int TRANSACTION_startActivityInTask = 190;
        static final int TRANSACTION_startAnyActivity = 191;
        static final int TRANSACTION_startCompactWindow = 132;
        static final int TRANSACTION_startFlexibleWindowForRecentTasks = 192;
        static final int TRANSACTION_startLockDeviceMode = 39;
        static final int TRANSACTION_startLockDeviceModeWithFlag = 42;
        static final int TRANSACTION_startMiniZoomFromZoom = 23;
        static final int TRANSACTION_startMirageWindowMode = 97;
        static final int TRANSACTION_startMirageWindowModeWithName = 96;
        static final int TRANSACTION_startPutt = 169;
        static final int TRANSACTION_startZoomWindow = 14;
        static final int TRANSACTION_startZoomWindowByPendingIntent = 15;
        static final int TRANSACTION_stopLockDeviceMode = 40;
        static final int TRANSACTION_stopMirageWindowMode = 100;
        static final int TRANSACTION_stopMirageWindowModeOld = 99;
        static final int TRANSACTION_stopPutt = 168;
        static final int TRANSACTION_takeScreenshot = 155;
        static final int TRANSACTION_toggleFlexibleWindow = 227;
        static final int TRANSACTION_unRegisterRegionScreenshot = 60;
        static final int TRANSACTION_unbindQuickReplyService = 151;
        static final int TRANSACTION_unregisterAppSwitchObserver = 11;
        static final int TRANSACTION_unregisterCompactWindowObserver = 138;
        static final int TRANSACTION_unregisterConfineModeObserver = 117;
        static final int TRANSACTION_unregisterDragAndDropListener = 13;
        static final int TRANSACTION_unregisterEmbeddedWindowContainerCallback = 201;
        static final int TRANSACTION_unregisterEventCallback = 127;
        static final int TRANSACTION_unregisterFlexibleTaskListener = 235;
        static final int TRANSACTION_unregisterFlexibleWindowObserver = 174;
        static final int TRANSACTION_unregisterKeyEventInterceptor = 87;
        static final int TRANSACTION_unregisterKeyEventObserver = 54;
        static final int TRANSACTION_unregisterLockScreenCallback = 67;
        static final int TRANSACTION_unregisterMirageDisplayObserver = 93;
        static final int TRANSACTION_unregisterMirageWindowObserver = 91;
        static final int TRANSACTION_unregisterPuttEventObserver = 167;
        static final int TRANSACTION_unregisterPuttObserver = 165;
        static final int TRANSACTION_unregisterSecurityPageCallback = 30;
        static final int TRANSACTION_unregisterSplitScreenObserver = 73;
        static final int TRANSACTION_unregisterSysStateChangeObserver = 63;
        static final int TRANSACTION_unregisterTaskInfoChangeListener = 226;
        static final int TRANSACTION_unregisterZoomAppObserver = 28;
        static final int TRANSACTION_unregisterZoomStateListener = 223;
        static final int TRANSACTION_unregisterZoomWindowObserver = 17;
        static final int TRANSACTION_updateAppData = 61;
        static final int TRANSACTION_updateCarModeMultiLaunchWhiteList = 114;
        static final int TRANSACTION_updateDeferStartingWindowApps = 32;
        static final int TRANSACTION_updateLockTaskFeatures = 231;
        static final int TRANSACTION_updateLockTaskPackages = 232;
        static final int TRANSACTION_updateMirageWindowCastFlag = 108;
        static final int TRANSACTION_updatePrivacyProtectionList = 109;
        static final int TRANSACTION_updatePrivacyProtectionListWithBundle = 110;
        static final int TRANSACTION_updateRecordSurfaceViewState = 205;
        static final int TRANSACTION_updateTaskVisibility = 208;
        static final int TRANSACTION_updateUntrustedTouchConfig = 129;
        static final int TRANSACTION_writeEdgeTouchPreventParam = 44;
        static final int TRANSACTION_writeNodeFile = 120;
        static final int TRANSACTION_writeNodeFileByDevice = 121;
        static final int TRANSACTION_writeNodeFileFromBt = 123;
        static final int TRANSACTION_writeNodeFileOneWay = 124;

        public Stub() {
            attachInterface(this, IOplusActivityTaskManager.DESCRIPTOR);
        }

        public static IOplusActivityTaskManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusActivityTaskManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusActivityTaskManager)) {
                return (IOplusActivityTaskManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "setSecureController";
                case 2:
                    return "getTopActivityComponentName";
                case 3:
                    return "getTopApplicationInfo";
                case 4:
                    return "getSplitScreenState";
                case 5:
                    return "getAllTopAppInfos";
                case 6:
                    return "getFreeformConfigList";
                case 7:
                    return "isFreeformEnabled";
                case 8:
                    return "addFreeformConfigChangedListener";
                case 9:
                    return "removeFreeformConfigChangedListener";
                case 10:
                    return "registerAppSwitchObserver";
                case 11:
                    return "unregisterAppSwitchObserver";
                case 12:
                    return "registerDragAndDropListener";
                case 13:
                    return "unregisterDragAndDropListener";
                case 14:
                    return "startZoomWindow";
                case 15:
                    return "startZoomWindowByPendingIntent";
                case 16:
                    return "registerZoomWindowObserver";
                case 17:
                    return "unregisterZoomWindowObserver";
                case 18:
                    return "getCurrentZoomWindowState";
                case 19:
                    return "hideZoomWindow";
                case 20:
                    return "getZoomAppConfigList";
                case 21:
                    return "isSupportZoomMode";
                case 22:
                    return "handleShowCompatibilityToast";
                case 23:
                    return "startMiniZoomFromZoom";
                case 24:
                    return "notifyZoomStateChange";
                case 25:
                    return "onInputEvent";
                case 26:
                    return "onControlViewChanged";
                case 27:
                    return "registerZoomAppObserver";
                case 28:
                    return "unregisterZoomAppObserver";
                case 29:
                    return "registerSecurityPageCallback";
                case 30:
                    return "unregisterSecurityPageCallback";
                case 31:
                    return "getSecurityFlagCurrentPage";
                case 32:
                    return "updateDeferStartingWindowApps";
                case 33:
                    return "onFloatHandleViewChanged";
                case 34:
                    return "isSupportZoomWindowMode";
                case 35:
                    return "getZoomWindowConfig";
                case 36:
                    return "setZoomWindowConfig";
                case 37:
                    return "addZoomWindowConfigChangedListener";
                case 38:
                    return "removeZoomWindowConfigChangedListener";
                case 39:
                    return "startLockDeviceMode";
                case 40:
                    return "stopLockDeviceMode";
                case 41:
                    return "isLockDeviceMode";
                case 42:
                    return "startLockDeviceModeWithFlag";
                case 43:
                    return "isZoomSimpleModeEnable";
                case 44:
                    return "writeEdgeTouchPreventParam";
                case 45:
                    return "setDefaultEdgeTouchPreventParam";
                case 46:
                    return "resetDefaultEdgeTouchPreventParam";
                case 47:
                    return "isSupportEdgeTouchPrevent";
                case 48:
                    return "setEdgeTouchCallRules";
                case 49:
                    return "splitScreenForEdgePanel";
                case 50:
                    return "setConfineMode";
                case 51:
                    return "getConfineMode";
                case 52:
                    return "setPermitList";
                case 53:
                    return "registerKeyEventObserver";
                case 54:
                    return "unregisterKeyEventObserver";
                case 55:
                    return "isPowerKeyPressed";
                case 56:
                    return "setRegionScreenshot";
                case 57:
                    return "releaseScreenshotRegion";
                case 58:
                    return "getLastEvent";
                case 59:
                    return "registerRegionScreenshot";
                case 60:
                    return "unRegisterRegionScreenshot";
                case 61:
                    return "updateAppData";
                case 62:
                    return "registerSysStateChangeObserver";
                case 63:
                    return "unregisterSysStateChangeObserver";
                case 64:
                    return "setGimbalLaunchPkg";
                case 65:
                    return "setPackagesState";
                case 66:
                    return "registerLockScreenCallback";
                case 67:
                    return "unregisterLockScreenCallback";
                case 68:
                    return "notifySplitScreenStateChanged";
                case 69:
                    return "setSplitScreenObserver";
                case 70:
                    return OplusSplitScreenManager.KEY_IS_IN_SPLIT_SCREEN_MODE;
                case 71:
                    return "dismissSplitScreenMode";
                case 72:
                    return "registerSplitScreenObserver";
                case 73:
                    return "unregisterSplitScreenObserver";
                case 74:
                    return "getSplitScreenStatus";
                case 75:
                    return "splitScreenForTopApp";
                case 76:
                    return "splitScreenForRecentTasks";
                case 77:
                    return "setTaskWindowingModeSplitScreen";
                case 78:
                    return "splitScreenForEdgePanelExt";
                case 79:
                    return "hasLargeScreenFeature";
                case 80:
                    return "isFolderInnerScreen";
                case 81:
                    return "getMinimizedBounds";
                case 82:
                    return "getSplitScreenSession";
                case 83:
                    return "splitScreenForApplication";
                case 84:
                    return "getLeftRightBoundsForIme";
                case 85:
                    return "hasColorSplitFeature";
                case 86:
                    return "registerKeyEventInterceptor";
                case 87:
                    return "unregisterKeyEventInterceptor";
                case 88:
                    return "getGlobalDragAndDropConfig";
                case 89:
                    return "setGlobalDragAndDropConfig";
                case 90:
                    return "registerMirageWindowObserver";
                case 91:
                    return "unregisterMirageWindowObserver";
                case 92:
                    return "registerMirageDisplayObserver";
                case 93:
                    return "unregisterMirageDisplayObserver";
                case 94:
                    return "createMirageDisplay";
                case 95:
                    return "getTaskInfo";
                case 96:
                    return "startMirageWindowModeWithName";
                case 97:
                    return "startMirageWindowMode";
                case 98:
                    return "isMirageWindowShow";
                case 99:
                    return "stopMirageWindowModeOld";
                case 100:
                    return "stopMirageWindowMode";
                case 101:
                    return "setMirageDisplaySurfaceById";
                case 102:
                    return "setMirageDisplaySurfaceByMode";
                case 103:
                    return "getMirageDisplayCastMode";
                case 104:
                    return "expandToFullScreen";
                case 105:
                    return "setMirageWindowSilent";
                case 106:
                    return "isSupportMirageWindowMode";
                case 107:
                    return "getMirageWindowInfo";
                case 108:
                    return "updateMirageWindowCastFlag";
                case 109:
                    return "updatePrivacyProtectionList";
                case 110:
                    return "updatePrivacyProtectionListWithBundle";
                case 111:
                    return "createMirageWindowSession";
                case 112:
                    return "getGetDisplayIdForPackageName";
                case 113:
                    return "feedbackUserSelection";
                case 114:
                    return "updateCarModeMultiLaunchWhiteList";
                case 115:
                    return "rebindDisplayIfNeeded";
                case 116:
                    return "registerConfineModeObserver";
                case 117:
                    return "unregisterConfineModeObserver";
                case 118:
                    return "readNodeFile";
                case 119:
                    return "readNodeFileByDevice";
                case 120:
                    return "writeNodeFile";
                case 121:
                    return "writeNodeFileByDevice";
                case 122:
                    return "isTouchNodeSupport";
                case 123:
                    return "writeNodeFileFromBt";
                case 124:
                    return "writeNodeFileOneWay";
                case 125:
                    return "notifyTouchNodeChange";
                case 126:
                    return "registerEventCallback";
                case 127:
                    return "unregisterEventCallback";
                case 128:
                    return "clientTransactionComplete";
                case 129:
                    return "updateUntrustedTouchConfig";
                case 130:
                    return "getAppThemeVersion";
                case 131:
                    return "lockRotationInGame";
                case 132:
                    return "startCompactWindow";
                case 133:
                    return "exitCompactWindow";
                case 134:
                    return "isCurrentAppSupportCompactMode";
                case 135:
                    return "moveCompactWindowToLeft";
                case 136:
                    return "moveCompactWindowToRight";
                case 137:
                    return "registerCompactWindowObserver";
                case 138:
                    return "unregisterCompactWindowObserver";
                case 139:
                    return "getPWAppInfo";
                case 140:
                    return "onProtocolUpdated";
                case 141:
                    return "getFocusMode";
                case 142:
                    return "getFocusBounds";
                case 143:
                    return "getFocusComponent";
                case 144:
                    return "getRealSize";
                case 145:
                    return "callMethod";
                case 146:
                    return "invokeSync";
                case 147:
                    return "addBracketWindowConfigChangedListener";
                case 148:
                    return "removeBracketWindowConfigChangedListener";
                case 149:
                    return "isNeedDisableWindowLayoutInfo";
                case 150:
                    return "bindQuickReplyService";
                case 151:
                    return "unbindQuickReplyService";
                case 152:
                    return "sendMessage";
                case 153:
                    return "shouldInterceptBackKeyForMultiSearch";
                case 154:
                    return "getMultiSearchSession";
                case 155:
                    return "takeScreenshot";
                case 156:
                    return "getZoomTaskController";
                case 157:
                    return "getRenderThreadTid";
                case 158:
                    return "setInputConsumerEnabled";
                case 159:
                    return "adjustWindowFrameForZoom";
                case 160:
                    return "isZoomSupportMultiWindow";
                case 161:
                    return "notifyUiSwitched";
                case TRANSACTION_pauseInRecentsAnim /* 162 */:
                    return "pauseInRecentsAnim";
                case 163:
                    return "getPauseInRecentsAnimPkgList";
                case 164:
                    return "registerPuttObserver";
                case 165:
                    return "unregisterPuttObserver";
                case 166:
                    return "registerPuttEventObserver";
                case 167:
                    return "unregisterPuttEventObserver";
                case 168:
                    return "stopPutt";
                case 169:
                    return "startPutt";
                case 170:
                    return "getEnterPuttAppInfos";
                case 171:
                    return "removePuttTask";
                case 172:
                    return "isSupportPuttMode";
                case 173:
                    return "registerFlexibleWindowObserver";
                case 174:
                    return "unregisterFlexibleWindowObserver";
                case 175:
                    return "calculateFlexibleWindowBounds";
                case 176:
                    return "isInPocketStudio";
                case 177:
                    return "isInPocketStudioForStandard";
                case 178:
                    return "getPocketStudioTaskRegion";
                case 179:
                    return "setMinimizedPocketStudio";
                case 180:
                    return "isMinimizedPocketStudio";
                case 181:
                    return "setFlexibleFrame";
                case 182:
                    return "setIsInFocusAnimating";
                case 183:
                    return "setEmbeddedContainerTask";
                case 184:
                    return "removeEmbeddedContainerTask";
                case 185:
                    return "exitFlexibleEmbeddedTask";
                case 186:
                    return "setFlexibleTaskEmbedding";
                case 187:
                    return "resetFlexibleTask";
                case 188:
                    return "clearEmbeddedContainerTask";
                case 189:
                    return "getRecentEmbeddedTasksForContainer";
                case 190:
                    return "startActivityInTask";
                case 191:
                    return "startAnyActivity";
                case 192:
                    return "startFlexibleWindowForRecentTasks";
                case 193:
                    return "isClickAtPocketStudioArea";
                case 194:
                    return "calculateCanvasLayoutRect";
                case 195:
                    return "calculateReplaceCanvasLayoutRect";
                case 196:
                    return "notifyMinimizedReady";
                case 197:
                    return "isInAppInnerSplitScreen";
                case 198:
                    return "notifyEmbeddedTasksChangeFocus";
                case 199:
                    return "notifyFlexibleSplitScreenStateChanged";
                case 200:
                    return "registerEmbeddedWindowContainerCallback";
                case 201:
                    return "unregisterEmbeddedWindowContainerCallback";
                case 202:
                    return "resetNoReparentTask";
                case 203:
                    return "getActivityConfigs";
                case 204:
                    return "adjustWindowFrame";
                case 205:
                    return "updateRecordSurfaceViewState";
                case 206:
                    return "reportViewExtractResult";
                case 207:
                    return "requestViewExtractData";
                case 208:
                    return "updateTaskVisibility";
                case 209:
                    return "shouldSkipStartPocketStudio";
                case 210:
                    return "createVirtualDisplayDevice";
                case 211:
                    return "releaseVirtualDisplayDevice";
                case 212:
                    return "moveTaskToDisplay";
                case 213:
                    return "isFlexibleTaskEnabled";
                case 214:
                    return "setFlexibleTaskEnabled";
                case 215:
                    return "startActivityFromRecentsForFlexible";
                case 216:
                    return "getEmbeddedChildren";
                case 217:
                    return "getEmbeddedChildrenSnapshot";
                case 218:
                    return "adjustEndAbsForFlexibleMinimizeIfNeed";
                case 219:
                    return "adjustEndAbsForFlexibleMinimize";
                case 220:
                    return "getFlexibleMinimizedTaskId";
                case 221:
                    return "notifyFlexibleTaskEvent";
                case 222:
                    return "registerZoomStateListener";
                case 223:
                    return "unregisterZoomStateListener";
                case 224:
                    return "getVisibleTasks";
                case 225:
                    return "registerTaskInfoChangeListener";
                case 226:
                    return "unregisterTaskInfoChangeListener";
                case 227:
                    return "toggleFlexibleWindow";
                case 228:
                    return "sendMirageEvents";
                case 229:
                    return "setMirageDisplayUserRotation";
                case 230:
                    return "getZoomBounds";
                case 231:
                    return "updateLockTaskFeatures";
                case 232:
                    return "updateLockTaskPackages";
                case 233:
                    return "getEmbeddedTaskSnapshot";
                case 234:
                    return "registerFlexibleTaskListener";
                case 235:
                    return "unregisterFlexibleTaskListener";
                case 236:
                    return "moveActivityTaskToBack";
                case 237:
                    return "getTaskDescriptionLabel";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, final Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOplusActivityTaskManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusActivityTaskManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IActivityController _arg0 = IActivityController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setSecureController(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    ComponentName _result = getTopActivityComponentName();
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 3:
                    ApplicationInfo _result2 = getTopApplicationInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 4:
                    Intent _arg02 = (Intent) data.readTypedObject(Intent.CREATOR);
                    data.enforceNoDataAvail();
                    int _result3 = getSplitScreenState(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 5:
                    List<OplusAppInfo> _result4 = getAllTopAppInfos();
                    reply.writeNoException();
                    reply.writeTypedList(_result4, 1);
                    return true;
                case 6:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result5 = getFreeformConfigList(_arg03);
                    reply.writeNoException();
                    reply.writeStringList(_result5);
                    return true;
                case 7:
                    boolean _result6 = isFreeformEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 8:
                    IOplusFreeformConfigChangedListener _arg04 = IOplusFreeformConfigChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result7 = addFreeformConfigChangedListener(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 9:
                    IOplusFreeformConfigChangedListener _arg05 = IOplusFreeformConfigChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result8 = removeFreeformConfigChangedListener(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 10:
                    String _arg06 = data.readString();
                    IOplusAppSwitchObserver _arg1 = IOplusAppSwitchObserver.Stub.asInterface(data.readStrongBinder());
                    OplusAppSwitchConfig _arg2 = (OplusAppSwitchConfig) data.readTypedObject(OplusAppSwitchConfig.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result9 = registerAppSwitchObserver(_arg06, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 11:
                    String _arg07 = data.readString();
                    OplusAppSwitchConfig _arg12 = (OplusAppSwitchConfig) data.readTypedObject(OplusAppSwitchConfig.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result10 = unregisterAppSwitchObserver(_arg07, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 12:
                    String _arg08 = data.readString();
                    IDragAndDropListener _arg13 = IDragAndDropListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerDragAndDropListener(_arg08, _arg13);
                    reply.writeNoException();
                    return true;
                case 13:
                    String _arg09 = data.readString();
                    IDragAndDropListener _arg14 = IDragAndDropListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterDragAndDropListener(_arg09, _arg14);
                    reply.writeNoException();
                    return true;
                case 14:
                    Intent _arg010 = (Intent) data.readTypedObject(Intent.CREATOR);
                    Bundle _arg15 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg22 = data.readInt();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    int _result11 = startZoomWindow(_arg010, _arg15, _arg22, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 15:
                    PendingIntent _arg011 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    Bundle _arg16 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg23 = data.readInt();
                    String _arg32 = data.readString();
                    data.enforceNoDataAvail();
                    int _result12 = startZoomWindowByPendingIntent(_arg011, _arg16, _arg23, _arg32);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 16:
                    IOplusZoomWindowObserver _arg012 = IOplusZoomWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result13 = registerZoomWindowObserver(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 17:
                    IOplusZoomWindowObserver _arg013 = IOplusZoomWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result14 = unregisterZoomWindowObserver(_arg013);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 18:
                    OplusZoomWindowInfo _result15 = getCurrentZoomWindowState();
                    reply.writeNoException();
                    reply.writeTypedObject(_result15, 1);
                    return true;
                case 19:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    hideZoomWindow(_arg014);
                    reply.writeNoException();
                    return true;
                case 20:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result16 = getZoomAppConfigList(_arg015);
                    reply.writeNoException();
                    reply.writeStringList(_result16);
                    return true;
                case 21:
                    String _arg016 = data.readString();
                    int _arg17 = data.readInt();
                    String _arg24 = data.readString();
                    Bundle _arg33 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result17 = isSupportZoomMode(_arg016, _arg17, _arg24, _arg33);
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case 22:
                    String _arg017 = data.readString();
                    int _arg18 = data.readInt();
                    String _arg25 = data.readString();
                    Bundle _arg34 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result18 = handleShowCompatibilityToast(_arg017, _arg18, _arg25, _arg34, _arg4);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case 23:
                    int _arg018 = data.readInt();
                    data.enforceNoDataAvail();
                    startMiniZoomFromZoom(_arg018);
                    reply.writeNoException();
                    return true;
                case 24:
                    String _arg019 = data.readString();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyZoomStateChange(_arg019, _arg19);
                    reply.writeNoException();
                    return true;
                case 25:
                    OplusZoomInputEventInfo _arg020 = (OplusZoomInputEventInfo) data.readTypedObject(OplusZoomInputEventInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onInputEvent(_arg020);
                    reply.writeNoException();
                    return true;
                case 26:
                    OplusZoomControlViewInfo _arg021 = (OplusZoomControlViewInfo) data.readTypedObject(OplusZoomControlViewInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onControlViewChanged(_arg021);
                    reply.writeNoException();
                    return true;
                case 27:
                    IOplusZoomAppObserver _arg022 = IOplusZoomAppObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result19 = registerZoomAppObserver(_arg022);
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 28:
                    IOplusZoomAppObserver _arg023 = IOplusZoomAppObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result20 = unregisterZoomAppObserver(_arg023);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 29:
                    ISecurityPageController _arg024 = ISecurityPageController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result21 = registerSecurityPageCallback(_arg024);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 30:
                    ISecurityPageController _arg025 = ISecurityPageController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result22 = unregisterSecurityPageCallback(_arg025);
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 31:
                    boolean _result23 = getSecurityFlagCurrentPage();
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 32:
                    List<String> _arg026 = data.createStringArrayList();
                    boolean _arg110 = data.readBoolean();
                    data.enforceNoDataAvail();
                    updateDeferStartingWindowApps(_arg026, _arg110);
                    return true;
                case 33:
                    OplusZoomFloatHandleViewInfo _arg027 = (OplusZoomFloatHandleViewInfo) data.readTypedObject(OplusZoomFloatHandleViewInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onFloatHandleViewChanged(_arg027);
                    reply.writeNoException();
                    return true;
                case 34:
                    boolean _result24 = isSupportZoomWindowMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 35:
                    OplusZoomWindowRUSConfig _result25 = getZoomWindowConfig();
                    reply.writeNoException();
                    reply.writeTypedObject(_result25, 1);
                    return true;
                case 36:
                    OplusZoomWindowRUSConfig _arg028 = (OplusZoomWindowRUSConfig) data.readTypedObject(OplusZoomWindowRUSConfig.CREATOR);
                    data.enforceNoDataAvail();
                    setZoomWindowConfig(_arg028);
                    reply.writeNoException();
                    return true;
                case 37:
                    IOplusZoomWindowConfigChangedListener _arg029 = IOplusZoomWindowConfigChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result26 = addZoomWindowConfigChangedListener(_arg029);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 38:
                    IOplusZoomWindowConfigChangedListener _arg030 = IOplusZoomWindowConfigChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result27 = removeZoomWindowConfigChangedListener(_arg030);
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 39:
                    String _arg031 = data.readString();
                    String[] _arg111 = data.createStringArray();
                    data.enforceNoDataAvail();
                    startLockDeviceMode(_arg031, _arg111);
                    reply.writeNoException();
                    return true;
                case 40:
                    stopLockDeviceMode();
                    reply.writeNoException();
                    return true;
                case 41:
                    boolean _result28 = isLockDeviceMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 42:
                    String _arg032 = data.readString();
                    String[] _arg112 = data.createStringArray();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    startLockDeviceModeWithFlag(_arg032, _arg112, _arg26);
                    reply.writeNoException();
                    return true;
                case 43:
                    boolean _result29 = isZoomSimpleModeEnable();
                    reply.writeNoException();
                    reply.writeBoolean(_result29);
                    return true;
                case 44:
                    String _arg033 = data.readString();
                    String _arg113 = data.readString();
                    List<String> _arg27 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    boolean _result30 = writeEdgeTouchPreventParam(_arg033, _arg113, _arg27);
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 45:
                    String _arg034 = data.readString();
                    List<String> _arg114 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    setDefaultEdgeTouchPreventParam(_arg034, _arg114);
                    reply.writeNoException();
                    return true;
                case 46:
                    String _arg035 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result31 = resetDefaultEdgeTouchPreventParam(_arg035);
                    reply.writeNoException();
                    reply.writeBoolean(_result31);
                    return true;
                case 47:
                    boolean _result32 = isSupportEdgeTouchPrevent();
                    reply.writeNoException();
                    reply.writeBoolean(_result32);
                    return true;
                case 48:
                    String _arg036 = data.readString();
                    int N = data.readInt();
                    final Map<String, List<String>> _arg115 = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: android.app.IOplusActivityTaskManager$Stub$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusActivityTaskManager.Stub.lambda$onTransact$0(data, _arg115, i);
                        }
                    });
                    data.enforceNoDataAvail();
                    setEdgeTouchCallRules(_arg036, _arg115);
                    reply.writeNoException();
                    return true;
                case 49:
                    Intent _arg037 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg116 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result33 = splitScreenForEdgePanel(_arg037, _arg116);
                    reply.writeNoException();
                    reply.writeInt(_result33);
                    return true;
                case 50:
                    int _arg038 = data.readInt();
                    boolean _arg117 = data.readBoolean();
                    IBinder _arg28 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    setConfineMode(_arg038, _arg117, _arg28);
                    reply.writeNoException();
                    return true;
                case 51:
                    int _result34 = getConfineMode();
                    reply.writeNoException();
                    reply.writeInt(_result34);
                    return true;
                case 52:
                    int _arg039 = data.readInt();
                    int _arg118 = data.readInt();
                    List<String> _arg29 = data.createStringArrayList();
                    boolean _arg35 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setPermitList(_arg039, _arg118, _arg29, _arg35);
                    reply.writeNoException();
                    return true;
                case 53:
                    String _arg040 = data.readString();
                    IOplusKeyEventObserver _arg119 = IOplusKeyEventObserver.Stub.asInterface(data.readStrongBinder());
                    int _arg210 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result35 = registerKeyEventObserver(_arg040, _arg119, _arg210);
                    reply.writeNoException();
                    reply.writeBoolean(_result35);
                    return true;
                case 54:
                    String _arg041 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result36 = unregisterKeyEventObserver(_arg041);
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case 55:
                    boolean _result37 = isPowerKeyPressed();
                    reply.writeNoException();
                    reply.writeBoolean(_result37);
                    return true;
                case 56:
                    boolean _arg042 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setRegionScreenshot(_arg042);
                    reply.writeNoException();
                    return true;
                case 57:
                    boolean _result38 = releaseScreenshotRegion();
                    reply.writeNoException();
                    reply.writeBoolean(_result38);
                    return true;
                case 58:
                    List<Point> _result39 = getLastEvent();
                    reply.writeNoException();
                    reply.writeTypedList(_result39, 1);
                    return true;
                case 59:
                    String _arg043 = data.readString();
                    ILongPressScreenshotCallback _arg120 = ILongPressScreenshotCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result40 = registerRegionScreenshot(_arg043, _arg120);
                    reply.writeNoException();
                    reply.writeBoolean(_result40);
                    return true;
                case 60:
                    String _arg044 = data.readString();
                    boolean _arg121 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result41 = unRegisterRegionScreenshot(_arg044, _arg121);
                    reply.writeNoException();
                    reply.writeBoolean(_result41);
                    return true;
                case 61:
                    String _arg045 = data.readString();
                    Bundle _arg122 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result42 = updateAppData(_arg045, _arg122);
                    reply.writeNoException();
                    reply.writeBoolean(_result42);
                    return true;
                case 62:
                    String _arg046 = data.readString();
                    ISysStateChangeCallback _arg123 = ISysStateChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result43 = registerSysStateChangeObserver(_arg046, _arg123);
                    reply.writeNoException();
                    reply.writeBoolean(_result43);
                    return true;
                case 63:
                    String _arg047 = data.readString();
                    ISysStateChangeCallback _arg124 = ISysStateChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result44 = unregisterSysStateChangeObserver(_arg047, _arg124);
                    reply.writeNoException();
                    reply.writeBoolean(_result44);
                    return true;
                case 64:
                    String _arg048 = data.readString();
                    data.enforceNoDataAvail();
                    setGimbalLaunchPkg(_arg048);
                    reply.writeNoException();
                    return true;
                case 65:
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg049 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    setPackagesState(_arg049);
                    reply.writeNoException();
                    return true;
                case 66:
                    IOplusLockScreenCallback _arg050 = IOplusLockScreenCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result45 = registerLockScreenCallback(_arg050);
                    reply.writeNoException();
                    reply.writeBoolean(_result45);
                    return true;
                case 67:
                    IOplusLockScreenCallback _arg051 = IOplusLockScreenCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result46 = unregisterLockScreenCallback(_arg051);
                    reply.writeNoException();
                    reply.writeBoolean(_result46);
                    return true;
                case 68:
                    String _arg052 = data.readString();
                    Bundle _arg125 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    boolean _arg211 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifySplitScreenStateChanged(_arg052, _arg125, _arg211);
                    reply.writeNoException();
                    return true;
                case 69:
                    IOplusSplitScreenObserver _arg053 = IOplusSplitScreenObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result47 = setSplitScreenObserver(_arg053);
                    reply.writeNoException();
                    reply.writeBoolean(_result47);
                    return true;
                case 70:
                    boolean _result48 = isInSplitScreenMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result48);
                    return true;
                case 71:
                    int _arg054 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result49 = dismissSplitScreenMode(_arg054);
                    reply.writeNoException();
                    reply.writeBoolean(_result49);
                    return true;
                case 72:
                    int _arg055 = data.readInt();
                    IOplusSplitScreenObserver _arg126 = IOplusSplitScreenObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result50 = registerSplitScreenObserver(_arg055, _arg126);
                    reply.writeNoException();
                    reply.writeBoolean(_result50);
                    return true;
                case 73:
                    int _arg056 = data.readInt();
                    IOplusSplitScreenObserver _arg127 = IOplusSplitScreenObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result51 = unregisterSplitScreenObserver(_arg056, _arg127);
                    reply.writeNoException();
                    reply.writeBoolean(_result51);
                    return true;
                case 74:
                    String _arg057 = data.readString();
                    data.enforceNoDataAvail();
                    Bundle _result52 = getSplitScreenStatus(_arg057);
                    reply.writeNoException();
                    reply.writeTypedObject(_result52, 1);
                    return true;
                case 75:
                    int _arg058 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result53 = splitScreenForTopApp(_arg058);
                    reply.writeNoException();
                    reply.writeBoolean(_result53);
                    return true;
                case 76:
                    int _arg059 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result54 = splitScreenForRecentTasks(_arg059);
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 77:
                    int _arg060 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result55 = setTaskWindowingModeSplitScreen(_arg060);
                    reply.writeNoException();
                    reply.writeInt(_result55);
                    return true;
                case 78:
                    Intent _arg061 = (Intent) data.readTypedObject(Intent.CREATOR);
                    boolean _arg128 = data.readBoolean();
                    int _arg212 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result56 = splitScreenForEdgePanelExt(_arg061, _arg128, _arg212);
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 79:
                    boolean _result57 = hasLargeScreenFeature();
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 80:
                    boolean _result58 = isFolderInnerScreen();
                    reply.writeNoException();
                    reply.writeBoolean(_result58);
                    return true;
                case 81:
                    int _arg062 = data.readInt();
                    data.enforceNoDataAvail();
                    Rect _result59 = getMinimizedBounds(_arg062);
                    reply.writeNoException();
                    reply.writeTypedObject(_result59, 1);
                    return true;
                case 82:
                    IOplusSplitScreenSession _result60 = getSplitScreenSession();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result60);
                    return true;
                case 83:
                    PendingIntent _arg063 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    int _arg129 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result61 = splitScreenForApplication(_arg063, _arg129);
                    reply.writeNoException();
                    reply.writeBoolean(_result61);
                    return true;
                case 84:
                    Bundle _result62 = getLeftRightBoundsForIme();
                    reply.writeNoException();
                    reply.writeTypedObject(_result62, 1);
                    return true;
                case 85:
                    boolean _result63 = hasColorSplitFeature();
                    reply.writeNoException();
                    reply.writeBoolean(_result63);
                    return true;
                case 86:
                    String _arg064 = data.readString();
                    IOplusKeyEventObserver _arg130 = IOplusKeyEventObserver.Stub.asInterface(data.readStrongBinder());
                    ClassLoader cl2 = getClass().getClassLoader();
                    Map _arg213 = data.readHashMap(cl2);
                    data.enforceNoDataAvail();
                    boolean _result64 = registerKeyEventInterceptor(_arg064, _arg130, _arg213);
                    reply.writeNoException();
                    reply.writeBoolean(_result64);
                    return true;
                case 87:
                    String _arg065 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result65 = unregisterKeyEventInterceptor(_arg065);
                    reply.writeNoException();
                    reply.writeBoolean(_result65);
                    return true;
                case 88:
                    OplusGlobalDragAndDropRUSConfig _result66 = getGlobalDragAndDropConfig();
                    reply.writeNoException();
                    reply.writeTypedObject(_result66, 1);
                    return true;
                case 89:
                    OplusGlobalDragAndDropRUSConfig _arg066 = (OplusGlobalDragAndDropRUSConfig) data.readTypedObject(OplusGlobalDragAndDropRUSConfig.CREATOR);
                    data.enforceNoDataAvail();
                    setGlobalDragAndDropConfig(_arg066);
                    reply.writeNoException();
                    return true;
                case 90:
                    IOplusMirageWindowObserver _arg067 = IOplusMirageWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result67 = registerMirageWindowObserver(_arg067);
                    reply.writeNoException();
                    reply.writeBoolean(_result67);
                    return true;
                case 91:
                    IOplusMirageWindowObserver _arg068 = IOplusMirageWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result68 = unregisterMirageWindowObserver(_arg068);
                    reply.writeNoException();
                    reply.writeBoolean(_result68);
                    return true;
                case 92:
                    IOplusMirageDisplayObserver _arg069 = IOplusMirageDisplayObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result69 = registerMirageDisplayObserver(_arg069);
                    reply.writeNoException();
                    reply.writeBoolean(_result69);
                    return true;
                case 93:
                    IOplusMirageDisplayObserver _arg070 = IOplusMirageDisplayObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result70 = unregisterMirageDisplayObserver(_arg070);
                    reply.writeNoException();
                    reply.writeBoolean(_result70);
                    return true;
                case 94:
                    Surface _arg071 = (Surface) data.readTypedObject(Surface.CREATOR);
                    data.enforceNoDataAvail();
                    int _result71 = createMirageDisplay(_arg071);
                    reply.writeNoException();
                    reply.writeInt(_result71);
                    return true;
                case 95:
                    ComponentName _arg072 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result72 = getTaskInfo(_arg072);
                    reply.writeNoException();
                    reply.writeTypedObject(_result72, 1);
                    return true;
                case 96:
                    ComponentName _arg073 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg131 = data.readInt();
                    int _arg214 = data.readInt();
                    Bundle _arg36 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    startMirageWindowModeWithName(_arg073, _arg131, _arg214, _arg36);
                    reply.writeNoException();
                    return true;
                case 97:
                    Intent _arg074 = (Intent) data.readTypedObject(Intent.CREATOR);
                    Bundle _arg132 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result73 = startMirageWindowMode(_arg074, _arg132);
                    reply.writeNoException();
                    reply.writeInt(_result73);
                    return true;
                case 98:
                    boolean _result74 = isMirageWindowShow();
                    reply.writeNoException();
                    reply.writeBoolean(_result74);
                    return true;
                case 99:
                    stopMirageWindowModeOld();
                    reply.writeNoException();
                    return true;
                case 100:
                    Bundle _arg075 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    stopMirageWindowMode(_arg075);
                    reply.writeNoException();
                    return true;
                case 101:
                    int _arg076 = data.readInt();
                    Surface _arg133 = (Surface) data.readTypedObject(Surface.CREATOR);
                    data.enforceNoDataAvail();
                    setMirageDisplaySurfaceById(_arg076, _arg133);
                    reply.writeNoException();
                    return true;
                case 102:
                    int _arg077 = data.readInt();
                    Surface _arg134 = (Surface) data.readTypedObject(Surface.CREATOR);
                    data.enforceNoDataAvail();
                    setMirageDisplaySurfaceByMode(_arg077, _arg134);
                    reply.writeNoException();
                    return true;
                case 103:
                    int _arg078 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result75 = getMirageDisplayCastMode(_arg078);
                    reply.writeNoException();
                    reply.writeInt(_result75);
                    return true;
                case 104:
                    expandToFullScreen();
                    reply.writeNoException();
                    return true;
                case 105:
                    String _arg079 = data.readString();
                    data.enforceNoDataAvail();
                    setMirageWindowSilent(_arg079);
                    reply.writeNoException();
                    return true;
                case 106:
                    boolean _result76 = isSupportMirageWindowMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result76);
                    return true;
                case 107:
                    OplusMirageWindowInfo _result77 = getMirageWindowInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result77, 1);
                    return true;
                case 108:
                    int _arg080 = data.readInt();
                    Bundle _arg135 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result78 = updateMirageWindowCastFlag(_arg080, _arg135);
                    reply.writeNoException();
                    reply.writeBoolean(_result78);
                    return true;
                case 109:
                    List<String> _arg081 = data.createStringArrayList();
                    boolean _arg136 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result79 = updatePrivacyProtectionList(_arg081, _arg136);
                    reply.writeNoException();
                    reply.writeBoolean(_result79);
                    return true;
                case 110:
                    List<String> _arg082 = data.createStringArrayList();
                    boolean _arg137 = data.readBoolean();
                    boolean _arg215 = data.readBoolean();
                    Bundle _arg37 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result80 = updatePrivacyProtectionListWithBundle(_arg082, _arg137, _arg215, _arg37);
                    reply.writeNoException();
                    reply.writeBoolean(_result80);
                    return true;
                case 111:
                    IOplusMirageSessionCallback _arg083 = IOplusMirageSessionCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    IOplusMirageWindowSession _result81 = createMirageWindowSession(_arg083);
                    reply.writeNoException();
                    reply.writeStrongInterface(_result81);
                    return true;
                case 112:
                    String _arg084 = data.readString();
                    data.enforceNoDataAvail();
                    int _result82 = getGetDisplayIdForPackageName(_arg084);
                    reply.writeNoException();
                    reply.writeInt(_result82);
                    return true;
                case 113:
                    int _arg085 = data.readInt();
                    int _arg138 = data.readInt();
                    Bundle _arg216 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    feedbackUserSelection(_arg085, _arg138, _arg216);
                    reply.writeNoException();
                    return true;
                case 114:
                    String _arg086 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result83 = updateCarModeMultiLaunchWhiteList(_arg086);
                    reply.writeNoException();
                    reply.writeBoolean(_result83);
                    return true;
                case 115:
                    int _arg087 = data.readInt();
                    int _arg139 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result84 = rebindDisplayIfNeeded(_arg087, _arg139);
                    reply.writeNoException();
                    reply.writeBoolean(_result84);
                    return true;
                case 116:
                    IOplusConfineModeObserver _arg088 = IOplusConfineModeObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result85 = registerConfineModeObserver(_arg088);
                    reply.writeNoException();
                    reply.writeBoolean(_result85);
                    return true;
                case 117:
                    IOplusConfineModeObserver _arg089 = IOplusConfineModeObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result86 = unregisterConfineModeObserver(_arg089);
                    reply.writeNoException();
                    reply.writeBoolean(_result86);
                    return true;
                case 118:
                    int _arg090 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result87 = readNodeFile(_arg090);
                    reply.writeNoException();
                    reply.writeString(_result87);
                    return true;
                case 119:
                    int _arg091 = data.readInt();
                    int _arg140 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result88 = readNodeFileByDevice(_arg091, _arg140);
                    reply.writeNoException();
                    reply.writeString(_result88);
                    return true;
                case 120:
                    int _arg092 = data.readInt();
                    String _arg141 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result89 = writeNodeFile(_arg092, _arg141);
                    reply.writeNoException();
                    reply.writeBoolean(_result89);
                    return true;
                case 121:
                    int _arg093 = data.readInt();
                    int _arg142 = data.readInt();
                    String _arg217 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result90 = writeNodeFileByDevice(_arg093, _arg142, _arg217);
                    reply.writeNoException();
                    reply.writeBoolean(_result90);
                    return true;
                case 122:
                    int _arg094 = data.readInt();
                    int _arg143 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result91 = isTouchNodeSupport(_arg094, _arg143);
                    reply.writeNoException();
                    reply.writeBoolean(_result91);
                    return true;
                case 123:
                    int _arg095 = data.readInt();
                    int _arg144 = data.readInt();
                    String _arg218 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result92 = writeNodeFileFromBt(_arg095, _arg144, _arg218);
                    reply.writeNoException();
                    reply.writeBoolean(_result92);
                    return true;
                case 124:
                    int _arg096 = data.readInt();
                    int _arg145 = data.readInt();
                    String _arg219 = data.readString();
                    data.enforceNoDataAvail();
                    writeNodeFileOneWay(_arg096, _arg145, _arg219);
                    reply.writeNoException();
                    return true;
                case 125:
                    int _arg097 = data.readInt();
                    long _arg146 = data.readLong();
                    int _arg220 = data.readInt();
                    int _arg38 = data.readInt();
                    int _arg42 = data.readInt();
                    String _arg5 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result93 = notifyTouchNodeChange(_arg097, _arg146, _arg220, _arg38, _arg42, _arg5);
                    reply.writeNoException();
                    reply.writeBoolean(_result93);
                    return true;
                case 126:
                    IOplusTouchNodeCallback _arg098 = IOplusTouchNodeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result94 = registerEventCallback(_arg098);
                    reply.writeNoException();
                    reply.writeBoolean(_result94);
                    return true;
                case 127:
                    IBinder _arg099 = data.readStrongBinder();
                    IOplusTouchNodeCallback _arg0100 = IOplusTouchNodeCallback.Stub.asInterface(_arg099);
                    data.enforceNoDataAvail();
                    boolean _result95 = unregisterEventCallback(_arg0100);
                    reply.writeNoException();
                    reply.writeBoolean(_result95);
                    return true;
                case 128:
                    IBinder _arg0101 = data.readStrongBinder();
                    int _arg147 = data.readInt();
                    data.enforceNoDataAvail();
                    clientTransactionComplete(_arg0101, _arg147);
                    reply.writeNoException();
                    return true;
                case 129:
                    String _arg0102 = data.readString();
                    boolean _arg148 = data.readBoolean();
                    data.enforceNoDataAvail();
                    updateUntrustedTouchConfig(_arg0102, _arg148);
                    return true;
                case 130:
                    String _arg0103 = data.readString();
                    boolean _arg149 = data.readBoolean();
                    data.enforceNoDataAvail();
                    String _result96 = getAppThemeVersion(_arg0103, _arg149);
                    reply.writeNoException();
                    reply.writeString(_result96);
                    return true;
                case 131:
                    int _arg0104 = data.readInt();
                    String[] _arg150 = data.createStringArray();
                    data.enforceNoDataAvail();
                    boolean _result97 = lockRotationInGame(_arg0104, _arg150);
                    reply.writeNoException();
                    reply.writeBoolean(_result97);
                    return true;
                case 132:
                    int _result98 = startCompactWindow();
                    reply.writeNoException();
                    reply.writeInt(_result98);
                    return true;
                case 133:
                    int _result99 = exitCompactWindow();
                    reply.writeNoException();
                    reply.writeInt(_result99);
                    return true;
                case 134:
                    boolean _result100 = isCurrentAppSupportCompactMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result100);
                    return true;
                case 135:
                    int _result101 = moveCompactWindowToLeft();
                    reply.writeNoException();
                    reply.writeInt(_result101);
                    return true;
                case 136:
                    int _result102 = moveCompactWindowToRight();
                    reply.writeNoException();
                    reply.writeInt(_result102);
                    return true;
                case 137:
                    IOplusCompactWindowObserver _arg0105 = IOplusCompactWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result103 = registerCompactWindowObserver(_arg0105);
                    reply.writeNoException();
                    reply.writeBoolean(_result103);
                    return true;
                case 138:
                    IOplusCompactWindowObserver _arg0106 = IOplusCompactWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result104 = unregisterCompactWindowObserver(_arg0106);
                    reply.writeNoException();
                    reply.writeBoolean(_result104);
                    return true;
                case 139:
                    Map _result105 = getPWAppInfo();
                    reply.writeNoException();
                    reply.writeMap(_result105);
                    return true;
                case 140:
                    String _arg0107 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result106 = onProtocolUpdated(_arg0107);
                    reply.writeNoException();
                    reply.writeBoolean(_result106);
                    return true;
                case 141:
                    int _result107 = getFocusMode();
                    reply.writeNoException();
                    reply.writeInt(_result107);
                    return true;
                case 142:
                    boolean _arg0108 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Rect _result108 = getFocusBounds(_arg0108);
                    reply.writeNoException();
                    reply.writeTypedObject(_result108, 1);
                    return true;
                case 143:
                    boolean _arg0109 = data.readBoolean();
                    data.enforceNoDataAvail();
                    ComponentName _result109 = getFocusComponent(_arg0109);
                    reply.writeNoException();
                    reply.writeTypedObject(_result109, 1);
                    return true;
                case 144:
                    Point _result110 = getRealSize();
                    reply.writeNoException();
                    reply.writeTypedObject(_result110, 1);
                    return true;
                case 145:
                    String _arg0110 = data.readString();
                    String _arg151 = data.readString();
                    int _arg221 = data.readInt();
                    boolean _arg39 = data.readBoolean();
                    String _arg43 = data.readString();
                    Bundle _arg52 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result111 = callMethod(_arg0110, _arg151, _arg221, _arg39, _arg43, _arg52);
                    reply.writeNoException();
                    reply.writeTypedObject(_result111, 1);
                    return true;
                case 146:
                    String _arg0111 = data.readString();
                    String _arg152 = data.readString();
                    String _arg222 = data.readString();
                    Bundle _arg310 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result112 = invokeSync(_arg0111, _arg152, _arg222, _arg310);
                    reply.writeNoException();
                    reply.writeTypedObject(_result112, 1);
                    return true;
                case 147:
                    IOplusBracketModeChangedListener _arg0112 = IOplusBracketModeChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result113 = addBracketWindowConfigChangedListener(_arg0112);
                    reply.writeNoException();
                    reply.writeBoolean(_result113);
                    return true;
                case 148:
                    IOplusBracketModeChangedListener _arg0113 = IOplusBracketModeChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result114 = removeBracketWindowConfigChangedListener(_arg0113);
                    reply.writeNoException();
                    reply.writeBoolean(_result114);
                    return true;
                case 149:
                    ComponentName _arg0114 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result115 = isNeedDisableWindowLayoutInfo(_arg0114);
                    reply.writeNoException();
                    reply.writeBoolean(_result115);
                    return true;
                case 150:
                    IQuickReplyCallback _arg0115 = IQuickReplyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    bindQuickReplyService(_arg0115);
                    reply.writeNoException();
                    return true;
                case 151:
                    unbindQuickReplyService();
                    reply.writeNoException();
                    return true;
                case 152:
                    PendingIntent _arg0116 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    String _arg153 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result116 = sendMessage(_arg0116, _arg153);
                    reply.writeNoException();
                    reply.writeBoolean(_result116);
                    return true;
                case 153:
                    IBinder _arg0117 = data.readStrongBinder();
                    boolean _arg154 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result117 = shouldInterceptBackKeyForMultiSearch(_arg0117, _arg154);
                    reply.writeNoException();
                    reply.writeBoolean(_result117);
                    return true;
                case 154:
                    IOplusMultiSearchManagerSession _result118 = getMultiSearchSession();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result118);
                    return true;
                case 155:
                    WindowContainerToken _arg0118 = (WindowContainerToken) data.readTypedObject(WindowContainerToken.CREATOR);
                    SurfaceControl _arg155 = (SurfaceControl) data.readTypedObject(SurfaceControl.CREATOR);
                    data.enforceNoDataAvail();
                    SurfaceControl _result119 = takeScreenshot(_arg0118, _arg155);
                    reply.writeNoException();
                    reply.writeTypedObject(_result119, 1);
                    return true;
                case 156:
                    IOplusZoomTaskController _result120 = getZoomTaskController();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result120);
                    return true;
                case 157:
                    int _arg0119 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result121 = getRenderThreadTid(_arg0119);
                    reply.writeNoException();
                    reply.writeInt(_result121);
                    return true;
                case 158:
                    boolean _arg0120 = data.readBoolean();
                    IRecentsAnimationController _arg156 = IRecentsAnimationController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setInputConsumerEnabled(_arg0120, _arg156);
                    return true;
                case 159:
                    WindowManager.LayoutParams _arg0121 = (WindowManager.LayoutParams) data.readTypedObject(WindowManager.LayoutParams.CREATOR);
                    int _arg157 = data.readInt();
                    Rect _arg223 = (Rect) data.readTypedObject(Rect.CREATOR);
                    Rect _arg311 = (Rect) data.readTypedObject(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    adjustWindowFrameForZoom(_arg0121, _arg157, _arg223, _arg311);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg223, 1);
                    reply.writeTypedObject(_arg311, 1);
                    return true;
                case 160:
                    String _arg0122 = data.readString();
                    ComponentName _arg158 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result122 = isZoomSupportMultiWindow(_arg0122, _arg158);
                    reply.writeNoException();
                    reply.writeBoolean(_result122);
                    return true;
                case 161:
                    String _arg0123 = data.readString();
                    int _arg159 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyUiSwitched(_arg0123, _arg159);
                    return true;
                case TRANSACTION_pauseInRecentsAnim /* 162 */:
                    int _arg0124 = data.readInt();
                    data.enforceNoDataAvail();
                    pauseInRecentsAnim(_arg0124);
                    return true;
                case 163:
                    List<String> _result123 = getPauseInRecentsAnimPkgList();
                    reply.writeNoException();
                    reply.writeStringList(_result123);
                    return true;
                case 164:
                    IPuttObserver _arg0125 = IPuttObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result124 = registerPuttObserver(_arg0125);
                    reply.writeNoException();
                    reply.writeBoolean(_result124);
                    return true;
                case 165:
                    IPuttObserver _arg0126 = IPuttObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result125 = unregisterPuttObserver(_arg0126);
                    reply.writeNoException();
                    reply.writeBoolean(_result125);
                    return true;
                case 166:
                    IPuttEventObserver _arg0127 = IPuttEventObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result126 = registerPuttEventObserver(_arg0127);
                    reply.writeNoException();
                    reply.writeBoolean(_result126);
                    return true;
                case 167:
                    IPuttEventObserver _arg0128 = IPuttEventObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result127 = unregisterPuttEventObserver(_arg0128);
                    reply.writeNoException();
                    reply.writeBoolean(_result127);
                    return true;
                case 168:
                    String _arg0129 = data.readString();
                    int _arg160 = data.readInt();
                    Bundle _arg224 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result128 = stopPutt(_arg0129, _arg160, _arg224);
                    reply.writeNoException();
                    reply.writeBoolean(_result128);
                    return true;
                case 169:
                    PuttParams _arg0130 = (PuttParams) data.readTypedObject(PuttParams.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result129 = startPutt(_arg0130);
                    reply.writeNoException();
                    reply.writeBoolean(_result129);
                    return true;
                case 170:
                    List<OplusPuttEnterInfo> _result130 = getEnterPuttAppInfos();
                    reply.writeNoException();
                    reply.writeTypedList(_result130, 1);
                    return true;
                case 171:
                    int _arg0131 = data.readInt();
                    String _arg161 = data.readString();
                    int _arg225 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result131 = removePuttTask(_arg0131, _arg161, _arg225);
                    reply.writeNoException();
                    reply.writeBoolean(_result131);
                    return true;
                case 172:
                    int _arg0132 = data.readInt();
                    String _arg162 = data.readString();
                    int _arg226 = data.readInt();
                    String _arg312 = data.readString();
                    Bundle _arg44 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result132 = isSupportPuttMode(_arg0132, _arg162, _arg226, _arg312, _arg44);
                    reply.writeNoException();
                    reply.writeBoolean(_result132);
                    return true;
                case 173:
                    IFlexibleWindowObserver _arg0133 = IFlexibleWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result133 = registerFlexibleWindowObserver(_arg0133);
                    reply.writeNoException();
                    reply.writeBoolean(_result133);
                    return true;
                case 174:
                    IFlexibleWindowObserver _arg0134 = IFlexibleWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result134 = unregisterFlexibleWindowObserver(_arg0134);
                    reply.writeNoException();
                    reply.writeBoolean(_result134);
                    return true;
                case 175:
                    Intent _arg0135 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg163 = data.readInt();
                    int _arg227 = data.readInt();
                    data.enforceNoDataAvail();
                    Bundle _result135 = calculateFlexibleWindowBounds(_arg0135, _arg163, _arg227);
                    reply.writeNoException();
                    reply.writeTypedObject(_result135, 1);
                    return true;
                case 176:
                    int _arg0136 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result136 = isInPocketStudio(_arg0136);
                    reply.writeNoException();
                    reply.writeBoolean(_result136);
                    return true;
                case 177:
                    int _arg0137 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result137 = isInPocketStudioForStandard(_arg0137);
                    reply.writeNoException();
                    reply.writeBoolean(_result137);
                    return true;
                case 178:
                    int _arg0138 = data.readInt();
                    data.enforceNoDataAvail();
                    Map _result138 = getPocketStudioTaskRegion(_arg0138);
                    reply.writeNoException();
                    reply.writeMap(_result138);
                    return true;
                case 179:
                    boolean _arg0139 = data.readBoolean();
                    int _arg164 = data.readInt();
                    data.enforceNoDataAvail();
                    setMinimizedPocketStudio(_arg0139, _arg164);
                    reply.writeNoException();
                    return true;
                case 180:
                    int _arg0140 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result139 = isMinimizedPocketStudio(_arg0140);
                    reply.writeNoException();
                    reply.writeBoolean(_result139);
                    return true;
                case 181:
                    int _arg0141 = data.readInt();
                    Bundle _arg165 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setFlexibleFrame(_arg0141, _arg165);
                    return true;
                case 182:
                    boolean _arg0142 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setIsInFocusAnimating(_arg0142);
                    reply.writeNoException();
                    return true;
                case 183:
                    int _arg0143 = data.readInt();
                    int _arg166 = data.readInt();
                    data.enforceNoDataAvail();
                    setEmbeddedContainerTask(_arg0143, _arg166);
                    reply.writeNoException();
                    return true;
                case 184:
                    int _arg0144 = data.readInt();
                    int _arg167 = data.readInt();
                    data.enforceNoDataAvail();
                    removeEmbeddedContainerTask(_arg0144, _arg167);
                    reply.writeNoException();
                    return true;
                case 185:
                    int _arg0145 = data.readInt();
                    data.enforceNoDataAvail();
                    exitFlexibleEmbeddedTask(_arg0145);
                    reply.writeNoException();
                    return true;
                case 186:
                    int _arg0146 = data.readInt();
                    boolean _arg168 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setFlexibleTaskEmbedding(_arg0146, _arg168);
                    reply.writeNoException();
                    return true;
                case 187:
                    int _arg0147 = data.readInt();
                    boolean _arg169 = data.readBoolean();
                    boolean _arg228 = data.readBoolean();
                    data.enforceNoDataAvail();
                    resetFlexibleTask(_arg0147, _arg169, _arg228);
                    reply.writeNoException();
                    return true;
                case 188:
                    int[] _arg0148 = data.createIntArray();
                    int _arg170 = data.readInt();
                    data.enforceNoDataAvail();
                    clearEmbeddedContainerTask(_arg0148, _arg170);
                    reply.writeNoException();
                    return true;
                case 189:
                    int _arg0149 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RecentTaskInfo> _result140 = getRecentEmbeddedTasksForContainer(_arg0149);
                    reply.writeNoException();
                    reply.writeTypedList(_result140, 1);
                    return true;
                case 190:
                    Intent _arg0150 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg171 = data.readInt();
                    data.enforceNoDataAvail();
                    startActivityInTask(_arg0150, _arg171);
                    reply.writeNoException();
                    return true;
                case 191:
                    Intent _arg0151 = (Intent) data.readTypedObject(Intent.CREATOR);
                    Bundle _arg172 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result141 = startAnyActivity(_arg0151, _arg172);
                    reply.writeNoException();
                    reply.writeInt(_result141);
                    return true;
                case 192:
                    int _arg0152 = data.readInt();
                    Rect _arg173 = (Rect) data.readTypedObject(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result142 = startFlexibleWindowForRecentTasks(_arg0152, _arg173);
                    reply.writeNoException();
                    reply.writeBoolean(_result142);
                    return true;
                case 193:
                    int _arg0153 = data.readInt();
                    int _arg174 = data.readInt();
                    int _arg229 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result143 = isClickAtPocketStudioArea(_arg0153, _arg174, _arg229);
                    reply.writeNoException();
                    reply.writeBoolean(_result143);
                    return true;
                case 194:
                    List<Intent> _arg0154 = data.createTypedArrayList(Intent.CREATOR);
                    int _arg175 = data.readInt();
                    int _arg230 = data.readInt();
                    boolean _arg313 = data.readBoolean();
                    data.enforceNoDataAvail();
                    List<Rect> _result144 = calculateCanvasLayoutRect(_arg0154, _arg175, _arg230, _arg313);
                    reply.writeNoException();
                    reply.writeTypedList(_result144, 1);
                    return true;
                case 195:
                    List<Intent> _arg0155 = data.createTypedArrayList(Intent.CREATOR);
                    int _arg176 = data.readInt();
                    int _arg231 = data.readInt();
                    int _arg314 = data.readInt();
                    boolean _arg45 = data.readBoolean();
                    data.enforceNoDataAvail();
                    List<Rect> _result145 = calculateReplaceCanvasLayoutRect(_arg0155, _arg176, _arg231, _arg314, _arg45);
                    reply.writeNoException();
                    reply.writeTypedList(_result145, 1);
                    return true;
                case 196:
                    int _arg0156 = data.readInt();
                    Bundle _arg177 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    IMinimizedCallback _arg232 = IMinimizedCallback.Stub.asInterface(data.readStrongBinder());
                    IRecentsAnimationController _arg315 = IRecentsAnimationController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result146 = notifyMinimizedReady(_arg0156, _arg177, _arg232, _arg315);
                    reply.writeNoException();
                    reply.writeBoolean(_result146);
                    return true;
                case 197:
                    int _arg0157 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result147 = isInAppInnerSplitScreen(_arg0157);
                    reply.writeNoException();
                    reply.writeBoolean(_result147);
                    return true;
                case 198:
                    boolean _arg0158 = data.readBoolean();
                    int _arg178 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyEmbeddedTasksChangeFocus(_arg0158, _arg178);
                    return true;
                case 199:
                    String _arg0159 = data.readString();
                    Bundle _arg179 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg233 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyFlexibleSplitScreenStateChanged(_arg0159, _arg179, _arg233);
                    return true;
                case 200:
                    IEmbeddedWindowContainerCallback _arg0160 = IEmbeddedWindowContainerCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg180 = data.readInt();
                    data.enforceNoDataAvail();
                    registerEmbeddedWindowContainerCallback(_arg0160, _arg180);
                    return true;
                case 201:
                    IEmbeddedWindowContainerCallback _arg0161 = IEmbeddedWindowContainerCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg181 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterEmbeddedWindowContainerCallback(_arg0161, _arg181);
                    return true;
                case 202:
                    int _arg0162 = data.readInt();
                    data.enforceNoDataAvail();
                    resetNoReparentTask(_arg0162);
                    return true;
                case 203:
                    IBinder _arg0163 = data.readStrongBinder();
                    String _arg182 = data.readString();
                    data.enforceNoDataAvail();
                    Bundle _result148 = getActivityConfigs(_arg0163, _arg182);
                    reply.writeNoException();
                    reply.writeTypedObject(_result148, 1);
                    return true;
                case 204:
                    WindowManager.LayoutParams _arg0164 = (WindowManager.LayoutParams) data.readTypedObject(WindowManager.LayoutParams.CREATOR);
                    int _arg183 = data.readInt();
                    Rect _arg234 = (Rect) data.readTypedObject(Rect.CREATOR);
                    Rect _arg316 = (Rect) data.readTypedObject(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    adjustWindowFrame(_arg0164, _arg183, _arg234, _arg316);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg234, 1);
                    reply.writeTypedObject(_arg316, 1);
                    return true;
                case 205:
                    IBinder _arg0165 = data.readStrongBinder();
                    boolean _arg184 = data.readBoolean();
                    boolean _arg235 = data.readBoolean();
                    data.enforceNoDataAvail();
                    updateRecordSurfaceViewState(_arg0165, _arg184, _arg235);
                    return true;
                case 206:
                    Bundle _arg0166 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    reportViewExtractResult(_arg0166);
                    return true;
                case 207:
                    IAssistDataReceiver _arg0167 = IAssistDataReceiver.Stub.asInterface(data.readStrongBinder());
                    Bundle _arg185 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    IBinder _arg236 = data.readStrongBinder();
                    int _arg317 = data.readInt();
                    data.enforceNoDataAvail();
                    requestViewExtractData(_arg0167, _arg185, _arg236, _arg317);
                    return true;
                case 208:
                    WindowContainerToken _arg0168 = (WindowContainerToken) data.readTypedObject(WindowContainerToken.CREATOR);
                    int _arg186 = data.readInt();
                    boolean _arg237 = data.readBoolean();
                    boolean _arg318 = data.readBoolean();
                    boolean _arg46 = data.readBoolean();
                    data.enforceNoDataAvail();
                    updateTaskVisibility(_arg0168, _arg186, _arg237, _arg318, _arg46);
                    reply.writeNoException();
                    return true;
                case 209:
                    List<Intent> _arg0169 = data.createTypedArrayList(Intent.CREATOR);
                    Bundle _arg187 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result149 = shouldSkipStartPocketStudio(_arg0169, _arg187);
                    reply.writeNoException();
                    reply.writeBoolean(_result149);
                    return true;
                case 210:
                    Bundle _arg0170 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result150 = createVirtualDisplayDevice(_arg0170);
                    reply.writeNoException();
                    reply.writeInt(_result150);
                    return true;
                case 211:
                    int _arg0171 = data.readInt();
                    data.enforceNoDataAvail();
                    releaseVirtualDisplayDevice(_arg0171);
                    reply.writeNoException();
                    return true;
                case 212:
                    int _arg0172 = data.readInt();
                    int _arg188 = data.readInt();
                    boolean _arg238 = data.readBoolean();
                    data.enforceNoDataAvail();
                    moveTaskToDisplay(_arg0172, _arg188, _arg238);
                    reply.writeNoException();
                    return true;
                case 213:
                    int _arg0173 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result151 = isFlexibleTaskEnabled(_arg0173);
                    reply.writeNoException();
                    reply.writeBoolean(_result151);
                    return true;
                case 214:
                    int _arg0174 = data.readInt();
                    boolean _arg189 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result152 = setFlexibleTaskEnabled(_arg0174, _arg189);
                    reply.writeNoException();
                    reply.writeBoolean(_result152);
                    return true;
                case 215:
                    int _arg0175 = data.readInt();
                    Bundle _arg190 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result153 = startActivityFromRecentsForFlexible(_arg0175, _arg190);
                    reply.writeNoException();
                    reply.writeInt(_result153);
                    return true;
                case 216:
                    int _arg0176 = data.readInt();
                    data.enforceNoDataAvail();
                    List _result154 = getEmbeddedChildren(_arg0176);
                    reply.writeNoException();
                    reply.writeList(_result154);
                    return true;
                case 217:
                    int _arg0177 = data.readInt();
                    boolean _arg191 = data.readBoolean();
                    boolean _arg239 = data.readBoolean();
                    data.enforceNoDataAvail();
                    TaskSnapshot _result155 = getEmbeddedChildrenSnapshot(_arg0177, _arg191, _arg239);
                    reply.writeNoException();
                    reply.writeTypedObject(_result155, 1);
                    return true;
                case 218:
                    TransitionInfo.Change _arg0178 = (TransitionInfo.Change) data.readTypedObject(TransitionInfo.Change.CREATOR);
                    data.enforceNoDataAvail();
                    Rect _result156 = adjustEndAbsForFlexibleMinimizeIfNeed(_arg0178);
                    reply.writeNoException();
                    reply.writeTypedObject(_result156, 1);
                    return true;
                case 219:
                    Rect _result157 = adjustEndAbsForFlexibleMinimize();
                    reply.writeNoException();
                    reply.writeTypedObject(_result157, 1);
                    return true;
                case 220:
                    int _result158 = getFlexibleMinimizedTaskId();
                    reply.writeNoException();
                    reply.writeInt(_result158);
                    return true;
                case 221:
                    int _arg0179 = data.readInt();
                    int _arg192 = data.readInt();
                    Bundle _arg240 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    notifyFlexibleTaskEvent(_arg0179, _arg192, _arg240);
                    reply.writeNoException();
                    return true;
                case 222:
                    IOplusZoomStateListener _arg0180 = IOplusZoomStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result159 = registerZoomStateListener(_arg0180);
                    reply.writeNoException();
                    reply.writeBoolean(_result159);
                    return true;
                case 223:
                    IOplusZoomStateListener _arg0181 = IOplusZoomStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result160 = unregisterZoomStateListener(_arg0181);
                    reply.writeNoException();
                    reply.writeBoolean(_result160);
                    return true;
                case 224:
                    int _arg0182 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RunningTaskInfo> _result161 = getVisibleTasks(_arg0182);
                    reply.writeNoException();
                    reply.writeTypedList(_result161, 1);
                    return true;
                case 225:
                    IOplusTaskInfoChangeListener _arg0183 = IOplusTaskInfoChangeListener.Stub.asInterface(data.readStrongBinder());
                    int _arg193 = data.readInt();
                    int _arg241 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result162 = registerTaskInfoChangeListener(_arg0183, _arg193, _arg241);
                    reply.writeNoException();
                    reply.writeBoolean(_result162);
                    return true;
                case 226:
                    IOplusTaskInfoChangeListener _arg0184 = IOplusTaskInfoChangeListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result163 = unregisterTaskInfoChangeListener(_arg0184);
                    reply.writeNoException();
                    reply.writeBoolean(_result163);
                    return true;
                case 227:
                    String _arg0185 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result164 = toggleFlexibleWindow(_arg0185);
                    reply.writeNoException();
                    reply.writeBoolean(_result164);
                    return true;
                case 228:
                    int _arg0186 = data.readInt();
                    Bundle _arg194 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    sendMirageEvents(_arg0186, _arg194);
                    reply.writeNoException();
                    return true;
                case 229:
                    int _arg0187 = data.readInt();
                    int _arg195 = data.readInt();
                    Bundle _arg242 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setMirageDisplayUserRotation(_arg0187, _arg195, _arg242);
                    reply.writeNoException();
                    return true;
                case 230:
                    boolean _arg0188 = data.readBoolean();
                    int _arg196 = data.readInt();
                    data.enforceNoDataAvail();
                    Rect _result165 = getZoomBounds(_arg0188, _arg196);
                    reply.writeNoException();
                    reply.writeTypedObject(_result165, 1);
                    return true;
                case 231:
                    int _arg0189 = data.readInt();
                    int _arg197 = data.readInt();
                    data.enforceNoDataAvail();
                    updateLockTaskFeatures(_arg0189, _arg197);
                    reply.writeNoException();
                    return true;
                case 232:
                    int _arg0190 = data.readInt();
                    String[] _arg198 = data.createStringArray();
                    data.enforceNoDataAvail();
                    updateLockTaskPackages(_arg0190, _arg198);
                    reply.writeNoException();
                    return true;
                case 233:
                    Intent _arg0191 = (Intent) data.readTypedObject(Intent.CREATOR);
                    WindowContainerToken _arg199 = (WindowContainerToken) data.readTypedObject(WindowContainerToken.CREATOR);
                    boolean _arg243 = data.readBoolean();
                    boolean _arg319 = data.readBoolean();
                    data.enforceNoDataAvail();
                    TaskSnapshot _result166 = getEmbeddedTaskSnapshot(_arg0191, _arg199, _arg243, _arg319);
                    reply.writeNoException();
                    reply.writeTypedObject(_result166, 1);
                    return true;
                case 234:
                    IFlexibleTaskListener _arg0192 = IFlexibleTaskListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerFlexibleTaskListener(_arg0192);
                    reply.writeNoException();
                    return true;
                case 235:
                    IFlexibleTaskListener _arg0193 = IFlexibleTaskListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterFlexibleTaskListener(_arg0193);
                    reply.writeNoException();
                    return true;
                case 236:
                    int _arg0194 = data.readInt();
                    boolean _arg1100 = data.readBoolean();
                    data.enforceNoDataAvail();
                    moveActivityTaskToBack(_arg0194, _arg1100);
                    reply.writeNoException();
                    return true;
                case 237:
                    int _arg0195 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result167 = getTaskDescriptionLabel(_arg0195);
                    reply.writeNoException();
                    reply.writeString(_result167);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$0(Parcel data, Map _arg1, int i) {
            String k = data.readString();
            _arg1.put(k, data.createStringArrayList());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class Proxy implements IOplusActivityTaskManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusActivityTaskManager.DESCRIPTOR;
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setSecureController(IActivityController controller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public ComponentName getTopActivityComponentName() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public ApplicationInfo getTopApplicationInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    ApplicationInfo _result = (ApplicationInfo) _reply.readTypedObject(ApplicationInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int getSplitScreenState(Intent intent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<OplusAppInfo> getAllTopAppInfos() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    List<OplusAppInfo> _result = _reply.createTypedArrayList(OplusAppInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<String> getFreeformConfigList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isFreeformEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean addFreeformConfigChangedListener(IOplusFreeformConfigChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean removeFreeformConfigChangedListener(IOplusFreeformConfigChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerAppSwitchObserver(String pkgName, IOplusAppSwitchObserver observer, OplusAppSwitchConfig config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(observer);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterAppSwitchObserver(String pkgName, OplusAppSwitchConfig config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void registerDragAndDropListener(String pkgName, IDragAndDropListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void unregisterDragAndDropListener(String pkgName, IDragAndDropListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int startZoomWindow(Intent intent, Bundle options, int userId, String callPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(options, 0);
                    _data.writeInt(userId);
                    _data.writeString(callPkg);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int startZoomWindowByPendingIntent(PendingIntent pendingIntent, Bundle options, int userId, String callPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(pendingIntent, 0);
                    _data.writeTypedObject(options, 0);
                    _data.writeInt(userId);
                    _data.writeString(callPkg);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerZoomWindowObserver(IOplusZoomWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterZoomWindowObserver(IOplusZoomWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public OplusZoomWindowInfo getCurrentZoomWindowState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    OplusZoomWindowInfo _result = (OplusZoomWindowInfo) _reply.readTypedObject(OplusZoomWindowInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void hideZoomWindow(int flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(flag);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<String> getZoomAppConfigList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isSupportZoomMode(String target, int userId, String callPkg, Bundle extension) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(target);
                    _data.writeInt(userId);
                    _data.writeString(callPkg);
                    _data.writeTypedObject(extension, 0);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean handleShowCompatibilityToast(String target, int userId, String callPkg, Bundle extension, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(target);
                    _data.writeInt(userId);
                    _data.writeString(callPkg);
                    _data.writeTypedObject(extension, 0);
                    _data.writeInt(type);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void startMiniZoomFromZoom(int startWay) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(startWay);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void notifyZoomStateChange(String packageName, int action) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(action);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void onInputEvent(OplusZoomInputEventInfo inputEventInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(inputEventInfo, 0);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void onControlViewChanged(OplusZoomControlViewInfo cvInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(cvInfo, 0);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerZoomAppObserver(IOplusZoomAppObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterZoomAppObserver(IOplusZoomAppObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerSecurityPageCallback(ISecurityPageController observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterSecurityPageCallback(ISecurityPageController observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean getSecurityFlagCurrentPage() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void updateDeferStartingWindowApps(List<String> packages, boolean removeImmdiately) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStringList(packages);
                    _data.writeBoolean(removeImmdiately);
                    this.mRemote.transact(32, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void onFloatHandleViewChanged(OplusZoomFloatHandleViewInfo floatHandleInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(floatHandleInfo, 0);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isSupportZoomWindowMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public OplusZoomWindowRUSConfig getZoomWindowConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    OplusZoomWindowRUSConfig _result = (OplusZoomWindowRUSConfig) _reply.readTypedObject(OplusZoomWindowRUSConfig.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setZoomWindowConfig(OplusZoomWindowRUSConfig config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean addZoomWindowConfigChangedListener(IOplusZoomWindowConfigChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean removeZoomWindowConfigChangedListener(IOplusZoomWindowConfigChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void startLockDeviceMode(String rootPkg, String[] packages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(rootPkg);
                    _data.writeStringArray(packages);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void stopLockDeviceMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isLockDeviceMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void startLockDeviceModeWithFlag(String rootPkg, String[] packages, int flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(rootPkg);
                    _data.writeStringArray(packages);
                    _data.writeInt(flag);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isZoomSimpleModeEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean writeEdgeTouchPreventParam(String callPkg, String scenePkg, List<String> paramCmdList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(callPkg);
                    _data.writeString(scenePkg);
                    _data.writeStringList(paramCmdList);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setDefaultEdgeTouchPreventParam(String callPkg, List<String> paramCmdList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(callPkg);
                    _data.writeStringList(paramCmdList);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean resetDefaultEdgeTouchPreventParam(String callPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(callPkg);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isSupportEdgeTouchPrevent() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setEdgeTouchCallRules(String callPkg, Map<String, List<String>> rulesMap) throws RemoteException {
                final Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(callPkg);
                    if (rulesMap == null) {
                        _data.writeInt(-1);
                    } else {
                        _data.writeInt(rulesMap.size());
                        rulesMap.forEach(new BiConsumer() { // from class: android.app.IOplusActivityTaskManager$Stub$Proxy$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusActivityTaskManager.Stub.Proxy.lambda$setEdgeTouchCallRules$0(_data, (String) obj, (List) obj2);
                            }
                        });
                    }
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$setEdgeTouchCallRules$0(Parcel _data, String k, List v) {
                _data.writeString(k);
                _data.writeStringList(v);
            }

            @Override // android.app.IOplusActivityTaskManager
            public int splitScreenForEdgePanel(Intent intent, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setConfineMode(int mode, boolean on, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeBoolean(on);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int getConfineMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setPermitList(int mode, int type, List<String> permits, boolean isMultiApp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeInt(type);
                    _data.writeStringList(permits);
                    _data.writeBoolean(isMultiApp);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerKeyEventObserver(String observerFingerPrint, IOplusKeyEventObserver observer, int listenFlag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(observerFingerPrint);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(listenFlag);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterKeyEventObserver(String observerFingerPrint) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(observerFingerPrint);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isPowerKeyPressed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setRegionScreenshot(boolean following) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeBoolean(following);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean releaseScreenshotRegion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<Point> getLastEvent() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    List<Point> _result = _reply.createTypedArrayList(Point.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerRegionScreenshot(String interceptorFingerPrint, ILongPressScreenshotCallback observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(interceptorFingerPrint);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unRegisterRegionScreenshot(String interceptorFingerPrint, boolean isBinderDied) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(interceptorFingerPrint);
                    _data.writeBoolean(isBinderDied);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean updateAppData(String module, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(module);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerSysStateChangeObserver(String module, ISysStateChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(module);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterSysStateChangeObserver(String module, ISysStateChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(module);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setGimbalLaunchPkg(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setPackagesState(Map packageMap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeMap(packageMap);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerLockScreenCallback(IOplusLockScreenCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterLockScreenCallback(IOplusLockScreenCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void notifySplitScreenStateChanged(String event, Bundle bundle, boolean broadcast) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(event);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeBoolean(broadcast);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean setSplitScreenObserver(IOplusSplitScreenObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isInSplitScreenMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean dismissSplitScreenMode(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerSplitScreenObserver(int observerId, IOplusSplitScreenObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(observerId);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterSplitScreenObserver(int observerId, IOplusSplitScreenObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(observerId);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Bundle getSplitScreenStatus(String event) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(event);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean splitScreenForTopApp(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean splitScreenForRecentTasks(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int setTaskWindowingModeSplitScreen(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean splitScreenForEdgePanelExt(Intent intent, boolean launchToPrimary, int launchArea) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeBoolean(launchToPrimary);
                    _data.writeInt(launchArea);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean hasLargeScreenFeature() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isFolderInnerScreen() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Rect getMinimizedBounds(int dockedSide) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(dockedSide);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public IOplusSplitScreenSession getSplitScreenSession() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                    IOplusSplitScreenSession _result = IOplusSplitScreenSession.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean splitScreenForApplication(PendingIntent intent, int position) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(position);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Bundle getLeftRightBoundsForIme() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean hasColorSplitFeature() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerKeyEventInterceptor(String interceptorFingerPrint, IOplusKeyEventObserver observer, Map configs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(interceptorFingerPrint);
                    _data.writeStrongInterface(observer);
                    _data.writeMap(configs);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterKeyEventInterceptor(String interceptorFingerPrint) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(interceptorFingerPrint);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public OplusGlobalDragAndDropRUSConfig getGlobalDragAndDropConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    OplusGlobalDragAndDropRUSConfig _result = (OplusGlobalDragAndDropRUSConfig) _reply.readTypedObject(OplusGlobalDragAndDropRUSConfig.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setGlobalDragAndDropConfig(OplusGlobalDragAndDropRUSConfig config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerMirageWindowObserver(IOplusMirageWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterMirageWindowObserver(IOplusMirageWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerMirageDisplayObserver(IOplusMirageDisplayObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterMirageDisplayObserver(IOplusMirageDisplayObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int createMirageDisplay(Surface surface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(surface, 0);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Bundle getTaskInfo(ComponentName name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(name, 0);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void startMirageWindowModeWithName(ComponentName cpnName, int taskId, int flags, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(cpnName, 0);
                    _data.writeInt(taskId);
                    _data.writeInt(flags);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int startMirageWindowMode(Intent intent, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isMirageWindowShow() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void stopMirageWindowModeOld() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void stopMirageWindowMode(Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setMirageDisplaySurfaceById(int displyId, Surface surface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displyId);
                    _data.writeTypedObject(surface, 0);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setMirageDisplaySurfaceByMode(int mode, Surface surface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeTypedObject(surface, 0);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int getMirageDisplayCastMode(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void expandToFullScreen() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setMirageWindowSilent(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isSupportMirageWindowMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public OplusMirageWindowInfo getMirageWindowInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                    OplusMirageWindowInfo _result = (OplusMirageWindowInfo) _reply.readTypedObject(OplusMirageWindowInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean updateMirageWindowCastFlag(int castFlag, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(castFlag);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean updatePrivacyProtectionList(List<String> name, boolean append) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStringList(name);
                    _data.writeBoolean(append);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean updatePrivacyProtectionListWithBundle(List<String> name, boolean append, boolean isDefault, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStringList(name);
                    _data.writeBoolean(append);
                    _data.writeBoolean(isDefault);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public IOplusMirageWindowSession createMirageWindowSession(IOplusMirageSessionCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                    IOplusMirageWindowSession _result = IOplusMirageWindowSession.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int getGetDisplayIdForPackageName(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(112, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void feedbackUserSelection(int eventId, int selection, Bundle extension) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(eventId);
                    _data.writeInt(selection);
                    _data.writeTypedObject(extension, 0);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean updateCarModeMultiLaunchWhiteList(String list) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(list);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean rebindDisplayIfNeeded(int castDisplayId, int mirageDisplayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(castDisplayId);
                    _data.writeInt(mirageDisplayId);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerConfineModeObserver(IOplusConfineModeObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterConfineModeObserver(IOplusConfineModeObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public String readNodeFile(int nodeFlag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(nodeFlag);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public String readNodeFileByDevice(int deviceId, int nodeFlag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(nodeFlag);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean writeNodeFile(int nodeFlag, String info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(nodeFlag);
                    _data.writeString(info);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean writeNodeFileByDevice(int deviceId, int nodeFlag, String info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(nodeFlag);
                    _data.writeString(info);
                    this.mRemote.transact(121, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isTouchNodeSupport(int deviceId, int nodeFlag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(nodeFlag);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean writeNodeFileFromBt(int deviceId, int nodeFlag, String info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(nodeFlag);
                    _data.writeString(info);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void writeNodeFileOneWay(int deviceId, int nodeFlag, String info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(nodeFlag);
                    _data.writeString(info);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean notifyTouchNodeChange(int clientFlag, long time, int deviceId, int nodeFlag, int data, String info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(clientFlag);
                    _data.writeLong(time);
                    _data.writeInt(deviceId);
                    _data.writeInt(nodeFlag);
                    _data.writeInt(data);
                    _data.writeString(info);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerEventCallback(IOplusTouchNodeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterEventCallback(IOplusTouchNodeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void clientTransactionComplete(IBinder token, int seq) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(seq);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void updateUntrustedTouchConfig(String configData, boolean isRus) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(configData);
                    _data.writeBoolean(isRus);
                    this.mRemote.transact(129, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public String getAppThemeVersion(String pkgName, boolean change) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeBoolean(change);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean lockRotationInGame(int state, String[] packages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(state);
                    _data.writeStringArray(packages);
                    this.mRemote.transact(131, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int startCompactWindow() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int exitCompactWindow() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isCurrentAppSupportCompactMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(134, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int moveCompactWindowToLeft() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int moveCompactWindowToRight() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerCompactWindowObserver(IOplusCompactWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterCompactWindowObserver(IOplusCompactWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Map getPWAppInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(139, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean onProtocolUpdated(String content) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(content);
                    this.mRemote.transact(140, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int getFocusMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(141, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Rect getFocusBounds(boolean isPrimary) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeBoolean(isPrimary);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public ComponentName getFocusComponent(boolean isPrimary) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeBoolean(isPrimary);
                    this.mRemote.transact(143, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Point getRealSize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                    Point _result = (Point) _reply.readTypedObject(Point.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Bundle callMethod(String method, String packageName, int param1, boolean param2, String param3, Bundle object) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(method);
                    _data.writeString(packageName);
                    _data.writeInt(param1);
                    _data.writeBoolean(param2);
                    _data.writeString(param3);
                    _data.writeTypedObject(object, 0);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Bundle invokeSync(String packageName, String method, String params, Bundle objects) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(method);
                    _data.writeString(params);
                    _data.writeTypedObject(objects, 0);
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean addBracketWindowConfigChangedListener(IOplusBracketModeChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean removeBracketWindowConfigChangedListener(IOplusBracketModeChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isNeedDisableWindowLayoutInfo(ComponentName componentName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(componentName, 0);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void bindQuickReplyService(IQuickReplyCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void unbindQuickReplyService() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean sendMessage(PendingIntent weChatIntent, String message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(weChatIntent, 0);
                    _data.writeString(message);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean shouldInterceptBackKeyForMultiSearch(IBinder activityToken, boolean down) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    _data.writeBoolean(down);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public IOplusMultiSearchManagerSession getMultiSearchSession() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                    IOplusMultiSearchManagerSession _result = IOplusMultiSearchManagerSession.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public SurfaceControl takeScreenshot(WindowContainerToken windowContainerToken, SurfaceControl outSurfaceControl) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(windowContainerToken, 0);
                    _data.writeTypedObject(outSurfaceControl, 0);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                    SurfaceControl _result = (SurfaceControl) _reply.readTypedObject(SurfaceControl.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public IOplusZoomTaskController getZoomTaskController() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(156, _data, _reply, 0);
                    _reply.readException();
                    IOplusZoomTaskController _result = IOplusZoomTaskController.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int getRenderThreadTid(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(157, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setInputConsumerEnabled(boolean enabled, IRecentsAnimationController controller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    _data.writeStrongInterface(controller);
                    this.mRemote.transact(158, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void adjustWindowFrameForZoom(WindowManager.LayoutParams attrs, int windowingMode, Rect outDisplayFrame, Rect outParentFrame) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(attrs, 0);
                    _data.writeInt(windowingMode);
                    _data.writeTypedObject(outDisplayFrame, 0);
                    _data.writeTypedObject(outParentFrame, 0);
                    this.mRemote.transact(159, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        outDisplayFrame.readFromParcel(_reply);
                    }
                    if (_reply.readInt() != 0) {
                        outParentFrame.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isZoomSupportMultiWindow(String packageName, ComponentName componentName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeTypedObject(componentName, 0);
                    this.mRemote.transact(160, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void notifyUiSwitched(String uiInfo, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(uiInfo);
                    _data.writeInt(status);
                    this.mRemote.transact(161, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void pauseInRecentsAnim(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(Stub.TRANSACTION_pauseInRecentsAnim, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<String> getPauseInRecentsAnimPkgList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(163, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerPuttObserver(IPuttObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(164, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterPuttObserver(IPuttObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(165, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerPuttEventObserver(IPuttEventObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(166, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterPuttEventObserver(IPuttEventObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(167, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean stopPutt(String puttHash, int action, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(puttHash);
                    _data.writeInt(action);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(168, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean startPutt(PuttParams params) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    this.mRemote.transact(169, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<OplusPuttEnterInfo> getEnterPuttAppInfos() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(170, _data, _reply, 0);
                    _reply.readException();
                    List<OplusPuttEnterInfo> _result = _reply.createTypedArrayList(OplusPuttEnterInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean removePuttTask(int action, String pkg, int puttTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(action);
                    _data.writeString(pkg);
                    _data.writeInt(puttTaskId);
                    this.mRemote.transact(171, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isSupportPuttMode(int type, String target, int userId, String callPkg, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(target);
                    _data.writeInt(userId);
                    _data.writeString(callPkg);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(172, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerFlexibleWindowObserver(IFlexibleWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(173, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterFlexibleWindowObserver(IFlexibleWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(174, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Bundle calculateFlexibleWindowBounds(Intent intent, int appOrientation, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(appOrientation);
                    _data.writeInt(displayId);
                    this.mRemote.transact(175, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isInPocketStudio(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(176, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isInPocketStudioForStandard(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(177, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Map getPocketStudioTaskRegion(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(178, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setMinimizedPocketStudio(boolean minimized, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeBoolean(minimized);
                    _data.writeInt(displayId);
                    this.mRemote.transact(179, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isMinimizedPocketStudio(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(180, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setFlexibleFrame(int taskId, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(181, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setIsInFocusAnimating(boolean isInFocusAnimating) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeBoolean(isInFocusAnimating);
                    this.mRemote.transact(182, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setEmbeddedContainerTask(int embeddedTaskId, int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(embeddedTaskId);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(183, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void removeEmbeddedContainerTask(int embeddedTaskId, int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(embeddedTaskId);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(184, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void exitFlexibleEmbeddedTask(int embeddedTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(embeddedTaskId);
                    this.mRemote.transact(185, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setFlexibleTaskEmbedding(int taskId, boolean state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeBoolean(state);
                    this.mRemote.transact(186, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void resetFlexibleTask(int embeddedTaskId, boolean needResize, boolean doAnimation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(embeddedTaskId);
                    _data.writeBoolean(needResize);
                    _data.writeBoolean(doAnimation);
                    this.mRemote.transact(187, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void clearEmbeddedContainerTask(int[] embeddedTaskIdList, int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeIntArray(embeddedTaskIdList);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(188, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<ActivityManager.RecentTaskInfo> getRecentEmbeddedTasksForContainer(int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(189, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RecentTaskInfo> _result = _reply.createTypedArrayList(ActivityManager.RecentTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void startActivityInTask(Intent intent, int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(taskId);
                    this.mRemote.transact(190, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int startAnyActivity(Intent intent, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(191, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean startFlexibleWindowForRecentTasks(int taskId, Rect rect) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(rect, 0);
                    this.mRemote.transact(192, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isClickAtPocketStudioArea(int displayId, int rowX, int rowY) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(rowX);
                    _data.writeInt(rowY);
                    this.mRemote.transact(193, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<Rect> calculateCanvasLayoutRect(List<Intent> intentList, int focusIndex, int layoutOrientation, boolean panoramaMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedList(intentList, 0);
                    _data.writeInt(focusIndex);
                    _data.writeInt(layoutOrientation);
                    _data.writeBoolean(panoramaMode);
                    this.mRemote.transact(194, _data, _reply, 0);
                    _reply.readException();
                    List<Rect> _result = _reply.createTypedArrayList(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<Rect> calculateReplaceCanvasLayoutRect(List<Intent> intentList, int focusIndex, int replace, int displayId, boolean panoramaMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedList(intentList, 0);
                    _data.writeInt(focusIndex);
                    _data.writeInt(replace);
                    _data.writeInt(displayId);
                    _data.writeBoolean(panoramaMode);
                    this.mRemote.transact(195, _data, _reply, 0);
                    _reply.readException();
                    List<Rect> _result = _reply.createTypedArrayList(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean notifyMinimizedReady(int taskId, Bundle bundle, IMinimizedCallback callback, IRecentsAnimationController recentsController) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeStrongInterface(callback);
                    _data.writeStrongInterface(recentsController);
                    this.mRemote.transact(196, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isInAppInnerSplitScreen(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(197, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void notifyEmbeddedTasksChangeFocus(boolean isStateSteady, int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeBoolean(isStateSteady);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(198, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void notifyFlexibleSplitScreenStateChanged(String event, Bundle bundle, int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(event);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(199, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void registerEmbeddedWindowContainerCallback(IEmbeddedWindowContainerCallback callback, int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(200, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void unregisterEmbeddedWindowContainerCallback(IEmbeddedWindowContainerCallback callback, int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(201, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void resetNoReparentTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(202, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Bundle getActivityConfigs(IBinder token, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeString(packageName);
                    this.mRemote.transact(203, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void adjustWindowFrame(WindowManager.LayoutParams attrs, int windowingMode, Rect outDisplayFrame, Rect outParentFrame) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(attrs, 0);
                    _data.writeInt(windowingMode);
                    _data.writeTypedObject(outDisplayFrame, 0);
                    _data.writeTypedObject(outParentFrame, 0);
                    this.mRemote.transact(204, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        outDisplayFrame.readFromParcel(_reply);
                    }
                    if (_reply.readInt() != 0) {
                        outParentFrame.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void updateRecordSurfaceViewState(IBinder token, boolean surfaceState, boolean attachedToWindow) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeBoolean(surfaceState);
                    _data.writeBoolean(attachedToWindow);
                    this.mRemote.transact(205, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void reportViewExtractResult(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(206, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void requestViewExtractData(IAssistDataReceiver receiver, Bundle receiverExtras, IBinder activityToken, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(receiver);
                    _data.writeTypedObject(receiverExtras, 0);
                    _data.writeStrongBinder(activityToken);
                    _data.writeInt(flags);
                    this.mRemote.transact(207, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void updateTaskVisibility(WindowContainerToken windowContainerToken, int containerTaskId, boolean visible, boolean skipBackToPrevTask, boolean force) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(windowContainerToken, 0);
                    _data.writeInt(containerTaskId);
                    _data.writeBoolean(visible);
                    _data.writeBoolean(skipBackToPrevTask);
                    _data.writeBoolean(force);
                    this.mRemote.transact(208, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean shouldSkipStartPocketStudio(List<Intent> intentList, Bundle canvasExtra) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedList(intentList, 0);
                    _data.writeTypedObject(canvasExtra, 0);
                    this.mRemote.transact(209, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int createVirtualDisplayDevice(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(210, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void releaseVirtualDisplayDevice(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(211, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void moveTaskToDisplay(int taskId, int displayId, boolean top) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(displayId);
                    _data.writeBoolean(top);
                    this.mRemote.transact(212, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean isFlexibleTaskEnabled(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(213, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean setFlexibleTaskEnabled(int displayId, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(214, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int startActivityFromRecentsForFlexible(int taskId, Bundle bOptions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(bOptions, 0);
                    this.mRemote.transact(215, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List getEmbeddedChildren(int containerTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(containerTaskId);
                    this.mRemote.transact(216, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public TaskSnapshot getEmbeddedChildrenSnapshot(int taskId, boolean isLowResolution, boolean takeSnapshotIfNeeded) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeBoolean(isLowResolution);
                    _data.writeBoolean(takeSnapshotIfNeeded);
                    this.mRemote.transact(217, _data, _reply, 0);
                    _reply.readException();
                    TaskSnapshot _result = (TaskSnapshot) _reply.readTypedObject(TaskSnapshot.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Rect adjustEndAbsForFlexibleMinimizeIfNeed(TransitionInfo.Change change) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(change, 0);
                    this.mRemote.transact(218, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Rect adjustEndAbsForFlexibleMinimize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(219, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public int getFlexibleMinimizedTaskId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    this.mRemote.transact(220, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void notifyFlexibleTaskEvent(int taskId, int event, Bundle extra) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(event);
                    _data.writeTypedObject(extra, 0);
                    this.mRemote.transact(221, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerZoomStateListener(IOplusZoomStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(222, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterZoomStateListener(IOplusZoomStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(223, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public List<ActivityManager.RunningTaskInfo> getVisibleTasks(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(224, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningTaskInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean registerTaskInfoChangeListener(IOplusTaskInfoChangeListener listener, int type, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(type);
                    _data.writeInt(displayId);
                    this.mRemote.transact(225, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean unregisterTaskInfoChangeListener(IOplusTaskInfoChangeListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(226, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public boolean toggleFlexibleWindow(String toType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeString(toType);
                    this.mRemote.transact(227, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void sendMirageEvents(int eventId, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(eventId);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(228, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void setMirageDisplayUserRotation(int displayId, int userRotation, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(userRotation);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(229, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public Rect getZoomBounds(boolean landApp, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeBoolean(landApp);
                    _data.writeInt(type);
                    this.mRemote.transact(230, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void updateLockTaskFeatures(int userId, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeInt(flags);
                    this.mRemote.transact(231, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void updateLockTaskPackages(int userId, String[] packages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeStringArray(packages);
                    this.mRemote.transact(232, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public TaskSnapshot getEmbeddedTaskSnapshot(Intent intent, WindowContainerToken windowContainerToken, boolean useCache, boolean updateCache) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(windowContainerToken, 0);
                    _data.writeBoolean(useCache);
                    _data.writeBoolean(updateCache);
                    this.mRemote.transact(233, _data, _reply, 0);
                    _reply.readException();
                    TaskSnapshot _result = (TaskSnapshot) _reply.readTypedObject(TaskSnapshot.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void registerFlexibleTaskListener(IFlexibleTaskListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(234, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void unregisterFlexibleTaskListener(IFlexibleTaskListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(235, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public void moveActivityTaskToBack(int taskId, boolean cancleAnim) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeBoolean(cancleAnim);
                    this.mRemote.transact(236, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusActivityTaskManager
            public String getTaskDescriptionLabel(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusActivityTaskManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(237, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 236;
        }
    }
}

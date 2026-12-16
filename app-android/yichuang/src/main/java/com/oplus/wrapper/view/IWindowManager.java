package com.oplus.wrapper.view;

import android.app.IApplicationThread;
import android.app.IAssistDataReceiver;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IRemoteCallback;
import android.os.RemoteException;
import android.view.ICrossWindowBlurEnabledListener;
import android.view.IDecorViewGestureListener;
import android.view.IDisplayChangeWindowController;
import android.view.IDisplayFoldListener;
import android.view.IDisplayWindowInsetsController;
import android.view.IDisplayWindowListener;
import android.view.IOnKeyguardExitResult;
import android.view.IPinnedTaskListener;
import android.view.IRotationWatcher;
import android.view.IScrollCaptureResponseListener;
import android.view.ISystemGestureExclusionListener;
import android.view.IWallpaperVisibilityListener;
import android.view.IWindow;
import android.view.IWindowManager;
import android.view.IWindowSession;
import android.view.IWindowSessionCallback;
import android.view.InsetsState;
import android.view.WindowContentFrameStats;
import android.view.displayhash.DisplayHash;
import android.view.displayhash.VerifiedDisplayHash;
import android.window.AddToSurfaceSyncGroupResult;
import android.window.IGlobalDragListener;
import android.window.IScreenRecordingCallback;
import android.window.ISurfaceSyncGroupCompletedListener;
import android.window.ITaskFpsCallback;
import android.window.ITrustedPresentationListener;
import android.window.InputTransferToken;
import android.window.ScreenCapture;
import android.window.TrustedPresentationThresholds;
import android.window.WindowContextInfo;
import com.android.internal.os.IResultReceiver;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.internal.policy.IKeyguardLockedStateListener;
import com.android.internal.policy.IShortcutService;
import com.oplus.wrapper.view.ISystemGestureExclusionListener;
import com.oplus.wrapper.view.IWindowManager;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IWindowManager {
    void clearForcedDisplayDensityForUser(int i, int i2) throws RemoteException;

    void createInputConsumer(IBinder iBinder, String str, int i, InputChannel inputChannel) throws RemoteException;

    boolean destroyInputConsumer(IBinder iBinder, int i) throws RemoteException;

    @Deprecated
    boolean destroyInputConsumer(String str, int i) throws RemoteException;

    int getBaseDisplayDensity(int i) throws RemoteException;

    void getBaseDisplaySize(int i, Point point) throws RemoteException;

    int getDockedStackSide() throws RemoteException;

    int getInitialDisplayDensity(int i) throws RemoteException;

    void getInitialDisplaySize(int i, Point point) throws RemoteException;

    void getStableInsets(int i, Rect rect) throws RemoteException;

    boolean hasNavigationBar(int i) throws RemoteException;

    boolean mirrorDisplay(int i, android.view.SurfaceControl surfaceControl) throws RemoteException;

    void registerSystemGestureExclusionListener(ISystemGestureExclusionListener iSystemGestureExclusionListener, int i) throws RemoteException;

    void removeRotationWatcher(IRotationWatcher iRotationWatcher) throws RemoteException;

    Bitmap screenshotWallpaper() throws RemoteException;

    void setForcedDisplayDensityForUser(int i, int i2, int i3) throws RemoteException;

    void setIgnoreOrientationRequest(int i, boolean z) throws RemoteException;

    void setNavBarVirtualKeyHapticFeedbackEnabled(boolean z) throws RemoteException;

    void setRecentsAppBehindSystemBars(boolean z) throws RemoteException;

    void setRecentsVisibility(boolean z) throws RemoteException;

    void unregisterSystemGestureExclusionListener(ISystemGestureExclusionListener iSystemGestureExclusionListener, int i) throws RemoteException;

    int watchRotation(IRotationWatcher iRotationWatcher, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IWindowManager {
        private final Map<android.view.ISystemGestureExclusionListener, ISystemGestureExclusionListener> mSystemGestureExclusionListenerMap = new ConcurrentHashMap();
        private final android.view.IWindowManager mIWindowManager = new AnonymousClass1();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.oplus.wrapper.view.IWindowManager$Stub$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public class AnonymousClass1 extends IWindowManager.Stub {
            AnonymousClass1() {
            }

            public void setGlobalDragListener(IGlobalDragListener listener) throws RemoteException {
            }

            public void freezeDisplayRotation(int displayId, int rotation, String caller) throws RemoteException {
            }

            public void freezeRotation(int rotation, String caller) throws RemoteException {
            }

            public void thawRotation(String caller) throws RemoteException {
            }

            public void thawDisplayRotation(int displayid, String caller) throws RemoteException {
            }

            public void requestImeKeyboardShortcuts(IResultReceiver receiver, int deviceId) throws RemoteException {
            }

            public WindowContextInfo attachWindowContextToDisplayArea(IApplicationThread appThread, IBinder clientToken, int type, int displayId, Bundle options) throws RemoteException {
                return null;
            }

            public WindowContextInfo attachWindowContextToWindowToken(IApplicationThread appThread, IBinder clientToken, IBinder token) throws RemoteException {
                return null;
            }

            public WindowContextInfo attachWindowContextToDisplayContent(IApplicationThread appThread, IBinder clientToken, int displayId) throws RemoteException {
                return null;
            }

            public void detachWindowContext(IBinder clientToken) throws RemoteException {
            }

            public boolean replaceContentOnDisplay(int displayId, android.view.SurfaceControl sc) throws RemoteException {
                return false;
            }

            public void registerTrustedPresentationListener(IBinder window, ITrustedPresentationListener listener, TrustedPresentationThresholds thresholds, int id) throws RemoteException {
            }

            public void unregisterTrustedPresentationListener(ITrustedPresentationListener listener, int id) throws RemoteException {
            }

            public boolean startViewServer(int i) throws RemoteException {
                return false;
            }

            public boolean stopViewServer() throws RemoteException {
                return false;
            }

            public boolean isViewServerRunning() throws RemoteException {
                return false;
            }

            public IWindowSession openSession(IWindowSessionCallback iWindowSessionCallback) throws RemoteException {
                return null;
            }

            public void getInitialDisplaySize(int i, Point point) throws RemoteException {
                Stub.this.getInitialDisplaySize(i, point);
            }

            public void getBaseDisplaySize(int displayId, Point size) throws RemoteException {
                Stub.this.getBaseDisplaySize(displayId, size);
            }

            public void setForcedDisplaySize(int i, int i1, int i2) throws RemoteException {
            }

            public void clearForcedDisplaySize(int i) throws RemoteException {
            }

            public int getInitialDisplayDensity(int displayId) throws RemoteException {
                return Stub.this.getInitialDisplayDensity(displayId);
            }

            public int getBaseDisplayDensity(int displayId) throws RemoteException {
                return Stub.this.getBaseDisplayDensity(displayId);
            }

            public void setForcedDisplayDensityForUser(int i, int i1, int i2) throws RemoteException {
                Stub.this.setForcedDisplayDensityForUser(i, i1, i2);
            }

            public void clearForcedDisplayDensityForUser(int i, int i1) throws RemoteException {
                Stub.this.clearForcedDisplayDensityForUser(i, i1);
            }

            public void setForcedDisplayScalingMode(int i, int i1) throws RemoteException {
            }

            public void setEventDispatching(boolean b) throws RemoteException {
            }

            public boolean isWindowToken(IBinder iBinder) throws RemoteException {
                return false;
            }

            public void addWindowToken(IBinder iBinder, int i, int i1, Bundle bundle) throws RemoteException {
            }

            public void removeWindowToken(IBinder iBinder, int i) throws RemoteException {
            }

            public void setDisplayChangeWindowController(IDisplayChangeWindowController controller) throws RemoteException {
            }

            public android.view.SurfaceControl addShellRoot(int i, IWindow iWindow, int i1) throws RemoteException {
                return null;
            }

            public void setShellRootAccessibilityWindow(int i, int i1, IWindow iWindow) throws RemoteException {
            }

            public void overridePendingAppTransitionMultiThumbFuture(android.view.IAppTransitionAnimationSpecsFuture iAppTransitionAnimationSpecsFuture, IRemoteCallback iRemoteCallback, boolean b, int i) throws RemoteException {
            }

            public void overridePendingAppTransitionRemote(android.view.RemoteAnimationAdapter remoteAnimationAdapter, int i) throws RemoteException {
            }

            public void endProlongedAnimations() throws RemoteException {
            }

            public void startFreezingScreen(int i, int i1) throws RemoteException {
            }

            public void stopFreezingScreen() throws RemoteException {
            }

            public void disableKeyguard(IBinder iBinder, String s, int i) throws RemoteException {
            }

            public void reenableKeyguard(IBinder iBinder, int i) throws RemoteException {
            }

            public void exitKeyguardSecurely(IOnKeyguardExitResult iOnKeyguardExitResult) throws RemoteException {
            }

            public boolean isKeyguardLocked() throws RemoteException {
                return false;
            }

            public boolean isKeyguardSecure(int i) throws RemoteException {
                return false;
            }

            public void dismissKeyguard(IKeyguardDismissCallback iKeyguardDismissCallback, CharSequence charSequence) throws RemoteException {
            }

            public void addKeyguardLockedStateListener(IKeyguardLockedStateListener iKeyguardLockedStateListener) throws RemoteException {
            }

            public void removeKeyguardLockedStateListener(IKeyguardLockedStateListener iKeyguardLockedStateListener) throws RemoteException {
            }

            public void setSwitchingUser(boolean b) throws RemoteException {
            }

            public void closeSystemDialogs(String s) throws RemoteException {
            }

            public float getAnimationScale(int i) throws RemoteException {
                return 0.0f;
            }

            public float[] getAnimationScales() throws RemoteException {
                return new float[0];
            }

            public void setAnimationScale(int i, float v) throws RemoteException {
            }

            public void setAnimationScales(float[] floats) throws RemoteException {
            }

            public float getCurrentAnimatorScale() throws RemoteException {
                return 0.0f;
            }

            public void setInTouchMode(boolean b, int displayId) throws RemoteException {
            }

            public void setInTouchModeOnAllDisplays(boolean inTouch) throws RemoteException {
            }

            public boolean isInTouchMode(int displayId) throws RemoteException {
                return false;
            }

            public void showStrictModeViolation(boolean b) throws RemoteException {
            }

            public void setStrictModeVisualIndicatorPreference(String s) throws RemoteException {
            }

            public void refreshScreenCaptureDisabled() throws RemoteException {
            }

            public int getDefaultDisplayRotation() throws RemoteException {
                return 0;
            }

            public int getDisplayUserRotation(int displayId) throws RemoteException {
                return 0;
            }

            public int watchRotation(final android.view.IRotationWatcher watcher, int displayId) throws RemoteException {
                Objects.requireNonNull(watcher);
                IRotationWatcher rotationWatcher = new IRotationWatcher() { // from class: com.oplus.wrapper.view.IWindowManager$Stub$1$$ExternalSyntheticLambda0
                    @Override // com.oplus.wrapper.view.IRotationWatcher
                    public final void onRotationChanged(int i) {
                        watcher.onRotationChanged(i);
                    }
                };
                return Stub.this.watchRotation(rotationWatcher, displayId);
            }

            public void removeRotationWatcher(android.view.IRotationWatcher iRotationWatcher) throws RemoteException {
            }

            public int registerProposedRotationListener(IBinder contextToken, android.view.IRotationWatcher listener) throws RemoteException {
                return 0;
            }

            public int getPreferredOptionsPanelGravity(int i) throws RemoteException {
                return 0;
            }

            public boolean isRotationFrozen() throws RemoteException {
                return false;
            }

            public boolean isDisplayRotationFrozen(int i) throws RemoteException {
                return false;
            }

            public void setFixedToUserRotation(int i, int i1) throws RemoteException {
            }

            public void setIgnoreOrientationRequest(int i, boolean b) throws RemoteException {
                Stub.this.setIgnoreOrientationRequest(i, b);
            }

            public Bitmap screenshotWallpaper() throws RemoteException {
                return Stub.this.screenshotWallpaper();
            }

            public android.view.SurfaceControl mirrorWallpaperSurface(int i) throws RemoteException {
                return null;
            }

            public boolean registerWallpaperVisibilityListener(IWallpaperVisibilityListener iWallpaperVisibilityListener, int i) throws RemoteException {
                return false;
            }

            public void unregisterWallpaperVisibilityListener(IWallpaperVisibilityListener iWallpaperVisibilityListener, int i) throws RemoteException {
            }

            public void registerSystemGestureExclusionListener(android.view.ISystemGestureExclusionListener iSystemGestureExclusionListener, int i) throws RemoteException {
                ISystemGestureExclusionListener oplusListener = (ISystemGestureExclusionListener) Stub.this.mSystemGestureExclusionListenerMap.computeIfAbsent(iSystemGestureExclusionListener, new Function() { // from class: com.oplus.wrapper.view.IWindowManager$Stub$1$$ExternalSyntheticLambda1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        ISystemGestureExclusionListener lambda$registerSystemGestureExclusionListener$0;
                        lambda$registerSystemGestureExclusionListener$0 = IWindowManager.Stub.AnonymousClass1.this.lambda$registerSystemGestureExclusionListener$0((android.view.ISystemGestureExclusionListener) obj);
                        return lambda$registerSystemGestureExclusionListener$0;
                    }
                });
                Stub.this.registerSystemGestureExclusionListener(oplusListener, i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ ISystemGestureExclusionListener lambda$registerSystemGestureExclusionListener$0(final android.view.ISystemGestureExclusionListener listener) {
                return new ISystemGestureExclusionListener.Stub() { // from class: com.oplus.wrapper.view.IWindowManager.Stub.1.1
                    @Override // com.oplus.wrapper.view.ISystemGestureExclusionListener
                    public void onSystemGestureExclusionChanged(int displayId, Region systemGestureExclusion, Region systemGestureExclusionUnrestricted) throws RemoteException {
                        listener.onSystemGestureExclusionChanged(displayId, systemGestureExclusion, systemGestureExclusionUnrestricted);
                    }
                };
            }

            public void unregisterSystemGestureExclusionListener(android.view.ISystemGestureExclusionListener iSystemGestureExclusionListener, int i) throws RemoteException {
                ISystemGestureExclusionListener oplusListener = (ISystemGestureExclusionListener) Stub.this.mSystemGestureExclusionListenerMap.computeIfAbsent(iSystemGestureExclusionListener, new Function() { // from class: com.oplus.wrapper.view.IWindowManager$Stub$1$$ExternalSyntheticLambda2
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        ISystemGestureExclusionListener lambda$unregisterSystemGestureExclusionListener$1;
                        lambda$unregisterSystemGestureExclusionListener$1 = IWindowManager.Stub.AnonymousClass1.this.lambda$unregisterSystemGestureExclusionListener$1((android.view.ISystemGestureExclusionListener) obj);
                        return lambda$unregisterSystemGestureExclusionListener$1;
                    }
                });
                Stub.this.unregisterSystemGestureExclusionListener(oplusListener, i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ ISystemGestureExclusionListener lambda$unregisterSystemGestureExclusionListener$1(final android.view.ISystemGestureExclusionListener listener) {
                return new ISystemGestureExclusionListener.Stub() { // from class: com.oplus.wrapper.view.IWindowManager.Stub.1.2
                    @Override // com.oplus.wrapper.view.ISystemGestureExclusionListener
                    public void onSystemGestureExclusionChanged(int displayId, Region systemGestureExclusion, Region systemGestureExclusionUnrestricted) throws RemoteException {
                        listener.onSystemGestureExclusionChanged(displayId, systemGestureExclusion, systemGestureExclusionUnrestricted);
                    }
                };
            }

            public boolean requestAssistScreenshot(IAssistDataReceiver iAssistDataReceiver) throws RemoteException {
                return false;
            }

            public void hideTransientBars(int i) throws RemoteException {
            }

            public void setRecentsVisibility(boolean b) throws RemoteException {
                Stub.this.setRecentsVisibility(b);
            }

            public void updateStaticPrivacyIndicatorBounds(int i, Rect[] rects) throws RemoteException {
            }

            public void setNavBarVirtualKeyHapticFeedbackEnabled(boolean b) throws RemoteException {
                Stub.this.setNavBarVirtualKeyHapticFeedbackEnabled(b);
            }

            public boolean hasNavigationBar(int displayId) throws RemoteException {
                return Stub.this.hasNavigationBar(displayId);
            }

            public void lockNow(Bundle bundle) throws RemoteException {
            }

            public boolean isSafeModeEnabled() throws RemoteException {
                return false;
            }

            public boolean clearWindowContentFrameStats(IBinder iBinder) throws RemoteException {
                return false;
            }

            public WindowContentFrameStats getWindowContentFrameStats(IBinder iBinder) throws RemoteException {
                return null;
            }

            public int getDockedStackSide() throws RemoteException {
                return Stub.this.getDockedStackSide();
            }

            public void registerPinnedTaskListener(int i, IPinnedTaskListener iPinnedTaskListener) throws RemoteException {
            }

            public void requestAppKeyboardShortcuts(IResultReceiver iResultReceiver, int i) throws RemoteException {
            }

            public void getStableInsets(int i, Rect rect) throws RemoteException {
                Stub.this.getStableInsets(i, rect);
            }

            public void registerShortcutKey(long l, IShortcutService iShortcutService) throws RemoteException {
            }

            public void createInputConsumer(IBinder iBinder, String s, int i, android.view.InputChannel inputChannel) throws RemoteException {
                Stub.this.createInputConsumer(iBinder, s, i, new InputChannel(inputChannel));
            }

            public boolean destroyInputConsumer(IBinder b, int i) throws RemoteException {
                return Stub.this.destroyInputConsumer(b, i);
            }

            public Region getCurrentImeTouchRegion() throws RemoteException {
                return null;
            }

            public void registerDisplayFoldListener(IDisplayFoldListener iDisplayFoldListener) throws RemoteException {
            }

            public void unregisterDisplayFoldListener(IDisplayFoldListener iDisplayFoldListener) throws RemoteException {
            }

            public int[] registerDisplayWindowListener(IDisplayWindowListener iDisplayWindowListener) throws RemoteException {
                return new int[0];
            }

            public void unregisterDisplayWindowListener(IDisplayWindowListener iDisplayWindowListener) throws RemoteException {
            }

            public void startWindowTrace() throws RemoteException {
            }

            public void stopWindowTrace() throws RemoteException {
            }

            public void saveWindowTraceToFile() throws RemoteException {
            }

            public void startTransitionTrace() throws RemoteException {
            }

            public void stopTransitionTrace() throws RemoteException {
            }

            public boolean isWindowTraceEnabled() throws RemoteException {
                return false;
            }

            public boolean isTransitionTraceEnabled() throws RemoteException {
                return false;
            }

            public int getWindowingMode(int i) throws RemoteException {
                return 0;
            }

            public void setWindowingMode(int i, int i1) throws RemoteException {
            }

            public int getRemoveContentMode(int i) throws RemoteException {
                return 0;
            }

            public void setRemoveContentMode(int i, int i1) throws RemoteException {
            }

            public boolean shouldShowWithInsecureKeyguard(int i) throws RemoteException {
                return false;
            }

            public void setShouldShowWithInsecureKeyguard(int i, boolean b) throws RemoteException {
            }

            public boolean shouldShowSystemDecors(int i) throws RemoteException {
                return false;
            }

            public void setShouldShowSystemDecors(int i, boolean b) throws RemoteException {
            }

            public int getDisplayImePolicy(int i) throws RemoteException {
                return 0;
            }

            public void setDisplayImePolicy(int i, int i1) throws RemoteException {
            }

            public void syncInputTransactions(boolean b) throws RemoteException {
            }

            public boolean isLayerTracing() throws RemoteException {
                return false;
            }

            public void setLayerTracing(boolean b) throws RemoteException {
            }

            public boolean mirrorDisplay(int i, android.view.SurfaceControl surfaceControl) throws RemoteException {
                return Stub.this.mirrorDisplay(i, surfaceControl);
            }

            public void setDisplayWindowInsetsController(int i, IDisplayWindowInsetsController iDisplayWindowInsetsController) throws RemoteException {
            }

            public void updateDisplayWindowRequestedVisibleTypes(int displayId, int requestedVisibleTypes) throws RemoteException {
            }

            public boolean getWindowInsets(int displayId, IBinder token, InsetsState insetsState) throws RemoteException {
                return false;
            }

            public List<android.view.DisplayInfo> getPossibleDisplayInfo(int displayId) throws RemoteException {
                return null;
            }

            public int getDisplayIdByUniqueId(String uniqueId) throws RemoteException {
                return -1;
            }

            public void showGlobalActions() throws RemoteException {
            }

            public void setLayerTracingFlags(int i) throws RemoteException {
            }

            public void setActiveTransactionTracing(boolean active) throws RemoteException {
            }

            public void requestScrollCapture(int i, IBinder iBinder, int i1, IScrollCaptureResponseListener iScrollCaptureResponseListener) throws RemoteException {
            }

            public void holdLock(IBinder iBinder, int i) throws RemoteException {
            }

            public String[] getSupportedDisplayHashAlgorithms() throws RemoteException {
                return new String[0];
            }

            public VerifiedDisplayHash verifyDisplayHash(DisplayHash displayHash) throws RemoteException {
                return null;
            }

            public void setDisplayHashThrottlingEnabled(boolean b) throws RemoteException {
            }

            public boolean registerCrossWindowBlurEnabledListener(ICrossWindowBlurEnabledListener iCrossWindowBlurEnabledListener) throws RemoteException {
                return false;
            }

            public void unregisterCrossWindowBlurEnabledListener(ICrossWindowBlurEnabledListener iCrossWindowBlurEnabledListener) throws RemoteException {
            }

            public boolean isTaskSnapshotSupported() throws RemoteException {
                return false;
            }

            public int getImeDisplayId() throws RemoteException {
                return 0;
            }

            public void setTaskSnapshotEnabled(boolean b) throws RemoteException {
            }

            public void registerTaskFpsCallback(int i, ITaskFpsCallback iTaskFpsCallback) throws RemoteException {
            }

            public void unregisterTaskFpsCallback(ITaskFpsCallback iTaskFpsCallback) throws RemoteException {
            }

            public Bitmap snapshotTaskForRecents(int i) throws RemoteException {
                return null;
            }

            public void setRecentsAppBehindSystemBars(boolean b) throws RemoteException {
                Stub.this.setRecentsAppBehindSystemBars(b);
            }

            public int getLetterboxBackgroundColorInArgb() {
                return -1;
            }

            public boolean isLetterboxBackgroundMultiColored() {
                return false;
            }

            public void captureDisplay(int displayId, ScreenCapture.CaptureArgs captureArgs, ScreenCapture.ScreenCaptureListener listener) {
            }

            public boolean isGlobalKey(int keyCode) throws RemoteException {
                return false;
            }

            public boolean addToSurfaceSyncGroup(IBinder syncGroupToken, boolean parentSyncGroupMerge, ISurfaceSyncGroupCompletedListener completedListener, AddToSurfaceSyncGroupResult addToSurfaceSyncGroupResult) {
                return false;
            }

            public void markSurfaceSyncGroupReady(IBinder syncGroupToken) {
            }

            public List<ComponentName> notifyScreenshotListeners(int displayId) {
                return null;
            }

            public void registerDecorViewGestureListener(IDecorViewGestureListener listener, int displayId) {
            }

            public void unregisterDecorViewGestureListener(IDecorViewGestureListener listener, int displayId) {
            }

            public boolean registerScreenRecordingCallback(IScreenRecordingCallback callback) throws RemoteException {
                return false;
            }

            public void unregisterScreenRecordingCallback(IScreenRecordingCallback callback) {
            }

            public boolean transferTouchGesture(InputTransferToken transferFromToken, InputTransferToken transferToToken) {
                return false;
            }
        }

        public static IWindowManager asInterface(IBinder obj) {
            return new Proxy(IWindowManager.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mIWindowManager.asBinder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class Proxy implements IWindowManager {
            private static Map<IRotationWatcher, android.view.IRotationWatcher> sRotationWatcherMap = new ConcurrentHashMap();
            private final android.view.IWindowManager mIWindowManager;
            private final Map<ISystemGestureExclusionListener, android.view.ISystemGestureExclusionListener> mSystemGestureExclusionListenerMap = new ConcurrentHashMap();

            Proxy(android.view.IWindowManager iWindowManager) {
                this.mIWindowManager = iWindowManager;
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public int getDockedStackSide() throws RemoteException {
                return this.mIWindowManager.getDockedStackSide();
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public int getInitialDisplayDensity(int displayId) throws RemoteException {
                return this.mIWindowManager.getInitialDisplayDensity(displayId);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public boolean hasNavigationBar(int displayId) throws RemoteException {
                return this.mIWindowManager.hasNavigationBar(displayId);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public int watchRotation(IRotationWatcher watcher, int displayId) throws RemoteException {
                android.view.IRotationWatcher rotationWatcher = sRotationWatcherMap.computeIfAbsent(watcher, new Function() { // from class: com.oplus.wrapper.view.IWindowManager$Stub$Proxy$$ExternalSyntheticLambda2
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        android.view.IRotationWatcher lambda$watchRotation$0;
                        lambda$watchRotation$0 = IWindowManager.Stub.Proxy.this.lambda$watchRotation$0((IRotationWatcher) obj);
                        return lambda$watchRotation$0;
                    }
                });
                return this.mIWindowManager.watchRotation(rotationWatcher, displayId);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ android.view.IRotationWatcher lambda$watchRotation$0(final IRotationWatcher observer) {
                return new IRotationWatcher.Stub() { // from class: com.oplus.wrapper.view.IWindowManager.Stub.Proxy.1
                    public void onRotationChanged(int rotation) throws RemoteException {
                        observer.onRotationChanged(rotation);
                    }
                };
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void removeRotationWatcher(IRotationWatcher watcher) throws RemoteException {
                android.view.IRotationWatcher rotationWatcher = sRotationWatcherMap.get(watcher);
                if (rotationWatcher == null) {
                    return;
                }
                sRotationWatcherMap.remove(watcher);
                this.mIWindowManager.removeRotationWatcher(rotationWatcher);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void setForcedDisplayDensityForUser(int displayId, int density, int userId) throws RemoteException {
                this.mIWindowManager.setForcedDisplayDensityForUser(displayId, density, userId);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public int getBaseDisplayDensity(int displayId) throws RemoteException {
                return this.mIWindowManager.getBaseDisplayDensity(displayId);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void getBaseDisplaySize(int displayId, Point size) throws RemoteException {
                this.mIWindowManager.getBaseDisplaySize(displayId, size);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void setIgnoreOrientationRequest(int displayId, boolean ignoreOrientationRequest) throws RemoteException {
                this.mIWindowManager.setIgnoreOrientationRequest(displayId, ignoreOrientationRequest);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void getStableInsets(int displayId, Rect outInsets) throws RemoteException {
                this.mIWindowManager.getStableInsets(displayId, outInsets);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void setNavBarVirtualKeyHapticFeedbackEnabled(boolean enabled) throws RemoteException {
                this.mIWindowManager.setNavBarVirtualKeyHapticFeedbackEnabled(enabled);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void setRecentsVisibility(boolean visible) throws RemoteException {
                this.mIWindowManager.setRecentsVisibility(visible);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public boolean mirrorDisplay(int displayId, android.view.SurfaceControl outSurfaceControl) throws RemoteException {
                return this.mIWindowManager.mirrorDisplay(displayId, outSurfaceControl);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void registerSystemGestureExclusionListener(ISystemGestureExclusionListener listener, int displayId) throws RemoteException {
                android.view.ISystemGestureExclusionListener iListener = this.mSystemGestureExclusionListenerMap.computeIfAbsent(listener, new Function() { // from class: com.oplus.wrapper.view.IWindowManager$Stub$Proxy$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        android.view.ISystemGestureExclusionListener lambda$registerSystemGestureExclusionListener$1;
                        lambda$registerSystemGestureExclusionListener$1 = IWindowManager.Stub.Proxy.this.lambda$registerSystemGestureExclusionListener$1((ISystemGestureExclusionListener) obj);
                        return lambda$registerSystemGestureExclusionListener$1;
                    }
                });
                this.mIWindowManager.registerSystemGestureExclusionListener(iListener, displayId);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ android.view.ISystemGestureExclusionListener lambda$registerSystemGestureExclusionListener$1(final ISystemGestureExclusionListener exclusionListener) {
                return new ISystemGestureExclusionListener.Stub() { // from class: com.oplus.wrapper.view.IWindowManager.Stub.Proxy.2
                    public void onSystemGestureExclusionChanged(int i, Region region, Region region1) throws RemoteException {
                        exclusionListener.onSystemGestureExclusionChanged(i, region, region1);
                    }
                };
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void unregisterSystemGestureExclusionListener(ISystemGestureExclusionListener listener, int displayId) throws RemoteException {
                android.view.ISystemGestureExclusionListener iListener = this.mSystemGestureExclusionListenerMap.computeIfAbsent(listener, new Function() { // from class: com.oplus.wrapper.view.IWindowManager$Stub$Proxy$$ExternalSyntheticLambda1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        android.view.ISystemGestureExclusionListener lambda$unregisterSystemGestureExclusionListener$2;
                        lambda$unregisterSystemGestureExclusionListener$2 = IWindowManager.Stub.Proxy.this.lambda$unregisterSystemGestureExclusionListener$2((ISystemGestureExclusionListener) obj);
                        return lambda$unregisterSystemGestureExclusionListener$2;
                    }
                });
                this.mIWindowManager.unregisterSystemGestureExclusionListener(iListener, displayId);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ android.view.ISystemGestureExclusionListener lambda$unregisterSystemGestureExclusionListener$2(final ISystemGestureExclusionListener exclusionListener) {
                return new ISystemGestureExclusionListener.Stub() { // from class: com.oplus.wrapper.view.IWindowManager.Stub.Proxy.3
                    public void onSystemGestureExclusionChanged(int i, Region region, Region region1) throws RemoteException {
                        exclusionListener.onSystemGestureExclusionChanged(i, region, region1);
                    }
                };
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void setRecentsAppBehindSystemBars(boolean behindSystemBars) throws RemoteException {
                this.mIWindowManager.setRecentsAppBehindSystemBars(behindSystemBars);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public boolean destroyInputConsumer(String name, int displayId) throws RemoteException {
                return false;
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public boolean destroyInputConsumer(IBinder binder, int displayId) throws RemoteException {
                return this.mIWindowManager.destroyInputConsumer(binder, displayId);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void createInputConsumer(IBinder token, String name, int displayId, InputChannel inputChannel) throws RemoteException {
                this.mIWindowManager.createInputConsumer(token, name, displayId, inputChannel.getInputChannel());
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void clearForcedDisplayDensityForUser(int displayId, int userId) throws RemoteException {
                this.mIWindowManager.clearForcedDisplayDensityForUser(displayId, userId);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public void getInitialDisplaySize(int displayId, Point size) throws RemoteException {
                this.mIWindowManager.getInitialDisplaySize(displayId, size);
            }

            @Override // com.oplus.wrapper.view.IWindowManager
            public Bitmap screenshotWallpaper() throws RemoteException {
                return this.mIWindowManager.screenshotWallpaper();
            }
        }
    }
}

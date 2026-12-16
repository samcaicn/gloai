package com.oplus.wrapper.view;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.IRecentsAnimationController;
import android.view.IRecentsAnimationRunner;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.WindowAnimationState;
import com.android.internal.os.IResultReceiver;
import com.oplus.wrapper.os.IResultReceiver;
import com.oplus.wrapper.view.IRecentsAnimationController;
import com.oplus.wrapper.window.IRemoteTransitionFinishedCallback;
import com.oplus.wrapper.window.PictureInPictureSurfaceTransaction;
import com.oplus.wrapper.window.TaskSnapshot;
import com.oplus.wrapper.window.WindowContainerTransaction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IRecentsAnimationRunner {
    void notifyInterceptKeyEvent(android.view.KeyEvent keyEvent) throws RemoteException;

    void onAnimationCanceled(int[] iArr, TaskSnapshot[] taskSnapshotArr) throws RemoteException;

    @Deprecated
    void onAnimationStart(IRecentsAnimationController iRecentsAnimationController, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, Rect rect, Rect rect2) throws RemoteException;

    void onAnimationStart(IRecentsAnimationController iRecentsAnimationController, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, Rect rect, Rect rect2, Bundle bundle) throws RemoteException;

    void onTasksAppeared(RemoteAnimationTarget[] remoteAnimationTargetArr) throws RemoteException;

    void onTasksAppearedCallback(RemoteAnimationTarget[] remoteAnimationTargetArr, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IRecentsAnimationRunner {
        private final android.view.IRecentsAnimationRunner mTarget = new IRecentsAnimationRunner.Stub() { // from class: com.oplus.wrapper.view.IRecentsAnimationRunner.Stub.1
            public void onAnimationCanceled(int[] ints, android.window.TaskSnapshot[] taskSnapshots) throws RemoteException {
                Stub.this.onAnimationCanceled(ints, TaskSnapshot.getWrapperTaskSnapshots(taskSnapshots));
            }

            public void onAnimationStart(final android.view.IRecentsAnimationController iRecentsAnimationController, android.view.RemoteAnimationTarget[] remoteAnimationTargets, android.view.RemoteAnimationTarget[] remoteAnimationTargets1, Rect rect, Rect rect1, Bundle extras) throws RemoteException {
                IRecentsAnimationController wrapperController = null;
                if (iRecentsAnimationController != null) {
                    wrapperController = new IRecentsAnimationController.Stub() { // from class: com.oplus.wrapper.view.IRecentsAnimationRunner.Stub.1.1
                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void animateNavigationBarToApp(long duration) throws RemoteException {
                            iRecentsAnimationController.animateNavigationBarToApp(duration);
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void cleanupScreenshot() throws RemoteException {
                            iRecentsAnimationController.cleanupScreenshot();
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void detachNavigationBarFromApp(boolean moveHomeToTop) throws RemoteException {
                            iRecentsAnimationController.detachNavigationBarFromApp(moveHomeToTop);
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void finish(boolean moveHomeToTop, boolean sendUserLeaveHint, final IResultReceiver finishCb) throws RemoteException {
                            com.android.internal.os.IResultReceiver resultReceiver = null;
                            if (finishCb != null) {
                                resultReceiver = new IResultReceiver.Stub() { // from class: com.oplus.wrapper.view.IRecentsAnimationRunner.Stub.1.1.1
                                    public void send(int i, Bundle bundle) throws RemoteException {
                                        finishCb.send(i, bundle);
                                    }
                                };
                            }
                            iRecentsAnimationController.finish(moveHomeToTop, sendUserLeaveHint, resultReceiver);
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void finish(boolean moveHomeToTop, boolean sendUserLeaveHint) throws RemoteException {
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public boolean removeTask(int taskId) throws RemoteException {
                            return iRecentsAnimationController.removeTask(taskId);
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public TaskSnapshot screenshotTask(int taskId) throws RemoteException {
                            return new TaskSnapshot(iRecentsAnimationController.screenshotTask(taskId));
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void setAnimationTargetsBehindSystemBars(boolean behindSystemBars) throws RemoteException {
                            iRecentsAnimationController.setAnimationTargetsBehindSystemBars(behindSystemBars);
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void setDeferCancelUntilNextTransition(boolean defer, boolean screenshot) throws RemoteException {
                            iRecentsAnimationController.setDeferCancelUntilNextTransition(defer, screenshot);
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void setInputConsumerEnabled(boolean enabled) throws RemoteException {
                            iRecentsAnimationController.setInputConsumerEnabled(enabled);
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void setWillFinishToHome(boolean willFinishToHome) throws RemoteException {
                            iRecentsAnimationController.setWillFinishToHome(willFinishToHome);
                        }

                        @Override // com.oplus.wrapper.view.IRecentsAnimationController
                        public void setFinishTaskTransaction(int taskId, PictureInPictureSurfaceTransaction finishTransaction, android.view.SurfaceControl overlay) throws RemoteException {
                            iRecentsAnimationController.setFinishTaskTransaction(taskId, finishTransaction.getPictureInPictureSurfaceTransaction(), overlay);
                        }
                    };
                }
                Stub.this.onAnimationStart(wrapperController, RemoteAnimationTarget.getWrapperRemoteAnimationTarget(remoteAnimationTargets), RemoteAnimationTarget.getWrapperRemoteAnimationTarget(remoteAnimationTargets1), rect, rect1);
            }

            public void onTasksAppeared(android.view.RemoteAnimationTarget[] remoteAnimationTargets) throws RemoteException {
                Stub.this.onTasksAppeared(RemoteAnimationTarget.getWrapperRemoteAnimationTarget(remoteAnimationTargets));
            }

            public void onTasksAppearedCallback(android.view.RemoteAnimationTarget[] remoteAnimationTargets, final android.window.IRemoteTransitionFinishedCallback cb) throws RemoteException {
                IRemoteTransitionFinishedCallback wrapperRemoteTransitionFinishedCallback = null;
                if (cb != null) {
                    wrapperRemoteTransitionFinishedCallback = new IRemoteTransitionFinishedCallback.Stub() { // from class: com.oplus.wrapper.view.IRecentsAnimationRunner.Stub.1.2
                        @Override // com.oplus.wrapper.window.IRemoteTransitionFinishedCallback
                        public void onTransitionFinished(WindowContainerTransaction wct, SurfaceControl.Transaction sct) throws RemoteException {
                            cb.onTransitionFinished(wct.get(), sct);
                        }
                    };
                }
                Stub.this.onTasksAppearedCallback(RemoteAnimationTarget.getWrapperRemoteAnimationTarget(remoteAnimationTargets), wrapperRemoteTransitionFinishedCallback);
            }

            public void notifyInterceptKeyEvent(android.view.KeyEvent keyEvent) throws RemoteException {
                Stub.this.notifyInterceptKeyEvent(keyEvent);
            }
        };

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        public static IRecentsAnimationRunner asInterface(IBinder obj) {
            return new Proxy(IRecentsAnimationRunner.Stub.asInterface(obj));
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IRecentsAnimationRunner {
            private final android.view.IRecentsAnimationRunner mTarget;

            Proxy(android.view.IRecentsAnimationRunner target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.view.IRecentsAnimationRunner
            public void onAnimationCanceled(int[] taskIds, TaskSnapshot[] taskSnapshots) throws RemoteException {
                this.mTarget.onAnimationCanceled(taskIds, TaskSnapshot.getInternalTaskSnapshots(taskSnapshots));
            }

            @Override // com.oplus.wrapper.view.IRecentsAnimationRunner
            public void onAnimationStart(IRecentsAnimationController controller, RemoteAnimationTarget[] apps, RemoteAnimationTarget[] wallpapers, Rect homeContentInsets, Rect minimizedHomeBounds) throws RemoteException {
            }

            @Override // com.oplus.wrapper.view.IRecentsAnimationRunner
            public void onAnimationStart(final IRecentsAnimationController controller, RemoteAnimationTarget[] apps, RemoteAnimationTarget[] wallpapers, Rect homeContentInsets, Rect minimizedHomeBounds, Bundle extras) throws RemoteException {
                IRecentsAnimationController.Stub stub = null;
                if (controller != null) {
                    stub = new IRecentsAnimationController.Stub() { // from class: com.oplus.wrapper.view.IRecentsAnimationRunner.Stub.Proxy.1
                        public android.window.TaskSnapshot screenshotTask(int i) throws RemoteException {
                            return controller.screenshotTask(i).getTaskSnapshot();
                        }

                        public void setFinishTaskTransaction(int i, android.window.PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction, android.view.SurfaceControl surfaceControl) throws RemoteException {
                            controller.setFinishTaskTransaction(i, new PictureInPictureSurfaceTransaction(pictureInPictureSurfaceTransaction), surfaceControl);
                        }

                        public void handOffAnimation(android.view.RemoteAnimationTarget[] targets, WindowAnimationState[] states) throws RemoteException {
                        }

                        public void finish(boolean b, boolean b1, final com.android.internal.os.IResultReceiver finishCb) throws RemoteException {
                            com.oplus.wrapper.os.IResultReceiver resultReceiver = null;
                            if (finishCb != null) {
                                resultReceiver = new IResultReceiver.Stub() { // from class: com.oplus.wrapper.view.IRecentsAnimationRunner.Stub.Proxy.1.1
                                    @Override // com.oplus.wrapper.os.IResultReceiver
                                    public void send(int resultCode, Bundle resultData) throws RemoteException {
                                        finishCb.send(resultCode, resultData);
                                    }
                                };
                            }
                            controller.finish(b, b1, resultReceiver);
                        }

                        public void setInputConsumerEnabled(boolean b) throws RemoteException {
                            controller.setInputConsumerEnabled(b);
                        }

                        public void setAnimationTargetsBehindSystemBars(boolean b) throws RemoteException {
                            controller.setAnimationTargetsBehindSystemBars(b);
                        }

                        public void cleanupScreenshot() throws RemoteException {
                            controller.cleanupScreenshot();
                        }

                        public void setDeferCancelUntilNextTransition(boolean b, boolean b1) throws RemoteException {
                            controller.setDeferCancelUntilNextTransition(b, b1);
                        }

                        public void setWillFinishToHome(boolean b) throws RemoteException {
                            controller.setWillFinishToHome(b);
                        }

                        public boolean removeTask(int i) throws RemoteException {
                            return controller.removeTask(i);
                        }

                        public void detachNavigationBarFromApp(boolean b) throws RemoteException {
                            controller.detachNavigationBarFromApp(b);
                        }

                        public void animateNavigationBarToApp(long l) throws RemoteException {
                            controller.animateNavigationBarToApp(l);
                        }

                        public void finishPutt(int type, int taskId, Rect rect, int orientation, Bundle bOptions) throws RemoteException {
                        }

                        public void finishZoom(boolean moveHomeToTop, boolean sendUserLeaveHint, int taskId, int type, Rect rect, int orientation, Bundle bOptions) throws RemoteException {
                        }

                        public void enterZoomFromRecent(android.view.SurfaceControl zoomRootLeash, android.view.SurfaceControl targetLeash, Rect windowCrop, Rect endRect, Bundle bOptions) throws RemoteException {
                        }

                        public void finishExtended(boolean moveHomeToTop, boolean sendUserLeaveHint, long seqId) throws RemoteException {
                        }
                    };
                }
                this.mTarget.onAnimationStart(stub, RemoteAnimationTarget.getInternalRemoteAnimationTarget(apps), RemoteAnimationTarget.getInternalRemoteAnimationTarget(wallpapers), homeContentInsets, minimizedHomeBounds, extras);
            }

            @Override // com.oplus.wrapper.view.IRecentsAnimationRunner
            public void onTasksAppeared(RemoteAnimationTarget[] app) throws RemoteException {
                this.mTarget.onTasksAppeared(RemoteAnimationTarget.getInternalRemoteAnimationTarget(app));
            }

            @Override // com.oplus.wrapper.view.IRecentsAnimationRunner
            public void onTasksAppearedCallback(RemoteAnimationTarget[] app, final IRemoteTransitionFinishedCallback cb) throws RemoteException {
                android.window.IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = null;
                if (cb != null) {
                    iRemoteTransitionFinishedCallback = new IRemoteTransitionFinishedCallback.Stub() { // from class: com.oplus.wrapper.view.IRecentsAnimationRunner.Stub.Proxy.2
                        public void onTransitionFinished(android.window.WindowContainerTransaction wct, SurfaceControl.Transaction sct) throws RemoteException {
                            cb.onTransitionFinished(new WindowContainerTransaction(wct), sct);
                        }
                    };
                }
                this.mTarget.onTasksAppearedCallback(RemoteAnimationTarget.getInternalRemoteAnimationTarget(app), iRemoteTransitionFinishedCallback);
            }

            @Override // com.oplus.wrapper.view.IRecentsAnimationRunner
            public void notifyInterceptKeyEvent(android.view.KeyEvent keyEvent) throws RemoteException {
                this.mTarget.notifyInterceptKeyEvent(keyEvent);
            }
        }
    }
}

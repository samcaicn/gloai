package com.oplus.wrapper.app;

import android.app.ActivityManager;
import android.app.ITaskStackListener;
import android.content.ComponentName;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.oplus.wrapper.window.TaskSnapshot;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ITaskStackListener {
    void onActivityDismissingDockedTask() throws RemoteException;

    void onActivityForcedResizable(String str, int i, int i2) throws RemoteException;

    void onActivityLaunchOnSecondaryDisplayFailed(ActivityManager.RunningTaskInfo runningTaskInfo, int i) throws RemoteException;

    void onActivityLaunchOnSecondaryDisplayRerouted(ActivityManager.RunningTaskInfo runningTaskInfo, int i) throws RemoteException;

    void onActivityPinned(String str, int i, int i2, int i3) throws RemoteException;

    void onActivityRequestedOrientationChanged(int i, int i2) throws RemoteException;

    void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) throws RemoteException;

    void onActivityRotation(int i) throws RemoteException;

    void onActivityUnpinned() throws RemoteException;

    void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException;

    void onLockTaskModeChanged(int i) throws RemoteException;

    void onRecentTaskListFrozenChanged(boolean z) throws RemoteException;

    void onRecentTaskListUpdated() throws RemoteException;

    void onTaskCreated(int i, ComponentName componentName) throws RemoteException;

    void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException;

    void onTaskDisplayChanged(int i, int i2) throws RemoteException;

    void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException;

    void onTaskProfileLocked(ActivityManager.RunningTaskInfo runningTaskInfo, int i) throws RemoteException;

    void onTaskRemoved(int i) throws RemoteException;

    void onTaskSnapshotChanged(int i, TaskSnapshot taskSnapshot) throws RemoteException;

    void onTaskStackChanged() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, ITaskStackListener {
        private final android.app.ITaskStackListener mTarget = new ITaskStackListener.Stub() { // from class: com.oplus.wrapper.app.ITaskStackListener.Stub.1
            public void onTaskStackChanged() throws RemoteException {
                Stub.this.onTaskStackChanged();
            }

            public void onTaskSnapshotInvalidated(int taskId) throws RemoteException {
            }

            public void onActivityPinned(String s, int i, int i1, int i2) throws RemoteException {
                Stub.this.onActivityPinned(s, i, i1, i2);
            }

            public void onActivityUnpinned() throws RemoteException {
                Stub.this.onActivityUnpinned();
            }

            public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean b, boolean b1, boolean b2) throws RemoteException {
                Stub.this.onActivityRestartAttempt(runningTaskInfo, b, b1, b2);
            }

            public void onActivityForcedResizable(String s, int i, int i1) throws RemoteException {
                Stub.this.onActivityForcedResizable(s, i, i1);
            }

            public void onActivityDismissingDockedTask() throws RemoteException {
                Stub.this.onActivityDismissingDockedTask();
            }

            public void onActivityLaunchOnSecondaryDisplayFailed(ActivityManager.RunningTaskInfo runningTaskInfo, int i) throws RemoteException {
                Stub.this.onActivityLaunchOnSecondaryDisplayFailed(runningTaskInfo, i);
            }

            public void onActivityLaunchOnSecondaryDisplayRerouted(ActivityManager.RunningTaskInfo runningTaskInfo, int i) throws RemoteException {
                Stub.this.onActivityLaunchOnSecondaryDisplayRerouted(runningTaskInfo, i);
            }

            public void onTaskCreated(int i, ComponentName componentName) throws RemoteException {
                Stub.this.onTaskCreated(i, componentName);
            }

            public void onTaskRemoved(int i) throws RemoteException {
                Stub.this.onTaskRemoved(i);
            }

            public void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
                Stub.this.onTaskMovedToFront(runningTaskInfo);
            }

            public void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
                Stub.this.onTaskDescriptionChanged(runningTaskInfo);
            }

            public void onActivityRequestedOrientationChanged(int i, int i1) throws RemoteException {
                Stub.this.onActivityRequestedOrientationChanged(i, i1);
            }

            public void onTaskRemovalStarted(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
            }

            public void onTaskProfileLocked(ActivityManager.RunningTaskInfo runningTaskInfo, int userid) throws RemoteException {
                Stub.this.onTaskProfileLocked(runningTaskInfo, userid);
            }

            public void onTaskSnapshotChanged(int i, android.window.TaskSnapshot taskSnapshot) throws RemoteException {
                if (taskSnapshot != null) {
                    Stub.this.onTaskSnapshotChanged(i, new TaskSnapshot(taskSnapshot));
                }
            }

            public void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
                Stub.this.onBackPressedOnTaskRoot(runningTaskInfo);
            }

            public void onTaskDisplayChanged(int i, int i1) throws RemoteException {
                Stub.this.onTaskDisplayChanged(i, i1);
            }

            public void onRecentTaskListUpdated() throws RemoteException {
                Stub.this.onRecentTaskListUpdated();
            }

            public void onRecentTaskListFrozenChanged(boolean b) throws RemoteException {
                Stub.this.onRecentTaskListFrozenChanged(b);
            }

            public void onTaskFocusChanged(int i, boolean b) throws RemoteException {
            }

            public void onTaskRequestedOrientationChanged(int i, int i1) throws RemoteException {
            }

            public void onActivityRotation(int i) throws RemoteException {
                Stub.this.onActivityRotation(i);
            }

            public void onTaskMovedToBack(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
            }

            public void onLockTaskModeChanged(int i) throws RemoteException {
                Stub.this.onLockTaskModeChanged(i);
            }
        };

        public static ITaskStackListener asInterface(IBinder obj) {
            return new Proxy(ITaskStackListener.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ITaskStackListener {
            private final android.app.ITaskStackListener mTarget;

            Proxy(android.app.ITaskStackListener target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onTaskSnapshotChanged(int taskId, TaskSnapshot snapshot) throws RemoteException {
                this.mTarget.onTaskSnapshotChanged(taskId, snapshot.getTaskSnapshot());
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityPinned(String packageName, int userId, int taskId, int stackId) throws RemoteException {
                this.mTarget.onActivityPinned(packageName, userId, taskId, stackId);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityUnpinned() throws RemoteException {
                this.mTarget.onActivityUnpinned();
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo taskInfo) throws RemoteException {
                this.mTarget.onTaskDescriptionChanged(taskInfo);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onLockTaskModeChanged(int mode) throws RemoteException {
                this.mTarget.onLockTaskModeChanged(mode);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityRotation(int displayId) throws RemoteException {
                this.mTarget.onActivityRotation(displayId);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onRecentTaskListFrozenChanged(boolean frozen) throws RemoteException {
                this.mTarget.onRecentTaskListFrozenChanged(frozen);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onRecentTaskListUpdated() throws RemoteException {
                this.mTarget.onRecentTaskListUpdated();
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onTaskDisplayChanged(int taskId, int newDisplayId) throws RemoteException {
                this.mTarget.onTaskDisplayChanged(taskId, newDisplayId);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo taskInfo) throws RemoteException {
                this.mTarget.onBackPressedOnTaskRoot(taskInfo);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityRequestedOrientationChanged(int taskId, int requestedOrientation) throws RemoteException {
                this.mTarget.onActivityRequestedOrientationChanged(taskId, requestedOrientation);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onTaskMovedToFront(ActivityManager.RunningTaskInfo taskInfo) throws RemoteException {
                this.mTarget.onTaskMovedToFront(taskInfo);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onTaskRemoved(int taskId) throws RemoteException {
                this.mTarget.onTaskRemoved(taskId);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onTaskCreated(int taskId, ComponentName componentName) throws RemoteException {
                this.mTarget.onTaskCreated(taskId, componentName);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onTaskProfileLocked(ActivityManager.RunningTaskInfo taskInfo, int userId) throws RemoteException {
                this.mTarget.onTaskProfileLocked(taskInfo, userId);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityLaunchOnSecondaryDisplayRerouted(ActivityManager.RunningTaskInfo taskInfo, int requestedDisplayId) throws RemoteException {
                this.mTarget.onActivityLaunchOnSecondaryDisplayRerouted(taskInfo, requestedDisplayId);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityLaunchOnSecondaryDisplayFailed(ActivityManager.RunningTaskInfo taskInfo, int requestedDisplayId) throws RemoteException {
                this.mTarget.onActivityLaunchOnSecondaryDisplayFailed(taskInfo, requestedDisplayId);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityForcedResizable(String packageName, int taskId, int reason) throws RemoteException {
                this.mTarget.onActivityForcedResizable(packageName, taskId, reason);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo task, boolean homeTaskVisible, boolean clearedTask, boolean wasVisible) throws RemoteException {
                this.mTarget.onActivityRestartAttempt(task, homeTaskVisible, clearedTask, wasVisible);
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onTaskStackChanged() throws RemoteException {
                this.mTarget.onTaskStackChanged();
            }

            @Override // com.oplus.wrapper.app.ITaskStackListener
            public void onActivityDismissingDockedTask() throws RemoteException {
                this.mTarget.onActivityDismissingDockedTask();
            }
        }
    }
}

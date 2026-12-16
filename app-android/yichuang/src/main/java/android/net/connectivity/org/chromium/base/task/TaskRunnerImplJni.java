package android.net.connectivity.org.chromium.base.task;

import android.net.connectivity.org.chromium.base.task.TaskRunnerImpl;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class TaskRunnerImplJni implements TaskRunnerImpl.Natives {
    public static final JniStaticTestMocker<TaskRunnerImpl.Natives> TEST_HOOKS = new JniStaticTestMocker<TaskRunnerImpl.Natives>() { // from class: android.net.connectivity.org.chromium.base.task.TaskRunnerImplJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(TaskRunnerImpl.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            TaskRunnerImplJni.testInstance = instance;
        }
    };
    private static TaskRunnerImpl.Natives testInstance;

    TaskRunnerImplJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl.Natives
    public boolean belongsToCurrentThread(long nativeTaskRunnerAndroid) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_belongsToCurrentThread(nativeTaskRunnerAndroid);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl.Natives
    public void destroy(long nativeTaskRunnerAndroid) {
        GEN_JNI.android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_destroy(nativeTaskRunnerAndroid);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl.Natives
    public long init(int taskRunnerType, int taskTraits) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_init(taskRunnerType, taskTraits);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl.Natives
    public void postDelayedTask(long nativeTaskRunnerAndroid, Runnable task, long delay, String runnableClassName) {
        GEN_JNI.android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_postDelayedTask(nativeTaskRunnerAndroid, task, delay, runnableClassName);
    }

    public static TaskRunnerImpl.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of TaskRunnerImpl.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new TaskRunnerImplJni();
    }
}

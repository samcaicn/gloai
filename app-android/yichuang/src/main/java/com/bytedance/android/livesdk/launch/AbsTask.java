package com.bytedance.android.livesdk.launch;

import com.bytedance.android.live.annotation.Task;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsTask {
    public static final int ERROR = 3;
    public static final int FINISHED = 2;
    public static final int IDLE = 0;
    public static final int RUNNING = 1;
    private AbsTask mNextTask;
    private volatile int mStatus = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public @interface TaskStatus {
    }

    public Callable asyncCallable() {
        return null;
    }

    public abstract void run();

    public List<Integer> preTasks() {
        return Arrays.asList(0);
    }

    public final List<Integer> getPreTasks() {
        ArrayList arrayList = new ArrayList();
        if (preTasks() != null) {
            arrayList.add(0);
            Iterator<Integer> it = preTasks().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite");
                if (!arrayList.contains(num)) {
                    arrayList.add(num);
                }
            }
        }
        return arrayList;
    }

    public void start() {
        if (this.mStatus == 2 || this.mStatus == 1) {
            return;
        }
        updateStatus(1);
        try {
            run();
            updateStatus(2);
        } catch (Exception e) {
            updateStatus(3);
            throw e;
        }
    }

    public synchronized boolean isIDLE() {
        return this.mStatus == 0;
    }

    public synchronized boolean isFinished() {
        return this.mStatus == 2;
    }

    public synchronized boolean isRunning() {
        return this.mStatus == 1;
    }

    public void updateStatus(int i) {
        this.mStatus = i;
    }

    public int getTaskId() {
        try {
            return ((Task) ZeusTransformUtils.preCheckCast(getClass().getAnnotation(Task.class), Task.class, "com.byted.broadcast.lite")).value();
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("ttlive_sdk_launch_error", getClass().getCanonicalName() + " task getTaskID exception");
            com.bytedance.android.live.core.b_.a.a(6, "ttlive_sdk_launch_error", e.getStackTrace());
            throw e;
        }
    }

    public void append(AbsTask absTask) {
        this.mNextTask = absTask;
    }

    public final AbsTask next() {
        return this.mNextTask;
    }
}

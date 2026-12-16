package com.bytedance.android.livesdk.launch;

import android.os.Handler;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SDKLauncher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private ConcurrentHashMap<Integer, AbsTask> a;
    private ConcurrentHashMap<Integer, Integer> b;
    private ConcurrentHashMap<Integer, Integer> c;
    private int[][] d;
    private Handler e;
    private AbsTask f;
    private Thread g;
    private volatile boolean h;

    /* compiled from: SDKLauncher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    protected static class a {
        public static b a = new b();
    }

    public boolean a(AbsTask absTask) {
        return true;
    }

    private b() {
        this.a = new ConcurrentHashMap<>();
        this.b = new ConcurrentHashMap<>();
        this.c = new ConcurrentHashMap<>();
        this.e = new Handler(Looper.getMainLooper());
    }

    public static b a() {
        return a.a;
    }

    public void a(int i, AbsTask absTask) {
        if (this.a.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.a.put(Integer.valueOf(i), absTask);
        int size = this.b.size();
        this.b.put(Integer.valueOf(i), Integer.valueOf(size));
        this.c.put(Integer.valueOf(size), Integer.valueOf(i));
    }

    public void b() {
        if (this.h) {
            return;
        }
        f();
        if (this.h) {
            return;
        }
        e();
    }

    public AbsTask a(int i) {
        return (AbsTask) ZeusTransformUtils.preCheckCast(this.a.get(Integer.valueOf(i)), AbsTask.class, "com.byted.broadcast.lite");
    }

    public synchronized void c() {
        if (this.f == null) {
            this.f = d();
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            try {
                e();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else if (this.g != null) {
        } else {
            f();
        }
    }

    private synchronized void e() {
        if (this.f != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
            AbsTask absTask = this.f;
            while (true) {
                boolean z = true;
                if (absTask != null) {
                    if (a(absTask)) {
                        Iterator<Integer> it = absTask.preTasks().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Integer num = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite");
                            if (num.intValue() != absTask.getTaskId() && !((AbsTask) ZeusTransformUtils.preCheckCast(this.a.get(num), AbsTask.class, "com.byted.broadcast.lite")).isFinished()) {
                                z = false;
                                break;
                            }
                        }
                        if (z && absTask.isIDLE()) {
                            absTask.start();
                        }
                    }
                    absTask = absTask.next();
                } else {
                    this.h = true;
                    return;
                }
            }
        }
    }

    private synchronized void f() {
        if (this.f != null && Thread.currentThread() != Looper.getMainLooper().getThread()) {
            this.g = Thread.currentThread();
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            for (final AbsTask absTask = this.f; absTask != null; absTask = absTask.next()) {
                if (a(absTask)) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    absTask.start();
                    long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis2;
                    arrayList.add(absTask.getClass().getCanonicalName());
                    hashMap.put(absTask.getClass().getCanonicalName(), Long.valueOf(currentTimeMillis3));
                } else if (absTask.getClass().getAnnotation(MainThreadTask.class) != null && !absTask.isFinished()) {
                    final Thread currentThread = Thread.currentThread();
                    if (absTask.isIDLE()) {
                        this.e.post(new Runnable() { // from class: com.bytedance.android.livesdk.launch.b.1
                            @Override // java.lang.Runnable
                            public void run() {
                                absTask.start();
                                currentThread.notify();
                            }
                        });
                    }
                    try {
                        Iterator<Integer> it = absTask.getPreTasks().iterator();
                        while (it.hasNext()) {
                            if (!((AbsTask) ZeusTransformUtils.preCheckCast(this.a.get((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")), AbsTask.class, "com.byted.broadcast.lite")).isFinished()) {
                                currentThread.wait();
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            com.bytedance.android.livesdk.launch.a.a(System.currentTimeMillis() - currentTimeMillis, arrayList, false, hashMap, "", "");
            this.g = null;
            this.h = true;
        }
    }

    public AbsTask d() {
        this.d = (int[][]) Array.newInstance((Class<?>) int.class, this.b.size(), this.b.size());
        int[] iArr = new int[this.b.size()];
        Iterator<Map.Entry<Integer, Integer>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            List<Integer> preTasks = ((AbsTask) ZeusTransformUtils.preCheckCast(this.a.get(entry.getKey()), AbsTask.class, "com.byted.broadcast.lite")).getPreTasks();
            if (preTasks != null) {
                Iterator<Integer> it2 = preTasks.iterator();
                while (it2.hasNext()) {
                    Integer num = (Integer) ZeusTransformUtils.preCheckCast(it2.next(), Integer.class, "com.byted.broadcast.lite");
                    if (num != entry.getKey()) {
                        try {
                            this.d[((Integer) ZeusTransformUtils.preCheckCast(this.b.get(num), Integer.class, "com.byted.broadcast.lite")).intValue()][((Integer) ZeusTransformUtils.preCheckCast(this.b.get(entry.getKey()), Integer.class, "com.byted.broadcast.lite")).intValue()] = 1;
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
        Stack stack = new Stack();
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            iArr[i] = 0;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (iArr[i2] == 0 && !a(i2, iArr, stack)) {
                throw new RuntimeException(((AbsTask) ZeusTransformUtils.preCheckCast(this.a.get(Integer.valueOf(i2)), AbsTask.class, "com.byted.broadcast.lite")).getClass().getCanonicalName() + "在环上，重新review task依赖");
            }
        }
        int i3 = -1;
        AbsTask absTask = null;
        while (!stack.empty()) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.c.get(stack.pop()), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (this.a.containsKey(Integer.valueOf(i3))) {
                ((AbsTask) ZeusTransformUtils.preCheckCast(this.a.get(Integer.valueOf(i3)), AbsTask.class, "com.byted.broadcast.lite")).append((AbsTask) ZeusTransformUtils.preCheckCast(this.a.get(Integer.valueOf(intValue)), AbsTask.class, "com.byted.broadcast.lite"));
            } else {
                absTask = (AbsTask) ZeusTransformUtils.preCheckCast(this.a.get(Integer.valueOf(intValue)), AbsTask.class, "com.byted.broadcast.lite");
            }
            i3 = intValue;
        }
        return absTask;
    }

    private boolean a(int i, int[] iArr, Stack stack) {
        iArr[i] = -1;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (this.d[i][i2] == 1) {
                if (iArr[i2] < 0) {
                    return false;
                }
                if (iArr[i2] != 1 && !a(i2, iArr, stack)) {
                    return false;
                }
            }
        }
        iArr[i] = 1;
        stack.push(Integer.valueOf(i));
        return true;
    }
}

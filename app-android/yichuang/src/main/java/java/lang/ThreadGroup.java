package java.lang;

import java.io.PrintStream;
import java.lang.Thread;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ThreadGroup implements Thread.UncaughtExceptionHandler {
    boolean daemon;
    boolean destroyed;
    ThreadGroup[] groups;
    int maxPriority;
    int nUnstartedThreads;
    String name;
    int ngroups;
    int nthreads;
    private final ThreadGroup parent;
    Thread[] threads;
    static final ThreadGroup systemThreadGroup = new ThreadGroup();
    static final ThreadGroup mainThreadGroup = new ThreadGroup(systemThreadGroup, "main");

    private ThreadGroup() {
        this.nUnstartedThreads = 0;
        this.name = "system";
        this.maxPriority = 10;
        this.parent = null;
    }

    public ThreadGroup(String name) {
        this(Thread.currentThread().getThreadGroup(), name);
    }

    public ThreadGroup(ThreadGroup parent, String name) {
        this(checkParentAccess(parent), parent, name);
    }

    private ThreadGroup(Void unused, ThreadGroup parent, String name) {
        this.nUnstartedThreads = 0;
        this.name = name;
        this.maxPriority = parent.maxPriority;
        this.daemon = parent.daemon;
        this.parent = parent;
        parent.add(this);
    }

    private static Void checkParentAccess(ThreadGroup parent) {
        parent.checkAccess();
        return null;
    }

    public final String getName() {
        return this.name;
    }

    public final ThreadGroup getParent() {
        if (this.parent != null) {
            this.parent.checkAccess();
        }
        return this.parent;
    }

    public final int getMaxPriority() {
        return this.maxPriority;
    }

    public final boolean isDaemon() {
        return this.daemon;
    }

    public synchronized boolean isDestroyed() {
        return this.destroyed;
    }

    public final void setDaemon(boolean daemon) {
        checkAccess();
        this.daemon = daemon;
    }

    public final void setMaxPriority(int pri) {
        int ngroupsSnapshot;
        ThreadGroup[] groupsSnapshot;
        synchronized (this) {
            checkAccess();
            if (pri < 1) {
                pri = 1;
            }
            if (pri > 10) {
                pri = 10;
            }
            this.maxPriority = this.parent != null ? Math.min(pri, this.parent.maxPriority) : pri;
            ngroupsSnapshot = this.ngroups;
            if (this.groups != null) {
                groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, ngroupsSnapshot);
            } else {
                groupsSnapshot = null;
            }
        }
        for (int i = 0; i < ngroupsSnapshot; i++) {
            groupsSnapshot[i].setMaxPriority(pri);
        }
    }

    public final boolean parentOf(ThreadGroup g) {
        while (g != null) {
            if (g != this) {
                g = g.parent;
            } else {
                return true;
            }
        }
        return false;
    }

    public final void checkAccess() {
    }

    public int activeCount() {
        ThreadGroup[] groupsSnapshot;
        synchronized (this) {
            if (this.destroyed) {
                return 0;
            }
            int result = this.nthreads;
            int ngroupsSnapshot = this.ngroups;
            if (this.groups != null) {
                groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, ngroupsSnapshot);
            } else {
                groupsSnapshot = null;
            }
            for (int i = 0; i < ngroupsSnapshot; i++) {
                result += groupsSnapshot[i].activeCount();
            }
            return result;
        }
    }

    public int enumerate(Thread[] list) {
        checkAccess();
        return enumerate(list, 0, true);
    }

    public int enumerate(Thread[] list, boolean recurse) {
        checkAccess();
        return enumerate(list, 0, recurse);
    }

    private int enumerate(Thread[] list, int n, boolean recurse) {
        int ngroupsSnapshot = 0;
        ThreadGroup[] groupsSnapshot = null;
        synchronized (this) {
            try {
                if (this.destroyed) {
                    return 0;
                }
                int nt = this.nthreads;
                if (nt > list.length - n) {
                    nt = list.length - n;
                }
                for (int i = 0; i < nt; i++) {
                    if (this.threads[i].isAlive()) {
                        int n2 = n + 1;
                        try {
                            list[n] = this.threads[i];
                            n = n2;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                }
                if (recurse) {
                    ngroupsSnapshot = this.ngroups;
                    if (this.groups != null) {
                        groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, ngroupsSnapshot);
                    } else {
                        groupsSnapshot = null;
                    }
                }
                if (recurse) {
                    for (int i2 = 0; i2 < ngroupsSnapshot; i2++) {
                        n = groupsSnapshot[i2].enumerate(list, n, true);
                    }
                }
                return n;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public int activeGroupCount() {
        ThreadGroup[] groupsSnapshot;
        synchronized (this) {
            if (this.destroyed) {
                return 0;
            }
            int ngroupsSnapshot = this.ngroups;
            if (this.groups != null) {
                groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, ngroupsSnapshot);
            } else {
                groupsSnapshot = null;
            }
            int n = ngroupsSnapshot;
            for (int i = 0; i < ngroupsSnapshot; i++) {
                n += groupsSnapshot[i].activeGroupCount();
            }
            return n;
        }
    }

    public int enumerate(ThreadGroup[] list) {
        checkAccess();
        return enumerate(list, 0, true);
    }

    public int enumerate(ThreadGroup[] list, boolean recurse) {
        checkAccess();
        return enumerate(list, 0, recurse);
    }

    private int enumerate(ThreadGroup[] list, int n, boolean recurse) {
        int ngroupsSnapshot = 0;
        ThreadGroup[] groupsSnapshot = null;
        synchronized (this) {
            if (this.destroyed) {
                return 0;
            }
            int ng = this.ngroups;
            if (ng > list.length - n) {
                ng = list.length - n;
            }
            if (ng > 0) {
                System.arraycopy(this.groups, 0, list, n, ng);
                n += ng;
            }
            if (recurse) {
                ngroupsSnapshot = this.ngroups;
                if (this.groups != null) {
                    groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, ngroupsSnapshot);
                } else {
                    groupsSnapshot = null;
                }
            }
            if (recurse) {
                for (int i = 0; i < ngroupsSnapshot; i++) {
                    n = groupsSnapshot[i].enumerate(list, n, true);
                }
            }
            return n;
        }
    }

    @Deprecated(since = "1.2")
    public final void stop() {
        if (stopOrSuspend(false)) {
            Thread.currentThread().stop();
        }
    }

    public final void interrupt() {
        int i;
        ThreadGroup[] groupsSnapshot;
        synchronized (this) {
            checkAccess();
            for (int i2 = 0; i2 < this.nthreads; i2++) {
                this.threads[i2].interrupt();
            }
            i = this.ngroups;
            if (this.groups != null) {
                groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, i);
            } else {
                groupsSnapshot = null;
            }
        }
        for (int i3 = 0; i3 < i; i3++) {
            groupsSnapshot[i3].interrupt();
        }
    }

    @Deprecated(since = "1.2")
    public final void suspend() {
        if (stopOrSuspend(true)) {
            Thread.currentThread().suspend();
        }
    }

    private boolean stopOrSuspend(boolean suspend) {
        int i;
        boolean suicide = false;
        Thread us = Thread.currentThread();
        ThreadGroup[] groupsSnapshot = null;
        synchronized (this) {
            checkAccess();
            for (int i2 = 0; i2 < this.nthreads; i2++) {
                if (this.threads[i2] == us) {
                    suicide = true;
                } else if (suspend) {
                    this.threads[i2].suspend();
                } else {
                    this.threads[i2].stop();
                }
            }
            i = this.ngroups;
            if (this.groups != null) {
                groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, i);
            }
        }
        for (int i3 = 0; i3 < i; i3++) {
            suicide = groupsSnapshot[i3].stopOrSuspend(suspend) || suicide;
        }
        return suicide;
    }

    @Deprecated(since = "1.2")
    public final void resume() {
        int i;
        ThreadGroup[] groupsSnapshot;
        synchronized (this) {
            checkAccess();
            for (int i2 = 0; i2 < this.nthreads; i2++) {
                this.threads[i2].resume();
            }
            i = this.ngroups;
            if (this.groups != null) {
                groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, i);
            } else {
                groupsSnapshot = null;
            }
        }
        for (int i3 = 0; i3 < i; i3++) {
            groupsSnapshot[i3].resume();
        }
    }

    public final void destroy() {
        int ngroupsSnapshot;
        ThreadGroup[] groupsSnapshot;
        synchronized (this) {
            checkAccess();
            if (this.destroyed || this.nthreads > 0) {
                throw new IllegalThreadStateException();
            }
            ngroupsSnapshot = this.ngroups;
            if (this.groups != null) {
                groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, ngroupsSnapshot);
            } else {
                groupsSnapshot = null;
            }
            if (this.parent != null) {
                this.destroyed = true;
                this.ngroups = 0;
                this.groups = null;
                this.nthreads = 0;
                this.threads = null;
            }
        }
        for (int i = 0; i < ngroupsSnapshot; i++) {
            groupsSnapshot[i].destroy();
        }
        if (this.parent != null) {
            this.parent.remove(this);
        }
    }

    private final void add(ThreadGroup g) {
        synchronized (this) {
            if (this.destroyed) {
                throw new IllegalThreadStateException();
            }
            if (this.groups == null) {
                this.groups = new ThreadGroup[4];
            } else if (this.ngroups == this.groups.length) {
                this.groups = (ThreadGroup[]) Arrays.copyOf(this.groups, this.ngroups * 2);
            }
            this.groups[this.ngroups] = g;
            this.ngroups++;
        }
    }

    private void remove(ThreadGroup g) {
        synchronized (this) {
            if (this.destroyed) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= this.ngroups) {
                    break;
                }
                if (this.groups[i] != g) {
                    i++;
                } else {
                    this.ngroups--;
                    System.arraycopy(this.groups, i + 1, this.groups, i, this.ngroups - i);
                    this.groups[this.ngroups] = null;
                    break;
                }
            }
            int i2 = this.nthreads;
            if (i2 == 0) {
                notifyAll();
            }
            if (this.daemon && this.nthreads == 0 && this.nUnstartedThreads == 0 && this.ngroups == 0) {
                destroy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addUnstarted() {
        synchronized (this) {
            if (this.destroyed) {
                throw new IllegalThreadStateException();
            }
            this.nUnstartedThreads++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void add(Thread t) {
        synchronized (this) {
            if (this.destroyed) {
                throw new IllegalThreadStateException();
            }
            if (this.threads == null) {
                this.threads = new Thread[4];
            } else if (this.nthreads == this.threads.length) {
                this.threads = (Thread[]) Arrays.copyOf(this.threads, this.nthreads * 2);
            }
            this.threads[this.nthreads] = t;
            this.nthreads++;
            this.nUnstartedThreads--;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void threadStartFailed(Thread t) {
        synchronized (this) {
            remove(t);
            this.nUnstartedThreads++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void threadTerminated(Thread t) {
        synchronized (this) {
            remove(t);
            if (this.nthreads == 0) {
                notifyAll();
            }
            if (this.daemon && this.nthreads == 0 && this.nUnstartedThreads == 0 && this.ngroups == 0) {
                destroy();
            }
        }
    }

    private void remove(Thread t) {
        synchronized (this) {
            if (this.destroyed) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= this.nthreads) {
                    break;
                }
                if (this.threads[i] != t) {
                    i++;
                } else {
                    Thread[] threadArr = this.threads;
                    int i2 = this.nthreads - 1;
                    this.nthreads = i2;
                    System.arraycopy(this.threads, i + 1, threadArr, i, i2 - i);
                    this.threads[this.nthreads] = null;
                    break;
                }
            }
        }
    }

    public void list() {
        list(System.out, 0);
    }

    void list(PrintStream out, int indent) {
        int indent2;
        int i;
        ThreadGroup[] groupsSnapshot;
        synchronized (this) {
            for (int j = 0; j < indent; j++) {
                out.print(" ");
            }
            out.println(this);
            indent2 = indent + 4;
            for (int i2 = 0; i2 < this.nthreads; i2++) {
                for (int j2 = 0; j2 < indent2; j2++) {
                    out.print(" ");
                }
                out.println(this.threads[i2]);
            }
            i = this.ngroups;
            if (this.groups != null) {
                groupsSnapshot = (ThreadGroup[]) Arrays.copyOf(this.groups, i);
            } else {
                groupsSnapshot = null;
            }
        }
        for (int i3 = 0; i3 < i; i3++) {
            groupsSnapshot[i3].list(out, indent2);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t, Throwable e) {
        if (this.parent != null) {
            this.parent.uncaughtException(t, e);
            return;
        }
        Thread.UncaughtExceptionHandler ueh = Thread.getDefaultUncaughtExceptionHandler();
        if (ueh != null) {
            ueh.uncaughtException(t, e);
        } else if (!(e instanceof ThreadDeath)) {
            System.err.print("Exception in thread \"" + t.getName() + "\" ");
            e.printStackTrace(System.err);
        }
    }

    @Deprecated(since = "1.2")
    public boolean allowThreadSuspension(boolean b) {
        return true;
    }

    public String toString() {
        return getClass().getName() + "[name=" + getName() + ",maxpri=" + this.maxPriority + "]";
    }
}

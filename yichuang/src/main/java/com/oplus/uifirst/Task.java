package com.oplus.uifirst;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Task {
    int mPid;
    int mTid;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task(int pid, int tid) {
        this.mPid = pid;
        this.mTid = tid;
    }

    public boolean equals(Object o) {
        if (!(o instanceof Task)) {
            return false;
        }
        Task t = (Task) o;
        return t.mPid == this.mPid && t.mTid == this.mTid;
    }

    public int hashCode() {
        return (this.mPid << 16) | this.mTid;
    }

    public String toString() {
        return "Task{" + this.mPid + ", " + this.mTid + "}";
    }
}

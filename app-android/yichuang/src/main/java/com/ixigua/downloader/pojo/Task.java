package com.ixigua.downloader.pojo;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Task implements Serializable, Comparable<Task> {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final int e;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface Priority {
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Task task) {
        return a((Task) ZeusTransformUtils.preCheckCast(task, Task.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public int a(Task task) {
        return task.e - this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((Task) ZeusTransformUtils.preCheckCast(obj, Task.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "Task{path='" + this.a + "', url='" + this.b + "', isOnlyWifi=" + this.c + ", isSupportMultiThread=" + this.d + ", priority=" + this.e + '}';
    }
}

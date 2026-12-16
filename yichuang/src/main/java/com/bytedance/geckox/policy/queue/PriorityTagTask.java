package com.bytedance.geckox.policy.queue;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class PriorityTagTask implements Comparable<PriorityTagTask>, Runnable {
    public int priority;
    public TaskProps taskProps;

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(PriorityTagTask priorityTagTask) {
        return compareTo2((PriorityTagTask) ZeusTransformUtils.preCheckCast(priorityTagTask, PriorityTagTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public PriorityTagTask(int i, TaskProps taskProps) {
        this.priority = i;
        this.taskProps = taskProps;
    }

    public int getPriority() {
        return this.priority;
    }

    public TaskProps getTaskProps() {
        return this.taskProps;
    }

    /* renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(PriorityTagTask priorityTagTask) {
        if (getPriority() < priorityTagTask.getPriority()) {
            return -1;
        }
        return getPriority() > priorityTagTask.getPriority() ? 1 : 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class TaskProps {
        public String accessKey;
        public String channel;
        public String group;
        public int reqType;

        public TaskProps(int i, String str, String str2, String str3) {
            this.reqType = i;
            this.accessKey = str;
            this.group = str2;
            this.channel = str3;
        }
    }
}

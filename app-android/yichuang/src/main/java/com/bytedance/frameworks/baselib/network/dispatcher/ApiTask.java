package com.bytedance.frameworks.baselib.network.dispatcher;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ApiTask extends IApiTask {
    private final boolean mIsDownload;
    private final String mName;
    private final IRequest.Priority mPriority;
    private final Runnable mRunnable;

    public ApiTask(String str, IRequest.Priority priority, int i, Runnable runnable, boolean z) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mPriority = priority;
        str = StringUtils.isEmpty(str) ? ApiTask.class.getSimpleName() : str;
        this.mDelayTime = i;
        this.mName = str;
        this.mRunnable = runnable2;
        this.mIsDownload = z;
    }

    /* renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(IRequest iRequest) {
        IRequest iRequest2 = (IRequest) ZeusTransformUtils.wrapperContextForParams(iRequest, IRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IRequest.Priority priority = getPriority();
        IRequest.Priority priority2 = iRequest2.getPriority();
        if (priority == null) {
            priority = IRequest.Priority.NORMAL;
        }
        if (priority2 == null) {
            priority2 = IRequest.Priority.NORMAL;
        }
        return priority == priority2 ? getSequence() - iRequest2.getSequence() : priority2.ordinal() - priority.ordinal();
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(IRequest iRequest) {
        return compareTo2((IRequest) ZeusTransformUtils.preCheckCast(iRequest, IRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public String getName() {
        return this.mName;
    }

    @Override // com.bytedance.frameworks.baselib.network.dispatcher.IRequest
    public IRequest.Priority getPriority() {
        return this.mPriority;
    }

    @Override // com.bytedance.frameworks.baselib.network.dispatcher.IRequest
    public int getSequence() {
        return this.mSequence;
    }

    public boolean isDownload() {
        return this.mIsDownload;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mRunnable == null || isCanceled()) {
            return;
        }
        this.mRunnable.run();
    }

    @Override // com.bytedance.frameworks.baselib.network.dispatcher.IApiTask
    public ApiTask setSequence(int i) {
        this.mSequence = i;
        return this;
    }
}

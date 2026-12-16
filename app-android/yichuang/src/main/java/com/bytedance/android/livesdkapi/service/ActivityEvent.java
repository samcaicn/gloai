package com.bytedance.android.livesdkapi.service;

import android.app.Activity;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ActivityEvent {
    private static final byte CREATE = 1;
    private static final byte DESTROY = 2;
    private static final byte PAUSE = 6;
    private static final byte RESUME = 5;
    private static final byte START = 3;
    private static final byte STOP = 4;
    public final WeakReference<Activity> activity;
    public final byte event;

    private ActivityEvent(Activity activity, byte b) {
        this.activity = new WeakReference<>((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.event = b;
    }

    public static ActivityEvent ofCreate(Activity activity) {
        return new ActivityEvent((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), CREATE);
    }

    public static ActivityEvent ofStart(Activity activity) {
        return new ActivityEvent((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), START);
    }

    public static ActivityEvent ofResume(Activity activity) {
        return new ActivityEvent((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), RESUME);
    }

    public static ActivityEvent ofPause(Activity activity) {
        return new ActivityEvent((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), PAUSE);
    }

    public static ActivityEvent ofStop(Activity activity) {
        return new ActivityEvent((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), STOP);
    }

    public static ActivityEvent ofDestroy(Activity activity) {
        return new ActivityEvent((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), DESTROY);
    }

    public Activity activity() {
        return (Activity) ZeusTransformUtils.preCheckCast(this.activity.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean isCreate() {
        return this.event == 1;
    }

    public boolean isStart() {
        return this.event == 3;
    }

    public boolean isResume() {
        return this.event == 5;
    }

    public boolean isPause() {
        return this.event == 6;
    }

    public boolean isStop() {
        return this.event == 4;
    }

    public boolean isDestroy() {
        return this.event == 2;
    }
}

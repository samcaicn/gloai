package com.bytedance.android.livesdkapi.lifecycle;

import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: ILiveLifecycleInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u000fJH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleInterceptor;", "", "interceptLifecycleEvent", "", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleInterceptor$Event;", "roomId", "", Api.COL_PARAM, "", "next", "Ljava/lang/Runnable;", PlayerMonitorEvent.LEVEL_ERROR, "Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleConsumer;", "", "Event", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveLifecycleInterceptor {
    void interceptLifecycleEvent(Event event, String roomId, Map<String, ? extends Object> params, Runnable next, ILiveLifecycleConsumer<Throwable> error);

    /* compiled from: ILiveLifecycleInterceptor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u0005¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0004\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleInterceptor$Event;", "", "description", "", "paramDescription", "", "Lkotlin/Triple;", "Ljava/lang/Class;", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "PreEnterRoom", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Event {
        PreEnterRoom("即将进入直播间", s.a());

        private final String description;
        private final List<kotlin.s<String, String, Class<?>>> paramDescription;

        public static Event valueOf(String str) {
            return (Event) ZeusTransformUtils.preCheckCast(Enum.valueOf(Event.class, str), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        Event(String str, List list) {
            List<kotlin.s<String, String, Class<?>>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.description = str;
            this.paramDescription = list2;
        }
    }
}

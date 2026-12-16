package com.bytedance.android.livesdkapi.lifecycle;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.business.ILiveRoomProvider;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: ILiveLifecycleObserver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\nJ2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleObserver;", "", "onLifecycleEvent", "", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleObserver$Event;", "roomId", "", Api.COL_PARAM, "", "Event", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveLifecycleObserver {
    void onLifecycleEvent(Event event, String roomId, Map<String, ? extends Object> params);

    /* compiled from: ILiveLifecycleObserver.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u0005¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0004\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleObserver$Event;", "", "description", "", "paramDescription", "", "Lkotlin/Triple;", "Ljava/lang/Class;", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "EnterLiveRoomSuccess", "InteractionFragmentDestroy", "ShowLiveEnd", "EndSession", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Event {
        EnterLiveRoomSuccess("进入直播间成功", s.b(new kotlin.s[]{new kotlin.s("fragment", "直播间fragment", Fragment.class), new kotlin.s("roomOwnerId", "直播间所有者id", String.class), new kotlin.s("provider", "房间参数提供者", ILiveRoomProvider.class)})),
        InteractionFragmentDestroy("直播页面上的控件页面销毁。在直播广场上下滑动直播间也会回调。横竖屏切换也会回调", s.a()),
        ShowLiveEnd("展示直播结束页面", s.a()),
        EndSession("直播间关闭", s.a());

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

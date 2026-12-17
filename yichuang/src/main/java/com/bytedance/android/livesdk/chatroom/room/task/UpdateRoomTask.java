package com.bytedance.android.livesdk.chatroom.room.task;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.paidlive.PaidLiveUtils;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.t;

/* compiled from: UpdateRoomTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/UpdateRoomTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "process", "", "extra", "", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class UpdateRoomTask extends IRoomTask {
    private final RoomSession a;

    public UpdateRoomTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.a = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        Intent intent;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map, "extra");
        Room m = this.a.getM();
        if (m != null) {
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "update room task " + this.a.getAl());
            Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(this.a.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c a = fragment != null ? com.bytedance.android.live.linkpk.c.a(m.getId(), ViewModelProviders.of(fragment), (LifecycleOwner) ZeusTransformUtils.preCheckCast(fragment, LifecycleOwner.class, "com.byted.broadcast.lite")) : null;
            if (m.getLinkMicInfo() != null) {
                m.getStreamType();
                LiveMode liveMode = LiveMode.THIRD_PARTY;
                if (a != null) {
                    a.a(m.getLinkMicInfo(), m);
                }
            }
            com.bytedance.android.livesdk.ao.c<Set<String>> cVar = com.bytedance.android.livesdk.ao.b.fL;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_WATCHED_ROOM_IDS");
            Set<String> set = (Set) ZeusTransformUtils.preCheckCast(cVar.getValue(), Set.class, "com.byted.broadcast.lite");
            if (!set.contains(String.valueOf(m.getId())) && set.size() > 20) {
                kotlin.jvm.internal.l.b(set, "watchedRoomIds");
                set.remove(s.c((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, "com.byted.broadcast.lite")));
            }
            set.add(String.valueOf(m.getId()));
            com.bytedance.android.livesdk.ao.c<Set<String>> cVar2 = com.bytedance.android.livesdk.ao.b.fL;
            kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_WATCHED_ROOM_IDS");
            cVar2.setValue(set);
            User owner = m.getOwner();
            if (owner != null) {
                TTLiveSDKContext.getHostService().g().a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(owner, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                context = null;
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
            if (activity != null && (intent = activity.getIntent()) != null) {
                intent.putExtra("live.intent.extra.USER_ID", this.a.getAm());
                intent.putExtra("current_room_id", this.a.getAl());
            }
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setStreamType(this.a.getZ());
            this.a.getJ().b().setValue(m);
            if (!this.a.getI()) {
                if (this.a.getZ() == LiveMode.OFFICIAL_ACTIVITY) {
                    if (m.background != null) {
                        Fragment fragment2 = (Fragment) ZeusTransformUtils.preCheckCast(this.a.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
                        HSImageView hSImageView = fragment2 != null ? (HSImageView) ZeusTransformUtils.preCheckCast(fragment2.getView().findViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background")), HSImageView.class, "com.byted.broadcast.lite") : null;
                        if (Build.VERSION.SDK_INT >= 23 && hSImageView != null) {
                            hSImageView.setForeground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, "com.byted.broadcast.lite"));
                        }
                        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, m.background);
                    }
                } else {
                    Fragment fragment3 = (Fragment) ZeusTransformUtils.preCheckCast(this.a.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
                    if ((fragment3 != null ? fragment3.getView() : null) != null) {
                        Fragment fragment4 = (Fragment) ZeusTransformUtils.preCheckCast(this.a.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
                        HSImageView hSImageView2 = fragment4 != null ? (HSImageView) ZeusTransformUtils.preCheckCast(fragment4.getView().findViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background")), HSImageView.class, "com.byted.broadcast.lite") : null;
                        if (m.background != null) {
                            if (Build.VERSION.SDK_INT < 23) {
                                Fragment fragment5 = (Fragment) ZeusTransformUtils.preCheckCast(this.a.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
                                UIUtils.setViewVisibility(fragment5 != null ? fragment5.getView().findViewById(ZeusTransformUtils.mapRes(R.id.video_background_foreground, "id", "video_background_foreground")) : null, 8);
                            } else if (hSImageView2 != null) {
                                hSImageView2.setForeground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, "com.byted.broadcast.lite"));
                            }
                            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, m.background);
                        } else if (!this.a.getV()) {
                            User owner2 = m.getOwner();
                            if ((owner2 != null ? owner2.getAvatarThumb() : null) != null) {
                                if (Build.VERSION.SDK_INT < 23) {
                                    Fragment fragment6 = (Fragment) ZeusTransformUtils.preCheckCast(this.a.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
                                    View findViewById = fragment6 != null ? fragment6.getView().findViewById(ZeusTransformUtils.mapRes(R.id.video_background_foreground, "id", "video_background_foreground")) : null;
                                    UIUtils.setViewVisibility(findViewById, 0);
                                    if (findViewById != null) {
                                        findViewById.setBackgroundResource(ZeusTransformUtils.mapRes(R.color.ttlive_play_foreground, "color", "ttlive_play_foreground"));
                                    }
                                } else if (hSImageView2 != null) {
                                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hSImageView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                                    hSImageView2.setForeground(context2 != null ? context2.getDrawable(ZeusTransformUtils.mapRes(R.color.ttlive_play_foreground, "color", "ttlive_play_foreground")) : null);
                                }
                                User owner3 = m.getOwner();
                                kotlin.jvm.internal.l.b(owner3, "room.owner");
                                com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, owner3.getAvatarThumb(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(2, UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) / UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
                            }
                        }
                    }
                }
            }
            IMediaReplayService iMediaReplayService = (IMediaReplayService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite");
            if (iMediaReplayService != null && iMediaReplayService.shouldStartReplay(m)) {
                IRoomTaskGraph.DefaultImpls.start$default(getTaskGraph(), StartMediaReplayTask.class, (Map) null, 2, (Object) null);
            }
            if (m.getStatus() == 4) {
                IRoomTaskGraph taskGraph = getTaskGraph();
                Object obj = map.get("show_live_end");
                if (!ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
                    obj = null;
                }
                taskGraph.start(EndRoomTask.class, ak.a(t.a("key_end_reason", new EndReason.LIVE_END(kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"), true)))));
            }
            if (!PaidLiveUtils.a(m, null, 2, null) && !m.isPullUrlValid()) {
                getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", new EndReason.FETCH_FAILED(204))));
            }
            IRoomTaskGraph.DefaultImpls.start$default(getTaskGraph(), UserInfoSecretTask.class, (Map) null, 2, (Object) null);
        }
    }
}

package com.bytedance.android.live.liveinteract.videotalk.ui;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.a;
import com.bytedance.android.live.liveinteract.api.c.c;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2;
import com.bytedance.android.live.liveinteract.videotalk.utils.VideoTalkAudioMixer;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.avframework.livestreamv2.c.b.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VideoCameraRoomWindowManagerV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016J\"\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001e\u0010\u0011\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, d2 = {"com/bytedance/android/live/liveinteract/videotalk/ui/VideoCameraRoomWindowManagerV2$infoCallback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$BaseCallback;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onOnlineListChanged", "", "list", "", "onTicketUpdated", "userId", "", "ticket", "", "onUserLeaved", "interactId", "onUserStateChanged", "foreground", "", "onWaitingListChanged", "totalCount", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoCameraRoomWindowManagerV2$infoCallback$1 extends h.a<d> {
    final /* synthetic */ VideoCameraRoomWindowManagerV2 this$0;

    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.a, com.bytedance.android.live.liveinteract.plantform.a.h.b
    public void onUserStateChanged(String userId, String interactId, boolean foreground) {
        l.d(userId, "userId");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCameraRoomWindowManagerV2$infoCallback$1(VideoCameraRoomWindowManagerV2 videoCameraRoomWindowManagerV2) {
        this.this$0 = videoCameraRoomWindowManagerV2;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.a, com.bytedance.android.live.liveinteract.plantform.a.h.b
    public void onUserLeaved(String userId, String interactId) {
        String str;
        User a;
        h<d> linkUserInfoCenter;
        l.d(userId, "userId");
        if (this.this$0.getMIsAnchor()) {
            IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
            if (a2 == null || (str = a2.getLastKickOutUserId()) == null) {
                str = "";
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(userId, CharSequence.class, "com.byted.broadcast.lite")) && (!l.a(userId, str)) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                IVideoTalkAnchorService a3 = IVideoTalkAnchorService.a.a();
                d dVar = (a3 == null || (linkUserInfoCenter = a3.getLinkUserInfoCenter()) == null) ? null : (d) ZeusTransformUtils.preCheckCast(linkUserInfoCenter.a(userId, interactId), d.class, "com.byted.broadcast.lite");
                if (dVar == null || (a = dVar.a()) == null) {
                    return;
                }
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_leave_hint_to_anchor, "string", "ttlive_live_interact_guest_leave_hint_to_anchor"), new Object[]{d.b(a.getNickName())}));
                return;
            }
            IVideoTalkAnchorService a4 = IVideoTalkAnchorService.a.a();
            if (a4 != null) {
                a4.setLastKickOutUserId("");
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.a, com.bytedance.android.live.liveinteract.plantform.a.h.b
    public void onOnlineListChanged(List<d> list) {
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2;
        RecyclerView recyclerView;
        VideoTalkAudioMixer videoTalkAudioMixer;
        Map map;
        String str;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        HashMap hashMap5;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int i = 6;
        List<? extends d> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(6), List.class, "com.byted.broadcast.lite");
        if (af.a(list2) || list2 == null) {
            return;
        }
        int i2 = 0;
        while (i2 <= 5) {
            d dVar = new d();
            dVar.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
            i2++;
            dVar.c = i2;
            list3.add(dVar);
        }
        IVideoTalkGuestService a = IVideoTalkGuestService.b.a();
        Boolean valueOf = a != null ? Boolean.valueOf(a.isEngineOn()) : null;
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.this$0.getMDataCenter().b("data_big_party_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).size();
        int i3 = 0;
        while (i3 < size) {
            d j = ((d) ZeusTransformUtils.preCheckCast(list2.get(i3), d.class, "com.byted.broadcast.lite")).j();
            l.b(bool, "supportSendGift");
            j.B = bool.booleanValue();
            int i4 = j.c;
            if (1 <= i4 && i >= i4) {
                if (!this.this$0.getMIsAnchor() && l.a(valueOf, false)) {
                    hashMap = this.this$0.positionTypeSEI;
                    l.b(j, "info");
                    if (hashMap.containsKey(j.d())) {
                        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
                        l.b(h, "LinkInRoomDataHolder.inst()");
                        if (h.j()) {
                            int i5 = j.c;
                            hashMap5 = this.this$0.positionTypeSEI;
                            Integer num = (Integer) ZeusTransformUtils.preCheckCast(hashMap5.get(j.d()), Integer.class, "com.byted.broadcast.lite");
                            if (num == null) {
                                num = -1;
                            }
                            j.c = num.intValue() + 1;
                            int i6 = i5 - 1;
                            if (i6 >= 0 && i6 < list3.size()) {
                                list3.set(i6, new d());
                            }
                        }
                    }
                    hashMap2 = this.this$0.mediaTypesSEI;
                    if (hashMap2.containsKey(j.d())) {
                        hashMap3 = this.this$0.mediaTypesSEI;
                        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(hashMap3.get(j.d()), Integer.class, "com.byted.broadcast.lite");
                        j.y = num2 != null ? num2.intValue() : 0;
                        HashMap<String, Boolean> videoState = this.this$0.getCallBack().getVideoState();
                        l.b(videoState, "callBack.videoState");
                        Map map2 = (Map) ZeusTransformUtils.preCheckCast(videoState, Map.class, "com.byted.broadcast.lite");
                        String d = j.d();
                        hashMap4 = this.this$0.mediaTypesSEI;
                        Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(hashMap4.get(j.d()), Integer.class, "com.byted.broadcast.lite");
                        map2.put(d, Boolean.valueOf(num3 == null || num3.intValue() != 1));
                        if (j.c - 1 >= 0 && j.c - 1 < list3.size()) {
                            int i7 = j.c - 1;
                            d j2 = j.j();
                            l.b(j2, "info.copy()");
                            list3.set(i7, j2);
                        }
                    }
                } else {
                    com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
                    l.b(h2, "LinkInRoomDataHolder.inst()");
                    if (!h2.j()) {
                        j.y = 2;
                        int i8 = j.c - 1;
                        d j3 = j.j();
                        l.b(j3, "info.copy()");
                        list3.set(i8, j3);
                    } else {
                        HashMap<String, Boolean> videoState2 = this.this$0.getCallBack().getVideoState();
                        l.b(j, "info");
                        if (videoState2.containsKey(j.d())) {
                            j.y = l.a((Boolean) ZeusTransformUtils.preCheckCast(this.this$0.getCallBack().getVideoState().get(j.d()), Boolean.class, "com.byted.broadcast.lite"), false) ^ true ? 2 : 1;
                        } else {
                            HashMap hashMap6 = new HashMap();
                            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap6, Map.class, "com.byted.broadcast.lite");
                            String d2 = j.d();
                            l.b(d2, "info.interactId");
                            map3.put("error_interact_id", d2);
                            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap6, Map.class, "com.byted.broadcast.lite");
                            User a2 = j.a();
                            if (a2 == null || (str = a2.getIdStr()) == null) {
                                str = "";
                            }
                            map4.put("error_uid", str);
                            c.a("media_state_error", (Map) ZeusTransformUtils.preCheckCast(hashMap6, Map.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.d.h(), a.class, "com.byted.broadcast.lite"), false);
                        }
                        int i9 = j.c - 1;
                        d j4 = j.j();
                        l.b(j4, "info.copy()");
                        list3.set(i9, j4);
                    }
                }
            }
            i3++;
            i = 6;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            d dVar2 = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite");
            if (dVar2.a() != null) {
                map = this.this$0.zhufenIconsMap;
                User a3 = dVar2.a();
                l.b(a3, "it.user");
                dVar2.K = (String) ZeusTransformUtils.preCheckCast(map.get(a3.getSecUid()), String.class, "com.byted.broadcast.lite");
            }
        }
        if (this.this$0.getMIsAnchor()) {
            IVideoTalkAnchorService a4 = IVideoTalkAnchorService.a.a();
            if ((a4 != null ? a4.getMixStreamType() : null) == a.g.c) {
                videoTalkAudioMixer = this.this$0.audioMixer;
                if (videoTalkAudioMixer != null) {
                    videoTalkAudioMixer.updateAudioStream(list3);
                }
            }
        }
        videoCameraRoomWindowAdapterV2 = this.this$0.mGuestAdapter;
        if (videoCameraRoomWindowAdapterV2 != null) {
            videoCameraRoomWindowAdapterV2.setGuestListWithDiffUpdate(list3);
        }
        recyclerView = this.this$0.mRvGuestWindow;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        this.this$0.mOnlineList = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        if (r1.intValue() <= 0) goto L34;
     */
    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.a, com.bytedance.android.live.liveinteract.plantform.a.h.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onWaitingListChanged(java.util.List<com.bytedance.android.live.liveinteract.plantform.model.d> r5, int r6) {
        /*
            r4 = this;
            java.lang.Class<java.util.List> r6 = java.util.List.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r6, r0)
            java.util.List r5 = (java.util.List) r5
            java.lang.String r6 = "list"
            kotlin.jvm.internal.l.d(r5, r6)
            com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r6 = r4.this$0
            boolean r6 = r6.getMIsAnchor()
            if (r6 != 0) goto L2f
            java.lang.Class<com.bytedance.android.live.user.b> r6 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r6 = com.bytedance.android.live.m.e.a(r6)
            java.lang.Class<com.bytedance.android.live.user.b> r1 = com.bytedance.android.live.user.IUserService.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r1, r0)
            com.bytedance.android.live.user.b r6 = (com.bytedance.android.live.user.IUserService) r6
            com.bytedance.android.livesdk.user.f r6 = r6.user()
            boolean r6 = r6.h()
            if (r6 == 0) goto La6
        L2f:
            boolean r5 = com.bytedance.common.utility.Lists.isEmpty(r5)
            java.lang.String r6 = ""
            java.lang.String r0 = "data_video_talk_dot_with_number_show"
            if (r5 == 0) goto L43
            com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r5 = r4.this$0
            com.bytedance.ies.sdk.widgets.a r5 = r5.getMDataCenter()
            r5.a(r0, r6)
            goto La6
        L43:
            com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r5 = r4.this$0
            boolean r5 = r5.getMIsAnchor()
            r1 = 0
            if (r5 == 0) goto L69
            com.bytedance.android.live.liveinteract.plantform.a.m$a r5 = com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService.a
            com.bytedance.android.live.liveinteract.plantform.a.m r5 = r5.a()
            if (r5 == 0) goto L85
            com.bytedance.android.live.liveinteract.plantform.a.h r5 = r5.getLinkUserInfoCenter()
            if (r5 == 0) goto L85
            java.util.List r5 = r5.e()
            if (r5 == 0) goto L85
            int r5 = r5.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            goto L85
        L69:
            com.bytedance.android.live.liveinteract.plantform.a.l$a r5 = com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService.a
            com.bytedance.android.live.liveinteract.plantform.a.l r5 = r5.a()
            if (r5 == 0) goto L85
            com.bytedance.android.live.liveinteract.plantform.a.h r5 = r5.getLinkUserInfoCenter()
            if (r5 == 0) goto L85
            java.util.List r5 = r5.e()
            if (r5 == 0) goto L85
            int r5 = r5.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
        L85:
            java.lang.String r5 = java.lang.String.valueOf(r1)
            if (r1 == 0) goto L9c
            int r2 = r1.intValue()
            r3 = 99
            if (r2 <= r3) goto L95
            java.lang.String r5 = "99+"
        L95:
            int r1 = r1.intValue()
            if (r1 > 0) goto L9c
            goto L9d
        L9c:
            r6 = r5
        L9d:
            com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r5 = r4.this$0
            com.bytedance.ies.sdk.widgets.a r5 = r5.getMDataCenter()
            r5.a(r0, r6)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$infoCallback$1.onWaitingListChanged(java.util.List, int):void");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.a, com.bytedance.android.live.liveinteract.plantform.a.h.b
    public void onTicketUpdated(String userId, long ticket) {
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2;
        RecyclerView recyclerView;
        l.d(userId, "userId");
        videoCameraRoomWindowAdapterV2 = this.this$0.mGuestAdapter;
        int updateGuestTicketAndReturnPosition = videoCameraRoomWindowAdapterV2 != null ? videoCameraRoomWindowAdapterV2.updateGuestTicketAndReturnPosition(userId, ticket) : -1;
        if (updateGuestTicketAndReturnPosition < 0) {
            return;
        }
        recyclerView = this.this$0.mRvGuestWindow;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(updateGuestTicketAndReturnPosition) : null;
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class)) {
            ((VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).updateFanTicketCount(ticket);
        }
    }
}

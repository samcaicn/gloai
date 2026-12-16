package com.bytedance.android.live.liveinteract.videotalk;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.a.a.a;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EqualTalkRoomWindowManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017"}, d2 = {"com/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomWindowManager$infoCallback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$BaseCallback;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onLockListChanged", "", "lockList", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/LinkmicPositionItem;", "onOnlineListChanged", "list", "onTicketUpdated", "userId", "", "ticket", "", "onUserLeaved", "interactId", "onUserStateChanged", "foreground", "", "onWaitingListChanged", "totalCount", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EqualTalkRoomWindowManager$infoCallback$1 extends h.a<d> {
    final /* synthetic */ EqualTalkRoomWindowManager this$0;

    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.a, com.bytedance.android.live.liveinteract.plantform.a.h.b
    public void onUserStateChanged(String userId, String interactId, boolean foreground) {
        l.d(userId, "userId");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EqualTalkRoomWindowManager$infoCallback$1(EqualTalkRoomWindowManager equalTalkRoomWindowManager) {
        this.this$0 = equalTalkRoomWindowManager;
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
        int i;
        EqualTalkRoomAdapter equalTalkRoomAdapter;
        RecyclerView recyclerView;
        Map map;
        View view;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        HashMap hashMap5;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<? extends d> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(9), List.class, "com.byted.broadcast.lite");
        if (af.a(list2) || list2 == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            i = 8;
            if (i2 > 8) {
                break;
            }
            d dVar = new d();
            dVar.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
            list3.add(dVar);
            i2++;
        }
        IVideoTalkGuestService a = IVideoTalkGuestService.b.a();
        Boolean valueOf = a != null ? Boolean.valueOf(a.isEngineOn()) : null;
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.this$0.getMDataCenter().b("data_big_party_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).size();
        int i3 = 0;
        while (i3 < size) {
            d dVar2 = (d) ZeusTransformUtils.preCheckCast(list2.get(i3), d.class, "com.byted.broadcast.lite");
            l.b(bool, "supportSendGift");
            dVar2.B = bool.booleanValue();
            int i4 = dVar2.c;
            if (i4 >= 0 && i >= i4) {
                r14 = true;
                boolean z = true;
                if (!this.this$0.getMIsAnchor() && l.a(valueOf, false)) {
                    hashMap = this.this$0.positionTypeSEI;
                    if (hashMap.containsKey(dVar2.d())) {
                        int i5 = dVar2.c;
                        hashMap5 = this.this$0.positionTypeSEI;
                        Integer num = (Integer) ZeusTransformUtils.preCheckCast(hashMap5.get(dVar2.d()), Integer.class, "com.byted.broadcast.lite");
                        dVar2.c = num != null ? num.intValue() : -1;
                        list3.set(i5, new d());
                    }
                    hashMap2 = this.this$0.mediaTypesSEI;
                    if (hashMap2.containsKey(dVar2.d())) {
                        hashMap3 = this.this$0.mediaTypesSEI;
                        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(hashMap3.get(dVar2.d()), Integer.class, "com.byted.broadcast.lite");
                        dVar2.y = num2 != null ? num2.intValue() : 0;
                        HashMap<String, Boolean> videoState = this.this$0.getCallBack().getVideoState();
                        l.b(videoState, "callBack.videoState");
                        Map map2 = (Map) ZeusTransformUtils.preCheckCast(videoState, Map.class, "com.byted.broadcast.lite");
                        String d = dVar2.d();
                        hashMap4 = this.this$0.mediaTypesSEI;
                        Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(hashMap4.get(dVar2.d()), Integer.class, "com.byted.broadcast.lite");
                        if (num3 != null && num3.intValue() == 1) {
                            z = false;
                        }
                        map2.put(d, Boolean.valueOf(z));
                        int i6 = dVar2.c;
                        d j = dVar2.j();
                        l.b(j, "info.copy()");
                        list3.set(i6, j);
                    }
                } else if (this.this$0.getCallBack().getVideoState().containsKey(dVar2.d())) {
                    if ((!l.a((Boolean) ZeusTransformUtils.preCheckCast(this.this$0.getCallBack().getVideoState().get(dVar2.d()), Boolean.class, "com.byted.broadcast.lite"), false)) || this.this$0.getCallBack().getSurfaceViewMap().get(dVar2.d()) != null) {
                        dVar2.y = l.a((Boolean) ZeusTransformUtils.preCheckCast(this.this$0.getCallBack().getVideoState().get(dVar2.d()), Boolean.class, "com.byted.broadcast.lite"), false) ^ true ? 2 : 1;
                        int i7 = dVar2.c;
                        d j2 = dVar2.j();
                        l.b(j2, "info.copy()");
                        list3.set(i7, j2);
                    }
                } else if (!this.this$0.getMIsAnchorInitVideoState() && this.this$0.getMIsAnchor()) {
                    String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                    User a2 = dVar2.a();
                    l.b(a2, "info.user");
                    if (l.a(b, a2.getId())) {
                        dVar2.y = 1;
                        int i8 = dVar2.c;
                        d j3 = dVar2.j();
                        l.b(j3, "info.copy()");
                        list3.set(i8, j3);
                        HashMap<String, Boolean> videoState2 = this.this$0.getCallBack().getVideoState();
                        l.b(videoState2, "callBack.videoState");
                        ((Map) ZeusTransformUtils.preCheckCast(videoState2, Map.class, "com.byted.broadcast.lite")).put(dVar2.d(), false);
                        view = this.this$0.anchorSurfaceView;
                        if (view != null) {
                            HashMap<String, View> surfaceViewMap = this.this$0.getCallBack().getSurfaceViewMap();
                            l.b(surfaceViewMap, "callBack.surfaceViewMap");
                            ((Map) ZeusTransformUtils.preCheckCast(surfaceViewMap, Map.class, "com.byted.broadcast.lite")).put(dVar2.d(), view);
                        }
                        a.a().a(2);
                        this.this$0.setMIsAnchorInitVideoState(true);
                        this.this$0.getCallBack().invalidateSei();
                    }
                }
            }
            i3++;
            i = 8;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            d dVar3 = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite");
            if (dVar3.a() != null) {
                map = this.this$0.zhufenIconsMap;
                User a3 = dVar3.a();
                l.b(a3, "it.user");
                dVar3.K = (String) ZeusTransformUtils.preCheckCast(map.get(a3.getSecUid()), String.class, "com.byted.broadcast.lite");
            }
        }
        equalTalkRoomAdapter = this.this$0.mGuestAdapter;
        if (equalTalkRoomAdapter != null) {
            equalTalkRoomAdapter.setGuestListWithDiffUpdate(list3);
        }
        recyclerView = this.this$0.mRvLinkUserWindow;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        this.this$0.mOnlineList = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        r0 = r6.this$0.mGuestAdapter;
     */
    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.a, com.bytedance.android.live.liveinteract.plantform.a.h.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLockListChanged(java.util.List<com.bytedance.android.live.liveinteract.multianchor.g.g> r7) {
        /*
            r6 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            java.util.List r7 = (java.util.List) r7
            super.onLockListChanged(r7)
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r0 = r6.this$0
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getMGuestAdapter$p(r0)
            if (r0 == 0) goto L18
            r0.setLockList(r7)
        L18:
            r0 = 0
            if (r7 == 0) goto L81
            java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r2, r1)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L27:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L81
            java.lang.Object r3 = r2.next()
            java.lang.Class<com.bytedance.android.live.liveinteract.multianchor.g.g> r4 = com.bytedance.android.live.liveinteract.multianchor.g.g.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.liveinteract.multianchor.g.g r3 = (com.bytedance.android.live.liveinteract.multianchor.g.g) r3
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r4 = r6.this$0
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter r4 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getMGuestAdapter$p(r4)
            if (r4 == 0) goto L5d
            java.util.List r4 = r4.getGuestList()
            if (r4 == 0) goto L5d
            int r5 = r3.a
            java.lang.Object r4 = r4.get(r5)
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.model.d> r5 = com.bytedance.android.live.liveinteract.plantform.model.d.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.live.liveinteract.plantform.model.d r4 = (com.bytedance.android.live.liveinteract.plantform.model.d) r4
            if (r4 == 0) goto L5d
            int r4 = r4.z
            int r5 = r3.b
            if (r4 == r5) goto L27
        L5d:
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r0 = r6.this$0
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getMGuestAdapter$p(r0)
            if (r0 == 0) goto L7f
            java.util.List r0 = r0.getGuestList()
            if (r0 == 0) goto L7f
            int r4 = r3.a
            java.lang.Object r0 = r0.get(r4)
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.model.d> r4 = com.bytedance.android.live.liveinteract.plantform.model.d.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)
            com.bytedance.android.live.liveinteract.plantform.model.d r0 = (com.bytedance.android.live.liveinteract.plantform.model.d) r0
            if (r0 == 0) goto L7f
            int r3 = r3.b
            r0.z = r3
        L7f:
            r0 = 1
            goto L27
        L81:
            if (r0 == 0) goto L8e
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r0 = r6.this$0
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getMGuestAdapter$p(r0)
            if (r0 == 0) goto L8e
            r0.notifyDataSetChanged()
        L8e:
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r0 = r6.this$0
            java.util.ArrayList r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getMLockList$p(r0)
            r0.clear()
            if (r7 == 0) goto Laa
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r0 = r6.this$0
            java.util.ArrayList r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getMLockList$p(r0)
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r2, r1)
            java.util.Collection r7 = (java.util.Collection) r7
            r0.addAll(r7)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$infoCallback$1.onLockListChanged(java.util.List):void");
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
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r6 = r4.this$0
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
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r5 = r4.this$0
            com.bytedance.ies.sdk.widgets.a r5 = r5.getMDataCenter()
            r5.a(r0, r6)
            goto La6
        L43:
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r5 = r4.this$0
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
            com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r5 = r4.this$0
            com.bytedance.ies.sdk.widgets.a r5 = r5.getMDataCenter()
            r5.a(r0, r6)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$infoCallback$1.onWaitingListChanged(java.util.List, int):void");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.a, com.bytedance.android.live.liveinteract.plantform.a.h.b
    public void onTicketUpdated(String userId, long ticket) {
        EqualTalkRoomAdapter equalTalkRoomAdapter;
        RecyclerView recyclerView;
        l.d(userId, "userId");
        equalTalkRoomAdapter = this.this$0.mGuestAdapter;
        int updateGuestTicketAndReturnPosition = equalTalkRoomAdapter != null ? equalTalkRoomAdapter.updateGuestTicketAndReturnPosition(userId, ticket) : -1;
        if (updateGuestTicketAndReturnPosition < 0) {
            return;
        }
        recyclerView = this.this$0.mRvLinkUserWindow;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(updateGuestTicketAndReturnPosition) : null;
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class)) {
            ((EqualTalkRoomAdapter.BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class, "com.byted.broadcast.lite")).updateFanTicketCount(ticket);
        }
    }
}

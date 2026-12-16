package com.bytedance.android.livesdk.feed.drawerfeed.b;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback;
import com.bytedance.android.livesdk.feed.k.f;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;

/* compiled from: NewDrawerSmallLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends d {
    private int y;
    private ILiveDrawerFeedTabCallback z;

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.d, com.bytedance.android.livesdk.feed.drawerfeed.b.b, com.bytedance.android.livesdk.feed.i.a
    public String g() {
        return "drawer_cover";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(android.view.View r17, com.bytedance.android.livesdk.feed.dislike.a r18, com.bytedance.android.livesdk.feed.c.b r19, com.bytedance.android.livesdk.feed.k.c r20, com.bytedance.android.livesdk.feed.repository.a r21, com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource r22, io.reactivex.subjects.PublishSubject<com.bytedance.android.live.base.model.feed.FeedItem> r23, io.reactivex.subjects.PublishSubject<java.lang.Boolean> r24, io.reactivex.subjects.PublishSubject<java.lang.Object> r25, io.reactivex.subjects.PublishSubject<java.lang.Object> r26, android.view.ViewGroup r27, java.util.Map<java.lang.String, java.lang.String> r28, com.bytedance.android.livesdk.feed.IFeedLiveParams r29, com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback r30) {
        /*
            r16 = this;
            r14 = r16
            java.lang.Class<com.bytedance.android.livesdk.feed.c.b> r0 = com.bytedance.android.livesdk.feed.c.b.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r19
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            r3 = r0
            com.bytedance.android.livesdk.feed.c.b r3 = (com.bytedance.android.livesdk.feed.c.b) r3
            java.lang.Class<com.bytedance.android.livesdk.feed.repository.a> r0 = com.bytedance.android.livesdk.feed.repository.a.class
            r2 = r21
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            r5 = r0
            com.bytedance.android.livesdk.feed.repository.a r5 = (com.bytedance.android.livesdk.feed.repository.a) r5
            java.lang.Class<com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource> r0 = com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource.class
            r2 = r22
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            r6 = r0
            com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource r6 = (com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource) r6
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            r2 = r28
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            r12 = r0
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Class<com.bytedance.android.livesdk.feed.j> r0 = com.bytedance.android.livesdk.feed.IFeedLiveParams.class
            r2 = r29
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            r13 = r0
            com.bytedance.android.livesdk.feed.j r13 = (com.bytedance.android.livesdk.feed.IFeedLiveParams) r13
            java.lang.Class<com.bytedance.android.livesdk.feed.b.b> r0 = com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback.class
            r2 = r30
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            r15 = r0
            com.bytedance.android.livesdk.feed.b.b r15 = (com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback) r15
            r0 = r16
            r1 = r17
            r2 = r18
            r4 = r20
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r0 = 0
            r14.y = r0
            r0 = 1
            r14.i = r0
            r14.z = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.drawerfeed.b.e.<init>(android.view.View, com.bytedance.android.livesdk.feed.dislike.a, com.bytedance.android.livesdk.feed.c.b, com.bytedance.android.livesdk.feed.k.c, com.bytedance.android.livesdk.feed.repository.a, com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource, io.reactivex.subjects.PublishSubject, io.reactivex.subjects.PublishSubject, io.reactivex.subjects.PublishSubject, io.reactivex.subjects.PublishSubject, android.view.ViewGroup, java.util.Map, com.bytedance.android.livesdk.feed.j, com.bytedance.android.livesdk.feed.b.b):void");
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.d, com.bytedance.android.livesdk.feed.drawerfeed.b.b
    public boolean f() {
        f a;
        return (this.k == null || this.d == null || (a = this.k.a(this.d.b())) == null || !a.i() || this.z.a(this.y)) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.d, com.bytedance.android.livesdk.feed.i.b, com.bytedance.android.livesdk.feed.i.a
    public void a(FeedItem feedItem, Room room, int i) {
        this.y = i;
        super.a(feedItem, room, i);
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.b, com.bytedance.android.livesdk.feed.i.a
    public boolean a(FeedItem feedItem, boolean z, String str, Bundle bundle) {
        long[] n = this.z.n();
        if (n.length > 0) {
            bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", n);
            bundle.putBoolean("enter_from_live_follow", true);
        }
        return super.a(feedItem, z, str, bundle);
    }

    @Override // com.bytedance.android.livesdk.feed.i.a
    public String l() {
        String innerUrl = com.bytedance.android.live.m.e.a(m.class) != null ? ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getInnerUrl() : "";
        if (TextUtils.isEmpty(innerUrl)) {
            innerUrl = this.z.e().c();
        }
        if (this.z.a(this.y) || ((Boolean) ZeusTransformUtils.preCheckCast(LiveFeedSettings.DRAWER_MULTI_TAB_USE_RECOMMEND_INNER_URL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.k == null || this.d == null) {
            return innerUrl;
        }
        f a = this.k.a(this.d.b());
        if (a != null && !TextUtils.isEmpty(a.c())) {
            return a.c();
        }
        List<f> d = com.bytedance.android.livesdk.feed.tab.b.c.a().d();
        return (Lists.isEmpty(d) || d.get(0) == null) ? innerUrl : ((f) ZeusTransformUtils.preCheckCast(d.get(0), f.class, "com.byted.broadcast.lite")).b();
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.d, com.bytedance.android.livesdk.feed.drawerfeed.b.b
    public String h() {
        return TextUtils.isEmpty(this.z.m()) ? this.z.m() : "";
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.d, com.bytedance.android.livesdk.feed.drawerfeed.b.b
    public HashMap<String, String> i() {
        f a;
        HashMap<String, String> i = super.i();
        if (this.k == null || (a = this.k.a(this.d.b())) == null) {
            return i;
        }
        boolean i2 = a.i();
        String str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        if (i2) {
            i.put("is_fans", this.z.a(this.y) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        }
        if (!a.j() && !a.i()) {
            if (this.z.a(this.y)) {
                str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
            }
            i.put("is_hot", str);
        }
        return i;
    }
}

package com.bytedance.android.livesdk.feed.drawerfeed.b;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;

/* compiled from: DrawerCommonLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b extends com.bytedance.android.livesdk.feed.i_.b {
    public boolean f() {
        return false;
    }

    public String h() {
        return "";
    }

    public b(View view, com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.k_.c cVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, PublishSubject<FeedItem> publishSubject, PublishSubject<Boolean> publishSubject2, PublishSubject<Object> publishSubject3, PublishSubject<Object> publishSubject4, IFeedLiveParams iFeedLiveParams) {
        super(view, aVar, (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite"), cVar, (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite"), publishSubject, publishSubject2, publishSubject3, publishSubject4, (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite"));
        this.h = true;
    }

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public boolean a(FeedItem feedItem, boolean z, String str, Bundle bundle) {
        boolean a = super.a(feedItem, z, str, bundle);
        if (a) {
            q();
        }
        return a;
    }

    private void q() {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.feed.drawer.b(0));
    }

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public String g() {
        return (com.bytedance.android.live.m.e.a(m.class) == null || !this.h || TextUtils.equals("live_merge", ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getEnterFromMerge())) ? "live_cover" : "drawer_cover";
    }

    public HashMap<String, String> i() {
        return new HashMap<>();
    }
}

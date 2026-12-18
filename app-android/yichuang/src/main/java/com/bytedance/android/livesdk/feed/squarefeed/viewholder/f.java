package com.bytedance.android.livesdk.feed.squarefeed.viewholder;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.RotateAnimation;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.w;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.i_.b;
import com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView;
import com.bytedance.android.livesdk.feed.squarefeed.IFeedActionCallback;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

/* compiled from: TTLargeLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends b implements IPreviewViewHolder {
    private IFeedActionCallback A;
    private boolean B;
    private CompositeDisposable C;
    private View a;
    private View y;
    private TTLargeLiveCardView z;

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public String g() {
        return "live_card";
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public int j() {
        return 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(android.view.View r17, com.bytedance.android.livesdk.feed.k_.c r18, io.reactivex.subjects.PublishSubject<java.lang.Boolean> r19, com.bytedance.android.livesdk.feed.IFeedLiveParams r20, com.bytedance.android.livesdk.feed.squarefeed.IFeedActionCallback r21) {
        /*
            r16 = this;
            r12 = r16
            r13 = r17
            java.lang.Class<com.bytedance.android.livesdk.feed.j> r0 = com.bytedance.android.livesdk.feed.IFeedLiveParams.class
            java.lang.String r14 = "com.byted.broadcast.lite"
            r1 = r20
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r1, r0, r14)
            r11 = r0
            com.bytedance.android.livesdk.feed.j r11 = (com.bytedance.android.livesdk.feed.IFeedLiveParams) r11
            java.lang.Class<com.bytedance.android.livesdk.feed.squarefeed.e> r0 = com.bytedance.android.livesdk.feed.squarefeed.IFeedActionCallback.class
            r1 = r21
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r1, r0, r14)
            r15 = r0
            com.bytedance.android.livesdk.feed.squarefeed.e r15 = (com.bytedance.android.livesdk.feed.squarefeed.IFeedActionCallback) r15
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r0 = r16
            r1 = r17
            r4 = r18
            r8 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = 0
            r12.B = r0
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r12.C = r0
            int r0 = com.byted.broadcast.lite.R.id.content_container
            java.lang.String r1 = "id"
            java.lang.String r2 = "content_container"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            android.view.View r0 = r13.findViewById(r0)
            r12.a = r0
            int r0 = com.byted.broadcast.lite.R.id.live_card
            java.lang.String r2 = "live_card"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            android.view.View r0 = r13.findViewById(r0)
            java.lang.Class<com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView> r2 = com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r14)
            com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView r0 = (com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView) r0
            r12.z = r0
            r12.A = r15
            int r0 = com.byted.broadcast.lite.R.id.dislike_view
            java.lang.String r2 = "dislike_view"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            android.view.View r0 = r13.findViewById(r0)
            r12.y = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.squarefeed.viewholder.f.<init>(android.view.View, com.bytedance.android.livesdk.feed.k_.c, io.reactivex.subjects.PublishSubject, com.bytedance.android.livesdk.feed.j, com.bytedance.android.livesdk.feed.squarefeed.e):void");
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b, com.bytedance.android.livesdk.feed.i_.a
    public void a(FeedItem feedItem, final Room room, int i) {
        super.a(feedItem, room, i);
        if (room != null) {
            UIUtils.setViewVisibility(this.p, 8);
            UIUtils.setViewVisibility(this.a, 8);
            UIUtils.setViewVisibility(this.o, 8);
            this.z.setVisibility(0);
        }
        this.itemView.setOnClickListener(null);
        this.itemView.setOnLongClickListener(null);
        this.C.add(a.a().a(w.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$f$Se7TkSjCpA67UHEB-12LNIb8u8s
            public final void accept(Object obj) {
                glide.this.a((w) obj);
            }
        }));
        this.z.a(room, this.l.l(), k(), this.l.h(), ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_DISLIKE_IN_FEED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$f$9h4jQZB7c8c2NYU6Zarq1gV08bI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                glide.this.a(room, view);
            }
        } : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, View view) {
        this.A.a(IFeedActionCallback.b.DISLIKE_ROOM, new IFeedActionCallback.a(room, view));
        a(0, NormalGiftView.ALPHA_180);
        this.B = true;
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public void a(FeedItem feedItem) {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle2.putString("live_source", "live_big_picture");
        String a = this.d.a();
        if (a.contains("live") && this.g != null) {
            a = this.g.f();
            if (TextUtils.isEmpty(a)) {
                a = "live_merge_null";
            }
        }
        bundle2.putString("subtab", a);
        bundle.putString("source", a);
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle2);
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, feedItem.logPb);
        bundle.putString("request_id", feedItem.resId);
        if (this.g != null) {
            bundle.putString("live.intent.extra.USER_FROM", String.valueOf(this.g.k()));
        }
        bundle.putString("enter_from", "live");
        bundle.putString("enter_from_merge", a);
        if (feedItem.isRecommendCard) {
            bundle.putString("enter_from_merge_recommend", "pop_card");
        }
        if (!TextUtils.isEmpty(feedItem.liveReason)) {
            bundle.putString("live_reason", feedItem.liveReason);
        }
        bundle.putString("enter_method", "live_cover");
        a(feedItem, true, "big_picture", bundle);
    }

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public String k() {
        return this.l.i();
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.viewholder.IPreviewViewHolder
    public void L_() {
        TTLargeLiveCardView tTLargeLiveCardView = this.z;
        if (tTLargeLiveCardView != null) {
            tTLargeLiveCardView.startPreview();
        }
    }

    public void a() {
        super.a();
        M_();
        this.C.dispose();
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.viewholder.IPreviewViewHolder
    public void M_() {
        TTLargeLiveCardView tTLargeLiveCardView = this.z;
        if (tTLargeLiveCardView != null) {
            tTLargeLiveCardView.stopPreview(false);
        }
    }

    private void a(int i, int i2) {
        RotateAnimation rotateAnimation = new RotateAnimation(i, i2, this.y.getMeasuredWidth() / 2, this.y.getMeasuredHeight() / 2);
        rotateAnimation.setDuration(100L);
        rotateAnimation.setFillAfter(true);
        this.y.startAnimation(rotateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(w wVar) {
        if (this.B) {
            a(NormalGiftView.ALPHA_180, 0);
            this.B = false;
        }
    }
}

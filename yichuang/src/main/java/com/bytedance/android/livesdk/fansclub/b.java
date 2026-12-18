package com.bytedance.android.livesdk.fansclub;

import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.FansclubStatisticMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.android.livesdk.message.model.am;
import com.bytedance.android.livesdk.message.model.an;
import com.bytedance.android.livesdk.message.model.ao;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FansClubMessagePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends n<a> implements com.ss.ugc.live.b.a.c_.g {

    /* compiled from: FansClubMessagePresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends j {
        void a(FansclubStatisticMessage fansclubStatisticMessage);

        void a(RankListAwardMessage rankListAwardMessage);

        void a(am amVar);

        void a(an anVar);

        void a(ao aoVar);

        void b(an anVar);

        void c(an anVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(aVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(a aVar) {
        super.a((b) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.FANS_CLUB_STATISTICS.getIntType(), this);
            this.d.a(MessageType.FANS_CLUB.getIntType(), this);
            this.d.a(MessageType.FANS_CLUB_REVIEW.getIntType(), this);
            this.d.a(MessageType.FANS_CLUB_GUIDE.getIntType(), this);
            this.d.a(MessageType.DAILY_RANK_AWARD.getIntType(), this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null) {
            return;
        }
        int i = AnonymousClass1.a[((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite")).getMessageType().ordinal()];
        if (i == 1) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((FansclubStatisticMessage) ZeusTransformUtils.preCheckCast(bVar2, FansclubStatisticMessage.class, "com.byted.broadcast.lite"));
            return;
        }
        if (i == 2) {
            an anVar = (an) ZeusTransformUtils.preCheckCast(bVar2, an.class, "com.byted.broadcast.lite");
            if (anVar.a == 2) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(anVar);
                return;
            } else if (anVar.a == 1) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(anVar);
                return;
            } else {
                if (anVar.a == 4) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c(anVar);
                    return;
                }
                return;
            }
        }
        if (i == 3) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((ao) ZeusTransformUtils.preCheckCast(bVar2, ao.class, "com.byted.broadcast.lite"));
        } else if (i == 4) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((am) ZeusTransformUtils.preCheckCast(bVar2, am.class, "com.byted.broadcast.lite"));
        } else {
            if (i != 5) {
                return;
            }
            RankListAwardMessage rankListAwardMessage = (RankListAwardMessage) ZeusTransformUtils.preCheckCast(bVar2, RankListAwardMessage.class, "com.byted.broadcast.lite");
            if (rankListAwardMessage.getRankType() == 100) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(rankListAwardMessage);
            }
        }
    }

    /* compiled from: FansClubMessagePresenter.java */
    /* renamed from: com.bytedance.android.livesdk.fansclub.b$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            a = iArr;
            try {
                iArr[MessageType.FANS_CLUB_STATISTICS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MessageType.FANS_CLUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MessageType.FANS_CLUB_REVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MessageType.FANS_CLUB_GUIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MessageType.DAILY_RANK_AWARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}

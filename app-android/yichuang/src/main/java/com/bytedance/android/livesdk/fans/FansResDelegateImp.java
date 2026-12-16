package com.bytedance.android.livesdk.fans;

import com.bytedance.android.live.room.fans.IFansResDelegate;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.k;

/* compiled from: FansResDelegateImp.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/fans/FansResDelegateImp;", "Lcom/bytedance/android/live/room/fans/IFansResDelegate;", "()V", "getFollowAniRes", "", "isNewFollowComp", "", "abtest", "", "getGuideActiveAniRes", "getGuideJoinFansClubAniRes", "getRenewAniRes", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.fans.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FansResDelegateImp implements IFansResDelegate {
    public static final a a = new a(null);
    private static final g b = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));

    @Override // com.bytedance.android.live.room.fans.IFansResDelegate
    public String a(boolean z, int i) {
        return z ? "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_follow_animator_new.webp" : (i == 4 || i == 2) ? "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_follow_animator_v4.webp" : "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_follow_animator.webp";
    }

    @Override // com.bytedance.android.live.room.fans.IFansResDelegate
    public String b(boolean z, int i) {
        return z ? "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_join_fan_club_guid_animator_new.webp" : (i == 4 || i == 2) ? "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_join_fan_club_guid_animator_v4.webp" : "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_join_fan_club_guid_animator.webp";
    }

    @Override // com.bytedance.android.live.room.fans.IFansResDelegate
    public String c(boolean z, int i) {
        return "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_fansclub_icon_active_guide.webp";
    }

    @Override // com.bytedance.android.live.room.fans.IFansResDelegate
    public String d(boolean z, int i) {
        return (i == 4 || i == 2) ? "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_fansclub_renew_icon_v4.webp" : "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_user_fansclub_renew_icon.webp";
    }

    /* compiled from: FansResDelegateImp.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/fans/FansResDelegateImp$Companion;", "", "()V", "instance", "Lcom/bytedance/android/livesdk/fans/FansResDelegateImp;", "getInstance", "()Lcom/bytedance/android/livesdk/fans/FansResDelegateImp;", "instance$delegate", "Lkotlin/Lazy;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.fans.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final FansResDelegateImp a() {
            g gVar = FansResDelegateImp.b;
            a aVar = FansResDelegateImp.a;
            return (FansResDelegateImp) ZeusTransformUtils.preCheckCast(gVar.a(), FansResDelegateImp.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: FansResDelegateImp.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/fans/FansResDelegateImp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.fans.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<FansResDelegateImp> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FansResDelegateImp invoke() {
            return new FansResDelegateImp();
        }
    }
}

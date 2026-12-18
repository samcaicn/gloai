package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PkCancelDialogInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/interact/PkCancelDialogInfo;", "", "()V", "avatar", "Lcom/bytedance/android/live/base/model/ImageModel;", "getAvatar", "()Lcom/bytedance/android/live/base/model/ImageModel;", "setAvatar", "(Lcom/bytedance/android/live/base/model/ImageModel;)V", "nickName", "", "getNickName", "()Ljava/lang/String;", "setNickName", "(Ljava/lang/String;)V", "recommendReason", "getRecommendReason", "setRecommendReason", "roomTags", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRivalTag;", "getRoomTags", "()Ljava/util/List;", "setRoomTags", "(Ljava/util/List;)V", "userTags", "getUserTags", "setUserTags", "transformByBattleRival", "", "battleRival", "Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRival;", "liveutility_release"}, PkCancelDialogInfo = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.interact.PkCancelDialogInfo, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkCancelDialogInfo {
    private List<? extends BattleRivalTag> a;
    private List<? extends BattleRivalTag> b;
    private String c;
    private ImageModel d;
    private String e;

    public final List<BattleRivalTag> a() {
        return this.a;
    }

    public final void a(List<? extends BattleRivalTag> list) {
        this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final List<BattleRivalTag> b() {
        return this.b;
    }

    public final void b(List<? extends BattleRivalTag> list) {
        this.b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final void a(String str) {
        this.c = str;
    }

    /* renamed from: c, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final void a(ImageModel imageModel) {
        this.d = imageModel;
    }

    /* renamed from: d, reason: from getter */
    public final ImageModel getD() {
        return this.d;
    }

    public final void b(String str) {
        this.e = str;
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void a(com.bytedance.android.livesdk.chatroom.g_.a_.j jVar) {
        kotlin.jvm.internal.l.d(jVar, "battleRival");
        this.a = jVar.d;
        this.b = jVar.e;
        this.c = jVar.f;
    }
}

package com.bytedance.android.live.base.model.video;

import android.graphics.RectF;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: LivePublishModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 F2\u00020\u0001:\u0001FB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010E\u001a\u00020%H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0007\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001a\u0010-\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000eR\u001a\u00100\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R&\u00103\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%04X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010\u001aR\u001a\u0010<\u001a\u00020=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010'\"\u0004\bD\u0010)¨\u0006G"}, d2 = {"Lcom/bytedance/android/live/base/model/video/LivePublishModel;", "", "()V", "anchor", "Lcom/bytedance/android/live/base/model/user/User;", "getAnchor", "()Lcom/bytedance/android/live/base/model/user/User;", "setAnchor", "(Lcom/bytedance/android/live/base/model/user/User;)V", "endTime", "", "getEndTime", "()J", "setEndTime", "(J)V", "isAnchor", "", "()Z", "(Z)V", "isWaterMark", "setWaterMark", "maxDuration", "", "getMaxDuration", "()I", "setMaxDuration", "(I)V", "minDuration", "getMinDuration", "setMinDuration", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "shoppingExtra", "", "getShoppingExtra", "()Ljava/lang/String;", "setShoppingExtra", "(Ljava/lang/String;)V", "source", "getSource", "setSource", "startTime", "getStartTime", "setStartTime", "title", "getTitle", "setTitle", "trackExtras", "", "getTrackExtras", "()Ljava/util/Map;", "setTrackExtras", "(Ljava/util/Map;)V", "type", "getType", "setType", "userInfoRectF", "Landroid/graphics/RectF;", "getUserInfoRectF", "()Landroid/graphics/RectF;", "setUserInfoRectF", "(Landroid/graphics/RectF;)V", "videoPath", "getVideoPath", "setVideoPath", "toString", "Companion", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.base.model.g.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LivePublishModel {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2202a = new a(null);

    /* renamed from: b, reason: collision with root package name and from toString */
    private User anchor;

    /* renamed from: c, reason: collision with root package name and from toString */
    private int type;

    /* renamed from: h, reason: from toString */
    private Room room;

    /* renamed from: i, reason: from toString */
    private boolean isAnchor;

    /* renamed from: j, reason: from toString */
    private long startTime;

    /* renamed from: k, reason: from toString */
    private long endTime;

    /* renamed from: d, reason: from toString */
    private String videoPath = "";

    /* renamed from: e, reason: from toString */
    private int minDuration = 1000;

    /* renamed from: f, reason: from toString */
    private int maxDuration = 90000;

    /* renamed from: g, reason: from toString */
    private RectF userInfoRectF = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    private int l = 1;
    private String m = "";
    private String n = "";
    private Map<String, String> o = ak.a(new n[]{t.a("anchor_id", ""), t.a("draft_item_id", ""), t.a("draft_from_source", ""), t.a("is_ecom", ""), t.a("room_id", ""), t.a("enter_from", ""), t.a("shoot_way", ""), t.a("content_type", ""), t.a("content_source", "")});

    /* compiled from: LivePublishModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/base/model/video/LivePublishModel$Companion;", "", "()V", "SOURCE_AUDIENCE_BACKTRACE", "", "SOURCE_BACKTRACK", "SOURCE_HIGHLIGHT", "SOURCE_RECORD", "TYPE_DRAFT", "TYPE_PUBLISH", "livebase_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.base.model.g.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(User user) {
        this.anchor = user;
    }

    public final void a(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.videoPath = str;
    }

    public final void b(int i) {
        this.maxDuration = i;
    }

    public final void a(RectF rectF) {
        l.d(rectF, "<set-?>");
        this.userInfoRectF = rectF;
    }

    public final void a(Room room) {
        this.room = room;
    }

    public final void a(boolean z) {
        this.isAnchor = z;
    }

    public final void a(long j) {
        this.startTime = j;
    }

    public final void b(long j) {
        this.endTime = j;
    }

    public final void c(int i) {
        this.l = i;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.m = str;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.n = str;
    }

    public final void a(Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "<set-?>");
        this.o = map2;
    }

    public String toString() {
        return "LivePublishModel(anchor=" + this.anchor + ", type=" + this.type + ", videoPath='" + this.videoPath + "', minDuration=" + this.minDuration + ", maxDuration=" + this.maxDuration + ", userInfoRectF=" + this.userInfoRectF + ", room=" + this.room + ", isAnchor=" + this.isAnchor + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ')';
    }
}

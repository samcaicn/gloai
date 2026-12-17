package com.bytedance.android.livesdk.jsbridge.methods.profile;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.filter.y;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: ReportUserMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0002¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/profile/ReportUserMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/bytedance/android/livesdk/jsbridge/methods/profile/ReportUserMethod$Params;", "", "()V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "logForReportClicked", "fromSource", "", "toUserId", "", "reportLiveComment", "Landroid/content/Context;", "commentReportModel", "Lcom/bytedance/android/livesdk/chatroom/event/CommentReportModel;", "roomId", "Params", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ReportUserMethod extends f<a, ab> {
    public /* synthetic */ Object invoke(Object obj, g gVar) {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
        return ab.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bytedance.android.livesdk.jsbridge.methods.profile.ReportUserMethod.a r22, com.bytedance.ies.web.jsbridge2.g r23) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.jsbridge.methods.profile.ReportUserMethod.a(com.bytedance.android.livesdk.jsbridge.methods.b.d$a, com.bytedance.ies.web.jsbridge2.g):void");
    }

    private final void a(Context context, com.bytedance.android.livesdk.chatroom.event.g gVar, long j) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        SettingKey<String> settingKey = LiveSettingKeys.LIVE_COMMENT_REPORT_URL;
        l.b(settingKey, "LiveSettingKeys.LIVE_COMMENT_REPORT_URL");
        UrlBuilder urlBuilder = new UrlBuilder((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        urlBuilder.addParam("comment", Uri.encode(gVar.c()));
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(gVar.b(), CharSequence.class, "com.byted.broadcast.lite"))) {
            urlBuilder.addParam("sec_reported_user_id", gVar.b());
        } else {
            urlBuilder.addParam("reported_user_id", gVar.a());
        }
        urlBuilder.addParam("msg_id", gVar.d());
        urlBuilder.addParam("chat_type", gVar.getType());
        urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, j);
        i a2 = h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a2, t.class)) {
            if (((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("enter_from_merge")) {
                urlBuilder.addParam("enter_from_merge", (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite"));
            }
            if (((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("enter_method")) {
                urlBuilder.addParam("enter_method", (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("enter_method"), String.class, "com.byted.broadcast.lite"));
            }
            if (((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("action_type")) {
                urlBuilder.addParam("action_type", (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("action_type"), String.class, "com.byted.broadcast.lite"));
            }
        }
        i a3 = h.a().a(Room.class);
        if (ZeusTransformUtils.instanceOf(a3, y.class)) {
            if (((y) ZeusTransformUtils.preCheckCast(a3, y.class, "com.byted.broadcast.lite")).a().containsKey("anchor_id")) {
                urlBuilder.addParam("anchor_id", (String) ZeusTransformUtils.preCheckCast(((y) ZeusTransformUtils.preCheckCast(a3, y.class, "com.byted.broadcast.lite")).a().get("anchor_id"), String.class, "com.byted.broadcast.lite"));
            }
            if (((y) ZeusTransformUtils.preCheckCast(a3, y.class, "com.byted.broadcast.lite")).a().containsKey(DefaultLivePlayerActivity.LOG_PB)) {
                urlBuilder.addParam(DefaultLivePlayerActivity.LOG_PB, (String) ZeusTransformUtils.preCheckCast(((y) ZeusTransformUtils.preCheckCast(a3, y.class, "com.byted.broadcast.lite")).a().get(DefaultLivePlayerActivity.LOG_PB), String.class, "com.byted.broadcast.lite"));
            }
            if (((y) ZeusTransformUtils.preCheckCast(a3, y.class, "com.byted.broadcast.lite")).a().containsKey("request_id")) {
                urlBuilder.addParam("request_id", (String) ZeusTransformUtils.preCheckCast(((y) ZeusTransformUtils.preCheckCast(a3, y.class, "com.byted.broadcast.lite")).a().get("request_id"), String.class, "com.byted.broadcast.lite"));
            }
        }
        urlBuilder.addParam("report_type", "report_message");
        TTLiveSDKContext.getHostService().f().openLiveBrowser(urlBuilder.build(), new Bundle(), context2);
    }

    private final void a(String str, long j) {
        boolean z = l.a(UserProfileEvent.SOURCE_COMMENT, str) || l.a(UserProfileEvent.SOURCE_BARRAGE, str);
        h a2 = h.a();
        n[] nVarArr = new n[2];
        nVarArr[0] = kotlin.t.a("report_type", z ? "report_message" : "report_user");
        nVarArr[1] = kotlin.t.a("to_user_id", String.valueOf(j));
        a2.a("livesdk_live_user_report", ak.b(nVarArr), new Object[]{Room.class, new s(), j.a()});
    }

    /* compiled from: ReportUserMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/profile/ReportUserMethod$Params;", "Lcom/bytedance/android/livesdk/chatroom/event/CommentReportModel;", "()V", "fromSource", "", "getFromSource", "()Ljava/lang/String;", "setFromSource", "(Ljava/lang/String;)V", "reportSource", "getReportSource", "setReportSource", "reportType", "getReportType", "setReportType", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "user", "Lcom/bytedance/android/live/base/model/user/User;", "getUser", "()Lcom/bytedance/android/live/base/model/user/User;", "setUser", "(Lcom/bytedance/android/live/base/model/user/User;)V", "vertical", "", "getVertical", "()Z", "setVertical", "(Z)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.b.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends com.bytedance.android.livesdk.chatroom.event.g {

        @SerializedName("user")
        private User a;

        @SerializedName("room")
        private Room b;

        @SerializedName("from_source")
        private String c;

        @SerializedName("report_source")
        private String d;

        @SerializedName("is_vertical")
        private boolean e = true;

        @SerializedName("report_type")
        private String f;

        /* renamed from: e, reason: from getter */
        public final User getA() {
            return this.a;
        }

        /* renamed from: f, reason: from getter */
        public final Room getB() {
            return this.b;
        }

        /* renamed from: g, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* renamed from: h, reason: from getter */
        public final String getD() {
            return this.d;
        }

        /* renamed from: i, reason: from getter */
        public final String getF() {
            return this.f;
        }
    }
}

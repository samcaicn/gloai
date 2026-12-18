package com.bytedance.android.livesdk.chatroom.room;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.h_;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: RoomEnterInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010A\u001a\u0004\u0018\u00010\u0006J\u0006\u0010B\u001a\u00020\u0006R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0004R\"\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0015\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u0011R\"\u0010\u0018\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u0011R\"\u0010\u001b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u0011R\"\u0010\u001e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u0011R\"\u0010!\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u0011R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010*\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010\u0011R\"\u0010-\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u0011R\u0011\u00100\u001a\u000201¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\"\u00104\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\t\"\u0004\b6\u0010\u0011R\u0011\u00107\u001a\u000208¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\"\u0010;\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\t\"\u0004\b=\u0010\u0011R\"\u0010>\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\t\"\u0004\b@\u0010\u0011¨\u0006C"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/RoomEnterInfo;", "", "args", "Landroid/os/Bundle;", "(Landroid/os/Bundle;)V", "cpsTrack", "", "kotlin.jvm.PlatformType", "getCpsTrack", "()Ljava/lang/String;", "enterExtra", "getEnterExtra", "()Landroid/os/Bundle;", "setEnterExtra", "enterFrom", "getEnterFrom", "setEnterFrom", "(Ljava/lang/String;)V", "enterFromRecommend", "getEnterFromRecommend", "setEnterFromRecommend", "enterFromUid", "getEnterFromUid", "setEnterFromUid", "enterLiveSource", "getEnterLiveSource", "setEnterLiveSource", "enterMerge", "getEnterMerge", "setEnterMerge", "enterMethod", "getEnterMethod", "setEnterMethod", "enterType", "getEnterType", "setEnterType", "fromNotification", "", "getFromNotification", "()Z", "setFromNotification", "(Z)V", "logPb", "getLogPb", "setLogPb", "requestId", "getRequestId", "setRequestId", "scenario", "", "getScenario", "()I", "schema", "getSchema", "setSchema", "shareUserId", "", "getShareUserId", "()J", "sourceType", "getSourceType", "setSourceType", "userFrom", "getUserFrom", "setUserFrom", "getLiveReason", "makeEnterRoomSource", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomEnterInfo {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private final long l;
    private final int m;
    private Bundle n;
    private boolean o;
    private final String p;
    private String q;

    public RoomEnterInfo(Bundle bundle) {
        String string;
        String string2;
        String string3;
        Long d;
        l.d(bundle, "args");
        this.a = bundle.getString("live.intent.extra.ENTER_TYPE", "click");
        this.b = bundle.getString("live.intent.extra.ENTER_LIVE_SOURCE", "");
        this.c = bundle.getString("enter_from_merge_recommend");
        this.d = bundle.getString("enter_from");
        this.e = bundle.getString("enter_from_merge");
        this.f = bundle.getString("enter_method");
        this.g = bundle.getString("live.intent.extra.SOURCE_EXTRA");
        this.h = bundle.getString("enter_from_user_id", "");
        this.i = bundle.getString("live.intent.extra.REQUEST_ID", null);
        this.j = bundle.getString("live.intent.extra.LOG_PB", null);
        this.k = bundle.getString("live.intent.extra.USER_FROM", "");
        String string4 = bundle.getString("share_user_id");
        this.l = (string4 == null || (d = n.d(string4)) == null) ? 0L : d.longValue();
        this.m = bundle.getInt("live.intent.extra.SCENARIO", 0);
        this.n = h.a(bundle);
        this.o = bundle.getBoolean("from_notification", false);
        this.p = bundle.getString("live.intent.extra.ENTER_ROOM_CPS_TRACK", "");
        this.q = bundle.getString("extra_live_enter_room_handle_schema");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.i, CharSequence.class, "com.byted.broadcast.lite"))) {
            Bundle bundle2 = this.n;
            if (bundle2 == null || (string3 = bundle2.getString("live.intent.extra.REQUEST_ID")) == null) {
                Bundle bundle3 = this.n;
                string3 = bundle3 != null ? bundle3.getString("request_id", "") : null;
            }
            this.i = string3;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.j, CharSequence.class, "com.byted.broadcast.lite"))) {
            Bundle bundle4 = this.n;
            if (bundle4 == null || (string2 = bundle4.getString("live.intent.extra.LOG_PB")) == null) {
                Bundle bundle5 = this.n;
                string2 = bundle5 != null ? bundle5.getString(DefaultLivePlayerActivity.LOG_PB, "") : null;
            }
            this.j = string2;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.k, CharSequence.class, "com.byted.broadcast.lite")) || l.a(IHostAction.IBeautyValueChangeService.GENDER_MALE, this.k)) {
            Bundle bundle6 = this.n;
            this.k = (bundle6 == null || (string = bundle6.getString("live.intent.extra.USER_FROM", "")) == null) ? "" : string;
        }
        if (this.c == null) {
            Bundle bundle7 = this.n;
            this.c = bundle7 != null ? bundle7.getString("enter_from_merge_recommend", "") : null;
        }
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final void a(String str) {
        this.a = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: e, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* renamed from: f, reason: from getter */
    public final String getG() {
        return this.g;
    }

    public final void b(String str) {
        this.h = str;
    }

    /* renamed from: g, reason: from getter */
    public final String getH() {
        return this.h;
    }

    /* renamed from: h, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* renamed from: i, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    /* renamed from: j, reason: from getter */
    public final String getK() {
        return this.k;
    }

    /* renamed from: k, reason: from getter */
    public final long getL() {
        return this.l;
    }

    /* renamed from: l, reason: from getter */
    public final int getM() {
        return this.m;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    /* renamed from: n, reason: from getter */
    public final String getP() {
        return this.p;
    }

    /* renamed from: o, reason: from getter */
    public final String getQ() {
        return this.q;
    }

    public final String p() {
        String str;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || n.a(charSequence))) {
            String str2 = this.d;
            l.b(str2, "enterFrom");
            return str2;
        }
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(this.e, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence2 == null || n.a(charSequence2))) {
            CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.preCheckCast(this.f, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence3 == null || n.a(charSequence3)) {
                str = this.e;
            } else {
                str = this.e + '-' + this.f;
            }
        } else {
            i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
            if (ZeusTransformUtils.instanceOf(a, t.class)) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite")).a().get("enter_from"), String.class, "com.byted.broadcast.lite");
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite")).a().get("source"), String.class, "com.byted.broadcast.lite");
                String str5 = str4 != null ? str4 : "";
                Map a2 = ((t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite")).a();
                k.a(str3, str5, a2);
                str = ((String) ZeusTransformUtils.preCheckCast(a2.get("enter_from_merge"), String.class, "com.byted.broadcast.lite")) + '-' + ((String) ZeusTransformUtils.preCheckCast(a2.get("enter_method"), String.class, "com.byted.broadcast.lite"));
            } else {
                str = "";
            }
        }
        l.b(str, "if (!enterMerge.isNullOr…      } else \"\"\n        }");
        return str;
    }

    public final String q() {
        Map a;
        i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (a2 == null || (a = a2.a()) == null) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(a.get("live_reason"), String.class, "com.byted.broadcast.lite");
    }
}

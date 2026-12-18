package com.bytedance.android.livesdk.broadcast.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.model.RoomStatsResponse;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub;
import com.bytedance.android.livesdk.broadcast.api.OpenRoomRetrofitApi;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveBroadcastFinishDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0015H\u0014J\b\u0010\u001a\u001a\u00020\u0015H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/LiveBroadcastFinishDialog;", "Lcom/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog;", "context", "Landroid/content/Context;", "isGame", "", "roomId", "", "(Landroid/content/Context;ZLjava/lang/String;)V", "layoutId", "", "getLayoutId", "()I", "tvCommentCount", "Landroid/widget/TextView;", "tvConsumeCount", "tvLikeCount", "tvNewFans", "tvTip", "tvWatchCount", "getData", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastFinishDialog extends BaseGameBroadcastDialog {
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private TextView g;
    private final boolean h;
    private final String i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastFinishDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "objectResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<d<p>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final void a(d<p> dVar) {
            String str;
            String str2;
            String str3 = "--:--";
            p.b a = ((p) ZeusTransformUtils.preCheckCast(dVar.data, p.class, "com.byted.broadcast.lite")).a();
            if (a != null) {
                try {
                    str = at.a(a.a());
                } catch (ParseException unused) {
                    str = "--:--";
                }
                try {
                    str3 = at.a(a.b());
                } catch (ParseException unused2) {
                }
                try {
                    str2 = at.a(at.b(a.b()) - at.b(a.a()));
                    l.b(str2, "TimeUtils.timeToString(stopStamp - startStamp)");
                } catch (ParseException unused3) {
                    str2 = "--";
                }
                LiveBroadcastFinishDialog.a(LiveBroadcastFinishDialog.this).setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.open_broadcast_duration, "string", "open_broadcast_duration"), new Object[]{str, str3, str2}), CharSequence.class, "com.byted.broadcast.lite"));
                LiveBroadcastFinishDialog.b(LiveBroadcastFinishDialog.this).setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(a.c()), CharSequence.class, "com.byted.broadcast.lite"));
                LiveBroadcastFinishDialog.c(LiveBroadcastFinishDialog.this).setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(a.d()), CharSequence.class, "com.byted.broadcast.lite"));
                LiveBroadcastFinishDialog.d(LiveBroadcastFinishDialog.this).setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(a.f()), CharSequence.class, "com.byted.broadcast.lite"));
                LiveBroadcastFinishDialog.e(LiveBroadcastFinishDialog.this).setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(a.e()), CharSequence.class, "com.byted.broadcast.lite"));
                LiveBroadcastFinishDialog.f(LiveBroadcastFinishDialog.this).setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(a.g()), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastFinishDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public static final /* synthetic */ TextView a(LiveBroadcastFinishDialog liveBroadcastFinishDialog) {
        TextView textView = liveBroadcastFinishDialog.b;
        if (textView == null) {
            l.c("tvTip");
        }
        return textView;
    }

    public static final /* synthetic */ TextView b(LiveBroadcastFinishDialog liveBroadcastFinishDialog) {
        TextView textView = liveBroadcastFinishDialog.c;
        if (textView == null) {
            l.c("tvLikeCount");
        }
        return textView;
    }

    public static final /* synthetic */ TextView c(LiveBroadcastFinishDialog liveBroadcastFinishDialog) {
        TextView textView = liveBroadcastFinishDialog.d;
        if (textView == null) {
            l.c("tvWatchCount");
        }
        return textView;
    }

    public static final /* synthetic */ TextView d(LiveBroadcastFinishDialog liveBroadcastFinishDialog) {
        TextView textView = liveBroadcastFinishDialog.e;
        if (textView == null) {
            l.c("tvConsumeCount");
        }
        return textView;
    }

    public static final /* synthetic */ TextView e(LiveBroadcastFinishDialog liveBroadcastFinishDialog) {
        TextView textView = liveBroadcastFinishDialog.f;
        if (textView == null) {
            l.c("tvNewFans");
        }
        return textView;
    }

    public static final /* synthetic */ TextView f(LiveBroadcastFinishDialog liveBroadcastFinishDialog) {
        TextView textView = liveBroadcastFinishDialog.g;
        if (textView == null) {
            l.c("tvCommentCount");
        }
        return textView;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBroadcastFinishDialog(android.content.Context r3, boolean r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.h = r4
            r2.i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastFinishDialog.<init>(android.content.Context, boolean, java.lang.String):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a("直播已结束");
        d();
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public int b() {
        return ZeusTransformUtils.mapRes(R.layout.open_broadcast_finish_layout, "layout", "open_broadcast_finish_layout");
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.tv_broadcast_finish_tip, "id", "tv_broadcast_finish_tip"));
        l.b(findViewById, "findViewById(R.id.tv_broadcast_finish_tip)");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_like_count, "id", "tv_like_count"));
        l.b(findViewById2, "findViewById(R.id.tv_like_count)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_watch_count, "id", "tv_watch_count"));
        l.b(findViewById3, "findViewById(R.id.tv_watch_count)");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_consume_count, "id", "tv_consume_count"));
        l.b(findViewById4, "findViewById(R.id.tv_consume_count)");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        View findViewById5 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_new_fans_count, "id", "tv_new_fans_count"));
        l.b(findViewById5, "findViewById(R.id.tv_new_fans_count)");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        View findViewById6 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_comment_count, "id", "tv_comment_count"));
        l.b(findViewById6, "findViewById(R.id.tv_comment_count)");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById6, TextView.class, "com.byted.broadcast.lite");
        i();
    }

    private final void i() {
        ((OpenRoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(OpenRoomRetrofitApi.class), OpenRoomRetrofitApi.class, "com.byted.broadcast.lite")).broadcastRoomStatus(this.i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("shoot_way", "direct_shoot");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_type", "show");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "anchor_live_ending");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_module", "live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, this.i);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", LoginStatusStub.INSTANCE.getUid());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", this.h ? "game" : "video_live");
        h.a().a("tobsdk_livesdk_assit_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }
}

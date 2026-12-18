package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.widget.widget.PairUserAdapter;
import com.bytedance.android.live.liveinteract.widget.widget.VideoFriendSelectPairDialog;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: VideoFriendPairDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001>B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\b\u0010/\u001a\u00020\rH\u0016J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\u0012\u00105\u001a\u0002012\b\u00106\u001a\u0004\u0018\u000107H\u0014J\b\u00108\u001a\u000201H\u0016J\u0016\u00109\u001a\u0002012\f\u0010:\u001a\b\u0012\u0004\u0012\u0002030;H\u0016J\u0006\u0010<\u001a\u000201J\b\u0010=\u001a\u000201H\u0002R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006?"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;", "Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$CallBack;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "showExtraButton", "", "requestPage", "", "showFrom", "", "callBack", "Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog$CallBack;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;ZLjava/lang/String;ILcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog$CallBack;)V", "adapter", "Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter;", "getAdapter", "()Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter;", "setAdapter", "(Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter;)V", "getCallBack", "()Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog$CallBack;", "setCallBack", "(Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog$CallBack;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mCoolingCountDownSubscribe", "Lio/reactivex/disposables/Disposable;", "getRequestPage", "()Ljava/lang/String;", "setRequestPage", "(Ljava/lang/String;)V", "getShowExtraButton", "()Z", "setShowExtraButton", "(Z)V", "getShowFrom", "()I", "setShowFrom", "(I)V", "getLayoutId", "onClickChangePair", "", "pairUser", "Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;", "onClickPair", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onUpdatePairSuccess", "users", "", "updateCoolingStatus", "updatePairUserList", "CallBack", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFriendPairDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog implements PairUserAdapter.b.a, VideoFriendSelectPairDialog.a {
    private Disposable a;
    private CompositeDisposable b;
    private PairUserAdapter c;
    private com.bytedance.ies.sdk.widgets.a d;
    private boolean e;
    private String f;
    private int g;
    private a h;

    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog$CallBack;", "", "onOpenPairSuccess", "", "pairUser", "Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void onOpenPairSuccess(com.bytedance.android.live.liveinteract.plantform.model.h hVar);
    }

    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog$onClickPair$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        final /* synthetic */ Room a;
        final /* synthetic */ VideoFriendPairDialog b;
        final /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.h c;

        b(Room room, VideoFriendPairDialog videoFriendPairDialog, com.bytedance.android.live.liveinteract.plantform.model.h hVar) {
            this.a = room;
            this.b = videoFriendPairDialog;
            this.c = hVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            User a;
            User a2;
            com.bytedance.android.livesdk.ao.c<Long> cVar = com.bytedance.android.livesdk.ao.b.go;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME");
            cVar.setValue(Long.valueOf(SystemClock.elapsedRealtime()));
            this.b.b();
            a h = this.b.getH();
            if (h != null) {
                h.onOpenPairSuccess(this.c);
            }
            HashMap hashMap = new HashMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            User owner = this.a.getOwner();
            String str = null;
            map.put("anchor_id", String.valueOf(owner != null ? owner.getId() : null));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.a.getId()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "party");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = this.c.a;
            map2.put("first_user_id", String.valueOf((dVar2 == null || (a2 = dVar2.a()) == null) ? null : a2.getId()));
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = this.c.b;
            if (dVar3 != null && (a = dVar3.a()) != null) {
                str = a.getId();
            }
            map3.put("second_user_id", String.valueOf(str));
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_date_pairing_success_icon_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
            this.b.dismiss();
        }
    }

    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "accept", "com/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog$onClickPair$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.h b;

        c(com.bytedance.android.live.liveinteract.plantform.model.h hVar) {
            this.b = hVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoFriendPairDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "aLong", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T, R> implements Function<T, R> {
        final /* synthetic */ long a;

        e(long j) {
            this.a = j;
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue()));
        }

        public final long a(long j) {
            return (this.a / 1000) - j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "timeLeft", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Long> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
        }

        public final void a(long j) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(VideoFriendPairDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_cooling_countdown, "id", "tv_cooling_countdown")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tv_cooling_countdown");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_video_friend_pair_cooling_countdown, "string", "ttlive_live_video_friend_pair_cooling_countdown"), new Object[]{at.a((int) (1000 * j))}), CharSequence.class, "com.byted.broadcast.lite"));
            if (j == 0) {
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(VideoFriendPairDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_cooling_countdown, "id", "tv_cooling_countdown")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView2, "tv_cooling_countdown");
                textView2.setVisibility(8);
                com.bytedance.android.livesdk.ao.c<Long> cVar = com.bytedance.android.livesdk.ao.b.go;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME");
                cVar.setValue(0L);
                VideoFriendPairDialog.this.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/ListPairUsersData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/widget/widget/VideoFriendPairDialog$updatePairUserList$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.e>> {
        final /* synthetic */ Room a;
        final /* synthetic */ VideoFriendPairDialog b;

        h(Room room, VideoFriendPairDialog videoFriendPairDialog) {
            this.a = room;
            this.b = videoFriendPairDialog;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.e> dVar) {
            List<com.bytedance.android.live.liveinteract.plantform.model.h> list;
            List<com.bytedance.android.live.liveinteract.plantform.model.h> list2;
            com.bytedance.android.live.liveinteract.plantform.model.e eVar = (com.bytedance.android.live.liveinteract.plantform.model.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.e.class, "com.byted.broadcast.lite");
            if (eVar != null && (list2 = eVar.a) != null && list2.size() > 0) {
                RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.rv_pair_user_list, "id", "rv_pair_user_list")), RecyclerView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(recyclerView, "rv_pair_user_list");
                recyclerView.setVisibility(0);
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.empty, "id", "empty")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout, "empty");
                linearLayout.setVisibility(8);
                this.b.getC().a(list2);
                this.b.getC().notifyDataSetChanged();
            }
            HashMap hashMap = new HashMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            User owner = this.a.getOwner();
            Integer num = null;
            map.put("anchor_id", String.valueOf(owner != null ? owner.getId() : null));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.a.getId()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "party");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.plantform.model.e eVar2 = (com.bytedance.android.live.liveinteract.plantform.model.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.e.class, "com.byted.broadcast.lite");
            if (eVar2 != null && (list = eVar2.a) != null) {
                num = Integer.valueOf(list.size());
            }
            map2.put("pair_cnt", String.valueOf(num));
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_date_pairing_panel_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Throwable> {
        public static final i a = new i();

        i() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            th.printStackTrace();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoFriendPairDialog(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, boolean r5, java.lang.String r6, int r7, com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog.a r8) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.live.liveinteract.widget.widget.p$a> r0 = com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog.a.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            com.bytedance.android.live.liveinteract.widget.widget.p$a r8 = (com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog.a) r8
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "requestPage"
            kotlin.jvm.internal.l.d(r6, r0)
            r2.<init>(r3)
            r2.d = r4
            r2.e = r5
            r2.f = r6
            r2.g = r7
            r2.h = r8
            io.reactivex.disposables.CompositeDisposable r4 = new io.reactivex.disposables.CompositeDisposable
            r4.<init>()
            r2.b = r4
            com.bytedance.android.live.liveinteract.widget.widget.l r4 = new com.bytedance.android.live.liveinteract.widget.widget.l
            java.lang.Class<com.bytedance.android.live.liveinteract.widget.widget.l$b$a> r5 = com.bytedance.android.live.liveinteract.widget.widget.PairUserAdapter.b.a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            com.bytedance.android.live.liveinteract.widget.widget.l$b$a r5 = (com.bytedance.android.live.liveinteract.widget.widget.PairUserAdapter.b.a) r5
            r4.<init>(r3, r5)
            r2.c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, boolean, java.lang.String, int, com.bytedance.android.live.liveinteract.widget.widget.p$a):void");
    }

    /* renamed from: c, reason: from getter */
    public final a getH() {
        return this.h;
    }

    /* renamed from: a, reason: from getter */
    public final PairUserAdapter getC() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        ((FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_back, "id", "ttlive_iv_back")), FrameLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        b();
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_pair_user_list, "id", "rv_pair_user_list")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView, "rv_pair_user_list");
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_pair_user_list, "id", "rv_pair_user_list")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView2, "rv_pair_user_list");
        recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.c, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        d();
    }

    /* compiled from: VideoFriendPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.p$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoFriendPairDialog.this.dismiss();
        }
    }

    private final void d() {
        w<Room> a2;
        RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            this.b.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getPairUserList(room.getId()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(room, this), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(i.a, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_video_friend_pair, "layout", "ttlive_dialog_video_friend_pair");
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.dispose();
    }

    @Override // com.bytedance.android.live.liveinteract.widget.widget.PairUserAdapter.b.a
    public void a(com.bytedance.android.live.liveinteract.plantform.model.h hVar) {
        String str;
        User a2;
        String id;
        User a3;
        w<Room> a4;
        kotlin.jvm.internal.l.d(hVar, "pairUser");
        RoomContext a5 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        Room room = (a5 == null || (a4 = a5.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a4.a(), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite");
            long id2 = room.getId();
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = hVar.a;
            String str2 = "";
            if (dVar == null || (a3 = dVar.a()) == null || (str = a3.getId()) == null) {
                str = "";
            }
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = hVar.b;
            if (dVar2 != null && (a2 = dVar2.a()) != null && (id = a2.getId()) != null) {
                str2 = id;
            }
            this.b.add(linkAnchorApi.openPair(id2, str, str2).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(room, this, hVar), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(hVar), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        com.bytedance.android.livesdk.ao.c<Long> cVar = com.bytedance.android.livesdk.ao.b.go;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME");
        Long l = (Long) ZeusTransformUtils.preCheckCast(cVar.getValue(), Long.class, "com.byted.broadcast.lite");
        if (l == null || l.longValue() != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            com.bytedance.android.livesdk.ao.c<Long> cVar2 = com.bytedance.android.livesdk.ao.b.go;
            kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME");
            Long value = cVar2.getValue();
            kotlin.jvm.internal.l.b(value, "LivePluginProperties.VID…IEND_OPEN_PAIR_TIME.value");
            long longValue = elapsedRealtime - ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue();
            SettingKey<Long> settingKey = LiveConfigSettingKeys.VIDEO_FRIEND_OPEN_PAIR_DURATION;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.VI…FRIEND_OPEN_PAIR_DURATION");
            Object value2 = settingKey.getValue();
            kotlin.jvm.internal.l.b(value2, "LiveConfigSettingKeys.VI…_OPEN_PAIR_DURATION.value");
            if (longValue < ((Number) ZeusTransformUtils.preCheckCast(value2, Number.class, "com.byted.broadcast.lite")).longValue()) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_cooling_countdown, "id", "tv_cooling_countdown")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "tv_cooling_countdown");
                textView.setVisibility(0);
                this.c.a(2);
                SettingKey<Long> settingKey2 = LiveConfigSettingKeys.VIDEO_FRIEND_OPEN_PAIR_DURATION;
                kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.VI…FRIEND_OPEN_PAIR_DURATION");
                long longValue2 = ((Number) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Number.class, "com.byted.broadcast.lite")).longValue();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                com.bytedance.android.livesdk.ao.c<Long> cVar3 = com.bytedance.android.livesdk.ao.b.go;
                kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME");
                Long value3 = cVar3.getValue();
                kotlin.jvm.internal.l.b(value3, "LivePluginProperties.VID…IEND_OPEN_PAIR_TIME.value");
                long longValue3 = longValue2 - (elapsedRealtime2 - ((Number) ZeusTransformUtils.preCheckCast(value3, Number.class, "com.byted.broadcast.lite")).longValue());
                Disposable disposable = this.a;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.a = com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take((longValue3 / 1000) + 1).map((Function) ZeusTransformUtils.preCheckCast(new e(longValue3), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite"));
                this.c.notifyDataSetChanged();
            }
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_cooling_countdown, "id", "tv_cooling_countdown")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "tv_cooling_countdown");
        textView2.setVisibility(8);
        com.bytedance.android.livesdk.ao.c<Long> cVar4 = com.bytedance.android.livesdk.ao.b.go;
        kotlin.jvm.internal.l.b(cVar4, "LivePluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME");
        cVar4.setValue(0L);
        this.c.a(1);
        this.c.notifyDataSetChanged();
    }

    @Override // com.bytedance.android.live.liveinteract.widget.widget.PairUserAdapter.b.a
    public void b(com.bytedance.android.live.liveinteract.plantform.model.h hVar) {
        User a2;
        User a3;
        User owner;
        w<Room> a4;
        kotlin.jvm.internal.l.d(hVar, "pairUser");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        new VideoFriendSelectPairDialog(context, this.d, hVar, (VideoFriendSelectPairDialog.a) ZeusTransformUtils.preCheckCast(this, VideoFriendSelectPairDialog.a.class, "com.byted.broadcast.lite")).show();
        RoomContext a5 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        String str = null;
        Room room = (a5 == null || (a4 = a5.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a4.a(), Room.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_id", String.valueOf((room == null || (owner = room.getOwner()) == null) ? null : owner.getId()));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room != null ? Long.valueOf(room.getId()) : null));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "party");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.plantform.model.d dVar = hVar.a;
        map.put("first_user_id", String.valueOf((dVar == null || (a3 = dVar.a()) == null) ? null : a3.getId()));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = hVar.b;
        if (dVar2 != null && (a2 = dVar2.a()) != null) {
            str = a2.getId();
        }
        map2.put("second_user_id", String.valueOf(str));
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_date_pairing_replace_icon_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.widget.widget.VideoFriendSelectPairDialog.a
    public void a(List<com.bytedance.android.live.liveinteract.plantform.model.h> list) {
        List<? extends com.bytedance.android.live.liveinteract.plantform.model.h> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "users");
        if (list2.size() > 0) {
            RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_pair_user_list, "id", "rv_pair_user_list")), RecyclerView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(recyclerView, "rv_pair_user_list");
            recyclerView.setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.empty, "id", "empty")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "empty");
            linearLayout.setVisibility(8);
            this.c.a(list2);
            this.c.notifyDataSetChanged();
        }
    }
}

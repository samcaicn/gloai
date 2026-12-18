package com.bytedance.android.livesdk.chatroom.broadcast.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.impl.utils.f;
import com.bytedance.android.live.network.response.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.utils.bh;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveRealStartUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/broadcast/utils/LiveRealStartUtils;", "", "()V", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRealStartUtils {
    public static final a a = new a(null);

    /* compiled from: LiveRealStartUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002JB\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u001c\u0010\u0017\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J$\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u0004H\u0002¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/broadcast/utils/LiveRealStartUtils$Companion;", "", "()V", "dismissLoadingDialog", "", "loadingDialog", "Landroid/app/Dialog;", "getLiveTypeStr", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onLiveRealStart", "event", "Lcom/bytedance/android/livesdk/event/LiveRealStartEvent;", "activity", "Landroid/app/Activity;", "mRoom", "mBackgroundView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mBackgroundDrawable", "Landroid/graphics/drawable/Drawable;", "callBack", "Lcom/bytedance/android/livesdk/chatroom/broadcast/utils/LiveRealStartUtils$Companion$RealStartCallback;", "setBackgroundView", "showTrialFailDialog", "e", "", "takeTrialDuration", "trackLiveTakeFail", "trackLiveTakeSuccess", "RealStartCallback", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        /* compiled from: LiveRealStartUtils.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/broadcast/utils/LiveRealStartUtils$Companion$RealStartCallback;", "", "onRealStartSuccess", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.a.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public interface InterfaceC0056a {
            void a(Room room);
        }

        /* compiled from: LiveRealStartUtils.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "r", "Lcom/bytedance/android/live/network/response/StartLiveResponse;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.a.a$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b<T> implements Consumer<e<Room>> {
            final /* synthetic */ InterfaceC0056a a;
            final /* synthetic */ Dialog b;

            b(InterfaceC0056a interfaceC0056a, Dialog dialog) {
                this.a = (InterfaceC0056a) ZeusTransformUtils.wrapperContextForParams(interfaceC0056a, InterfaceC0056a.class, "com.byted.broadcast.lite");
                this.b = dialog;
            }

            public /* synthetic */ void accept(Object obj) {
                a((e) ZeusTransformUtils.preCheckCast(obj, e.class, "com.byted.broadcast.lite"));
            }

            public final void a(e<Room> eVar) {
                l.d(eVar, "r");
                this.a.a((Room) ZeusTransformUtils.preCheckCast(eVar.b, Room.class, "com.byted.broadcast.lite"));
                LiveRealStartUtils.a.b();
                LiveRealStartUtils.a.a(this.b);
                glide.a().i();
            }
        }

        /* compiled from: LiveRealStartUtils.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "e", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.a.a$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class c<T> implements Consumer<Throwable> {
            final /* synthetic */ Dialog a;
            final /* synthetic */ Activity b;

            c(Dialog dialog, Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                this.a = dialog;
                this.b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Throwable th) {
                a aVar = LiveRealStartUtils.a;
                Dialog dialog = this.a;
                l.b(dialog, "loadingDialog");
                a.a(aVar, dialog, th, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public static final /* synthetic */ void a(a aVar, Dialog dialog, Throwable th, Activity activity) {
            aVar.a(dialog, th, (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.event.g gVar, Activity activity, Room room, HSImageView hSImageView, Drawable drawable, InterfaceC0056a interfaceC0056a) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            InterfaceC0056a interfaceC0056a2 = (InterfaceC0056a) ZeusTransformUtils.wrapperContextForParams(interfaceC0056a, InterfaceC0056a.class, "com.byted.broadcast.lite");
            l.d(interfaceC0056a2, "callBack");
            if (activity2 == null) {
                return;
            }
            f a = glide.a();
            l.b(a, "TrialBroadcastHelper.getInstance()");
            if (a.b() && gVar != null && gVar.c()) {
                f a2 = glide.a();
                l.b(a2, "TrialBroadcastHelper.getInstance()");
                HashMap<String, String> g = a2.g();
                if (g != null) {
                    ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(hSImageView, drawable);
                    Dialog a3 = bh.a((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"));
                    a3.setCancelable(false);
                    a3.setCanceledOnTouchOutside(false);
                    ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(room);
                    a3.show();
                    f a4 = glide.a();
                    l.b(a4, "TrialBroadcastHelper.getInstance()");
                    a4.b(false);
                    glide.a().a(false);
                    ((Map) ZeusTransformUtils.preCheckCast(g, Map.class, "com.byted.broadcast.lite")).put("live_agreement", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                    ((Map) ZeusTransformUtils.preCheckCast(g, Map.class, "com.byted.broadcast.lite")).put("live_answer", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                    ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).createRoom(g).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(interfaceC0056a2, a3), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(a3, activity2), Consumer.class, "com.byted.broadcast.lite"));
                }
            }
        }

        private final void a() {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("is_pre_trial", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_take_fail", map, new Object[0]);
        }

        private final void a(Room room) {
            f a = glide.a();
            l.b(a, "TrialBroadcastHelper.getInstance()");
            if (a.b()) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("live_type", ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b(room));
                String idStr = room != null ? room.getIdStr() : "";
                l.b(idStr, "if (room != null) room.idStr else \"\"");
                map.put(DefaultLivePlayerActivity.ROOM_ID, idStr);
                f a2 = glide.a();
                l.b(a2, "TrialBroadcastHelper.getInstance()");
                String d2 = a2.d();
                l.b(d2, "TrialBroadcastHelper.get…ce().trialTimeInSecondStr");
                map.put("duration", d2);
                com.bytedance.android.livesdk.log.h.a().a("livesdk_live_take_trial_duration", map, new Object[0]);
            }
        }

        private final String b(Room room) {
            LiveMode streamType;
            if (room == null || (streamType = room.getStreamType()) == null) {
                return "video_live";
            }
            int i = com.bytedance.android.livesdk.chatroom.broadcast.utils.b.a[streamType.ordinal()];
            return i != 1 ? i != 2 ? "video_live" : "third_party" : "voice_live";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b() {
            f a = glide.a();
            l.b(a, "TrialBroadcastHelper.getInstance()");
            Map<String, String> h = a.h();
            if (h != null) {
                h.put("is_pre_trial", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                com.bytedance.android.livesdk.log.h.a().a("livesdk_live_take", h, new Object[0]);
            }
        }

        private final void a(Dialog dialog, Throwable th, Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            glide.a().i();
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a();
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(dialog);
            if (!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) || activity2 == null) {
                return;
            }
            new al.a((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), 1).a((CharSequence) ZeusTransformUtils.preCheckCast("提示", CharSequence.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c(), CharSequence.class, "com.byted.broadcast.lite")).a(false).b(false).a((CharSequence) ZeusTransformUtils.preCheckCast("结束试播", CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new d(activity2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a().show();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveRealStartUtils.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.a.a$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d implements DialogInterface.OnClickListener {
            final /* synthetic */ Activity a;

            d(Activity activity) {
                this.a = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.finish();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Dialog dialog) {
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            dialog.dismiss();
        }

        private final void a(HSImageView hSImageView, Drawable drawable) {
            if (hSImageView == null) {
                return;
            }
            if (drawable != null) {
                hSImageView.setImageDrawable(drawable);
                hSImageView.setVisibility(0);
                return;
            }
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite");
            IService a = com.bytedance.android.live.m.e.a(m.class);
            l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if ((currentRoom != null ? currentRoom.getOwner() : null) != null) {
                User owner = currentRoom.getOwner();
                l.b(owner, "room.owner");
                imageModel = owner.getAvatarThumb();
            }
            if (imageModel == null) {
                return;
            }
            hSImageView.setVisibility(0);
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, imageModel, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, an.b() / an.a(), (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
        }
    }
}

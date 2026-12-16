package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.config.LiveFastMatchConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback;
import com.bytedance.c.a.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ChatRoomGuestSettingDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u001f\u001a\u00020\u000bH\u0016J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020!H\u0002J\u0012\u0010$\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020!H\u0016J\b\u0010(\u001a\u00020!H\u0002J\b\u0010)\u001a\u00020!H\u0002J\u0010\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u000bH\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/ChatRoomGuestSettingDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "showExtraButton", "", "requestPage", "", "showFrom", "", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;ZLjava/lang/String;I)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getRequestPage", "()Ljava/lang/String;", "setRequestPage", "(Ljava/lang/String;)V", "getShowExtraButton", "()Z", "setShowExtraButton", "(Z)V", "getShowFrom", "()I", "setShowFrom", "(I)V", "getLayoutId", "initLisenter", "", "initSwitchLisenter", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "showNewDistribution", "showOldDistribution", "updateNewDistributionStatus", "status", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChatRoomGuestSettingDialog extends com.bytedance.android.livesdk.widget.c {
    public static final a a = new a(null);
    private CompositeDisposable b;
    private com.bytedance.ies.sdk.widgets.a c;
    private boolean d;
    private String e;
    private int f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatRoomGuestSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        /* compiled from: ChatRoomGuestSettingDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/widget/widget/ChatRoomGuestSettingDialog$initLisenter$2$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
            final /* synthetic */ Room a;
            final /* synthetic */ c b;
            final /* synthetic */ JSONArray c;
            final /* synthetic */ boolean d;

            a(Room room, c cVar, JSONArray jSONArray, boolean z) {
                this.a = room;
                this.b = cVar;
                this.c = jSONArray;
                this.d = z;
            }

            public /* synthetic */ void accept(Object obj) {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
                Room room;
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gs;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH");
                cVar.setValue(Boolean.valueOf(this.d));
                if (((ChatMatchViewModel) ZeusTransformUtils.preCheckCast(com.bytedance.c.a.j.a(ChatMatchWidget.a, ChatMatchViewModel.class), ChatMatchViewModel.class, "com.byted.broadcast.lite")) == null || (room = this.a) == null) {
                    return;
                }
                new ChatMatchLogger(room).b(this.d);
            }
        }

        /* compiled from: ChatRoomGuestSettingDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b<T> implements Consumer<Throwable> {
            public static final b a = new b();

            b() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Throwable th) {
                kotlin.jvm.internal.l.d(th, "throwable");
                th.printStackTrace();
            }
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            w<Room> a2;
            int ordinal;
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                if (z) {
                    ordinal = LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal();
                } else {
                    ordinal = LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal();
                }
                jSONObject2.put("status", ordinal);
                jSONObject.put("key", 3);
                jSONObject.put("value", jSONObject2);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
            Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                ChatRoomGuestSettingDialog.this.b.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).updateAudienceSettings(room.getId(), jSONArray.toString()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(room, this, jSONArray, z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite")));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatRoomGuestSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements CompoundButton.OnCheckedChangeListener {
        e() {
        }

        /* compiled from: ChatRoomGuestSettingDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/widget/widget/ChatRoomGuestSettingDialog$initSwitchLisenter$1$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
            final /* synthetic */ JSONArray b;
            final /* synthetic */ boolean c;

            a(JSONArray jSONArray, boolean z) {
                this.b = jSONArray;
                this.c = z;
            }

            public /* synthetic */ void accept(Object obj) {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
                int i;
                String str;
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gq;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENA…ROOM_DISTRIBUTE_TO_FRIEND");
                cVar.setValue(Boolean.valueOf(this.c));
                LinkDistributeSettingDialog.a.a();
                if (this.c) {
                    i = R.string.ttlive_guest_distribute_interact_on_tips;
                    str = "ttlive_guest_distribute_interact_on_tips";
                } else {
                    i = R.string.ttlive_guest_distribute_interact_off_tips;
                    str = "ttlive_guest_distribute_interact_off_tips";
                }
                au.a(ZeusTransformUtils.mapRes(i, "string", str));
            }
        }

        /* compiled from: ChatRoomGuestSettingDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$e$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b<T> implements Consumer<Throwable> {
            public static final b a = new b();

            b() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Throwable th) {
                kotlin.jvm.internal.l.d(th, "throwable");
                th.printStackTrace();
            }
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            w<Room> a2;
            int ordinal;
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                if (z) {
                    ordinal = LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal();
                } else {
                    ordinal = LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal();
                }
                jSONObject2.put("status", ordinal);
                jSONObject.put("key", LinkmicAudienceSetting.a.ENABLE_DELEGATED_TO_FRIENDS.ordinal());
                jSONObject.put("value", jSONObject2);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
            Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                ChatRoomGuestSettingDialog.this.b.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).updateAudienceSettings(room.getId(), jSONArray.toString()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(jSONArray, z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite")));
            }
        }
    }

    /* compiled from: ChatRoomGuestSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/LinkmicAudienceSettingResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<LinkmicAudienceSettingResponse>> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<LinkmicAudienceSettingResponse> dVar) {
            List<LinkmicAudienceSetting> a;
            Integer a2;
            LinkmicAudienceSettingResponse linkmicAudienceSettingResponse = (LinkmicAudienceSettingResponse) ZeusTransformUtils.preCheckCast(dVar.data, LinkmicAudienceSettingResponse.class, "com.byted.broadcast.lite");
            if (linkmicAudienceSettingResponse == null || (a = linkmicAudienceSettingResponse.a()) == null) {
                return;
            }
            Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(a, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                LinkmicAudienceSetting linkmicAudienceSetting = (LinkmicAudienceSetting) ZeusTransformUtils.preCheckCast(it.next(), LinkmicAudienceSetting.class, "com.byted.broadcast.lite");
                Integer a3 = linkmicAudienceSetting.getA();
                if (a3 != null && a3.intValue() == 3) {
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gs;
                    kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH");
                    LinkmicAudienceSetting.b b = linkmicAudienceSetting.getB();
                    cVar.setValue(Boolean.valueOf(((b == null || (a2 = b.getA()) == null) ? LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal() : a2.intValue()) == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal()));
                    Switch r2 = (Switch) ZeusTransformUtils.preCheckCast(ChatRoomGuestSettingDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.switch_shake, "id", "switch_shake")), Switch.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(r2, "switch_shake");
                    Boolean valueOf = Boolean.valueOf(r2.isChecked());
                    kotlin.jvm.internal.l.b(com.bytedance.android.livesdk.ao.b.gs, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH");
                    if (!kotlin.jvm.internal.l.a(valueOf, (Boolean) ZeusTransformUtils.preCheckCast(r4.getValue(), Boolean.class, "com.byted.broadcast.lite"))) {
                        Switch r22 = (Switch) ZeusTransformUtils.preCheckCast(ChatRoomGuestSettingDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.switch_shake, "id", "switch_shake")), Switch.class, "com.byted.broadcast.lite");
                        kotlin.jvm.internal.l.b(r22, "switch_shake");
                        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.gs;
                        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH");
                        Boolean value = cVar2.getValue();
                        kotlin.jvm.internal.l.b(value, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH.value");
                        r22.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                    }
                }
                Integer a4 = linkmicAudienceSetting.getA();
                LinkmicAudienceSetting.a.ENABLE_DELEGATED_TO_FRIENDS.ordinal();
                if (a4 != null) {
                    a4.intValue();
                }
            }
        }
    }

    /* compiled from: ChatRoomGuestSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            th.printStackTrace();
            com.bytedance.android.live.core.b.a.e("ChatRoomGuestSettingDialog", "onCreate getAudienceSettings error");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ChatRoomGuestSettingDialog(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, boolean r5, java.lang.String r6, int r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "requestPage"
            kotlin.jvm.internal.l.d(r6, r0)
            r2.<init>(r3)
            r2.c = r4
            r2.d = r5
            r2.e = r6
            r2.f = r7
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.ChatRoomGuestSettingDialog.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, boolean, java.lang.String, int):void");
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getC() {
        return this.c;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* renamed from: c, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: d, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* compiled from: ChatRoomGuestSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/ChatRoomGuestSettingDialog$Companion;", "", "()V", "ENABLE_FASTMATCH_SHAKE", "", "SHOW_FROM_CHATROOM", "SHOW_FROM_INTERACT_AUDIENCE", "logClickDistributionSetting", "", "logClickSetting", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a() {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            IService a = com.bytedance.android.live.m.e.a(IInteractService.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…eractService::class.java)");
            int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
            TalkRoomLogUtils.a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
            TalkRoomLogUtils.a((Map<String, String>) map, currentScene);
            com.bytedance.android.livesdk.u.h.a().a("livesdk_link_setting_click", map, new Object[]{Room.class, s.class});
        }

        public final void b() {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            IService a = com.bytedance.android.live.m.e.a(IInteractService.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…eractService::class.java)");
            int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
            TalkRoomLogUtils.a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
            TalkRoomLogUtils.a((Map<String, String>) map, currentScene);
            com.bytedance.android.livesdk.u.h.a().a("livesdk_guest_connection_settings_policy_click", map, new Object[]{Room.class, s.class});
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        e();
        h();
        this.b.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).getAudienceSettings(new JSONArray().toString()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.c()) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_BIG_PARTY_ENABLE_FAST_MATCH;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_BIG_PARTY_ENABLE_FAST_MATCH");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_BIG…Y_ENABLE_FAST_MATCH.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                SettingKey<LiveFastMatchConfig> settingKey2 = LiveSettingKeys.LIVE_FAST_MATCH_SETTINGS;
                kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_FAST_MATCH_SETTINGS");
                if (((LiveFastMatchConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), LiveFastMatchConfig.class, "com.byted.broadcast.lite")).c()) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.shake_ctrl_container, "id", "shake_ctrl_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(constraintLayout, "shake_ctrl_container");
                    constraintLayout.setVisibility(0);
                    Switch r0 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_shake, "id", "switch_shake")), Switch.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(r0, "switch_shake");
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gs;
                    kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH");
                    Boolean value2 = cVar.getValue();
                    kotlin.jvm.internal.l.b(value2, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH.value");
                    r0.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                }
            }
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.shake_ctrl_container, "id", "shake_ctrl_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout2, "shake_ctrl_container");
            constraintLayout2.setVisibility(8);
        } else {
            SettingKey<LiveFastMatchConfig> settingKey3 = LiveSettingKeys.LIVE_FAST_MATCH_SETTINGS;
            kotlin.jvm.internal.l.b(settingKey3, "LiveSettingKeys.LIVE_FAST_MATCH_SETTINGS");
            if (!((LiveFastMatchConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), LiveFastMatchConfig.class, "com.byted.broadcast.lite")).c()) {
                ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.shake_ctrl_container, "id", "shake_ctrl_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout3, "shake_ctrl_container");
                constraintLayout3.setVisibility(8);
            } else {
                ConstraintLayout constraintLayout4 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.shake_ctrl_container, "id", "shake_ctrl_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout4, "shake_ctrl_container");
                constraintLayout4.setVisibility(0);
                Switch r02 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_shake, "id", "switch_shake")), Switch.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(r02, "switch_shake");
                com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.gs;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH");
                Boolean value3 = cVar2.getValue();
                kotlin.jvm.internal.l.b(value3, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH.value");
                r02.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            }
        }
        int a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.a.f.a.a();
        if (a2 == 1) {
            g();
        } else {
            if (a2 != 2) {
                return;
            }
            f();
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar3 = com.bytedance.android.livesdk.ao.b.gp;
            kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            a(((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar3.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f() {
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ll_link_distribute_more, "id", "ll_link_distribute_more")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "ll_link_distribute_more");
        linearLayout.setVisibility(0);
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.placeholder, "id", "placeholder"));
        kotlin.jvm.internal.l.b(findViewById, "placeholder");
        findViewById.setVisibility(0);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_distribute_tips, "id", "tv_link_distribute_tips")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tv_link_distribute_tips");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_chatroom_distribute_tips_new, "string", "ttlive_chatroom_distribute_tips_new")), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_tips, "id", "tv_tips")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "tv_tips");
        textView2.setVisibility(8);
        Switch r0 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_distribute_to_friend, "id", "switch_distribute_to_friend")), Switch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(r0, "switch_distribute_to_friend");
        r0.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g() {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_tips, "id", "tv_tips")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tv_tips");
        textView.setVisibility(0);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_distribute_tips, "id", "tv_link_distribute_tips")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "tv_link_distribute_tips");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_chatroom_distribute_tips, "string", "ttlive_chatroom_distribute_tips")), CharSequence.class, "com.byted.broadcast.lite"));
        Switch r0 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_distribute_to_friend, "id", "switch_distribute_to_friend")), Switch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(r0, "switch_distribute_to_friend");
        r0.setVisibility(0);
        Switch r02 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_distribute_to_friend, "id", "switch_distribute_to_friend")), Switch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(r02, "switch_distribute_to_friend");
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gq;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENA…ROOM_DISTRIBUTE_TO_FRIEND");
        Boolean value = cVar.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.ENA…ISTRIBUTE_TO_FRIEND.value");
        r02.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ll_link_distribute_more, "id", "ll_link_distribute_more")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "ll_link_distribute_more");
        linearLayout.setVisibility(8);
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.placeholder, "id", "placeholder"));
        kotlin.jvm.internal.l.b(findViewById, "placeholder");
        findViewById.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        if (i == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.getValue()) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_distribute_status, "id", "tv_link_distribute_status")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tv_link_distribute_status");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_link_distribute_item_friends, "string", "ttlive_live_link_distribute_item_friends")), CharSequence.class, "com.byted.broadcast.lite"));
        } else if (i == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.getValue()) {
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_distribute_status, "id", "tv_link_distribute_status")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "tv_link_distribute_status");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_link_distribute_item_every, "string", "ttlive_live_link_distribute_item_every")), CharSequence.class, "com.byted.broadcast.lite"));
        } else if (i == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue()) {
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_distribute_status, "id", "tv_link_distribute_status")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView3, "tv_link_distribute_status");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_link_distribute_item_off, "string", "ttlive_live_link_distribute_item_off")), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatRoomGuestSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ChatRoomGuestSettingDialog.this.getF() == 2) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ChatRoomGuestSettingDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                new com.bytedance.android.live.liveinteract.interact.audience.b.c(context, ChatRoomGuestSettingDialog.this.getC()).show();
            } else {
                DynamicEmojiDialog.Companion companion = DynamicEmojiDialog.INSTANCE;
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ChatRoomGuestSettingDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context2, "context");
                companion.newInstance(context2, ChatRoomGuestSettingDialog.this.getC(), ChatRoomGuestSettingDialog.this.getD(), ChatRoomGuestSettingDialog.this.getE()).show();
            }
            ChatRoomGuestSettingDialog.this.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void h() {
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_back, "id", "ttlive_iv_back")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_shake, "id", "switch_shake")), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new c(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        int a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.a.f.a.a();
        if (a2 == 1) {
            i();
        } else {
            if (a2 != 2) {
                return;
            }
            ((ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ct_link_distribute_container, "id", "ct_link_distribute_container")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatRoomGuestSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ChatRoomGuestSettingDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                kotlin.jvm.internal.l.a();
            }
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = com.bytedance.android.livesdk.ao.b.gp;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            LinkDistributeSettingDialog linkDistributeSettingDialog = new LinkDistributeSettingDialog(context, ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue(), "live_settings", (ILinkDistributionSettingCallback) ZeusTransformUtils.preCheckCast(new ILinkDistributionSettingCallback() { // from class: com.bytedance.android.live.liveinteract.widget.widget.a.d.1
                public final void onStatusChanged(int i) {
                    ChatRoomGuestSettingDialog.this.a(i);
                }
            }, ILinkDistributionSettingCallback.class, "com.byted.broadcast.lite"));
            linkDistributeSettingDialog.a();
            linkDistributeSettingDialog.show();
            ChatRoomGuestSettingDialog.a.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void i() {
        ((Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_distribute_to_friend, "id", "switch_distribute_to_friend")), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new e(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_chat_room_guest_setting, "layout", "ttlive_dialog_chat_room_guest_setting");
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.b;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }
}

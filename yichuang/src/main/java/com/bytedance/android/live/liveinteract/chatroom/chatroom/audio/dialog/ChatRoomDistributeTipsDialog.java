package com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.DelegateSetting;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ChatRoomDistributeTipsDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\u001a\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0002J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/ChatRoomDistributeTipsDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "mDelegateSetting", "Lcom/bytedance/android/livesdk/chatroom/model/DelegateSetting;", "initCustomView", "", "initLisenter", "initSwitchLisenter", "initView", "logConfirm", "logDismiss", "logShow", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onViewCreated", "view", "showLinkmicDistributionDialog", "updateLinkDistributionStatus", NotificationCompat.CATEGORY_STATUS, "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.ChatRoomDistributeTipsDialog, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ChatRoomDistributeTipsDialog extends h {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4554a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private l f4555b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f4556c;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.f4556c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i) {
        if (this.f4556c == null) {
            this.f4556c = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f4556c.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f4556c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatRoomDistributeTipsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public static final c f4558a = new c();

        c() {
        }

        /* compiled from: ChatRoomDistributeTipsDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/ChatRoomDistributeTipsDialog$initSwitchLisenter$1$1$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.b$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a<T> implements Consumer<d<Void>> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ JSONArray f4559a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f4560b;

            a(JSONArray jSONArray, boolean z) {
                this.f4559a = jSONArray;
                this.f4560b = z;
            }

            public /* synthetic */ void accept(Object obj) {
                a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public final void a(d<Void> dVar) {
                int i;
                String str;
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.gq;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENA…ROOM_DISTRIBUTE_TO_FRIEND");
                cVar.setValue(Boolean.valueOf(this.f4560b));
                e.a.a();
                if (this.f4560b) {
                    i = R.string.ttlive_guest_distribute_interact_on_tips;
                    str = "ttlive_guest_distribute_interact_on_tips";
                } else {
                    i = R.string.ttlive_guest_distribute_interact_off_tips;
                    str = "ttlive_guest_distribute_interact_off_tips";
                }
                au.a(ZeusTransformUtils.mapRes(i, "string", str));
            }
        }

        /* compiled from: ChatRoomDistributeTipsDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.b$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class b<T> implements Consumer<Throwable> {

            /* renamed from: a, reason: collision with root package name */
            public static final b f4561a = new b();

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
            w a2;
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
                jSONObject2.put(NotificationCompat.CATEGORY_STATUS, ordinal);
                jSONObject.put("key", LinkmicAudienceSetting.a.b.ordinal());
                jSONObject.put("value", jSONObject2);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            i a3 = i.a.a(i.b, (com.bytedance.ies.sdk.widgets.a) null, 0L, 3, (Object) null);
            Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                ((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).updateAudienceSettings(room.getId(), jSONArray.toString()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(jSONArray, z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.f4561a, Consumer.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: ChatRoomDistributeTipsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0017\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/ChatRoomDistributeTipsDialog$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/ChatRoomDistributeTipsDialog;", "delegateSetting", "Lcom/bytedance/android/livesdk/chatroom/model/DelegateSetting;", "setLinkDistributionRange", "", NotificationCompat.CATEGORY_STATUS, "", "(Ljava/lang/Integer;)V", "showDistributeTips", "context", "Landroid/content/Context;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(Context context, l lVar) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(context2, "context");
            if (lVar == null) {
                return;
            }
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.gq;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENA…ROOM_DISTRIBUTE_TO_FRIEND");
            cVar.setValue(Boolean.valueOf(lVar.b()));
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(lVar.e());
            if (lVar.a()) {
                ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(lVar).show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "ChatRoomDistributeTipsDialog");
            }
        }

        @JvmStatic
        public final ChatRoomDistributeTipsDialog a(l lVar) {
            kotlin.jvm.internal.l.d(lVar, "delegateSetting");
            ChatRoomDistributeTipsDialog chatRoomDistributeTipsDialog = new ChatRoomDistributeTipsDialog();
            chatRoomDistributeTipsDialog.f4555b = lVar;
            return chatRoomDistributeTipsDialog;
        }

        private final void a(Integer num) {
            LinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus;
            if (num != null) {
                ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.gp;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
                if (num.intValue() == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.getValue()) {
                    linkmicSettingStatus = LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN;
                } else {
                    if (num.intValue() == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.getValue()) {
                        linkmicSettingStatus = LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE;
                    } else {
                        if (num.intValue() == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue()) {
                            linkmicSettingStatus = LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF;
                        } else {
                            linkmicSettingStatus = LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF;
                        }
                    }
                }
                cVar.setValue(linkmicSettingStatus);
            }
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        kotlin.jvm.internal.l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setGravity(80);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_chatroom_distribute_tips, "layout", "ttlive_dialog_chatroom_distribute_tips"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        a();
        c();
        e();
    }

    private final void a() {
        String d;
        ImageModel c2;
        com.bytedance.android.live.base.model.user.h a2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a();
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
        ImageModel avatarMedium = a2.getAvatarMedium();
        if (avatarMedium != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.b((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_iv, "id", "avatar_iv")), HSImageView.class, "com.byted.broadcast.lite"), avatarMedium, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        }
        l lVar = this.f4555b;
        if (lVar != null && (c2 = lVar.c()) != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_status_tips, "id", "iv_interact_status_tips")), HSImageView.class, "com.byted.broadcast.lite"), c2);
        }
        l lVar2 = this.f4555b;
        if (lVar2 != null && (d = lVar2.d()) != null) {
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                d = null;
            }
            if (d != null) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_tips, "id", "tv_tips")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "tv_tips");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        b();
    }

    private final void b() {
        Switch r0 = (Switch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.switch_distribute_to_friend, "id", "switch_distribute_to_friend")), Switch.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(r0, "switch_distribute_to_friend");
        r0.setVisibility(0);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ll_link_distribute_more, "id", "ll_link_distribute_more")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "ll_link_distribute_more");
        linearLayout.setVisibility(8);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tips, "id", "tips")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tips");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(getString(ZeusTransformUtils.mapRes(R.string.ttlive_chatroom_distribute_tips, "string", "ttlive_chatroom_distribute_tips")), CharSequence.class, "com.byted.broadcast.lite"));
        l lVar = this.f4555b;
        if (lVar != null) {
            boolean b2 = lVar.b();
            Switch r1 = (Switch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.switch_distribute_to_friend, "id", "switch_distribute_to_friend")), Switch.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(r1, "switch_distribute_to_friend");
            r1.setChecked(b2);
        }
    }

    private final void c() {
        d();
        ((Button) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_i_know, "id", "tv_i_know")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatRoomDistributeTipsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChatRoomDistributeTipsDialog.this.f();
            ChatRoomDistributeTipsDialog.this.dismiss();
        }
    }

    private final void d() {
        ((Switch) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.switch_distribute_to_friend, "id", "switch_distribute_to_friend")), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(c.f4558a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
    }

    private final void e() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(map, currentScene);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_link_distribute_panel_show", map, new Object[]{Room.class, s.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(map, currentScene);
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.gp;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        int value = ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue();
        String str = "none";
        if (value == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.getValue()) {
            str = "mutual";
        } else if (value == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.getValue()) {
            str = "all";
        } else {
            LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue();
        }
        map.put("selection", str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_distribution_popup_click", map, new Object[]{Room.class, s.class});
    }

    private final void g() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        String str = "radio";
        if (currentScene != 5) {
            if (currentScene == 9) {
                str = "ktv";
            } else if (currentScene == 10) {
                str = "watch";
            }
        }
        map.put("function_type", str);
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.gq;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENA…ROOM_DISTRIBUTE_TO_FRIEND");
        Object value = cVar.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.ENA…ISTRIBUTE_TO_FRIEND.value");
        map.put("switch_status", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_link_distribute_panel_close", map, new Object[]{Room.class, s.class});
    }

    public void onDestroy() {
        super.onDestroy();
        g();
    }
}

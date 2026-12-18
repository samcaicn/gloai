package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.widget.widget.ItemData;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributionHelpDialog;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LinkDistributeSettingDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 72\u00020\u0001:\u00017B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001aH\u0002J\u0006\u0010#\u001a\u00020!J\u0006\u0010$\u001a\u00020%J\b\u0010&\u001a\u00020\u0005H\u0016J\b\u0010'\u001a\u00020!H\u0002J\b\u0010(\u001a\u00020!H\u0002J\b\u0010)\u001a\u00020!H\u0002J\b\u0010*\u001a\u00020!H\u0002J\u0010\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020-H\u0002J\u0012\u0010.\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J\b\u00101\u001a\u00020!H\u0002J\u000e\u00102\u001a\u00020!2\u0006\u0010,\u001a\u00020-J\u001c\u00103\u001a\u00020!2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u00104\u001a\u00020%J\u0010\u00105\u001a\u00020!2\u0006\u00106\u001a\u00020\u001aH\u0002R\u0014\u0010\u000b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00068"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkDistributeSettingDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "curItemValue", "", "from", "", "mSettingCallback", "Lcom/bytedance/android/livesdkapi/service/ILinkDistributionSettingCallback;", "(Landroid/content/Context;ILjava/lang/String;Lcom/bytedance/android/livesdkapi/service/ILinkDistributionSettingCallback;)V", "RES_ID_NONE", "getRES_ID_NONE", "()I", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "itemData", "", "Lcom/bytedance/android/live/liveinteract/widget/widget/ItemData;", "mItemContainer", "Landroid/view/ViewGroup;", "getMItemContainer", "()Landroid/view/ViewGroup;", "mItemContainer$delegate", "Lkotlin/Lazy;", "mList", "Landroid/view/View;", "requestPage", "getRequestPage", "()Ljava/lang/String;", "setRequestPage", "(Ljava/lang/String;)V", "addView", "", "view", "buildLinkDistributeDialog", "getItemListener", "Landroid/view/View$OnClickListener;", "getLayoutId", "initCancelBtn", "initHeader", "initItemView", "logDistributionItemSelect", "logDistributionItemSelectFromSetting", "status", "Lcom/bytedance/android/livesdk/chatroom/model/LinkmicAudienceSetting$LinkmicSettingStatus;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "resetCheckState", "sendRequest", "setChatControlItemData", "listener", "setPickedItem", "itemView", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkDistributeSettingDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    public static final a a = new a(null);
    private final kotlin.g b;
    private List<View> c;
    private CompositeDisposable d;
    private final int LinkDistributeSettingDialog;
    private List<ItemData> f;
    private final int g;
    private final String h;
    private final ILinkDistributionSettingCallback i;

    private final ViewGroup c() {
        return (ViewGroup) ZeusTransformUtils.preCheckCast(this.b.a(), ViewGroup.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkDistributeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/widget/widget/LinkDistributeSettingDialog$sendRequest$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        final /* synthetic */ JSONArray b;
        final /* synthetic */ LinkmicAudienceSetting.LinkmicSettingStatus c;

        f(JSONArray jSONArray, LinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus) {
            this.b = jSONArray;
            this.c = linkmicSettingStatus;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = com.bytedance.android.livesdk.ao.b.gp;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            cVar.setValue(this.c);
            LinkDistributeSettingDialog.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkDistributeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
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
    public LinkDistributeSettingDialog(android.content.Context r3, int r4, java.lang.String r5, com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback> r0 = com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback r6 = (com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "from"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r3)
            r2.g = r4
            r2.h = r5
            r2.i = r6
            com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$LinkDistributeSettingDialog r3 = new com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$LinkDistributeSettingDialog
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.b = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<java.util.List> r4 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            java.util.List r3 = (java.util.List) r3
            r2.c = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.d = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<java.util.List> r4 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            java.util.List r3 = (java.util.List) r3
            r2.f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog.<init>(android.content.Context, int, java.lang.String, com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback):void");
    }

    /* compiled from: LinkDistributeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/ViewGroup;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$LinkDistributeSettingDialog */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class LinkDistributeSettingDialog extends kotlin.jvm.internal.m implements Function0<ViewGroup> {
        LinkDistributeSettingDialog() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewGroup invoke() {
            View findViewById = LinkDistributeSettingDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.ll_link_dialog_item_container, "id", "ll_link_dialog_item_container"));
            if (findViewById == null) {
                kotlin.jvm.internal.l.a();
            }
            return (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById, ViewGroup.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkDistributeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkDistributeSettingDialog$Companion;", "", "()V", "getDistributionlogStatus", "", "logUpdateSetting", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a() {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            IService a = com.bytedance.android.live.m.LinkDistributeSettingDialog.a(IInteractService.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…eractService::class.java)");
            int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
            String str = "radio";
            if (currentScene != 5) {
                if (currentScene == 9) {
                    str = "ktv";
                } else if (currentScene == 10) {
                    str = "watch";
                }
            }
            map.put("function_type", str);
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gq;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ENA…ROOM_DISTRIBUTE_TO_FRIEND");
            Boolean value = cVar.getValue();
            kotlin.jvm.internal.l.b(value, "LivePluginProperties.ENA…ISTRIBUTE_TO_FRIEND.value");
            map.put("switch_status", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_link_distribute_switch", map, new Object[]{Room.class, s.class});
        }

        public final String b() {
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = com.bytedance.android.livesdk.ao.b.gp;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            LinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus = (LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite");
            if (linkmicSettingStatus == null) {
                return "none";
            }
            int i = com.bytedance.android.live.liveinteract.widget.widget.f.a[linkmicSettingStatus.ordinal()];
            return i != 1 ? i != 2 ? "none" : "all" : "mutual";
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        d();
        LinkDistributeSettingDialog();
        f();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_link_distribute_setting, "layout", "ttlive_dialog_link_distribute_setting");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d() {
        ImageView imageView;
        SettingKey<Map<String, String>> settingKey = LiveSettingKeys.LINK_DISTRIBUTION_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LINK_DISTRIBUTION_CONFIG");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LINK_DISTRIBUTION_CONFIG.value");
        Map map = (Map) ZeusTransformUtils.preCheckCast(value, Map.class, "com.byted.broadcast.lite");
        map.put(IHostAction.BUNDLE_TITLE, "我的连线房间可推荐给");
        map.put("rule_url", "https://sf6-draftcdn-tos.pstatp.com/obj/ies-hotsoon-draft/douyin/980efbca-e38f-4aa7-a46d-56bef7ae6301.html");
        if (map != null) {
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_link_distribute_help, "id", "iv_link_distribute_help")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView2, "iv_link_distribute_help");
            imageView2.setVisibility(0);
            String str = (String) ZeusTransformUtils.preCheckCast(map.get(IHostAction.BUNDLE_TITLE), String.class, "com.byted.broadcast.lite");
            if (str != null) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_distribute_setting_tips, "id", "tv_link_distribute_setting_tips")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "tv_link_distribute_setting_tips");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            }
            String str2 = (String) ZeusTransformUtils.preCheckCast(map.get("rule_url"), String.class, "com.byted.broadcast.lite");
            if (str2 == null || (imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_link_distribute_help, "id", "iv_link_distribute_help")), ImageView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(str2, this), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkDistributeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "onClick", "com/bytedance/android/live/liveinteract/widget/widget/LinkDistributeSettingDialog$initHeader$1$2$1", "com/bytedance/android/live/liveinteract/widget/widget/LinkDistributeSettingDialog$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        final /* synthetic */ String a;
        final /* synthetic */ LinkDistributeSettingDialog b;

        d(String str, LinkDistributeSettingDialog linkDistributeSettingDialog) {
            this.a = str;
            this.b = linkDistributeSettingDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kotlin.jvm.internal.l.d(view, "view");
            LinkDistributionHelpDialog linkDistributionHelpDialog = new LinkDistributionHelpDialog(this.a, (LinkDistributionHelpDialog.b) ZeusTransformUtils.preCheckCast(new LinkDistributionHelpDialog.b() { // from class: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog.d.1
                @Override // com.bytedance.android.live.liveinteract.widget.widget.LinkDistributionHelpDialog.b
                public void a() {
                    d.this.b.show();
                }
            }, LinkDistributionHelpDialog.b.class, "com.byted.broadcast.lite"));
            this.b.dismiss();
            LiveDialogFragment.INSTANCE.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) ZeusTransformUtils.preCheckCast(linkDistributionHelpDialog, DialogFragment.class, "com.byted.broadcast.lite"));
        }
    }

    private final void LinkDistributeSettingDialog() {
        Iterator<ItemData> it = this.f.iterator();
        while (it.hasNext()) {
            ItemData itemData = (ItemData) ZeusTransformUtils.preCheckCast(it.next(), ItemData.class, "com.byted.broadcast.lite");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_setting_item, "layout", "ttlive_dialog_setting_item"), (ViewGroup) null, "com.byted.broadcast.lite");
            inflate.setId(itemData.getC());
            c().addView(inflate);
            kotlin.jvm.internal.l.b(inflate, "itemView");
            a(inflate);
            inflate.setOnClickListener(itemData.getE());
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_distribute_setting_item_title, "id", "tv_link_distribute_setting_item_title")), TextView.class, "com.byted.broadcast.lite");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_distribute_setting_item_dec, "id", "tv_link_distribute_setting_item_dec")), TextView.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(itemData.getB(), CharSequence.class, "com.byted.broadcast.lite"))) {
                kotlin.jvm.internal.l.b(textView, "itemTvTitle");
                textView.setVisibility(8);
            } else {
                kotlin.jvm.internal.l.b(textView, "itemTvTitle");
                textView.setVisibility(0);
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(itemData.getB(), CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(itemData.getA(), CharSequence.class, "com.byted.broadcast.lite"))) {
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                if (textView2 != null) {
                    textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(itemData.getA(), CharSequence.class, "com.byted.broadcast.lite"));
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
            if (this.g == itemData.getD()) {
                View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.item_right_icon, "id", "item_right_icon"));
                kotlin.jvm.internal.l.b(findViewById, "itemView.findViewById<Im…ew>(R.id.item_right_icon)");
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (imageView != null) {
                    imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ic_ttlive_dialog_item_selected, "drawable", "ic_ttlive_dialog_item_selected"));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkDistributeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LinkDistributeSettingDialog.this.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f() {
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_dialog_link_distribute_setting_cancel, "id", "tv_dialog_link_distribute_setting_cancel")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    private final void a(View view) {
        this.c.add(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(View view) {
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_right_icon, "id", "item_right_icon"));
        kotlin.jvm.internal.l.b(findViewById, "itemView.findViewById(R.id.item_right_icon)");
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
        g();
        imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ic_ttlive_dialog_item_selected, "drawable", "ic_ttlive_dialog_item_selected"));
    }

    private final void g() {
        Iterator<View> it = this.c.iterator();
        while (it.hasNext()) {
            ((ImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.item_right_icon, "id", "item_right_icon")), ImageView.class, "com.byted.broadcast.lite")).setImageResource(this.LinkDistributeSettingDialog);
        }
    }

    public final void a() {
        a(this.f, b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkDistributeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "curItemView", "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kotlin.jvm.internal.l.d(view, "curItemView");
            LinkDistributeSettingDialog.this.b(view);
            int id = view.getId();
            if (id == ZeusTransformUtils.mapRes(R.id.link_distribute_setting_every, "id", "link_distribute_setting_every")) {
                LinkDistributeSettingDialog.this.a(LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE);
            } else if (id == ZeusTransformUtils.mapRes(R.id.link_distribute_setting_friends, "id", "link_distribute_setting_friends")) {
                LinkDistributeSettingDialog.this.a(LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN);
            } else if (id == ZeusTransformUtils.mapRes(R.id.link_distribute_setting_off, "id", "link_distribute_setting_off")) {
                LinkDistributeSettingDialog.this.a(LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF);
            }
            LinkDistributeSettingDialog.this.dismiss();
        }
    }

    public final View.OnClickListener b() {
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    public final void a(List<ItemData> list, View.OnClickListener onClickListener) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "itemData");
        kotlin.jvm.internal.l.d(onClickListener2, "listener");
        ItemData.a aVar = new ItemData.a();
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_link_distribute_item_every, "string", "ttlive_live_link_distribute_item_every"));
        kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.stri…nk_distribute_item_every)");
        list2.add(aVar.a(a2).a(ZeusTransformUtils.mapRes(R.id.link_distribute_setting_every, "id", "link_distribute_setting_every")).a(onClickListener2).b(LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.getValue()).f());
        ItemData.a aVar2 = new ItemData.a();
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_link_distribute_item_friends, "string", "ttlive_live_link_distribute_item_friends"));
        kotlin.jvm.internal.l.b(a3, "ResUtil.getString(R.stri…_distribute_item_friends)");
        ItemData.a a4 = aVar2.a(a3);
        String a5 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_link_distribute_item_friends_dec, "string", "ttlive_live_link_distribute_item_friends_dec"));
        kotlin.jvm.internal.l.b(a5, "ResUtil.getString(R.stri…tribute_item_friends_dec)");
        list2.add(a4.b(a5).a(ZeusTransformUtils.mapRes(R.id.link_distribute_setting_friends, "id", "link_distribute_setting_friends")).a(onClickListener2).b(LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.getValue()).f());
        ItemData.a aVar3 = new ItemData.a();
        String a6 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_link_distribute_item_off, "string", "ttlive_live_link_distribute_item_off"));
        kotlin.jvm.internal.l.b(a6, "ResUtil.getString(R.stri…link_distribute_item_off)");
        ItemData.a a7 = aVar3.a(a6);
        String a8 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_link_distribute_item_off_dec, "string", "ttlive_live_link_distribute_item_off_dec"));
        kotlin.jvm.internal.l.b(a8, "ResUtil.getString(R.stri…_distribute_item_off_dec)");
        list2.add(a7.b(a8).a(ZeusTransformUtils.mapRes(R.id.link_distribute_setting_off, "id", "link_distribute_setting_off")).b(LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue()).a(onClickListener2).f());
    }

    public final void a(LinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus) {
        w<Room> a2;
        kotlin.jvm.internal.l.d(linkmicSettingStatus, "status");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("status", linkmicSettingStatus.getValue());
            jSONObject.put("key", LinkmicAudienceSetting.a.ENABLE_DELEGATED_TO_FRIENDS.ordinal());
            jSONObject.put("value", jSONObject2);
            jSONArray.put(jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            this.d.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).updateAudienceSettings(room.getId(), jSONArray.toString()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(jSONArray, linkmicSettingStatus), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite")));
        }
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("privacy_settings", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(this.h, CharSequence.class, "com.byted.broadcast.lite"))) {
            b(linkmicSettingStatus);
        }
        ILinkDistributionSettingCallback iLinkDistributionSettingCallback = this.i;
        if (iLinkDistributionSettingCallback != null) {
            iLinkDistributionSettingCallback.onStatusChanged(linkmicSettingStatus.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.LinkDistributeSettingDialog.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        TalkRoomLogUtils.a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.a((Map<String, String>) map, currentScene);
        map.put("selection", a.b());
        map.put("request_page", this.h);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_distribution_popup_select", map, new Object[]{Room.class, s.class});
    }

    private final void b(LinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        int i = com.bytedance.android.live.liveinteract.widget.widget.g.a[linkmicSettingStatus.ordinal()];
        String str = "none";
        if (i == 1) {
            str = "mutual";
        } else if (i == 2) {
            str = "all";
        }
        map.put("selection", str);
        map.put("request_page", this.h);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_distribution_popup_select", map, new Object[0]);
    }
}

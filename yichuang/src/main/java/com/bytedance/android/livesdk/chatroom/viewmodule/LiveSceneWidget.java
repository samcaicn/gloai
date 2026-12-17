package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: LiveSceneWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0014H\u0002J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002J\u0012\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u0010 \u001a\u00020\u000e2\u0010\u0010!\u001a\f\u0012\u0006\b\u0001\u0012\u00020#\u0018\u00010\"H\u0016¢\u0006\u0002\u0010$J\u001f\u0010%\u001a\u00020\u000e2\u0010\u0010!\u001a\f\u0012\u0006\b\u0001\u0012\u00020#\u0018\u00010\"H\u0016¢\u0006\u0002\u0010$J\b\u0010&\u001a\u00020\u000eH\u0016J\u0010\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020)H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/LiveSceneWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "canShowScene", "", "icon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "textView", "Landroid/widget/TextView;", "bannerClick", "", "context", "Landroid/content/Context;", "banner", "Lcom/bytedance/android/livesdkapi/depend/model/live/BannerInRoom;", "extractText", "", "extra", "getLayoutId", "", "handleScheme", "logDialogEvent", "buttonType", "logEvent", "eventName", "entranceType", "onChanged", "t", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "showScene", "bannerInfo", "Lcom/bytedance/android/livesdk/chatroom/model/BannerInRoomCollection$BannerInfo;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveSceneWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private HSImageView a;
    private TextView b;
    private Room c;
    private boolean d;

    /* compiled from: LiveSceneWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "data", "Lcom/bytedance/android/livesdk/banner/InRoomBannerManager$Data;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<InRoomBannerManager.Data> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((InRoomBannerManager.Data) ZeusTransformUtils.preCheckCast(obj, InRoomBannerManager.Data.class, "com.byted.broadcast.lite"));
        }

        public final void a(InRoomBannerManager.Data data) {
            i.a f = data.getData().f();
            if (f != null) {
                LiveSceneWidget liveSceneWidget = LiveSceneWidget.this;
                kotlin.jvm.internal.l.b(f, "it");
                liveSceneWidget.a(f);
            }
        }
    }

    public static final /* synthetic */ void a(LiveSceneWidget liveSceneWidget, Context context, BannerInRoom bannerInRoom) {
        liveSceneWidget.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), bannerInRoom);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.scene_icon, "id", "scene_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.scene_tv, "id", "scene_tv")), TextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        y yVar;
        this.c = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.d = false;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        boolean b2 = com.bytedance.android.live.core.utils.l.a(aVar).b();
        if (!b2) {
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_scene_bg_land, "drawable", "ttlive_scene_bg_land")));
        } else {
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            view2.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_scene_bg, "drawable", "ttlive_scene_bg")));
        }
        View view3 = this.contentView;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (!b2) {
            UIUtils.updateLayoutMargin(this.contentView, 0, -3, an.a(8.0f), -3);
        } else {
            UIUtils.updateLayoutMargin(this.contentView, an.a(6.0f), -3, 0, -3);
        }
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_in_room_banner_manager", (Object) null), InRoomBannerManager.class, "com.byted.broadcast.lite");
        if (inRoomBannerManager != null) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            Observable<InRoomBannerManager.Data> a2 = inRoomBannerManager.a(room != null ? Long.valueOf(room.getId()) : null);
            if (a2 != null && (yVar = (y) ZeusTransformUtils.preCheckCast(a2.as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")) != null) {
                yVar.a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
            }
        }
        this.dataCenter.a("data_keyboard_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(i.a aVar) {
        if (aVar.b().isEmpty()) {
            return;
        }
        this.d = true;
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(0);
        }
        List<BannerInRoom> b2 = aVar.b();
        if (b2 != null) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(b2, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable) {
                BannerInRoom bannerInRoom = (BannerInRoom) ZeusTransformUtils.preCheckCast(obj, BannerInRoom.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(bannerInRoom, "it");
                if (bannerInRoom.getExtra() != null) {
                    collection.add(obj);
                }
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                BannerInRoom bannerInRoom2 = (BannerInRoom) ZeusTransformUtils.preCheckCast(it.next(), BannerInRoom.class, "com.byted.broadcast.lite");
                TextView textView = this.b;
                if (textView != null) {
                    String extra = bannerInRoom2 != null ? bannerInRoom2.getExtra() : null;
                    if (extra == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a(extra), CharSequence.class, "com.byted.broadcast.lite"));
                }
                if (bannerInRoom2.getImage() != null) {
                    HSImageView hSImageView = this.a;
                    if (hSImageView != null) {
                        hSImageView.setVisibility(0);
                    }
                    com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(this.a, ImageView.class, "com.byted.broadcast.lite"), bannerInRoom2.getImage());
                }
                String str = bannerInRoom2.getActionType() == 1 ? "live" : "h5";
                View view2 = this.contentView;
                if (view2 != null) {
                    view2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(bannerInRoom2, str, this), View.OnClickListener.class, "com.byted.broadcast.lite"));
                }
                a("livesdk_activity_entrance_show", str);
            }
        }
        this.dataCenter.a("data_live_scene_shown", true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSceneWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/viewmodule/LiveSceneWidget$showScene$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        final /* synthetic */ BannerInRoom a;
        final /* synthetic */ String b;
        final /* synthetic */ LiveSceneWidget c;

        d(BannerInRoom bannerInRoom, String str, LiveSceneWidget liveSceneWidget) {
            this.a = bannerInRoom;
            this.b = str;
            this.c = liveSceneWidget;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
            kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
            if (!g.d() && this.a.getActionType() == 1) {
                TTLiveSDKContext.getHostService().g().a(this.c.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setSource("live").setFromType(-1).build()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(this.c.getAutoUnbindTransformer(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
                return;
            }
            LiveSceneWidget liveSceneWidget = this.c;
            LiveSceneWidget.a(liveSceneWidget, liveSceneWidget.context, this.a);
            this.c.a("livesdk_activity_entrance_click", this.b);
        }
    }

    private final void a(Context context, BannerInRoom bannerInRoom) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int actionType = bannerInRoom.getActionType();
        if (actionType == 1) {
            a(bannerInRoom);
            return;
        }
        if (actionType == 2) {
            UrlBuilder urlBuilder = new UrlBuilder(bannerInRoom.getSchemaUrl());
            urlBuilder.addParam(IHostAction.BUNDLE_TITLE, bannerInRoom.getTitle());
            Uri parse = Uri.parse(urlBuilder.build());
            kotlin.jvm.internal.l.b(parse, "Uri.parse(builder.build())");
            com.bytedance.android.livesdk.al.h.k().i().handle(context2, parse);
            return;
        }
        if (actionType != 3) {
            return;
        }
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            kotlin.jvm.internal.l.a();
        }
        String schemaUrl = bannerInRoom.getSchemaUrl();
        kotlin.jvm.internal.l.b(schemaUrl, "banner.schemaUrl");
        iBrowserService.buildFullScreenWebPage(context2, schemaUrl).b(bannerInRoom.getTitle()).a();
    }

    private final void a(BannerInRoom bannerInRoom) {
        Resources resources;
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(bool, "isAnchor");
        if (bool.booleanValue()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_cannot_open_record, "string", "ttlive_anchor_cannot_open_record"));
            return;
        }
        if (!TTLiveSDK.hostService().user().hasLivePermission()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_no_permission, "string", "ttlive_record_no_permission"));
            return;
        }
        b("null");
        j.a aVar = new j.a(this.context, 4);
        Context context = this.context;
        aVar.b((CharSequence) ZeusTransformUtils.preCheckCast((context == null || (resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) == null) ? null : resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_open_record_confirm, "string", "ttlive_open_record_confirm")), CharSequence.class, "com.byted.broadcast.lite")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_join_record, "string", "ttlive_join_record"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new a(bannerInRoom), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_button_cancel, "string", "ttlive_button_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSceneWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements DialogInterface.OnClickListener {
        final /* synthetic */ BannerInRoom b;

        a(BannerInRoom bannerInRoom) {
            this.b = bannerInRoom;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            LiveSceneWidget.this.b("live");
            UrlBuilder urlBuilder = new UrlBuilder(this.b.getSchemaUrl());
            urlBuilder.addParam(IHostAction.BUNDLE_TITLE, this.b.getTitle());
            Uri parse = Uri.parse(urlBuilder.build());
            kotlin.jvm.internal.l.b(parse, "Uri.parse(builder.build())");
            com.bytedance.android.livesdk.al.h.k().i().handle(LiveSceneWidget.this.context, parse);
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSceneWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            LiveSceneWidget.this.b("cancel");
            dialogInterface2.dismiss();
        }
    }

    public void a_() {
        this.dataCenter.a("data_live_scene_shown", false);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_scene_widget, "layout", "ttlive_scene_widget");
    }

    private final String a(String str) {
        String optString = new JSONObject(str).optString(IHostAction.BUNDLE_TITLE);
        kotlin.jvm.internal.l.b(optString, "data.optString(\"title\")");
        return optString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        String str3;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        Room room = this.c;
        if (room == null || (str3 = room.getOwnerUserId()) == null) {
            str3 = "";
        }
        map.put("anchor_id", str3);
        map.put("entrance_type", str2);
        com.bytedance.android.livesdk.log.h.a().a(str, map, new Object[]{new s(), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        String str2;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        Room room = this.c;
        if (room == null || (str2 = room.getOwnerUserId()) == null) {
            str2 = "";
        }
        map.put("anchor_id", str2);
        map.put("button_type", str);
        map.put("page_type", "live");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_activity_entrance_page_show", map, new Object[]{new s(), Room.class});
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "data_keyboard_status") || dVar.b() == null) {
            return;
        }
        Object b2 = dVar.b();
        if (b2 == null) {
            kotlin.jvm.internal.l.a();
        }
        kotlin.jvm.internal.l.b(b2, "t.getData<Boolean>()!!");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (!this.d) {
            View view = this.contentView;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.contentView;
        if (view2 != null) {
            view2.setVisibility(booleanValue ? 8 : 0);
        }
    }
}

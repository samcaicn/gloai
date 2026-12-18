package com.bytedance.android.livesdk.dislike;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.dislike.layout.IMContactLayout;
import com.bytedance.android.livesdk.dislike.layout.NormalOptionLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DislikeOptionsDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\u0012\u0010\u001e\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u0019H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/dislike/DislikeOptionsDialog;", "Landroid/app/Dialog;", "Lcom/bytedance/android/livesdk/dislike/IOptionsDialog;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterFrom", "", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;)V", "getEnterFrom", "()Ljava/lang/String;", "mActionsManager", "Lcom/bytedance/android/livesdk/dislike/ActionsManager;", "mEnterTime", "", "mOptionsView", "Landroid/widget/LinearLayout;", "mRootView", "Landroid/view/View;", "mSecondaryLayout", "Landroid/view/ViewGroup;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "addOptionItemView", "", "itemList", "", "Lcom/bytedance/android/livesdk/dislike/Item;", "logDialogShow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DislikeOptionsDialog extends Dialog implements IOptionsDialog {
    private View a;
    private LinearLayout b;
    private long c;
    private ActionsManager d;
    private final Room e;
    private final String f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DislikeOptionsDialog(android.content.Context r5, com.bytedance.android.livesdkapi.depend.model.live.Room r6, java.lang.String r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_dislike_center_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_dislike_center_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            r4.e = r6
            r4.f = r7
            java.lang.Class<com.bytedance.android.livesdk.dislike.f> r5 = com.bytedance.android.livesdk.dislike.IOptionsDialog.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.dislike.f r5 = (com.bytedance.android.livesdk.dislike.IOptionsDialog) r5
            if (r7 == 0) goto L2b
            goto L2d
        L2b:
            java.lang.String r7 = ""
        L2d:
            com.bytedance.android.livesdk.dislike.a r0 = new com.bytedance.android.livesdk.dislike.a
            r0.<init>(r5, r6, r7)
            r4.d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.DislikeOptionsDialog.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String):void");
    }

    public static final /* synthetic */ void a(DislikeOptionsDialog dislikeOptionsDialog, List list) {
        dislikeOptionsDialog.a((List<Item>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        View decorView;
        try {
            Window window = getWindow();
            if (window != null) {
                window.setGravity(17);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.addFlags(Integer.MIN_VALUE);
            }
            Window window3 = getWindow();
            if (window3 != null && (decorView = window3.getDecorView()) != null) {
                decorView.setPadding(0, 0, 0, 0);
            }
            Window window4 = getWindow();
            WindowManager.LayoutParams attributes = window4 != null ? window4.getAttributes() : null;
            if (attributes != null) {
                attributes.width = -1;
            }
            if (attributes != null) {
                attributes.height = -1;
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setAttributes(attributes);
            }
        } catch (Exception e) {
            Logger.e(e.getMessage());
        }
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_mask_layer_options, "layout", "ttlive_dialog_mask_layer_options"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.root, "id", "root"));
        l.b(findViewById, "findViewById(R.id.root)");
        this.a = findViewById;
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.options, "id", "options"));
        l.b(findViewById2, "findViewById(R.id.options)");
        this.b = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById2, LinearLayout.class, "com.byted.broadcast.lite");
        this.c = System.currentTimeMillis();
        b();
        a();
        View view = this.a;
        if (view == null) {
            l.c("mRootView");
        }
        view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: DislikeOptionsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.dislike.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DislikeOptionsDialog.this.dismiss();
        }
    }

    private final void a() {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("layer_show_page", "live_detail");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live_detail");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_click_trans_layer", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    private final void b() {
        User owner;
        RoomAuthStatus roomAuthStatus;
        List<Item> a2 = this.d.a();
        SettingKey<ReportConfig> settingKey = LiveSettingKeys.REPORT_CONFIG;
        l.b(settingKey, "LiveSettingKeys.REPORT_CONFIG");
        ReportConfig reportConfig = (ReportConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), ReportConfig.class, "com.byted.broadcast.lite");
        List list = reportConfig != null ? reportConfig.longPressShowList : null;
        com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
        l.b(g, "TTLiveSDKContext.getHostService().user()");
        if (!g.d()) {
            a(a2);
            return;
        }
        if (list != null && !list.contains("message")) {
            a(a2);
            return;
        }
        Room room = this.e;
        int i = (room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null) ? 0 : roomAuthStatus.showShare;
        Room room2 = this.e;
        if (room2 != null && room2.isMediaRoom() && i == 2) {
            a(a2);
            return;
        }
        Room room3 = this.e;
        if (room3 != null && (owner = room3.getOwner()) != null && owner.getSecret() == 1) {
            a(a2);
        } else {
            TTLiveSDK.hostService().user().loadRecentContact(2, (com.bytedance.android.live.base.model.user.g) ZeusTransformUtils.preCheckCast(new a(this, a2), com.bytedance.android.live.base.model.user.g.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DislikeOptionsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/dislike/DislikeOptionsDialog$addOptionItemView$1", "Lcom/bytedance/android/live/base/model/user/IContactCallback;", "onLoadError", "", "t", "", "onLoadSuccess", "list", "", "Lcom/bytedance/android/live/base/model/user/ContactUser;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.dislike.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements com.bytedance.android.live.base.model.user.g {
        final /* synthetic */ DislikeOptionsDialog a;
        final /* synthetic */ List b;

        a(DislikeOptionsDialog dislikeOptionsDialog, List list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = dislikeOptionsDialog;
            this.b = list2;
        }

        public void a(List<com.bytedance.android.live.base.model.user.e> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            if (list2 != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    list3.add(this.a.d.a((com.bytedance.android.live.base.model.user.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.user.e.class, "com.byted.broadcast.lite")));
                }
            }
            if (list3.size() > 2) {
                list3 = list3.subList(0, 2);
            }
            if (list2 != null && (!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                this.b.addAll((Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite"));
            }
            DislikeOptionsDialog.a(this.a, this.b);
        }
    }

    private final void a(List<Item> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        LinearLayout linearLayout = this.b;
        if (linearLayout == null) {
            l.c("mOptionsView");
        }
        linearLayout.removeAllViews();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Item item = (Item) ZeusTransformUtils.preCheckCast(it.next(), Item.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(item, NormalItem.class)) {
                NormalOptionLayout normalOptionLayout = new NormalOptionLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                normalOptionLayout.update((NormalItem) ZeusTransformUtils.preCheckCast(item, NormalItem.class, "com.byted.broadcast.lite"));
                LinearLayout linearLayout2 = this.b;
                if (linearLayout2 == null) {
                    l.c("mOptionsView");
                }
                linearLayout2.addView((View) ZeusTransformUtils.preCheckCast(normalOptionLayout, View.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(item, IMContactItem.class)) {
                IMContactLayout iMContactLayout = new IMContactLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                iMContactLayout.update((IMContactItem) ZeusTransformUtils.preCheckCast(item, IMContactItem.class, "com.byted.broadcast.lite"));
                LinearLayout linearLayout3 = this.b;
                if (linearLayout3 == null) {
                    l.c("mOptionsView");
                }
                linearLayout3.addView((View) ZeusTransformUtils.preCheckCast(iMContactLayout, View.class, "com.byted.broadcast.lite"));
            }
        }
        LinearLayout linearLayout4 = this.b;
        if (linearLayout4 == null) {
            l.c("mOptionsView");
        }
        linearLayout4.requestLayout();
    }

    @Override // android.app.Dialog
    public void show() {
        Object systemService;
        try {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            systemService = context != null ? context.getSystemService("vibrator") : null;
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("DislikeOptionsDialog", "DislikeOptionsDialog show, vibrator exception = " + e);
        }
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.os.Vibrator");
        }
        Vibrator vibrator = (Vibrator) ZeusTransformUtils.preCheckCast(systemService, Vibrator.class, "com.byted.broadcast.lite");
        if (vibrator != null) {
            vibrator.vibrate(15L);
        }
        super.show();
    }
}

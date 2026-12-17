package com.bytedance.android.livesdk.roommanage;

import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;

/* compiled from: LiveRoomManageAppLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0004H\u0007J\b\u0010\u000e\u001a\u00020\u0007H\u0007J\b\u0010\u000f\u001a\u00020\u0007H\u0007J \u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007J\b\u0010\u0011\u001a\u00020\u0007H\u0007J\b\u0010\u0012\u001a\u00020\u0007H\u0007J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J \u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007J \u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007JG\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000425\b\u0002\u0010\u001e\u001a/\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!\u0012\u0004\u0012\u00020\u00070\u001f¢\u0006\u0002\b\"H\u0002J \u0010#\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0004H\u0007J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010'\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0004H\u0007J\u0018\u0010(\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/livesdk/roommanage/LiveRoomManageAppLogger;", "", "()V", "USER_TYPE_ADMIN", "", "USER_TYPE_ANCHOR", "sendAdminClickEvent", "", "isAnchor", "", "toUserId", "actionType", "sendAdminPrivilegeButtonClickEvent", "buttonType", "sendAdminPrivilegeSetClickEvent", "sendAdminPrivilegeSetShowEvent", "sendAnchorAdminCancelClickEvent", "sendAnchorAdminListClickEvent", "sendAnchorAdminListShowEvent", "sendAnchorBlockCancelClickEvent", "sendAnchorBlockListShowEvent", "sendAnchorMuteCancelClickEvent", "sendAnchorMuteListShowEvent", "sendAnchorRoomManageClickEvent", "sendAnchorSetPageClickEvent", "sendAnchorSetPageShowEvent", "sendBlocklistClickEvent", "sendBlocklistToastClickEvent", "sendEvent", Api.KEY_V1, "paramsBuilder", "Lkotlin/Function1;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lkotlin/ExtensionFunctionType;", "sendMuteClickEvent", "sendStopwordCancelEvent", "content", "sendStopwordSetEvent", "sendStopwordSetSuccessEvent", "sendStopwordSetToastEvent", "toastType", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger, reason: from Kotlin metadata */
/* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveRoomManageAppLogger {
    public static final LiveRoomManageAppLogger a = new LiveRoomManageAppLogger();

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$a */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, String str, String str2) {
            super(1);
            this.a = z;
            this.b = str;
            this.c = str2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
            hashMap.put("to_user_id", this.b);
            hashMap.put("action_type", this.c);
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$b */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function1<HashMap<String, String>, ab> {
        public static final b a = new b();

        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(ILiveRoomPlayFragment.REQUEST_PAGE, "room");
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$c */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z, String str, String str2) {
            super(1);
            this.a = z;
            this.b = str;
            this.c = str2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
            hashMap.put("to_user_id", this.b);
            hashMap.put(ILiveRoomPlayFragment.REQUEST_PAGE, "room");
            hashMap.put("button_type", this.c);
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$LiveRoomManageAppLogger */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class LiveRoomManageAppLogger extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        LiveRoomManageAppLogger(boolean z) {
            super(1);
            this.a = z;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$e */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(boolean z) {
            super(1);
            this.a = z;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$f */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z) {
            super(1);
            this.a = z;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$g */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(boolean z) {
            super(1);
            this.a = z;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$h */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(boolean z) {
            super(1);
            this.a = z;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$i */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(boolean z, String str) {
            super(1);
            this.a = z;
            this.b = str;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
            hashMap.put("to_user_id", this.b);
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$j */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class j extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(boolean z, String str, String str2) {
            super(1);
            this.a = z;
            this.b = str;
            this.c = str2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
            hashMap.put("to_user_id", this.b.toString());
            hashMap.put("action_type", this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$k */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k extends m implements Function1<HashMap<String, String>, ab> {
        public static final k a = new k();

        k() {
            super(1);
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }
    }

    /* compiled from: LiveRoomManageAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger$l */
    /* loaded from: /Volumes/LiveRoomManageAppLogger/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class l extends m implements Function1<HashMap<String, String>, ab> {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(boolean z, String str, String str2) {
            super(1);
            this.a = z;
            this.b = str;
            this.c = str2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(HashMap<String, String> hashMap) {
            kotlin.jvm.internal.l.LiveRoomManageAppLogger(hashMap, "$receiver");
            hashMap.put(Api.KEY_USER_TYPE, this.a ? "anchor" : "user");
            hashMap.put("to_user_id", this.b);
            hashMap.put("action_type", this.c);
        }
    }

    private LiveRoomManageAppLogger() {
    }

    @JvmStatic
    public static final void a(boolean z) {
        a.a("livesdk_anchor_set_page_click", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new g(z), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void b(boolean z) {
        a.a("livesdk_anchor_set_page_show", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new h(z), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void a() {
        a(a, "livesdk_anchor_admin_list_click", null, 2, null);
    }

    @JvmStatic
    public static final void b() {
        a(a, "livesdk_anchor_admin_list_show", null, 2, null);
    }

    @JvmStatic
    public static final void a(boolean z, String str, String str2) {
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str, "toUserId");
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str2, "buttonType");
        a.a("livesdk_anchor_admin_cancel_click", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new c(z, str, str2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void c() {
        a.a("livesdk_admin_privilege_set_show", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(b.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void c(boolean z) {
        a.a("livesdk_anchor_room_manage_click", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new f(z), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void LiveRoomManageAppLogger(boolean z) {
        a.a("livesdk_anchor_mute_list_show", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new e(z), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void e(boolean z) {
        a.a("livesdk_anchor_blocklist_show", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new LiveRoomManageAppLogger(z), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void a(boolean z, String str) {
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str, "toUserId");
        a.a("livesdk_blocklist_click", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new i(z, str), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void b(boolean z, String str, String str2) {
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str, "toUserId");
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str2, "actionType");
        a.a("livesdk_blocklist_toast_click", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new j(z, str, str2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void c(boolean z, String str, String str2) {
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str, "toUserId");
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str2, "actionType");
        a.a("livesdk_admin_click", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new a(z, str, str2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final void LiveRoomManageAppLogger(boolean z, String str, String str2) {
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str, "toUserId");
        kotlin.jvm.internal.l.LiveRoomManageAppLogger(str2, "actionType");
        a.a("livesdk_mute_click", (Function1<? super HashMap<String, String>, ab>) ZeusTransformUtils.preCheckCast(new l(z, str, str2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void a(LiveRoomManageAppLogger liveRoomManageAppLogger, String str, Function1 function1, int i2, Object obj) {
        Function1<? super HashMap<String, String>, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i2 & 2) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast(k.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        liveRoomManageAppLogger.a(str, function12);
    }

    private final void a(String str, Function1<? super HashMap<String, String>, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            HashMap hashMap = new HashMap();
            function12.invoke(hashMap);
            com.bytedance.android.livesdk.log.h.a().a(str, (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new s(), Room.class);
        } catch (Exception unused) {
        }
    }
}

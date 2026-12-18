package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import kotlin.u;

/* compiled from: ToolbarOperateManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bJ\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J*\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u001bJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001dJ\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u001f\u001a\u00020\u00132\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001dJ\u0016\u0010!\u001a\u00020\u00132\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001dJ(\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0002J:\u0010'\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000b2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00130)H\u0002J\u000e\u0010+\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010,\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bJ\u001d\u0010-\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010/¢\u0006\u0002\u00100R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u000f¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarOperateManager;", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "componentConfigManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ComponentConfigManager;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "enterRoomToolbarRealLoadedList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/collections/ArrayList;", "isAnchor", "", "()Z", "isAnchor$delegate", "Lkotlin/Lazy;", "addToMorePanel", "", "toolbarButton", "addToToolbar", "checkOrientation", "action", "", "checkThenDo", "actionName", "Lkotlin/Function1;", "getLoadedButtons", "", "initConfigManager", "initMorePanelData", "morePanelList", "initToolbarData", "toolbarList", "logFuncInvoke", "isInMore", "isLoad", "simpleName", "realInvokeFunc", "func", "Lkotlin/Function2;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "removeFromMorePanel", "removeFromToolbar", "updateExistBehavior", "operate", "", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Ljava/lang/Integer;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarOperateManager {
    private final kotlin.g a;
    private ComponentConfigManager b;
    private final ArrayList<NewToolbarModel> c;
    private final com.bytedance.ies.sdk.widgets.a d;

    private final boolean b() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.a.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends m implements Function1<NewToolbarModel, ab> {
        final /* synthetic */ NewToolbarModel b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(NewToolbarModel newToolbarModel) {
            super(1);
            this.b = newToolbarModel;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ToolbarOperateManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0015\u0010\u0007\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/ParameterName;", "name", "p0", "p2", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.j implements Function2<NewToolbarModel, n.b, ab> {
            AnonymousClass1(ak akVar) {
                super(2, akVar);
            }

            public final String getName() {
                return "loadNetButton";
            }

            public final kotlin.c.d getOwner() {
                return x.b(ak.class);
            }

            public final String getSignature() {
                return "loadNetButton(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;)V";
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"), (n.b) ZeusTransformUtils.preCheckCast(obj2, n.b.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(NewToolbarModel newToolbarModel, n.b bVar) {
                n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
                l.d(newToolbarModel, "p1");
                l.d(bVar2, "p2");
                ((ak) ZeusTransformUtils.preCheckCast(this.receiver, ak.class, "com.byted.broadcast.lite")).b(newToolbarModel, bVar2);
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(NewToolbarModel newToolbarModel) {
            l.d(newToolbarModel, "it");
            ToolbarOperateManager.a(ToolbarOperateManager.this, true, true, this.b, (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(al.b()), Function2.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0015\u0010\u0007\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/ParameterName;", "name", "p0", "p2", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class b extends kotlin.jvm.internal.j implements Function2<NewToolbarModel, n.b, ab> {
        b(ak akVar) {
            super(2, akVar);
        }

        public final String getName() {
            return "loadNetButton";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ak.class);
        }

        public final String getSignature() {
            return "loadNetButton(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;)V";
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"), (n.b) ZeusTransformUtils.preCheckCast(obj2, n.b.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(NewToolbarModel newToolbarModel, n.b bVar) {
            n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
            l.d(newToolbarModel, "p1");
            l.d(bVar2, "p2");
            ((ak) ZeusTransformUtils.preCheckCast(this.receiver, ak.class, "com.byted.broadcast.lite")).b(newToolbarModel, bVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0015\u0010\u0007\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/ParameterName;", "name", "p0", "p2", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class c extends kotlin.jvm.internal.j implements Function2<NewToolbarModel, n.b, ab> {
        c(ak akVar) {
            super(2, akVar);
        }

        public final String getName() {
            return "loadNetButton";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ak.class);
        }

        public final String getSignature() {
            return "loadNetButton(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;)V";
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"), (n.b) ZeusTransformUtils.preCheckCast(obj2, n.b.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(NewToolbarModel newToolbarModel, n.b bVar) {
            n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
            l.d(newToolbarModel, "p1");
            l.d(bVar2, "p2");
            ((ak) ZeusTransformUtils.preCheckCast(this.receiver, ak.class, "com.byted.broadcast.lite")).b(newToolbarModel, bVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function0<ab> {
        final /* synthetic */ String a;
        final /* synthetic */ NewToolbarModel b;
        final /* synthetic */ long c;
        final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, NewToolbarModel newToolbarModel, long j, Function1 function1) {
            super(0);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = str;
            this.b = newToolbarModel;
            this.c = j;
            this.d = function12;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "start action " + this.a + ' ' + this.b + " - " + this.c);
            this.d.invoke(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends m implements Function1<String, ab> {
        final /* synthetic */ String a;
        final /* synthetic */ NewToolbarModel b;
        final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, NewToolbarModel newToolbarModel, long j) {
            super(1);
            this.a = str;
            this.b = newToolbarModel;
            this.c = j;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            l.d(str, "it");
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "stop action " + this.a + ' ' + this.b + " - " + this.c + ", reason: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "model", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "invoke", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarOperateManager$initToolbarData$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends m implements Function1<NewToolbarModel, ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(NewToolbarModel newToolbarModel) {
            l.d(newToolbarModel, "model");
            ToolbarOperateManager.this.c.add(newToolbarModel);
            ToolbarOperateManager.this.c(newToolbarModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0015\u0010\u0007\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t2\u0015\u0010\n\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b¢\u0006\u0002\b\f"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "p1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/ParameterName;", "name", "toolbarButton", "p2", "", "isInMore", "p3", "isAnchor", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class h extends kotlin.jvm.internal.j implements Function3<NewToolbarModel, Boolean, Boolean, n.b> {
        h(ComponentConfigManager componentConfigManager) {
            super(3, componentConfigManager);
        }

        public final String getName() {
            return "getOrCreateBehavior";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ComponentConfigManager.class);
        }

        public final String getSignature() {
            return "getOrCreateBehavior(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;ZZ)Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;";
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(obj3, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }

        public final n.b a(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
            l.d(newToolbarModel, "p1");
            return ((ComponentConfigManager) ZeusTransformUtils.preCheckCast(this.receiver, ComponentConfigManager.class, "com.byted.broadcast.lite")).c(newToolbarModel, z, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0015\u0010\u0007\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t2\u0015\u0010\n\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b¢\u0006\u0002\b\f"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "p1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/ParameterName;", "name", "model", "p2", "", "isInMore", "p3", "isAnchor", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class i extends kotlin.jvm.internal.j implements Function3<NewToolbarModel, Boolean, Boolean, n.b> {
        i(ComponentConfigManager componentConfigManager) {
            super(3, componentConfigManager);
        }

        public final String getName() {
            return "getExistedBehavior";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ComponentConfigManager.class);
        }

        public final String getSignature() {
            return "getExistedBehavior(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;ZZ)Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;";
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(obj3, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }

        public final n.b a(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
            l.d(newToolbarModel, "p1");
            return ((ComponentConfigManager) ZeusTransformUtils.preCheckCast(this.receiver, ComponentConfigManager.class, "com.byted.broadcast.lite")).b(newToolbarModel, z, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0015\u0010\u0007\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/ParameterName;", "name", "p0", "p2", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class j extends kotlin.jvm.internal.j implements Function2<NewToolbarModel, n.b, ab> {
        j(ak akVar) {
            super(2, akVar);
        }

        public final String getName() {
            return "unloadNetButton";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ak.class);
        }

        public final String getSignature() {
            return "unloadNetButton(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;)V";
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"), (n.b) ZeusTransformUtils.preCheckCast(obj2, n.b.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(NewToolbarModel newToolbarModel, n.b bVar) {
            n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
            l.d(newToolbarModel, "p1");
            l.d(bVar2, "p2");
            ((ak) ZeusTransformUtils.preCheckCast(this.receiver, ak.class, "com.byted.broadcast.lite")).c(newToolbarModel, bVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0015\u0010\u0007\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/ParameterName;", "name", "p0", "p2", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class k extends kotlin.jvm.internal.j implements Function2<NewToolbarModel, n.b, ab> {
        k(ak akVar) {
            super(2, akVar);
        }

        public final String getName() {
            return "unloadNetButton";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ak.class);
        }

        public final String getSignature() {
            return "unloadNetButton(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;)V";
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"), (n.b) ZeusTransformUtils.preCheckCast(obj2, n.b.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(NewToolbarModel newToolbarModel, n.b bVar) {
            n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
            l.d(newToolbarModel, "p1");
            l.d(bVar2, "p2");
            ((ak) ZeusTransformUtils.preCheckCast(this.receiver, ak.class, "com.byted.broadcast.lite")).c(newToolbarModel, bVar2);
        }
    }

    public ToolbarOperateManager(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        this.d = aVar;
        this.a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, "com.byted.broadcast.lite"));
        this.c = new ArrayList<>();
    }

    public static final /* synthetic */ void a(ToolbarOperateManager toolbarOperateManager, boolean z, boolean z2, NewToolbarModel newToolbarModel, Function2 function2) {
        toolbarOperateManager.a(z, z2, newToolbarModel, (Function2<? super NewToolbarModel, ? super n.b, ab>) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getD() {
        return this.d;
    }

    /* compiled from: ToolbarOperateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.k$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function0<Boolean> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return (Boolean) ZeusTransformUtils.preCheckCast(ToolbarOperateManager.this.getD().b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        }
    }

    public final void a(List<NewToolbarModel> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.c.clear();
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                a("roomEnter", (NewToolbarModel) ZeusTransformUtils.preCheckCast(it.next(), NewToolbarModel.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new f(), Function1.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void b(List<NewToolbarModel> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                a((NewToolbarModel) ZeusTransformUtils.preCheckCast(it.next(), NewToolbarModel.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void a(NewToolbarModel newToolbarModel, Integer num) {
        n.b b2;
        l.d(newToolbarModel, "toolbarButton");
        boolean z = num != null && num.intValue() == 1;
        ak b3 = z ? al.b() : al.a();
        l.b(b3, "if(isInMore) ToolbarMana…anagerProvider.unfolded()");
        ComponentConfigManager componentConfigManager = this.b;
        if (componentConfigManager != null && (b2 = componentConfigManager.b(newToolbarModel, z, b())) != null) {
            b3.a(newToolbarModel, b2);
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", newToolbarModel.toString() + " updating " + b2.getClass().getSimpleName());
            return;
        }
        com.bytedance.android.live.core.b_.a.e("NewToolbarLog", "error, updating an unload behavior.");
    }

    public final void a(NewToolbarModel newToolbarModel) {
        ComponentConfigManager componentConfigManager;
        l.d(newToolbarModel, "toolbarButton");
        if (a(newToolbarModel, "toMore")) {
            Object value = LiveConfigSettingKeys.LIVE_SHARE_IN_TOOLBAR.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…ARE_IN_TOOLBAR.getValue()");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (componentConfigManager = this.b) != null && componentConfigManager.a(newToolbarModel)) {
                a("more", newToolbarModel, (Function1) ZeusTransformUtils.preCheckCast(new a(newToolbarModel), Function1.class, "com.byted.broadcast.lite"));
            } else {
                a(true, true, newToolbarModel, (Function2<? super NewToolbarModel, ? super n.b, ab>) ZeusTransformUtils.preCheckCast(new b(al.b()), Function2.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void b(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "toolbarButton");
        a(true, false, newToolbarModel, (Function2<? super NewToolbarModel, ? super n.b, ab>) ZeusTransformUtils.preCheckCast(new j(al.b()), Function2.class, "com.byted.broadcast.lite"));
    }

    public final void a(String str, NewToolbarModel newToolbarModel, Function1<? super NewToolbarModel, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(str, "actionName");
        l.d(newToolbarModel, "toolbarButton");
        l.d(function12, "action");
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "checkThenDoAction " + str + " - " + newToolbarModel + " - " + currentTimeMillis);
        ToolbarComponentCheckManager.a.a(newToolbarModel, (Function0) ZeusTransformUtils.preCheckCast(new d(str, newToolbarModel, currentTimeMillis, function12), Function0.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new e(str, newToolbarModel, currentTimeMillis), Function1.class, "com.byted.broadcast.lite"));
    }

    public final void c(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "toolbarButton");
        if (a(newToolbarModel, "toToolbar")) {
            ak a2 = al.a();
            if (a2 != null) {
                a(false, true, newToolbarModel, (Function2<? super NewToolbarModel, ? super n.b, ab>) ZeusTransformUtils.preCheckCast(new c(a2), Function2.class, "com.byted.broadcast.lite"));
                return;
            }
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        }
    }

    public final void d(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "toolbarButton");
        this.c.remove(newToolbarModel);
        ak a2 = al.a();
        if (a2 != null) {
            a(false, false, newToolbarModel, (Function2<? super NewToolbarModel, ? super n.b, ab>) ZeusTransformUtils.preCheckCast(new k(a2), Function2.class, "com.byted.broadcast.lite"));
            return;
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
    }

    private final boolean a(NewToolbarModel newToolbarModel, String str) {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.d.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite");
        if (newToolbarModel.getH() == 2) {
            l.b(bool, "isPortrait");
            if (bool.booleanValue()) {
                com.bytedance.android.live.core.b_.a.b("NewToolbarLog", newToolbarModel + " is only horizon " + str);
                return false;
            }
        }
        if (newToolbarModel.getH() != 1 || bool.booleanValue()) {
            return true;
        }
        com.bytedance.android.live.core.b_.a.b("NewToolbarLog", newToolbarModel + " is only portrait " + str);
        return false;
    }

    private final void a(boolean z, boolean z2, NewToolbarModel newToolbarModel, Function2<? super NewToolbarModel, ? super n.b, ab> function2) {
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        ComponentConfigManager componentConfigManager = this.b;
        if (componentConfigManager != null) {
            newToolbarModel.getI().a(Boolean.valueOf(z));
            String str = z2 ? "cmd_specific_behavior_loaded" : "cmd_specific_behavior_un_loaded";
            Object hVar = z2 ? new h(componentConfigManager) : new i(componentConfigManager);
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "realInvokeFunc isLoad：" + z2 + " isInMore：" + z);
            n.b bVar = (n.b) ZeusTransformUtils.preCheckCast(((Function3) ZeusTransformUtils.preCheckCast(hVar, Function3.class, "com.byted.broadcast.lite")).invoke(newToolbarModel, Boolean.valueOf(z), Boolean.valueOf(b())), n.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "realInvokeFunc behavior：" + bVar);
                function22.invoke(newToolbarModel, bVar);
                this.d.a(str, new ToolbarBehaviorData(componentConfigManager.d(newToolbarModel, z, b()), z, newToolbarModel.f()));
                if (z2) {
                    componentConfigManager.a(newToolbarModel, bVar, z, b());
                } else {
                    componentConfigManager.b(newToolbarModel, bVar, z, b());
                }
            } else {
                bVar = null;
            }
            String newToolbarModel2 = newToolbarModel.toString();
            String simpleName = bVar == null ? "null" : bVar.getClass().getSimpleName();
            l.b(simpleName, "if (behavior == null) \"n…or::class.java.simpleName");
            a(z, z2, newToolbarModel2, simpleName);
        }
    }

    private final void a(boolean z, boolean z2, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(" in ");
        sb.append(z ? "more" : "toolbar");
        String sb2 = sb.toString();
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "realInvokeFunc " + str + ' ' + (z2 ? "load" : "unload") + ' ' + str2 + ' ' + sb2);
    }

    public final void a(ComponentConfigManager componentConfigManager) {
        l.d(componentConfigManager, "componentConfigManager");
        this.b = componentConfigManager;
    }
}

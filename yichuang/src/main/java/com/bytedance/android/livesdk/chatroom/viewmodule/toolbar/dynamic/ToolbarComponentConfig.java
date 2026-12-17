package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ToolbarComponentConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\b&\u0018\u0000 -2\u00020\u0001:\u0001-B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\u0012\u0010 \u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\u0012\u0010!\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\"\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0014J)\u0010$\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010%J\u0018\u0010&\u001a\u00020'2\u0006\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020\u000eH&J\b\u0010)\u001a\u00020\u0006H&J\u0018\u0010*\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fJ\b\u0010+\u001a\u00020\fH\u0016J\b\u0010,\u001a\u00020\u0015H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarComponentConfig;", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "constants", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "getConstants", "()Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "constants$delegate", "Lkotlin/Lazy;", "isAnchor", "", "mappingRule", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarButtonMappingRule;", "getMappingRule", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarButtonMappingRule;", "mappingRule$delegate", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "afterBehaviorLoad", "", "toolbarButton", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "behavior", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "afterBehaviorUnLoaded", "checkToolBarData", "createAnchorFoldBehavior", "button", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "createAnchorUnfoldBehavior", "createAudienceFoldBehavior", "createAudienceUnfoldBehavior", "createBehavior", "isInMore", "getBehavior", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;ZLjava/lang/Boolean;)Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "getBehaviorTypeString", "", "getButtonMappingRule", "getNewToolbarConstants", "getToolbarButton", "needCheckWhenAdding2MorePanel", "onDestroy", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class ToolbarComponentConfig {
    public static final a a = new a(null);
    private static final SparseArray<ToolbarButtonMappingRule> f = new SparseArray<>();
    private boolean b;
    private RoomContext c;
    private final kotlin.g d;
    private final kotlin.g e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ToolbarComponentConfig() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentConfig.<init>():void");
    }

    private final ToolbarButtonMappingRule f() {
        return (ToolbarButtonMappingRule) ZeusTransformUtils.preCheckCast(this.d.a(), ToolbarButtonMappingRule.class, "com.byted.broadcast.lite");
    }

    public n.b a(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "button");
        return null;
    }

    public n.b a(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
        l.d(newToolbarModel, "button");
        return null;
    }

    public final NewToolbarButtonConstants a() {
        return (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(this.e.a(), NewToolbarButtonConstants.class, "com.byted.broadcast.lite");
    }

    public void a(ToolbarButton toolbarButton, n.b bVar) {
        l.d((n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite"), "behavior");
    }

    public abstract ToolbarButtonMappingRule b();

    public n.b b(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "button");
        return null;
    }

    public void b(ToolbarButton toolbarButton, n.b bVar) {
        l.d((n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite"), "behavior");
    }

    public n.b c(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "button");
        return null;
    }

    public abstract NewToolbarButtonConstants c();

    public n.b d(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "button");
        return null;
    }

    public boolean d() {
        return false;
    }

    public ToolbarComponentConfig(com.bytedance.ies.sdk.widgets.a aVar) {
        q<Boolean> h;
        Boolean bool;
        this.d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
        this.e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
        RoomContext a2 = RoomContext.a.a(RoomContext.b, aVar, 0L, 2, null);
        this.c = a2;
        this.b = (a2 == null || (h = a2.h()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue();
        a.a(a().getId(), f());
    }

    public /* synthetic */ ToolbarComponentConfig(com.bytedance.ies.sdk.widgets.a aVar, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite") : aVar);
    }

    /* compiled from: ToolbarComponentConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarButtonMappingRule;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<ToolbarButtonMappingRule> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ToolbarButtonMappingRule invoke() {
            return ToolbarComponentConfig.this.b();
        }
    }

    /* compiled from: ToolbarComponentConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<NewToolbarButtonConstants> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NewToolbarButtonConstants invoke() {
            return ToolbarComponentConfig.this.c();
        }
    }

    public final ToolbarButton a(boolean z, boolean z2) {
        return f().a(z, z2);
    }

    public final n.b a(NewToolbarModel newToolbarModel, boolean z, Boolean bool) {
        l.d(newToolbarModel, "button");
        n.b a2 = a(newToolbarModel, z, bool != null ? bool.booleanValue() : false);
        if (a2 != null) {
            return a2;
        }
        if (l.a(bool, true)) {
            if (z) {
                return d(newToolbarModel);
            }
            return c(newToolbarModel);
        }
        if (z) {
            return b(newToolbarModel);
        }
        return a(newToolbarModel);
    }

    public String b(boolean z, boolean z2) {
        String name = c().getName();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(name, CharSequence.class, "com.byted.broadcast.lite"))) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append(z ? "_More" : "_Toolbar");
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        sb3.append(z2 ? "_Anchor" : "_Audience");
        return sb3.toString();
    }

    /* compiled from: ToolbarComponentConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J \u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarComponentConfig$Companion;", "", "()V", "mappingList", "Landroid/util/SparseArray;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarButtonMappingRule;", "addMappingRule", "", "id", "", "rule", "mappingButton", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "isAnchor", "", "isFold", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(int i, ToolbarButtonMappingRule toolbarButtonMappingRule) {
            l.d(toolbarButtonMappingRule, "rule");
            ToolbarComponentConfig.f.put(i, toolbarButtonMappingRule);
        }

        public final ToolbarButton a(int i, boolean z, boolean z2) {
            ToolbarButtonMappingRule toolbarButtonMappingRule = (ToolbarButtonMappingRule) ZeusTransformUtils.preCheckCast(ToolbarComponentConfig.f.get(i), ToolbarButtonMappingRule.class, "com.byted.broadcast.lite");
            if (toolbarButtonMappingRule != null) {
                return toolbarButtonMappingRule.a(z, z2);
            }
            return null;
        }
    }
}

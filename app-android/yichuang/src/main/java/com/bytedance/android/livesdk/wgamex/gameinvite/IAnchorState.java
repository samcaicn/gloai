package com.bytedance.android.livesdk.wgamex.gameinvite;

import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GameInviteViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "", "()V", "CreatingState", "EnableState", "HideState", "InvitingState", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState$HideState;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState$EnableState;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState$CreatingState;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState$InvitingState;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class IAnchorState {

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState$HideState;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends IAnchorState {
        public c() {
            super(null);
        }
    }

    private IAnchorState() {
    }

    public /* synthetic */ IAnchorState(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState$EnableState;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "(Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;)V", "getSwitch", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends IAnchorState {
        private final au.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(au.b bVar) {
            super(null);
            kotlin.jvm.internal.l.d(bVar, "switch");
            this.a = bVar;
        }

        /* renamed from: a, reason: from getter */
        public final au.b getA() {
            return this.a;
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState$CreatingState;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "(Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;)V", "getInviteItem", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "getSwitch", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.i$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class CreatingState extends IAnchorState {
        private final au.b a;

        /* renamed from: b, reason: from toString */
        private final au.a inviteItem;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, CreatingState.class)) {
                return false;
            }
            CreatingState creatingState = (CreatingState) ZeusTransformUtils.preCheckCast(other, CreatingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return kotlin.jvm.internal.l.a(this.a, creatingState.a) && kotlin.jvm.internal.l.a(this.inviteItem, creatingState.inviteItem);
        }

        public int hashCode() {
            au.b bVar = this.a;
            int hashCode = (bVar != null ? bVar.hashCode() : 0) * 31;
            au.a aVar = this.inviteItem;
            return hashCode + (aVar != null ? aVar.hashCode() : 0);
        }

        public String toString() {
            return "CreatingState(switch=" + this.a + ", inviteItem=" + this.inviteItem + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreatingState(au.b bVar, au.a aVar) {
            super(null);
            kotlin.jvm.internal.l.d(bVar, "switch");
            kotlin.jvm.internal.l.d(aVar, "inviteItem");
            this.a = bVar;
            this.inviteItem = aVar;
        }

        /* renamed from: a, reason: from getter */
        public final au.a getInviteItem() {
            return this.inviteItem;
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState$InvitingState;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "userId", "", "(Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;Ljava/lang/String;)V", "getInviteItem", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "getSwitch", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.i$d, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class InvitingState extends IAnchorState {
        private final au.b a;

        /* renamed from: b, reason: from toString */
        private final au.a inviteItem;

        /* renamed from: c, reason: from toString */
        private String userId;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, InvitingState.class)) {
                return false;
            }
            InvitingState invitingState = (InvitingState) ZeusTransformUtils.preCheckCast(other, InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return kotlin.jvm.internal.l.a(this.a, invitingState.a) && kotlin.jvm.internal.l.a(this.inviteItem, invitingState.inviteItem) && kotlin.jvm.internal.l.a(this.userId, invitingState.userId);
        }

        public int hashCode() {
            au.b bVar = this.a;
            int hashCode = (bVar != null ? bVar.hashCode() : 0) * 31;
            au.a aVar = this.inviteItem;
            int hashCode2 = (hashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
            String str = this.userId;
            return hashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "InvitingState(switch=" + this.a + ", inviteItem=" + this.inviteItem + ", userId=" + this.userId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvitingState(au.b bVar, au.a aVar, String str) {
            super(null);
            kotlin.jvm.internal.l.d(bVar, "switch");
            kotlin.jvm.internal.l.d(aVar, "inviteItem");
            this.a = bVar;
            this.inviteItem = aVar;
            this.userId = str;
        }

        public /* synthetic */ InvitingState(au.b bVar, au.a aVar, String str, int i, kotlin.jvm.internal.g gVar) {
            this(bVar, aVar, (i & 4) != 0 ? "" : str);
        }

        /* renamed from: a, reason: from getter */
        public final au.b getA() {
            return this.a;
        }

        public final void a(String str) {
            this.userId = str;
        }

        /* renamed from: b, reason: from getter */
        public final au.a getInviteItem() {
            return this.inviteItem;
        }

        /* renamed from: c, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }
    }
}

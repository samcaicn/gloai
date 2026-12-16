package com.bytedance.android.livesdkapi.room.handler.toolbar;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;

/* compiled from: NewToolbarButtonConstants.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000f2\u00020\u0001:\u000e\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u0006H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\r\u001c\u001d\u001e\u001f !\"#$%&'(¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "", "id", "", "groupId", "name", "", "(IILjava/lang/String;)V", "getGroupId", "()I", "getId", "getName", "()Ljava/lang/String;", "toString", "CommerceCart", "Companion", "GamePromote", "LifeGroupon", "MiniApp", "MiniGame", "TicketSale", "ToolbarEasterEgg", "ToolbarIM", "ToolbarMorePanel", "ToolbarShare", "ToolbarVR", "TransformWidget", "Welfare", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$CommerceCart;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$TransformWidget;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$MiniApp;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$Welfare;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$GamePromote;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$MiniGame;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$LifeGroupon;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$TicketSale;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarShare;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarIM;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarEasterEgg;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarVR;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarMorePanel;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class NewToolbarButtonConstants {
    public static final int COMMERCE_CART = 1;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int GAME_PROMOTE = 5;
    public static final String IN_ANCHOR = "_Anchor";
    public static final String IN_AUDIENCE = "_Audience";
    public static final String IN_MORE = "_More";
    public static final String IN_TOOLBAR = "_Toolbar";
    public static final int LIFE_GROUPON = 7;
    public static final int MINI_APP = 3;
    public static final int MINI_GAME = 6;
    public static final int TICKET_SALE = 8;
    public static final int TOOLBAR_EASTER_EGG = 22;
    public static final int TOOLBAR_IM = 21;
    public static final int TOOLBAR_MORE = 24;
    public static final int TOOLBAR_SHARE = 20;
    public static final int TOOLBAR_VR = 23;
    public static final int TRANSFORM_WIDGET = 2;
    public static final int WELFARE = 4;
    private static ArrayList<NewToolbarButtonConstants> list;
    private final int groupId;
    private final int id;
    private final String name;

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$Companion;", "", "()V", "COMMERCE_CART", "", "GAME_PROMOTE", "IN_ANCHOR", "", "IN_AUDIENCE", "IN_MORE", "IN_TOOLBAR", "LIFE_GROUPON", "MINI_APP", "MINI_GAME", "TICKET_SALE", "TOOLBAR_EASTER_EGG", "TOOLBAR_IM", "TOOLBAR_MORE", "TOOLBAR_SHARE", "TOOLBAR_VR", "TRANSFORM_WIDGET", "WELFARE", "list", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "Lkotlin/collections/ArrayList;", "getConstants", "id", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final NewToolbarButtonConstants getConstants(int id) {
            if (NewToolbarButtonConstants.list == null) {
                NewToolbarButtonConstants.list = s.d(new NewToolbarButtonConstants[]{(NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(CommerceCart.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(TransformWidget.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(MiniApp.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(Welfare.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(GamePromote.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(MiniGame.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(LifeGroupon.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(TicketSale.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(ToolbarShare.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(ToolbarMorePanel.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(ToolbarVR.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(ToolbarIM.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(ToolbarEasterEgg.INSTANCE, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)});
            }
            ArrayList arrayList = NewToolbarButtonConstants.list;
            Object obj = null;
            if (arrayList == null) {
                return null;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(next, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getId() == id) {
                    obj = next;
                    break;
                }
            }
            return (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(obj, NewToolbarButtonConstants.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    private NewToolbarButtonConstants(int i, int i2, String str) {
        this.id = i;
        this.groupId = i2;
        this.name = str;
    }

    /* synthetic */ NewToolbarButtonConstants(int i, int i2, String str, int i3, g gVar) {
        this(i, i2, (i3 & 4) != 0 ? "" : str);
    }

    public /* synthetic */ NewToolbarButtonConstants(int i, int i2, String str, g gVar) {
        this(i, i2, str);
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.id + ')';
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$CommerceCart;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class CommerceCart extends NewToolbarButtonConstants {
        public static final CommerceCart INSTANCE = new CommerceCart();

        private CommerceCart() {
            super(1, 0, "CommerceCart", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$TransformWidget;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class TransformWidget extends NewToolbarButtonConstants {
        public static final TransformWidget INSTANCE = new TransformWidget();

        private TransformWidget() {
            super(2, 0, "Transform", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$MiniApp;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class MiniApp extends NewToolbarButtonConstants {
        public static final MiniApp INSTANCE = new MiniApp();

        private MiniApp() {
            super(3, 0, "MiniApp", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$Welfare;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Welfare extends NewToolbarButtonConstants {
        public static final Welfare INSTANCE = new Welfare();

        private Welfare() {
            super(4, 0, "Welfare", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$GamePromote;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class GamePromote extends NewToolbarButtonConstants {
        public static final GamePromote INSTANCE = new GamePromote();

        private GamePromote() {
            super(5, 0, "GamePromote", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$MiniGame;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class MiniGame extends NewToolbarButtonConstants {
        public static final MiniGame INSTANCE = new MiniGame();

        private MiniGame() {
            super(6, 0, "MiniGame", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$LifeGroupon;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class LifeGroupon extends NewToolbarButtonConstants {
        public static final LifeGroupon INSTANCE = new LifeGroupon();

        private LifeGroupon() {
            super(7, 0, "LifeGroupon", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$TicketSale;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class TicketSale extends NewToolbarButtonConstants {
        public static final TicketSale INSTANCE = new TicketSale();

        private TicketSale() {
            super(8, 0, "TicketSale", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarShare;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ToolbarShare extends NewToolbarButtonConstants {
        public static final ToolbarShare INSTANCE = new ToolbarShare();

        private ToolbarShare() {
            super(20, 1, "Share", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarIM;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ToolbarIM extends NewToolbarButtonConstants {
        public static final ToolbarIM INSTANCE = new ToolbarIM();

        private ToolbarIM() {
            super(21, 2, "IM", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarEasterEgg;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ToolbarEasterEgg extends NewToolbarButtonConstants {
        public static final ToolbarEasterEgg INSTANCE = new ToolbarEasterEgg();

        private ToolbarEasterEgg() {
            super(22, 3, "EasterEgg", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarVR;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ToolbarVR extends NewToolbarButtonConstants {
        public static final ToolbarVR INSTANCE = new ToolbarVR();

        private ToolbarVR() {
            super(23, 4, "VR", null);
        }
    }

    /* compiled from: NewToolbarButtonConstants.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants$ToolbarMorePanel;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ToolbarMorePanel extends NewToolbarButtonConstants {
        public static final ToolbarMorePanel INSTANCE = new ToolbarMorePanel();

        private ToolbarMorePanel() {
            super(24, 5, "MorePanel", null);
        }
    }
}

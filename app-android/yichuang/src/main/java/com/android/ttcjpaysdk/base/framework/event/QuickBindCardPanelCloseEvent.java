package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: QuickBindCardPanelCloseEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0002\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/QuickBindCardPanelCloseEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "eventCode", "", "quickBindCardAdapterBean", "Ljava/lang/Object;", "CJPayOneKeySignOrderResponseBean", "cardType", "", "fromIndependentBindCard", "", "bindCardInfo", "callbackOberver", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Object;)V", "getCJPayOneKeySignOrderResponseBean", "()Ljava/lang/Object;", "getBindCardInfo", "()Ljava/lang/String;", "getCallbackOberver", "getCardType", "getEventCode", "()I", "getFromIndependentBindCard", "()Z", "getQuickBindCardAdapterBean", "Companion", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class QuickBindCardPanelCloseEvent extends BaseEvent {
    private final Object CJPayOneKeySignOrderResponseBean;
    private final String bindCardInfo;
    private final Object callbackOberver;
    private final String cardType;
    private final int eventCode;
    private final boolean fromIndependentBindCard;
    private final Object quickBindCardAdapterBean;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MY_BANK_CARD_PAGE = 1000;
    private static final int BIND_CARD_PAGE = 1001;

    public final int getEventCode() {
        return this.eventCode;
    }

    public final Object getQuickBindCardAdapterBean() {
        return this.quickBindCardAdapterBean;
    }

    public final Object getCJPayOneKeySignOrderResponseBean() {
        return this.CJPayOneKeySignOrderResponseBean;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final boolean getFromIndependentBindCard() {
        return this.fromIndependentBindCard;
    }

    public final String getBindCardInfo() {
        return this.bindCardInfo;
    }

    public final Object getCallbackOberver() {
        return this.callbackOberver;
    }

    /* compiled from: QuickBindCardPanelCloseEvent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/QuickBindCardPanelCloseEvent$Companion;", "", "()V", "BIND_CARD_PAGE", "", "getBIND_CARD_PAGE", "()I", "MY_BANK_CARD_PAGE", "getMY_BANK_CARD_PAGE", "base-framework_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final int getMY_BANK_CARD_PAGE() {
            return QuickBindCardPanelCloseEvent.MY_BANK_CARD_PAGE;
        }

        public final int getBIND_CARD_PAGE() {
            return QuickBindCardPanelCloseEvent.BIND_CARD_PAGE;
        }
    }

    public QuickBindCardPanelCloseEvent(int i, Object obj, Object obj2, String str, boolean z, String str2, Object obj3) {
        l.d(obj, "quickBindCardAdapterBean");
        l.d(obj2, "CJPayOneKeySignOrderResponseBean");
        l.d(str, "cardType");
        l.d(str2, "bindCardInfo");
        l.d(obj3, "callbackOberver");
        this.eventCode = i;
        this.quickBindCardAdapterBean = obj;
        this.CJPayOneKeySignOrderResponseBean = obj2;
        this.cardType = str;
        this.fromIndependentBindCard = z;
        this.bindCardInfo = str2;
        this.callbackOberver = obj3;
    }
}

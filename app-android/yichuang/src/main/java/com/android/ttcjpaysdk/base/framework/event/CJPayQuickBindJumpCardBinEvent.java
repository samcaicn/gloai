package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: CJPayQuickBindJumpCardBinEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayQuickBindJumpCardBinEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "eventCode", "", "(I)V", "getEventCode", "()I", "Companion", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayQuickBindJumpCardBinEvent extends BaseEvent {
    private final int eventCode;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MY_BANK_CARD_PAGE = 1000;
    private static final int BIND_CARD_PAGE = 1001;

    /* compiled from: CJPayQuickBindJumpCardBinEvent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayQuickBindJumpCardBinEvent$Companion;", "", "()V", "BIND_CARD_PAGE", "", "getBIND_CARD_PAGE", "()I", "MY_BANK_CARD_PAGE", "getMY_BANK_CARD_PAGE", "base-framework_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final int getMY_BANK_CARD_PAGE() {
            return CJPayQuickBindJumpCardBinEvent.MY_BANK_CARD_PAGE;
        }

        public final int getBIND_CARD_PAGE() {
            return CJPayQuickBindJumpCardBinEvent.BIND_CARD_PAGE;
        }
    }

    public CJPayQuickBindJumpCardBinEvent(int i) {
        this.eventCode = i;
    }

    public final int getEventCode() {
        return this.eventCode;
    }
}

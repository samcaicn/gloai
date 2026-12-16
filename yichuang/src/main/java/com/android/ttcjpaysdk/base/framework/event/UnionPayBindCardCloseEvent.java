package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;

/* compiled from: UnionPayBindCardCloseEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/UnionPayBindCardCloseEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "hasBindableCard", "", "(Z)V", "getHasBindableCard", "()Z", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class UnionPayBindCardCloseEvent extends BaseEvent {
    private final boolean hasBindableCard;

    public UnionPayBindCardCloseEvent(boolean z) {
        this.hasBindableCard = z;
    }

    public final boolean getHasBindableCard() {
        return this.hasBindableCard;
    }
}

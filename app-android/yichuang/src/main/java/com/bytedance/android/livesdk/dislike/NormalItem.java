package com.bytedance.android.livesdk.dislike;

import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.dislike.layout.OptionDescVO;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Items.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/NormalItem;", "Lcom/bytedance/android/livesdk/dislike/Item;", "vo", "Lcom/bytedance/android/livesdk/dislike/layout/OptionDescVO;", "optionAction", "Lcom/bytedance/android/livesdk/dislike/action/OptionAction;", "(Lcom/bytedance/android/livesdk/dislike/layout/OptionDescVO;Lcom/bytedance/android/livesdk/dislike/action/OptionAction;)V", "getOptionAction", "()Lcom/bytedance/android/livesdk/dislike/action/OptionAction;", "getVo", "()Lcom/bytedance/android/livesdk/dislike/layout/OptionDescVO;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NormalItem extends Item {
    private final OptionDescVO a;
    private final OptionAction b;

    public NormalItem(OptionDescVO optionDescVO, OptionAction optionAction) {
        l.d(optionDescVO, "vo");
        l.d(optionAction, "optionAction");
        this.a = optionDescVO;
        this.b = optionAction;
    }

    /* renamed from: a, reason: from getter */
    public final OptionDescVO getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final OptionAction getB() {
        return this.b;
    }
}

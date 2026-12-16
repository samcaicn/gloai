package com.bytedance.android.livesdk.dislike;

import com.bytedance.android.livesdk.dislike.action.IMShareAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Items.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/IMContactItem;", "Lcom/bytedance/android/livesdk/dislike/Item;", "contact", "Lcom/bytedance/android/live/base/model/user/ContactUser;", "imShareAction", "Lcom/bytedance/android/livesdk/dislike/action/IMShareAction;", "(Lcom/bytedance/android/live/base/model/user/ContactUser;Lcom/bytedance/android/livesdk/dislike/action/IMShareAction;)V", "getContact", "()Lcom/bytedance/android/live/base/model/user/ContactUser;", "getImShareAction", "()Lcom/bytedance/android/livesdk/dislike/action/IMShareAction;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class IMContactItem extends Item {
    private final com.bytedance.android.live.base.model.user.e a;
    private final IMShareAction b;

    public IMContactItem(com.bytedance.android.live.base.model.user.e eVar, IMShareAction iMShareAction) {
        l.d(eVar, "contact");
        l.d(iMShareAction, "imShareAction");
        this.a = eVar;
        this.b = iMShareAction;
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.android.live.base.model.user.e getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final IMShareAction getB() {
        return this.b;
    }
}

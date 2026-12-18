package com.bytedance.android.livehostapi.business;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.d_.a;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LiveHostEmojiDummy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livehostapi/business/LiveHostEmojiDummy;", "Lcom/bytedance/android/livehostapi/business/IHostEmoji;", "()V", "getRealDrawable", "Landroid/graphics/drawable/Drawable;", "emojiText", "", "loadAllBaseEmoji", "", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveHostEmojiDummy implements IHostEmoji {
    @Override // com.bytedance.android.livehostapi.business.IHostEmoji
    public Drawable getRealDrawable(String emojiText) {
        return null;
    }

    public LiveHostEmojiDummy() {
        e.a((Class<IService>) IHostEmoji.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostEmoji
    public List<a> loadAllBaseEmoji() {
        return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }
}

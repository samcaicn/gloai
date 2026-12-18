package com.bytedance.android.live.emoji.api;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.IService;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IAwemeEmojiProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\b\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/emoji/api/IAwemeEmojiProxy;", "Lcom/bytedance/android/live/base/IService;", "getRealDrawable", "Landroid/graphics/drawable/Drawable;", "emojiText", "", "getRecommendEmojiList", "", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "loadAllBaseEmoji", "preloadOnlineEmoji", "", "updateRecentEmoji", "liveemoji-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IAwemeEmojiProxy extends IService {
    Drawable getRealDrawable(String emojiText);

    List<com.bytedance.android.live.base.model.d_.a> getRecommendEmojiList();

    List<com.bytedance.android.live.base.model.d_.a> loadAllBaseEmoji();

    void preloadOnlineEmoji();

    void updateRecentEmoji(String emojiText);
}

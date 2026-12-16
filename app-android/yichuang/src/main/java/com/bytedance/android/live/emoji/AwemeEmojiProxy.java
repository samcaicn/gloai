package com.bytedance.android.live.emoji;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.emoji.api.IAwemeEmojiProxy;
import com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager;
import com.bytedance.android.live.emoji.utils.EmojiResHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AwemeEmojiProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016J\u0010\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/emoji/AwemeEmojiProxy;", "Lcom/bytedance/android/live/emoji/api/IAwemeEmojiProxy;", "()V", "getRealDrawable", "Landroid/graphics/drawable/Drawable;", "emojiText", "", "getRecommendEmojiList", "", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "loadAllBaseEmoji", "preloadOnlineEmoji", "", "updateRecentEmoji", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class AwemeEmojiProxy implements IAwemeEmojiProxy {
    @Override // com.bytedance.android.live.emoji.api.IAwemeEmojiProxy
    public List<com.bytedance.android.live.base.model.d.a> getRecommendEmojiList() {
        return RecentEmojiHelper.f4185a.a();
    }

    @Override // com.bytedance.android.live.emoji.api.IAwemeEmojiProxy
    public List<com.bytedance.android.live.base.model.d.a> loadAllBaseEmoji() {
        EmojiResHelper.a aVar = EmojiResHelper.f4192a;
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        l.b(application, "GlobalContext.getApplication()");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "GlobalContext.getApplication().applicationContext");
        EmojiResHelper a2 = aVar.a(context);
        return a2.a(0, a2.a());
    }

    @Override // com.bytedance.android.live.emoji.api.IAwemeEmojiProxy
    public Drawable getRealDrawable(String emojiText) {
        EmojiResHelper.a aVar = EmojiResHelper.f4192a;
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        l.b(application, "GlobalContext.getApplication()");
        return aVar.a((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), emojiText);
    }

    @Override // com.bytedance.android.live.emoji.api.IAwemeEmojiProxy
    public void preloadOnlineEmoji() {
        if (com.bytedance.android.live.emoji.utils.a.a().e()) {
            OnlineSmallEmojiResManager.f4239a.a().d();
        }
        OnlineSmallEmojiResManager.a(OnlineSmallEmojiResManager.f4239a.a(), false, 1, null);
    }

    @Override // com.bytedance.android.live.emoji.api.IAwemeEmojiProxy
    public void updateRecentEmoji(String emojiText) {
        RecentEmojiHelper.f4185a.a(emojiText);
    }
}

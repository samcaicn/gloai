package com.bytedance.android.live.emoji.online;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.emoji.ISmallEmojiAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: OnlineSmallEmojiAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiAdapter;", "Lcom/bytedance/android/live/emoji/ISmallEmojiAdapter;", "()V", "getAllEmojiCount", "", "getEmojiResourceMd5", "", "getRealDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "text", "isValidEmojiText", "", "loadBaseEmoji", "", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "startIndex", "size", "loadBaseEmojiAndEnsureSize", "textList", "", "minSize", "Companion", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.online.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OnlineSmallEmojiAdapter implements ISmallEmojiAdapter {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4228a = new a(null);

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public List<com.bytedance.android.live.base.model.d.a> a(int i, int i2) {
        return OnlineSmallEmojiResManager.f4239a.a().a(i, i2);
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public List<com.bytedance.android.live.base.model.d.a> a(List<String> list, int i) {
        List<com.bytedance.android.live.base.model.d.a> a2;
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return (list2 == null || (a2 = OnlineSmallEmojiResManager.f4239a.a().a(list2, i)) == null) ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : a2;
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public int a() {
        return OnlineSmallEmojiResManager.f4239a.a().c();
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public Drawable a(Context context, String str) {
        Bitmap a2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || charSequence.length() == 0) || (a2 = OnlineSmallEmojiResManager.f4239a.a().a(str)) == null) {
            return null;
        }
        return (Drawable) ZeusTransformUtils.preCheckCast(new BitmapDrawable(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite"), a2), Drawable.class, "com.byted.broadcast.lite");
    }

    /* compiled from: OnlineSmallEmojiAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiAdapter$Companion;", "", "()V", "isOnlineEnabled", "", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final boolean a() {
            return OnlineSmallEmojiResManager.f4239a.a().b();
        }
    }
}

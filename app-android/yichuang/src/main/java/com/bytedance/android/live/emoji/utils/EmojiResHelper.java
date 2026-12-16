package com.bytedance.android.live.emoji.utils;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.emoji.ISmallEmojiAdapter;
import com.bytedance.android.live.emoji.LocalSmallEmojiAdapter;
import com.bytedance.android.live.emoji.online.OnlineSmallEmojiAdapter;
import com.bytedance.android.live.m.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EmojiResHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0001H\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/emoji/utils/EmojiResHelper;", "Lcom/bytedance/android/live/emoji/ISmallEmojiAdapter;", "()V", "disableOnline", "", "mAdapter", "getAllEmojiCount", "", "getEmojiAdapter", "getEmojiResourceMd5", "", "getRealDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "text", "isValidEmojiText", "loadBaseEmoji", "", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "startIndex", "size", "loadBaseEmojiAndEnsureSize", "textList", "", "minSize", "Companion", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.f.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EmojiResHelper implements ISmallEmojiAdapter {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4192a = new a(null);
    private static EmojiResHelper d;

    /* renamed from: b, reason: collision with root package name */
    private ISmallEmojiAdapter f4193b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f4194c;

    private EmojiResHelper() {
        this.f4194c = true;
    }

    public /* synthetic */ EmojiResHelper(g gVar) {
        this();
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public List<com.bytedance.android.live.base.model.d.a> a(List<String> list, int i) {
        return c().a((List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), i);
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public List<com.bytedance.android.live.base.model.d.a> a(int i, int i2) {
        return c().a(i, i2);
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public int a() {
        return c().a();
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public Drawable a(Context context, String str) {
        return c().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
    }

    private final ISmallEmojiAdapter c() {
        if (!this.f4194c || !OnlineSmallEmojiAdapter.f4228a.a()) {
            ISmallEmojiAdapter iSmallEmojiAdapter = this.f4193b;
            if (iSmallEmojiAdapter == null || ZeusTransformUtils.instanceOf(iSmallEmojiAdapter, OnlineSmallEmojiAdapter.class)) {
                synchronized (this) {
                    Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
                    l.b(application, "GlobalContext.getApplication()");
                    this.f4193b = (ISmallEmojiAdapter) ZeusTransformUtils.preCheckCast(new LocalSmallEmojiAdapter((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite")), ISmallEmojiAdapter.class, "com.byted.broadcast.lite");
                    com.bytedance.android.live.core.b.a.b("EmojiResHelper", " init local adapter");
                    ab abVar = ab.a;
                }
            }
        } else {
            ISmallEmojiAdapter iSmallEmojiAdapter2 = this.f4193b;
            if (iSmallEmojiAdapter2 == null || ZeusTransformUtils.instanceOf(iSmallEmojiAdapter2, LocalSmallEmojiAdapter.class)) {
                synchronized (this) {
                    this.f4193b = (ISmallEmojiAdapter) ZeusTransformUtils.preCheckCast(new OnlineSmallEmojiAdapter(), ISmallEmojiAdapter.class, "com.byted.broadcast.lite");
                    com.bytedance.android.live.core.b.a.b("EmojiResHelper", " init online adapter");
                    ab abVar2 = ab.a;
                }
            }
        }
        ISmallEmojiAdapter iSmallEmojiAdapter3 = this.f4193b;
        if (iSmallEmojiAdapter3 == null) {
            l.a();
        }
        return iSmallEmojiAdapter3;
    }

    /* compiled from: EmojiResHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/emoji/utils/EmojiResHelper$Companion;", "", "()V", "TAG", "", "sInstance", "Lcom/bytedance/android/live/emoji/utils/EmojiResHelper;", "getInstance", "context", "Landroid/content/Context;", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.f.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final EmojiResHelper a(Context context) {
            l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
            if (EmojiResHelper.d == null) {
                synchronized (EmojiResHelper.class) {
                    if (EmojiResHelper.d == null) {
                        EmojiResHelper.d = new EmojiResHelper(null);
                    }
                    ab abVar = ab.a;
                }
            }
            EmojiResHelper emojiResHelper = EmojiResHelper.d;
            if (emojiResHelper == null) {
                l.a();
            }
            return emojiResHelper;
        }
    }
}

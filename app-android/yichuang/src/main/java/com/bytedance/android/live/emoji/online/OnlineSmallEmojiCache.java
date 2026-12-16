package com.bytedance.android.live.emoji.online;

import android.graphics.Bitmap;
import android.util.Log;
import android.util.LruCache;
import com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: OnlineSmallEmojiCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\bH\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001cR'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RC\u0010\r\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u000ej\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f`\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiCache;", "", "resInfo", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", "(Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;)V", "lruCache", "Landroid/util/LruCache;", "", "Landroid/graphics/Bitmap;", "getLruCache", "()Landroid/util/LruCache;", "lruCache$delegate", "Lkotlin/Lazy;", "weakRefCache", "Ljava/util/HashMap;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/HashMap;", "getWeakRefCache", "()Ljava/util/HashMap;", "weakRefCache$delegate", "addBitmapToCache", "", "fileName", "bitmap", "loadBitmapFromCache", "loadBitmapFromDiskCache", "loadBitmapSync", "diskCache", "", "Companion", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.online.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OnlineSmallEmojiCache {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4229a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final g f4230b;

    /* renamed from: c, reason: collision with root package name */
    private final g f4231c;
    private final OnlineSmallEmojiResInfo d;

    private final LruCache<String, Bitmap> a() {
        return (LruCache) ZeusTransformUtils.preCheckCast(this.f4230b.a(), LruCache.class, "com.byted.broadcast.lite");
    }

    private OnlineSmallEmojiCache(OnlineSmallEmojiResInfo onlineSmallEmojiResInfo) {
        this.d = onlineSmallEmojiResInfo;
        this.f4230b = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f4232a, Function0.class, "com.byted.broadcast.lite"));
        this.f4231c = h.a((Function0) ZeusTransformUtils.preCheckCast(c.f4233a, Function0.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ OnlineSmallEmojiCache(OnlineSmallEmojiResInfo onlineSmallEmojiResInfo, kotlin.jvm.internal.g gVar) {
        this(onlineSmallEmojiResInfo);
    }

    /* compiled from: OnlineSmallEmojiCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiCache$Companion;", "", "()V", "MAX_LRU_POOR_SIZE", "", "MAX_LRU_SIZE", "TAG", "", "create", "Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiCache;", "resInfo", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final OnlineSmallEmojiCache a(OnlineSmallEmojiResInfo onlineSmallEmojiResInfo) {
            l.d(onlineSmallEmojiResInfo, "resInfo");
            return new OnlineSmallEmojiCache(onlineSmallEmojiResInfo, null);
        }
    }

    /* compiled from: OnlineSmallEmojiCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroid/util/LruCache;", "", "Landroid/graphics/Bitmap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<LruCache<String, Bitmap>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f4232a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LruCache<String, Bitmap> invoke() {
            return new LruCache<>(40);
        }
    }

    /* compiled from: OnlineSmallEmojiCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003`\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Ljava/lang/ref/WeakReference;", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function0<HashMap<String, WeakReference<Bitmap>>> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f4233a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<String, WeakReference<Bitmap>> invoke() {
            return new HashMap<>();
        }
    }

    public static /* synthetic */ Bitmap a(OnlineSmallEmojiCache onlineSmallEmojiCache, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return onlineSmallEmojiCache.a(str, z);
    }

    public final Bitmap a(String str, boolean z) {
        if (str == null) {
            return null;
        }
        Bitmap a2 = a(str);
        if (a2 != null) {
            Log.d("OnlineSmallEmojiCache", "loadBitmapSync use ref cache");
            if (a2 != null) {
                return a2;
            }
        }
        if (!z) {
            return null;
        }
        Log.d("OnlineSmallEmojiCache", "loadBitmapSync use disk cache");
        return b(str);
    }

    private final synchronized Bitmap a(String str) {
        return (Bitmap) ZeusTransformUtils.preCheckCast(a().get(str), Bitmap.class, "com.byted.broadcast.lite");
    }

    private final synchronized void a(String str, Bitmap bitmap) {
        a().put(str, bitmap);
    }

    private final Bitmap b(String str) {
        Bitmap c2 = OnlineSmallEmojiFileHelper.f4234a.c(this.d.getI(), str);
        if (c2 != null) {
            a(str, c2);
        }
        return c2;
    }
}

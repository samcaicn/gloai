package com.bytedance.android.live.emoji.online;

import com.bytedance.android.live.emoji.online.model.OnlineSmallEmoji;
import com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.d.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: HadesEmojiResManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011J\u0012\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\u001f\u001a\u00020\u001c2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J\u0012\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\u0011J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\b\b\u0002\u0010(\u001a\u00020\u000eJ\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/emoji/online/HadesEmojiResManager;", "", "()V", "MAX_RECENT_EMOJI_SIZE", "", "emojiCache", "Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiCache;", "emojiResInfo", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", "getEmojiResInfo", "()Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", "setEmojiResInfo", "(Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;)V", "initFinish", "", "recentKeys", "", "", "richEmojiLikeNameMap", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "enabled", "findHadesEmoji", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "key", "getPicFilePath", "fileName", "init", "", "info", "cache", "initEmojiNameMap", "stickers", "", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmoji;", "initRecentKeys", "loadBitmapSync", "Landroid/graphics/Bitmap;", "emojiText", "loadEmoji", "needFilterRecentKeys", "loadRecentEmoji", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.online.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HadesEmojiResManager {

    /* renamed from: a, reason: collision with root package name */
    public static final HadesEmojiResManager f4212a = new HadesEmojiResManager();

    /* renamed from: b, reason: collision with root package name */
    private static final LinkedHashMap<String, String> f4213b = new LinkedHashMap<>(256);

    /* renamed from: c, reason: collision with root package name */
    private static List<String> f4214c = s.a();
    private static OnlineSmallEmojiResInfo d;
    private static OnlineSmallEmojiCache e;
    private static boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HadesEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmoji;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends m implements Function1<OnlineSmallEmoji, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f4215a = new a();

        a() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((OnlineSmallEmoji) ZeusTransformUtils.preCheckCast(obj, OnlineSmallEmoji.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(OnlineSmallEmoji onlineSmallEmoji) {
            l.d(onlineSmallEmoji, "it");
            return onlineSmallEmoji.c();
        }
    }

    private HadesEmojiResManager() {
    }

    public final void a(OnlineSmallEmojiResInfo onlineSmallEmojiResInfo, OnlineSmallEmojiCache onlineSmallEmojiCache) {
        l.d(onlineSmallEmojiResInfo, "info");
        d = onlineSmallEmojiResInfo;
        e = onlineSmallEmojiCache;
        a(onlineSmallEmojiResInfo.a());
        a();
        f = true;
    }

    private final void a(List<OnlineSmallEmoji> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(256);
        Iterator a2 = h.a(s.r((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(a.f4215a, Function1.class, "com.byted.broadcast.lite")).a();
        while (a2.hasNext()) {
            OnlineSmallEmoji onlineSmallEmoji = (OnlineSmallEmoji) ZeusTransformUtils.preCheckCast(a2.next(), OnlineSmallEmoji.class, "com.byted.broadcast.lite");
            ((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite")).put(onlineSmallEmoji.getDisplayNameLang(), onlineSmallEmoji.getF4217b());
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(s.b(new String[]{"[爱心]", "[赞]", "[看]", "[笑哭]", "[比心]", "[屎]", "[绝]", "[666]"}), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(linkedHashMap.remove(str), String.class, "com.byted.broadcast.lite");
            if (str2 != null) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(f4213b, Map.class, "com.byted.broadcast.lite");
                l.b(str2, "value");
                map.put(str, str2);
            }
        }
        f4213b.putAll((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite"));
    }

    private final void a() {
        com.bytedance.android.live.emoji.utils.a a2 = com.bytedance.android.live.emoji.utils.a.a();
        l.b(a2, "BusinessEmojiSPUtils.get()");
        List<String> b2 = a2.b();
        if (b2 == null) {
            b2 = s.a();
        }
        if (b2.size() < 6) {
            b2 = s.b(new String[]{"[爱心]", "[赞]", "[大笑]", "[捂脸]", "[看]", "[屎]"});
        }
        f4214c = b2;
    }
}

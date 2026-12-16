package com.bytedance.android.live.emoji;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.emoji.utils.EmojiResHelper;
import com.bytedance.android.livesdk.user.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: RecentEmojiHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\r\u001a\u00020\bH\u0002J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/emoji/RecentEmojiHelper;", "", "()V", "TAG", "", "recentList", "", "sysSmallColumnNum", "", "uid", "convertEmojiTextsToEmojis", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "emojiTexts", "emojiCount", "getRecentEmojis", "getRecentEmojisInternal", "updateRecentSystemSmallEmojiNew", "", "emojiText", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RecentEmojiHelper {

    /* renamed from: b, reason: collision with root package name */
    private static List<String> f4186b;

    /* renamed from: a, reason: collision with root package name */
    public static final RecentEmojiHelper f4185a = new RecentEmojiHelper();

    /* renamed from: c, reason: collision with root package name */
    private static volatile String f4187c = "0";

    private RecentEmojiHelper() {
    }

    public final void a(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        w.d dVar = new w.d();
        dVar.a = new ArrayList();
        List<String> list = f4186b;
        if (list != null) {
            ((ArrayList) ZeusTransformUtils.preCheckCast(dVar.a, ArrayList.class, "com.byted.broadcast.lite")).addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
        }
        if (((ArrayList) ZeusTransformUtils.preCheckCast(dVar.a, ArrayList.class, "com.byted.broadcast.lite")).isEmpty()) {
            ((ArrayList) ZeusTransformUtils.preCheckCast(dVar.a, ArrayList.class, "com.byted.broadcast.lite")).add(str);
        } else {
            ((ArrayList) ZeusTransformUtils.preCheckCast(dVar.a, ArrayList.class, "com.byted.broadcast.lite")).remove(str);
            ((ArrayList) ZeusTransformUtils.preCheckCast(dVar.a, ArrayList.class, "com.byted.broadcast.lite")).add(0, str);
            if (((ArrayList) ZeusTransformUtils.preCheckCast(dVar.a, ArrayList.class, "com.byted.broadcast.lite")).size() > 8) {
                List subList = ((ArrayList) ZeusTransformUtils.preCheckCast(dVar.a, ArrayList.class, "com.byted.broadcast.lite")).subList(0, 8);
                l.b(subList, "tempList.subList(0, sysSmallColumnNum)");
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(subList, Collection.class, "com.byted.broadcast.lite"));
                dVar.a = arrayList;
            }
        }
        f4186b = (List) ZeusTransformUtils.preCheckCast((ArrayList) ZeusTransformUtils.preCheckCast(dVar.a, ArrayList.class, "com.byted.broadcast.lite"), List.class, "com.byted.broadcast.lite");
        Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new a(dVar), ObservableOnSubscribe.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).subscribe();
    }

    /* compiled from: RecentEmojiHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.d f4188a;

        a(w.d dVar) {
            this.f4188a = dVar;
        }

        public final void subscribe(ObservableEmitter<Object> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "it");
            com.bytedance.android.live.emoji.utils.a.a().a((ArrayList<String>) ZeusTransformUtils.preCheckCast(this.f4188a.a, ArrayList.class, "com.byted.broadcast.lite"));
            observableEmitter2.onNext(ab.a);
            observableEmitter2.onComplete();
        }
    }

    public final List<com.bytedance.android.live.base.model.d.a> a() {
        return a(b(), 8);
    }

    private final List<String> b() {
        String str;
        f user;
        com.bytedance.android.live.user.b bVar = (com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite");
        if (bVar == null || (user = bVar.user()) == null || (str = user.b()) == null) {
            str = "0";
        }
        if (!l.a(f4187c, str)) {
            f4187c = str;
            com.bytedance.android.live.emoji.utils.a a2 = com.bytedance.android.live.emoji.utils.a.a();
            l.b(a2, "BusinessEmojiSPUtils.get()");
            f4186b = a2.c();
        }
        List<String> list = f4186b;
        return list != null ? list : s.a();
    }

    private final List<com.bytedance.android.live.base.model.d.a> a(List<String> list, int i) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        EmojiResHelper.a aVar = EmojiResHelper.f4192a;
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        l.b(application, "GlobalContext.getApplication()");
        List<com.bytedance.android.live.base.model.d.a> a2 = aVar.a((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite")).a(list2, i);
        return a2.size() > i ? a2.subList(0, i) : a2;
    }
}

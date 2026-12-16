package com.bytedance.android.live.emoji.online;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiRes;
import com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo;
import com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResponse;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: OnlineSmallEmojiResManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 72\u00020\u0001:\u00017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0003J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0006\u0010\u001d\u001a\u00020\u0017J\u0012\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0002J\u0006\u0010 \u001a\u00020\u0007J\u0006\u0010!\u001a\u00020\u0010J\b\u0010\"\u001a\u00020\u0010H\u0002J\u0010\u0010#\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\u0007J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0007J&\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010,2\u0006\u0010-\u001a\u00020\u0017H\u0007J\u0012\u0010.\u001a\u0004\u0018\u00010/2\b\u0010$\u001a\u0004\u0018\u00010\u0007J\u0010\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u0010H\u0007J\u0014\u00102\u001a\u0004\u0018\u00010\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u00103\u001a\u00020\u00192\b\b\u0002\u00101\u001a\u00020\u0010J\u0006\u00104\u001a\u00020\u0019J\u0018\u00105\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u0007H\u0003R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0014\u0010\nR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiResManager;", "", "()V", "emojiCache", "Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiCache;", "emojiNameIdMap", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "getEmojiNameIdMap", "()Ljava/util/LinkedHashMap;", "emojiNameIdMap$delegate", "Lkotlin/Lazy;", "emojiResInfo", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", "isLoaded", "", "isRefreshed", "loadingOrLoadedMd5", "panelEmojiNameMap", "getPanelEmojiNameMap", "panelEmojiNameMap$delegate", "preloadState", "", "clearExpireResource", "", "resource", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiRes;", "downloadResource", "getEmojiCount", "getPicFilePath", "fileName", "getResourceMd5", "isEnabled", "isLoadingOrLoaded", "isValidEmoji", "emojiText", "loadBaseEmoji", "", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "startIndex", "size", "loadBaseEmojiEnsureSize", "emojiTextList", "", "minSize", "loadBitmapSync", "Landroid/graphics/Bitmap;", "loadResourceInfo", "force", "mapResource", "preloadResource", "refreshEmoji", "unZipResource", "zipFilePath", "Companion", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.online.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OnlineSmallEmojiResManager {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4239a = new a(null);
    private static final OnlineSmallEmojiResManager j = new OnlineSmallEmojiResManager();

    /* renamed from: b, reason: collision with root package name */
    private OnlineSmallEmojiResInfo f4240b;
    private OnlineSmallEmojiCache e;
    private volatile int g;
    private volatile boolean h;
    private volatile boolean i;

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.g f4241c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.f4244a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(f.f4248a, Function0.class, "com.byted.broadcast.lite"));
    private volatile String f = "";

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkedHashMap<String, String> f() {
        return (LinkedHashMap) ZeusTransformUtils.preCheckCast(this.f4241c.a(), LinkedHashMap.class, "com.byted.broadcast.lite");
    }

    public final LinkedHashMap<String, String> a() {
        return (LinkedHashMap) ZeusTransformUtils.preCheckCast(this.d.a(), LinkedHashMap.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OnlineSmallEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g<V> implements Callable<ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4250b;

        g(boolean z) {
            this.f4250b = z;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ ab call() {
            call2();
            return ab.a;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public final void call2() {
            OnlineSmallEmojiResManager.this.a(this.f4250b);
        }
    }

    private OnlineSmallEmojiResManager() {
    }

    /* compiled from: OnlineSmallEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiResManager$Companion;", "", "()V", "INSTANCE", "Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiResManager;", "MAX_DOWNLOAD_RETRY_COUNT", "", "PRELOAD_RESOURCE_DEFAULT", "PRELOAD_RESOURCE_FAILED", "PRELOAD_RESOURCE_LOADING", "PRELOAD_RESOURCE_SUCCESS", "TAG", "", "inst", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final OnlineSmallEmojiResManager a() {
            return OnlineSmallEmojiResManager.j;
        }
    }

    /* compiled from: OnlineSmallEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function0<LinkedHashMap<String, String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f4244a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinkedHashMap<String, String> invoke() {
            return new LinkedHashMap<>(256);
        }
    }

    /* compiled from: OnlineSmallEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f extends m implements Function0<LinkedHashMap<String, String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f4248a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinkedHashMap<String, String> invoke() {
            return new LinkedHashMap<>(256);
        }
    }

    public final void a(boolean z) {
        com.bytedance.android.live.emoji.utils.a a2 = com.bytedance.android.live.emoji.utils.a.a();
        l.b(a2, "BusinessEmojiSPUtils.get()");
        String d2 = a2.d();
        Log.v("OnlineEmojiResManager", "preloadResourceInfo: " + d2);
        l.b(d2, "lastCacheMd5");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(d2, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", " preloadResourceInfo lastCacheMd5 empty");
            return;
        }
        if (this.i && !z) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", " resource has loaded");
            return;
        }
        this.i = true;
        this.f = d2;
        this.g = 1;
        a.h.a((Callable) ZeusTransformUtils.preCheckCast(new d(d2), Callable.class, "com.byted.broadcast.lite")).a((a.f) ZeusTransformUtils.preCheckCast(new e(d2), a.f.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [TResult] */
    /* compiled from: OnlineSmallEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<V, TResult> implements Callable<TResult> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4245a;

        d(String str) {
            this.f4245a = str;
        }

        @Override // java.util.concurrent.Callable
        public final OnlineSmallEmojiResInfo call() {
            OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = OnlineSmallEmojiFileHelper.f4234a;
            String str = this.f4245a;
            l.b(str, "lastCacheMd5");
            return onlineSmallEmojiFileHelper.e(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [TResult] */
    /* compiled from: OnlineSmallEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "task", "Lbolts/Task;", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", "kotlin.jvm.PlatformType", "then"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<TTaskResult, TContinuationResult, TResult> implements a.f<TResult, TContinuationResult> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4247b;

        e(String str) {
            this.f4247b = str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x00c5, code lost:
        
            if (r8 != null) goto L21;
         */
        @Override // a.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Void a(a.h<com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo> r8) {
            /*
                r7 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "  preloadResourceInfo: "
                r0.append(r1)
                java.lang.String r1 = r7.f4247b
                r0.append(r1)
                java.lang.String r1 = ", result="
                r0.append(r1)
                java.lang.String r1 = "task"
                kotlin.jvm.internal.l.b(r8, r1)
                java.lang.Object r1 = r8.e()
                java.lang.Class<com.bytedance.android.live.emoji.online.a.c> r2 = com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo.class
                java.lang.String r3 = "com.byted.broadcast.lite"
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
                com.bytedance.android.live.emoji.online.a.c r1 = (com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo) r1
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "OnlineEmojiResManager"
                com.bytedance.android.live.core.b.a.b(r1, r0)
                java.lang.Object r8 = r8.e()
                java.lang.Class<com.bytedance.android.live.emoji.online.a.c> r0 = com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo.class
                java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r3)
                com.bytedance.android.live.emoji.online.a.c r8 = (com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo) r8
                r0 = 0
                if (r8 == 0) goto Lc8
                boolean r1 = r8.c()
                if (r1 == 0) goto L4a
                goto L4b
            L4a:
                r8 = r0
            L4b:
                if (r8 == 0) goto Lc8
                com.bytedance.android.live.emoji.online.e r1 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.this
                com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.a(r1, r8)
                java.util.List r1 = r8.a()
                if (r1 == 0) goto Laf
                java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
            L64:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto Laf
                java.lang.Object r2 = r1.next()
                java.lang.Class<com.bytedance.android.live.emoji.online.a.a> r4 = com.bytedance.android.live.emoji.online.model.OnlineSmallEmoji.class
                java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r3)
                com.bytedance.android.live.emoji.online.a.a r2 = (com.bytedance.android.live.emoji.online.model.OnlineSmallEmoji) r2
                com.bytedance.android.live.emoji.online.e r4 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.this
                java.util.LinkedHashMap r4 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.a(r4)
                java.lang.Class<java.util.Map> r5 = java.util.Map.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
                java.util.Map r4 = (java.util.Map) r4
                java.lang.String r5 = r2.getDisplayNameLang()
                java.lang.String r6 = r2.getF4217b()
                r4.put(r5, r6)
                boolean r4 = r2.c()
                if (r4 == 0) goto L64
                com.bytedance.android.live.emoji.online.e r4 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.this
                java.util.LinkedHashMap r4 = r4.a()
                java.lang.Class<java.util.Map> r5 = java.util.Map.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
                java.util.Map r4 = (java.util.Map) r4
                java.lang.String r5 = r2.getDisplayNameLang()
                java.lang.String r2 = r2.getF4217b()
                r4.put(r5, r2)
                goto L64
            Laf:
                com.bytedance.android.live.emoji.online.e r1 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.this
                com.bytedance.android.live.emoji.online.c$a r2 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiCache.f4229a
                com.bytedance.android.live.emoji.online.c r2 = r2.a(r8)
                com.bytedance.android.live.emoji.online.a r3 = com.bytedance.android.live.emoji.online.HadesEmojiResManager.f4212a
                r3.a(r8, r2)
                com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.a(r1, r2)
                com.bytedance.android.live.emoji.online.e r1 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.this
                r2 = 2
                com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.a(r1, r2)
                if (r8 == 0) goto Lc8
                goto Ld6
            Lc8:
                com.bytedance.android.live.emoji.online.e r8 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.this
                r1 = 3
                com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.a(r8, r1)
                com.bytedance.android.live.emoji.online.e r8 = com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.this
                r1 = 0
                com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.a(r8, r1)
                kotlin.ab r8 = kotlin.ab.a
            Ld6:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.emoji.online.OnlineSmallEmojiResManager.e.a(a.h):java.lang.Void");
        }
    }

    public final boolean b() {
        boolean z = this.g == 2;
        if (!z) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "  not enabled: " + this.g);
        }
        return z;
    }

    private final boolean g() {
        int i = this.g;
        return i == 1 || i == 2;
    }

    public final int c() {
        return a().size();
    }

    public final List<com.bytedance.android.live.base.model.d.a> a(int i, int i2) {
        if (!b()) {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        List<com.bytedance.android.live.base.model.d.a> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (i >= a().size()) {
            return list;
        }
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(a(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (i3 >= i && i3 < i + i2) {
                com.bytedance.android.live.base.model.d.a aVar = new com.bytedance.android.live.base.model.d.a();
                aVar.b((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"));
                aVar.a(b((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
                list.add(aVar);
            }
            i3++;
            if (i3 >= i + i2) {
                break;
            }
        }
        int size = i2 - list.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                list.add(new com.bytedance.android.live.base.model.d.a());
            }
        }
        return list;
    }

    public final List<com.bytedance.android.live.base.model.d.a> a(List<String> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!b()) {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                String str2 = (String) ZeusTransformUtils.preCheckCast(a().get(str), String.class, "com.byted.broadcast.lite");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence == null || charSequence.length() == 0)) {
                    ((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite")).put(str, str2);
                }
            }
        }
        if (linkedHashMap.size() < i) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(a(), Map.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (!linkedHashMap.keySet().contains(entry.getKey())) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it3 = s.d((Iterable) ZeusTransformUtils.preCheckCast(map2.entrySet(), Iterable.class, "com.byted.broadcast.lite"), i - linkedHashMap.size()).iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
                ((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite")).put(entry2.getKey(), entry2.getValue());
            }
        }
        List<com.bytedance.android.live.base.model.d.a> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it4 = ((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it4.next(), Map.Entry.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.base.model.d.a aVar = new com.bytedance.android.live.base.model.d.a();
            aVar.b((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"));
            aVar.a(b((String) ZeusTransformUtils.preCheckCast(entry3.getValue(), String.class, "com.byted.broadcast.lite")));
            list3.add(aVar);
        }
        return list3;
    }

    private final String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("file://");
        OnlineSmallEmojiResInfo onlineSmallEmojiResInfo = this.f4240b;
        if (onlineSmallEmojiResInfo == null) {
            l.a();
        }
        sb.append(onlineSmallEmojiResInfo.getI());
        sb.append(File.separator);
        sb.append(str);
        return sb.toString();
    }

    public final Bitmap a(String str) {
        OnlineSmallEmojiCache onlineSmallEmojiCache;
        if (b() && (onlineSmallEmojiCache = this.e) != null) {
            return OnlineSmallEmojiCache.a(onlineSmallEmojiCache, c(str), false, 2, null);
        }
        return null;
    }

    private final String c(String str) {
        if (!b()) {
            return null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(f(), Map.class, "com.byted.broadcast.lite")).get(str), String.class, "com.byted.broadcast.lite");
        if (str2 != null) {
            return str2;
        }
        com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "  mapResource not found: " + str);
        return (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
    }

    public final void d() {
        if (this.h) {
            return;
        }
        this.h = true;
        com.bytedance.android.live.emoji.utils.a.a().f();
        com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "  refreshEmoji start");
        Object a2 = com.bytedance.android.livesdk.al.h.k().b().a(OnlineEmojiApi.class);
        l.b(a2, "LiveInternalService.inst…lineEmojiApi::class.java)");
        ((OnlineEmojiApi) ZeusTransformUtils.preCheckCast(a2, OnlineEmojiApi.class, "com.byted.broadcast.lite")).getSmallEmojiResources().subscribe((SingleObserver) ZeusTransformUtils.preCheckCast(new h(), SingleObserver.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: OnlineSmallEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/live/emoji/online/OnlineSmallEmojiResManager$refreshEmoji$1", "Lio/reactivex/SingleObserver;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResponse;", "onError", "", "e", "", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "onSuccess", "response", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.e$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements SingleObserver<com.bytedance.android.live.network.response.d<OnlineSmallEmojiResponse>> {
        public void onError(Throwable e) {
            l.d(e, "e");
        }

        public void onSubscribe(Disposable d) {
            l.d((Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite"), "d");
        }

        h() {
        }

        public /* synthetic */ void onSuccess(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public void a(com.bytedance.android.live.network.response.d<OnlineSmallEmojiResponse> dVar) {
            OnlineSmallEmojiRes resources;
            l.d(dVar, "response");
            OnlineSmallEmojiResponse onlineSmallEmojiResponse = (OnlineSmallEmojiResponse) ZeusTransformUtils.preCheckCast(dVar.data, OnlineSmallEmojiResponse.class, "com.byted.broadcast.lite");
            boolean z = true;
            if (onlineSmallEmojiResponse != null && onlineSmallEmojiResponse.getEmojiStatus() == 1) {
                com.bytedance.android.live.emoji.utils.a a2 = com.bytedance.android.live.emoji.utils.a.a();
                l.b(a2, "BusinessEmojiSPUtils.get()");
                a2.a("");
                com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "  refreshEmoji fallback");
                return;
            }
            com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "refreshEmoji success: " + dVar);
            if (onlineSmallEmojiResponse != null && (resources = onlineSmallEmojiResponse.getResources()) != null) {
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(resources.getMd5(), CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(resources.getResourceUrl(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    z = false;
                }
                if (z) {
                    resources = null;
                }
                if (resources != null) {
                    com.bytedance.android.live.emoji.utils.a a3 = com.bytedance.android.live.emoji.utils.a.a();
                    l.b(a3, "BusinessEmojiSPUtils.get()");
                    if (l.a(resources.getMd5(), a3.d())) {
                        OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = OnlineSmallEmojiFileHelper.f4234a;
                        String md5 = resources.getMd5();
                        if (md5 == null) {
                            l.a();
                        }
                        if (!onlineSmallEmojiFileHelper.c(md5)) {
                            Log.d("OnlineEmojiResManager", "refreshEmoji cache not expired: " + resources.getMd5());
                            OnlineSmallEmojiResManager.this.b(resources);
                            return;
                        }
                    }
                    OnlineSmallEmojiResManager.this.a(resources);
                    return;
                }
            }
            com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "  refreshEmoji fail: " + dVar);
        }
    }

    /* compiled from: OnlineSmallEmojiResManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/emoji/online/OnlineSmallEmojiResManager$downloadResource$downloadListener$1", "Lcom/ss/android/socialbase/downloader/depend/AbsDownloadListener;", "onFailed", "", "entity", "Lcom/ss/android/socialbase/downloader/model/DownloadInfo;", "e", "Lcom/ss/android/socialbase/downloader/exception/BaseException;", "onSuccessed", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends AbsDownloadListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnlineSmallEmojiRes f4243b;

        b(OnlineSmallEmojiRes onlineSmallEmojiRes) {
            this.f4243b = onlineSmallEmojiRes;
        }

        public void onSuccessed(DownloadInfo entity) {
            String str;
            super.onSuccessed(entity);
            com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", " download succeed");
            OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.this;
            OnlineSmallEmojiRes onlineSmallEmojiRes = this.f4243b;
            if (entity == null || (str = entity.getTargetFilePath()) == null) {
                str = "";
            }
            onlineSmallEmojiResManager.a(onlineSmallEmojiRes, str);
        }

        public void onFailed(DownloadInfo entity, BaseException e) {
            super.onFailed(entity, e);
            StringBuilder sb = new StringBuilder();
            sb.append(" download failed: ");
            sb.append(e != null ? Integer.valueOf(e.getErrorCode()) : null);
            sb.append(", ");
            sb.append(e != null ? e.getMessage() : null);
            com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(OnlineSmallEmojiRes onlineSmallEmojiRes) {
        b bVar = new b(onlineSmallEmojiRes);
        DownloadTask savePath = Downloader.with((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).url(onlineSmallEmojiRes.getResourceUrl()).retryCount(3).savePath(OnlineSmallEmojiFileHelper.f4234a.a());
        OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = OnlineSmallEmojiFileHelper.f4234a;
        String md5 = onlineSmallEmojiRes.getMd5();
        if (md5 == null) {
            l.a();
        }
        savePath.name(onlineSmallEmojiFileHelper.a(md5)).subThreadListener((IDownloadListener) ZeusTransformUtils.preCheckCast(bVar, IDownloadListener.class, "com.byted.broadcast.lite")).monitorScene("emoji_online_small").download();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(OnlineSmallEmojiRes onlineSmallEmojiRes, String str) {
        OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = OnlineSmallEmojiFileHelper.f4234a;
        String md5 = onlineSmallEmojiRes.getMd5();
        if (md5 == null) {
            l.a();
        }
        OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper2 = onlineSmallEmojiFileHelper.b(str, md5) ? onlineSmallEmojiFileHelper : null;
        if (onlineSmallEmojiFileHelper2 != null) {
            String md52 = onlineSmallEmojiRes.getMd5();
            if (md52 == null) {
                l.a();
            }
            String b2 = onlineSmallEmojiFileHelper2.b(md52);
            if (onlineSmallEmojiFileHelper2.a(str, b2)) {
                com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "  unZip success");
                b(onlineSmallEmojiRes);
                com.bytedance.android.live.emoji.utils.a a2 = com.bytedance.android.live.emoji.utils.a.a();
                l.b(a2, "BusinessEmojiSPUtils.get()");
                a2.a(onlineSmallEmojiRes.getMd5());
                b(true);
            } else {
                com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "  unZip failed");
                OnlineSmallEmojiFileHelper.f4234a.d(b2);
            }
        } else {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiResManager", "  resource zip not valid");
        }
        onlineSmallEmojiFileHelper.b();
    }

    public static /* synthetic */ void a(OnlineSmallEmojiResManager onlineSmallEmojiResManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        onlineSmallEmojiResManager.b(z);
    }

    public final void b(boolean z) {
        a.h.call((Callable) ZeusTransformUtils.preCheckCast(new g(z), Callable.class, "com.byted.broadcast.lite"), a.h.f15b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(OnlineSmallEmojiRes onlineSmallEmojiRes) {
        OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = OnlineSmallEmojiFileHelper.f4234a;
        if (g()) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(this.f, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                String[] strArr = new String[2];
                strArr[0] = this.f;
                String md5 = onlineSmallEmojiRes.getMd5();
                if (md5 == null) {
                    l.a();
                }
                strArr[1] = md5;
                onlineSmallEmojiFileHelper.a(strArr);
                return;
            }
        }
        String[] strArr2 = new String[1];
        String md52 = onlineSmallEmojiRes.getMd5();
        if (md52 == null) {
            l.a();
        }
        strArr2[0] = md52;
        onlineSmallEmojiFileHelper.a(strArr2);
    }
}

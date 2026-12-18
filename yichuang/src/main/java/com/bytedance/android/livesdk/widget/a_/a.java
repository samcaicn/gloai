package com.bytedance.android.livesdk.widget.a_;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.q;
import com.bytedance.android.live.core.utils.u;
import com.bytedance.android.live.core.widget.LiveEditText;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.chatroom.model.p;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.widget.a_.a;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LiveFontManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements u {
    private PublishSubject<b> a;
    private Map<String, b> b;
    private File c;
    private boolean d;
    private boolean e;

    private a() {
        this.a = PublishSubject.create();
        this.b = new ConcurrentHashMap();
    }

    public void a() {
        if (this.d) {
            return;
        }
        LiveTextView.setFontManager(this);
        LiveEditText.setFontManager(this);
        File file = new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDKContext.getHostService().a().context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        this.c = file;
        if (!q.a(file)) {
            Logger.e("LiveFontManager", "ensure font directory exists failed");
            return;
        }
        this.a.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<b>() { // from class: com.bytedance.android.livesdk.widget.a_.a.1
            public void onComplete() {
            }

            public void onSubscribe(Disposable disposable) {
            }

            public /* synthetic */ void onNext(Object obj) {
                a((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public void a(b bVar) {
                a.this.b.put(bVar.b, bVar);
            }

            public void onError(Throwable th) {
                Logger.e("LiveFontManager", th.toString());
            }
        });
        c();
        this.d = true;
    }

    public Single<Typeface> b() {
        final String str = ((p) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_CUSTOM_FONT_CONFIG.getValue(), p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
        Logger.d("LiveFontManager", "get font: ");
        if (str == null) {
            return Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.widget.a_.-$$Lambda$a$54Gwrf2yItl5o7l_4Tf6jN9yRjk
                public final void subscribe(SingleEmitter singleEmitter) {
                    a.a(singleEmitter);
                }
            });
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar != null) {
            Logger.d("LiveFontManager", "cache hit: " + str);
            return Single.just(bVar.a).observeOn(AndroidSchedulers.mainThread());
        }
        Logger.d("LiveFontManager", "cache not hit, waiting for font ready: " + str);
        return this.a.filter(new Predicate() { // from class: com.bytedance.android.livesdk.widget.a_.-$$Lambda$a$_1KEZBvZGYYsfhomHK3dOtqwL3U
            public final boolean test(Object obj) {
                boolean a;
                a = a.a(str, (a.b) obj);
                return a;
            }
        }).map(new Function() { // from class: com.bytedance.android.livesdk.widget.a_.-$$Lambda$a$fVSryhnzrOm7PqN1C5OjzFyOa80
            public final Object apply(Object obj) {
                Typeface typeface;
                typeface = ((a.b) obj).a;
                return typeface;
            }
        }).firstOrError().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(SingleEmitter singleEmitter) throws Exception {
        ((SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onError(new NoSuchElementException("Font not found!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(String str, b bVar) throws Exception {
        return TextUtils.equals(bVar.b, str);
    }

    public Typeface a(int i) {
        return TTLiveSDKContext.getHostService().c().getHostTypeface(i);
    }

    private void c() {
        Logger.d("LiveFontManager", "loading local fonts");
        File[] listFiles = this.c.listFiles();
        if (listFiles == null) {
            d();
        } else {
            Observable.fromArray(listFiles).subscribeOn(Schedulers.io()).filter(new Predicate() { // from class: com.bytedance.android.livesdk.widget.a_.-$$Lambda$a$rcbBXRSuekIuNuOSU8OMHvyNXWU
                public final boolean test(Object obj) {
                    boolean b2;
                    b2 = a.b((File) obj);
                    return b2;
                }
            }).map(new Function() { // from class: com.bytedance.android.livesdk.widget.a_.-$$Lambda$a$Td9mXqsjAaOuPqtxKCkMIih_aHA
                public final Object apply(Object obj) {
                    a.b a;
                    a = a.a((File) obj);
                    return a;
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<b>() { // from class: com.bytedance.android.livesdk.widget.a_.a.2
                public void onSubscribe(Disposable disposable) {
                }

                public /* synthetic */ void onNext(Object obj) {
                    a((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public void a(b bVar) {
                    Logger.d("LiveFontManager", "local font loaded: " + bVar.b);
                    a.this.a.onNext(bVar);
                }

                public void onError(Throwable th) {
                    Logger.d("LiveFontManager", "local font load failed: " + th.getMessage());
                    a.this.d();
                }

                public void onComplete() {
                    Logger.d("LiveFontManager", "local font load complete.");
                    a.this.d();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(File file) throws Exception {
        return !file.isDirectory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b a(File file) throws Exception {
        return new b(file.getName().replace(".ttf", ""), Typeface.createFromFile(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.e) {
            return;
        }
        p pVar = (p) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_CUSTOM_FONT_CONFIG.getValue(), p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = pVar.a;
        if (TextUtils.isEmpty(str)) {
            Logger.e("LiveFontManager", "font name from setting is empty");
            return;
        }
        if (this.b.get(str) != null) {
            Logger.d("LiveFontManager", "font already loaded from local");
            return;
        }
        ImageModel imageModel = pVar.b;
        if (imageModel == null) {
            Logger.e("LiveFontManager", "font url from setting is null");
            return;
        }
        String str2 = null;
        Iterator it = imageModel.getUrls().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str3)) {
                str2 = str3;
                break;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            Logger.e("LiveFontManager", "no valid download url");
            return;
        }
        this.e = true;
        Downloader.with((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDKContext.getHostService().a().context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).url(str2).name(str + ".ttf").savePath(this.c.getAbsolutePath()).mainThreadListener(new AnonymousClass3(str)).download();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveFontManager.java */
    /* renamed from: com.bytedance.android.livesdk.widget.a_.a$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class AnonymousClass3 extends AbsDownloadListener {
        final /* synthetic */ String a;

        AnonymousClass3(String str) {
            this.a = str;
        }

        public void onSuccessed(final DownloadInfo downloadInfo) {
            super.onSuccessed(downloadInfo);
            a.this.e = false;
            Observable observeOn = Observable.fromCallable(new Callable() { // from class: com.bytedance.android.livesdk.widget.a_.-$$Lambda$a$3$W1P_nqupGcAjwuIjGOMnUCWPqg0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Typeface a;
                    a = a.AnonymousClass3.a(downloadInfo);
                    return a;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final String str = this.a;
            observeOn.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.widget.a_.-$$Lambda$a$3$6EYXepKpfw6NXZyxaM-FvwpkhN4
                public final void accept(Object obj) {
                    a.AnonymousClass3.this.a(str, (Typeface) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.widget.a_.-$$Lambda$a$3$ytN9LkrP9g4jwzQR_zNbKTqtWlk
                public final void accept(Object obj) {
                    com.bytedance.android.live.core.b_.a.b("LiveFontManager", "font download succeed with exception!!", (Throwable) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Typeface a(DownloadInfo downloadInfo) throws Exception {
            return Typeface.createFromFile(downloadInfo.getTargetFilePath());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str, Typeface typeface) throws Exception {
            com.bytedance.android.live.core.b_.a.b("LiveFontManager", "font download succeed: " + str);
            a.this.a.onNext(new b(str, typeface));
        }

        public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            super.onFailed(downloadInfo, baseException);
            Logger.e("LiveFontManager", "font download failed: " + this.a);
            a.this.e = false;
            com.bytedance.android.live.core.b_.a.b("LiveFontManager", baseException);
        }
    }

    private static String a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            File externalCacheDir = context2.getExternalCacheDir();
            if (externalCacheDir != null) {
                return externalCacheDir.getAbsolutePath() + "/fonts";
            }
            return Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + context2.getPackageName() + "/cache/fonts";
        } catch (Exception e) {
            j.b().b("ttlive_init", "LiveFontManager init crash!!!");
            j.b().a("ttlive_exception", e);
            return "";
        }
    }

    /* compiled from: LiveFontManager.java */
    /* renamed from: com.bytedance.android.livesdk.widget.a_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0020a implements g.b<u> {
        public g.b.a<u> setup(g.b.a<u> aVar) {
            return aVar.a(new a()).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveFontManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        private Typeface a;
        private String b;

        private b(String str, Typeface typeface) {
            this.a = typeface;
            this.b = str;
        }
    }
}

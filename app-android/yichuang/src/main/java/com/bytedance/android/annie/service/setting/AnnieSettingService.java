package com.bytedance.android.annie.service.setting;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AnnieSettingService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0017¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/service/setting/AnnieSettingService;", "Lcom/bytedance/android/annie/service/setting/IAnnieSettingService;", "()V", "updateLocalSetting", "", "context", "Landroid/content/Context;", "name", "", "value", "type", "Ljava/lang/reflect/Type;", "updateSetting", "settings", "Lcom/google/gson/JsonObject;", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.r.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieSettingService implements IAnnieSettingService {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1890a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static boolean f1891b;

    /* renamed from: c, reason: collision with root package name */
    private static final PublishSubject<Boolean> f1892c;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AnnieSettingService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.r.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<V, T> implements Callable<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SharedPreferences f1893a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JsonObject f1894b;

        b(SharedPreferences sharedPreferences, JsonObject jsonObject) {
            this.f1893a = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
            this.f1894b = jsonObject;
        }

        @Override // java.util.concurrent.Callable
        public /* synthetic */ Object call() {
            return Boolean.valueOf(call());
        }

        @Override // java.util.concurrent.Callable
        public final boolean call() {
            SharedPreferences.Editor edit = this.f1893a.edit();
            edit.putString("annie_setting_from_server_key", this.f1894b.toString());
            return edit.commit();
        }
    }

    /* compiled from: AnnieSettingService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "result", "", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.r.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f1895a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    AnnieSettingService.f1890a.a(true);
                }
                AnnieSettingService.f1890a.a().onNext(bool);
            }
        }
    }

    @Override // com.bytedance.android.annie.service.setting.IAnnieSettingService
    public void a(Context context, JsonObject jsonObject) {
        SharedPreferences sharedPreferences;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(jsonObject, "settings");
        if (f1891b || (sharedPreferences = context2.getSharedPreferences("annie_setting_sp", 0)) == null) {
            return;
        }
        Observable.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new b(sharedPreferences, jsonObject), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(c.f1895a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AnnieSettingService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001f\u0010\b\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/service/setting/AnnieSettingService$Companion;", "", "()V", "isUpdated", "", "()Z", "setUpdated", "(Z)V", "update", "Lio/reactivex/subjects/PublishSubject;", "kotlin.jvm.PlatformType", "getUpdate", "()Lio/reactivex/subjects/PublishSubject;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.r.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(boolean z) {
            AnnieSettingService.f1891b = z;
        }

        public final PublishSubject<Boolean> a() {
            return AnnieSettingService.f1892c;
        }
    }

    static {
        PublishSubject<Boolean> create = PublishSubject.create();
        l.b(create, "PublishSubject.create<Boolean>()");
        f1892c = create;
    }
}

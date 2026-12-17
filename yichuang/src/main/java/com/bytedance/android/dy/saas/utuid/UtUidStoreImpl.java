package com.bytedance.android.dy.saas.utuid;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.bytedance.android.dy.saas.utuid.network.IUtUidNetwork;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.concurrent.ThreadsKt;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.random.RandomKt;
import kotlin.random.d;
import kotlin.t;
import kotlin.u;

/* compiled from: UtUidStoreImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00042\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000200\u0018\u00010/J4\u00101\u001a\u00020(2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002000/H\u0002J*\u00105\u001a\u00020(2\u0006\u00106\u001a\u0002072\u0006\u0010+\u001a\u00020,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002000/J \u00108\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0004H\u0002J \u00109\u001a\u00020(2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0007R\u0014\u0010\u001d\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0007R\u0014\u0010\u001f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0007R\u0014\u0010!\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0007R\u0014\u0010#\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0007R\u0014\u0010%\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0007¨\u0006:"}, d2 = {"Lcom/bytedance/android/dy/saas/utuid/UtUidStoreImpl;", "Lcom/bytedance/android/dy/saas/utuid/IUtUidStore;", "()V", "FETCHER_UID_PARAMS_URL", "", "bdDid", "getBdDid", "()Ljava/lang/String;", "iUtUidNetwork", "Lcom/bytedance/android/dy/saas/utuid/network/IUtUidNetwork;", "getIUtUidNetwork", "()Lcom/bytedance/android/dy/saas/utuid/network/IUtUidNetwork;", "setIUtUidNetwork", "(Lcom/bytedance/android/dy/saas/utuid/network/IUtUidNetwork;)V", "initialized", "", "getInitialized", "()Z", "innerBdDid", "innerInitialized", "innerNatureOpenID", "innerSalt", "innerSecUid", "innerSecUt", "innerUid", "innerUt", "isLoading", "natureOpenID", "getNatureOpenID", "salt", "getSalt", "secUid", "getSecUid", "secUt", "getSecUt", "uid", "getUid", "ut", "getUt", "asyncFetch", "", "app", "Landroid/app/Application;", "params", "Lcom/bytedance/android/dy/saas/utuid/UtUidConfig;", "did", "callback", "Lcom/bytedance/android/dy/saas/utuid/CommonCallback;", "", "asyncLoad", "sp", "Landroid/content/SharedPreferences;", "saltSeed", "loadFromLocalCache", "cxt", "Landroid/content/Context;", "syncFetch", "syncLoad", "ds_uid_fetcher_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.utuid.UtUidStoreImpl, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class UtUidStoreImpl implements IUtUidStore {

    /* renamed from: a, reason: collision with root package name */
    public static final UtUidStoreImpl f2023a = new UtUidStoreImpl();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f2024b;

    /* renamed from: c, reason: collision with root package name */
    private static String f2025c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static String h;
    private static String i;
    private static IUtUidNetwork j;
    private static boolean k;

    /* compiled from: UtUidStoreImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.b.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f2026a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ UtUidConfig f2027b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2028c;
        final /* synthetic */ CommonCallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Application application, UtUidConfig utUidConfig, String str, CommonCallback commonCallback) {
            super(0);
            Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
            CommonCallback commonCallback2 = (CommonCallback) ZeusTransformUtils.wrapperContextForParams(commonCallback, CommonCallback.class, "com.byted.broadcast.lite");
            this.f2026a = application2;
            this.f2027b = utUidConfig;
            this.f2028c = str;
            this.d = commonCallback2;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            try {
                if (UtUidStoreImpl.a(UtUidStoreImpl.f2023a, this.f2026a, this.f2027b, this.f2028c)) {
                    if (UtUidStoreImpl.f2023a.a()) {
                        CommonCallback commonCallback = this.d;
                        if (commonCallback != null) {
                            commonCallback.onSuccess(true);
                        }
                    } else {
                        CommonCallback commonCallback2 = this.d;
                        if (commonCallback2 != null) {
                            commonCallback2.onSuccess(false);
                        }
                    }
                } else {
                    CommonCallback commonCallback3 = this.d;
                    if (commonCallback3 != null) {
                        commonCallback3.onError(new IllegalStateException("request failed"));
                    }
                }
            } catch (Throwable th) {
                CommonCallback commonCallback4 = this.d;
                if (commonCallback4 != null) {
                    commonCallback4.onError(th);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UtUidStoreImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.b.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends m implements Function0<ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SharedPreferences f2029a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2030b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ UtUidConfig f2031c;
        final /* synthetic */ CommonCallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(SharedPreferences sharedPreferences, String str, UtUidConfig utUidConfig, CommonCallback commonCallback) {
            super(0);
            SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
            CommonCallback commonCallback2 = (CommonCallback) ZeusTransformUtils.wrapperContextForParams(commonCallback, CommonCallback.class, "com.byted.broadcast.lite");
            this.f2029a = sharedPreferences2;
            this.f2030b = str;
            this.f2031c = utUidConfig;
            this.d = commonCallback2;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            try {
                UtUidStoreImpl.a(UtUidStoreImpl.f2023a, this.f2029a, this.f2030b, this.f2031c);
                if (UtUidStoreImpl.f2023a.a()) {
                    this.d.onSuccess(true);
                } else {
                    this.d.onSuccess(false);
                }
            } catch (Throwable th) {
                this.d.onError(th);
            }
        }
    }

    private UtUidStoreImpl() {
    }

    public static final /* synthetic */ void a(UtUidStoreImpl utUidStoreImpl, SharedPreferences sharedPreferences, String str, UtUidConfig utUidConfig) {
        utUidStoreImpl.a((SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite"), str, utUidConfig);
    }

    public static final /* synthetic */ boolean a(UtUidStoreImpl utUidStoreImpl, Application application, UtUidConfig utUidConfig, String str) {
        return utUidStoreImpl.a((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), utUidConfig, str);
    }

    @Override // com.bytedance.android.dy.saas.utuid.IUtUidStore
    public boolean a() {
        return f2024b;
    }

    @Override // com.bytedance.android.dy.saas.utuid.IUtUidStore
    public String b() {
        String str = f2025c;
        if (str == null) {
            l.c("innerUt");
        }
        return str;
    }

    @Override // com.bytedance.android.dy.saas.utuid.IUtUidStore
    public String c() {
        String str = d;
        if (str == null) {
            l.c("innerUid");
        }
        return str;
    }

    @Override // com.bytedance.android.dy.saas.utuid.IUtUidStore
    public String d() {
        String str = e;
        if (str == null) {
            l.c("innerSecUt");
        }
        return str;
    }

    @Override // com.bytedance.android.dy.saas.utuid.IUtUidStore
    public String e() {
        String str = f;
        if (str == null) {
            l.c("innerSecUid");
        }
        return str;
    }

    @Override // com.bytedance.android.dy.saas.utuid.IUtUidStore
    public String f() {
        String str = g;
        if (str == null) {
            l.c("innerSalt");
        }
        return str;
    }

    @Override // com.bytedance.android.dy.saas.utuid.IUtUidStore
    public String g() {
        String str = h;
        if (str == null) {
            l.c("innerNatureOpenID");
        }
        return str;
    }

    public final void a(IUtUidNetwork iUtUidNetwork) {
        j = (IUtUidNetwork) ZeusTransformUtils.wrapperContextForParams(iUtUidNetwork, IUtUidNetwork.class, "com.byted.broadcast.lite");
    }

    public final void a(Context context, UtUidConfig utUidConfig, CommonCallback<Boolean, Throwable> commonCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        CommonCallback<Boolean, Throwable> commonCallback2 = (CommonCallback) ZeusTransformUtils.wrapperContextForParams(commonCallback, CommonCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "cxt");
        l.d(utUidConfig, "params");
        l.d(commonCallback2, "callback");
        SharedPreferences sharedPreferences = context2.getSharedPreferences("IUtUidStore", 0);
        String string = sharedPreferences.getString("salt_seed", null);
        if (string == null) {
            commonCallback2.onSuccess(false);
        } else {
            l.b(sharedPreferences, "sp");
            a(sharedPreferences, string, utUidConfig, commonCallback2);
        }
    }

    private final void a(SharedPreferences sharedPreferences, String str, UtUidConfig utUidConfig, CommonCallback<Boolean, Throwable> commonCallback) {
        ThreadsKt.thread$default(false, false, (ClassLoader) null, (String) null, 0, (Function0) ZeusTransformUtils.preCheckCast(new b((SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite"), str, utUidConfig, (CommonCallback) ZeusTransformUtils.wrapperContextForParams(commonCallback, CommonCallback.class, "com.byted.broadcast.lite")), Function0.class, "com.byted.broadcast.lite"), 31, (Object) null);
    }

    private final synchronized void a(SharedPreferences sharedPreferences, String str, UtUidConfig utUidConfig) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        if (k) {
            return;
        }
        k = true;
        try {
            String string = sharedPreferences2.getString("enc_content", null);
            if (string != null) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    String a2 = EncryptUtils.f2019a.a(str + utUidConfig.getGeneralAppId());
                    if (a2 == null) {
                        throw new u("null cannot be cast to non-null type java.lang.String");
                    }
                    String substring = a2.substring(0, 10);
                    l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    g = substring;
                    if (n.b(utUidConfig.getPartnerSecret(), "enc_", false, 2, (Object) null)) {
                        String partnerSecret = utUidConfig.getPartnerSecret();
                        if (partnerSecret == null) {
                            throw new u("null cannot be cast to non-null type java.lang.String");
                        }
                        String substring2 = partnerSecret.substring(4);
                        l.b(substring2, "(this as java.lang.String).substring(startIndex)");
                        EncryptUtils encryptUtils = EncryptUtils.f2019a;
                        String a3 = EncryptUtils.f2019a.a(utUidConfig.getWebcastAppId());
                        if (a3 != null) {
                            String substring3 = a3.substring(0, 16);
                            l.b(substring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            encryptUtils.a(substring2, substring3);
                        } else {
                            throw new u("null cannot be cast to non-null type java.lang.String");
                        }
                    } else {
                        utUidConfig.getPartnerSecret();
                    }
                    JsonElement parse = new JsonParser().parse(string);
                    l.b(parse, "JsonParser().parse(encryptedContent)");
                    JsonObject asJsonObject = parse.getAsJsonObject();
                    JsonElement jsonElement = asJsonObject.get("status_code");
                    l.b(jsonElement, "decrypted.get(\"status_code\")");
                    if (jsonElement.getAsInt() != 0) {
                        k = false;
                        return;
                    }
                    JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("data");
                    JsonElement jsonElement2 = asJsonObject2.get("uid");
                    l.b(jsonElement2, "data.get(\"uid\")");
                    String asString = jsonElement2.getAsString();
                    l.b(asString, "data.get(\"uid\").asString");
                    d = asString;
                    JsonElement jsonElement3 = asJsonObject2.get("user_type");
                    l.b(jsonElement3, "data.get(\"user_type\")");
                    String asString2 = jsonElement3.getAsString();
                    l.b(asString2, "data.get(\"user_type\").asString");
                    f2025c = asString2;
                    JsonElement jsonElement4 = asJsonObject2.get("nature_open_id");
                    l.b(jsonElement4, "data.get(\"nature_open_id\")");
                    String asString3 = jsonElement4.getAsString();
                    l.b(asString3, "data.get(\"nature_open_id\").asString");
                    h = asString3;
                    JsonElement jsonElement5 = asJsonObject2.get("bd_did");
                    l.b(jsonElement5, "data.get(\"bd_did\")");
                    String asString4 = jsonElement5.getAsString();
                    l.b(asString4, "data.get(\"bd_did\").asString");
                    i = asString4;
                    EncryptUtils encryptUtils2 = EncryptUtils.f2019a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(utUidConfig.getWebcastAppId());
                    String str2 = g;
                    if (str2 == null) {
                        l.c("innerSalt");
                    }
                    sb.append(str2);
                    String a4 = encryptUtils2.a(sb.toString());
                    if (a4 == null) {
                        throw new u("null cannot be cast to non-null type java.lang.String");
                    }
                    String substring4 = a4.substring(0, 16);
                    l.b(substring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    EncryptUtils encryptUtils3 = EncryptUtils.f2019a;
                    String str3 = d;
                    if (str3 == null) {
                        l.c("innerUid");
                    }
                    f = encryptUtils3.b(str3, substring4);
                    EncryptUtils encryptUtils4 = EncryptUtils.f2019a;
                    String str4 = f2025c;
                    if (str4 == null) {
                        l.c("innerUt");
                    }
                    e = encryptUtils4.b(str4, substring4);
                    f2024b = true;
                }
            }
            k = false;
        } catch (Throwable unused) {
            k = false;
        }
    }

    public final void a(Application application, UtUidConfig utUidConfig, String str, CommonCallback<Boolean, Throwable> commonCallback) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        CommonCallback commonCallback2 = (CommonCallback) ZeusTransformUtils.wrapperContextForParams(commonCallback, CommonCallback.class, "com.byted.broadcast.lite");
        l.d(application2, "app");
        l.d(utUidConfig, "params");
        l.d(str, "did");
        ThreadsKt.thread$default(false, false, (ClassLoader) null, (String) null, 0, (Function0) ZeusTransformUtils.preCheckCast(new a(application2, utUidConfig, str, commonCallback2), Function0.class, "com.byted.broadcast.lite"), 31, (Object) null);
    }

    private final boolean a(Application application, UtUidConfig utUidConfig, String str) {
        String partnerSecret;
        String str2;
        String sdkVersion;
        String str3;
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        d Random = RandomKt.Random(System.currentTimeMillis());
        int a2 = Random.a(1000000, 9999999);
        String a3 = EncryptUtils.f2019a.a(a2 + utUidConfig.getGeneralAppId());
        if (a3 == null) {
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        String substring = a3.substring(0, 10);
        l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (n.b(utUidConfig.getPartnerSecret(), "enc_", false, 2, (Object) null)) {
            String partnerSecret2 = utUidConfig.getPartnerSecret();
            if (partnerSecret2 == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String substring2 = partnerSecret2.substring(4);
            l.b(substring2, "(this as java.lang.String).substring(startIndex)");
            EncryptUtils encryptUtils = EncryptUtils.f2019a;
            String a4 = EncryptUtils.f2019a.a(utUidConfig.getWebcastAppId());
            if (a4 != null) {
                String substring3 = a4.substring(0, 16);
                l.b(substring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                partnerSecret = encryptUtils.a(substring2, substring3);
            } else {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
        } else {
            partnerSecret = utUidConfig.getPartnerSecret();
        }
        if (n.b(utUidConfig.getPartner(), "enc_", false, 2, (Object) null)) {
            String partner = utUidConfig.getPartner();
            if (partner == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String substring4 = partner.substring(4);
            l.b(substring4, "(this as java.lang.String).substring(startIndex)");
            EncryptUtils encryptUtils2 = EncryptUtils.f2019a;
            String a5 = EncryptUtils.f2019a.a(utUidConfig.getWebcastAppId());
            if (a5 != null) {
                String substring5 = a5.substring(0, 16);
                l.b(substring5, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                encryptUtils2.a(substring4, substring5);
            } else {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
        } else {
            utUidConfig.getPartner();
        }
        Map<String, String> b2 = ak.b(new kotlin.n[]{t.a("Salt", substring), t.a("webcast-app-id", utUidConfig.getWebcastAppId()), t.a("Content-Type", "application/x-www-form-urlencoded")});
        IUtUidNetwork iUtUidNetwork = j;
        if (iUtUidNetwork != null) {
            if (iUtUidNetwork == null || (str3 = iUtUidNetwork.getSdkVersion()) == null) {
                str3 = "";
            }
        }
        String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String valueOf2 = String.valueOf(Random.a(100000, 999999));
        String str4 = "";
        Map b3 = ak.b(new kotlin.n[]{t.a("device_id", str), t.a("timestamp", valueOf), t.a("app_id", utUidConfig.getGeneralAppId()), t.a("nonce", valueOf2), t.a("signature", EncryptUtils.f2019a.a(s.a((Iterable) ZeusTransformUtils.preCheckCast(s.j((Iterable) ZeusTransformUtils.preCheckCast(s.b(new String[]{partnerSecret, valueOf, valueOf2, str}), Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)))});
        IUtUidNetwork iUtUidNetwork2 = j;
        if (iUtUidNetwork2 != null) {
            if (iUtUidNetwork2 != null && (sdkVersion = iUtUidNetwork2.getSdkVersion()) != null) {
                str4 = sdkVersion;
            }
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(utUidConfig.getOriginalPartner(), CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            b3.put("original_partner", utUidConfig.getOriginalPartner());
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(utUidConfig.getOriginalUUID(), CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            b3.put("original_uuid", utUidConfig.getOriginalUUID());
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(b3.size()), Collection.class, "com.byted.broadcast.lite");
        Iterator it = b3.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            collection.add(((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + '=' + URLEncoder.encode((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"), "utf-8"));
        }
        String a6 = s.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("&", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        IUtUidNetwork iUtUidNetwork3 = j;
        if (iUtUidNetwork3 != null) {
            Charset charset = kotlin.e.d.b;
            if (a6 == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = a6.getBytes(charset);
            l.b(bytes, "(this as java.lang.String).getBytes(charset)");
            str2 = iUtUidNetwork3.post("https://webcast-open.douyin.com/webcast/openapi/pangle/common_params/", bytes, b2);
        } else {
            str2 = null;
        }
        JsonElement parse = new JsonParser().parse(str2);
        l.b(parse, "JsonParser().parse(encryptedResult)");
        JsonElement jsonElement = parse.getAsJsonObject().get("status_code");
        l.b(jsonElement, "resultJson.get(\"status_code\")");
        if (jsonElement.getAsInt() != 0) {
            Log.e("UtUidStoreImpl", "request failed(dec):" + str2);
            return false;
        }
        SharedPreferences sharedPreferences = application2.getSharedPreferences("IUtUidStore", 0);
        sharedPreferences.edit().putString("salt_seed", String.valueOf(a2)).putString("enc_content", str2).commit();
        l.b(sharedPreferences, "sp");
        a(sharedPreferences, String.valueOf(a2), utUidConfig);
        return true;
    }
}

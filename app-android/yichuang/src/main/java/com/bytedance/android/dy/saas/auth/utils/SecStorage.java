package com.bytedance.android.dy.saas.auth.utils;

import android.content.SharedPreferences;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: SecStorage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\nJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/utils/SecStorage;", "", "sp", "Landroid/content/SharedPreferences;", "secKey", "", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "edit", "Lcom/bytedance/android/dy/saas/auth/utils/SecStorage$Editor;", "getLong", "", "key", "defVal", "getString", "Companion", "Editor", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SecStorage {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2008a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final SharedPreferences f2009b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2010c;

    public SecStorage(SharedPreferences sharedPreferences, String str) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "sp");
        l.d(str, "secKey");
        this.f2009b = sharedPreferences2;
        this.f2010c = str;
    }

    /* compiled from: SecStorage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\"\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/utils/SecStorage$Companion;", "", "()V", "decode", "", "encodedValue", "key", "secKey", "encode", "value", "hash", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.auth.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a(String str) {
            l.d(str, "key");
            return EncryptUtils.f2007a.a(str);
        }

        public final String a(String str, String str2, String str3) {
            l.d(str2, "key");
            l.d(str3, "secKey");
            if (str == null) {
                return null;
            }
            EncryptUtils encryptUtils = EncryptUtils.f2007a;
            String a2 = EncryptUtils.f2007a.a(str2 + str3);
            if (a2 == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String substring = a2.substring(0, 16);
            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return encryptUtils.b(str, substring);
        }

        public final String b(String str, String str2, String str3) {
            l.d(str2, "key");
            l.d(str3, "secKey");
            if (str == null) {
                return null;
            }
            EncryptUtils encryptUtils = EncryptUtils.f2007a;
            String a2 = EncryptUtils.f2007a.a(str2 + str3);
            if (a2 != null) {
                String substring = a2.substring(0, 16);
                l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return encryptUtils.a(str, substring);
            }
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* compiled from: SecStorage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/utils/SecStorage$Editor;", "", "edit", "Landroid/content/SharedPreferences$Editor;", "secKey", "", "(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V", "apply", "", "putLong", "key", "value", "", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/bytedance/android/dy/saas/auth/utils/SecStorage$Editor;", "putString", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.auth.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final SharedPreferences.Editor f2011a;

        /* renamed from: b, reason: collision with root package name */
        private final String f2012b;

        public b(SharedPreferences.Editor editor, String str) {
            SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
            l.d(editor2, "edit");
            l.d(str, "secKey");
            this.f2011a = editor2;
            this.f2012b = str;
        }

        public final b a(String str, String str2) {
            l.d(str, "key");
            this.f2011a.putString(SecStorage.f2008a.a(str), SecStorage.f2008a.a(str2, str, this.f2012b));
            return this;
        }

        public final b a(String str, Long l) {
            l.d(str, "key");
            this.f2011a.putString(SecStorage.f2008a.a(str), SecStorage.f2008a.a(l != null ? String.valueOf(l.longValue()) : null, str, this.f2012b));
            return this;
        }

        public final void a() {
            this.f2011a.apply();
        }
    }

    public final b a() {
        SharedPreferences.Editor edit = this.f2009b.edit();
        l.b(edit, "sp.edit()");
        return new b(edit, this.f2010c);
    }

    public final String a(String str, String str2) {
        l.d(str, "key");
        l.d(str2, "defVal");
        SharedPreferences sharedPreferences = this.f2009b;
        a aVar = f2008a;
        String string = sharedPreferences.getString(aVar.a(str), null);
        if (string != null) {
            return !(((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) ? aVar.b(string, str, this.f2010c) : str2;
        }
        return str2;
    }

    public final long a(String str, long j) {
        String b2;
        l.d(str, "key");
        SharedPreferences sharedPreferences = this.f2009b;
        a aVar = f2008a;
        String string = sharedPreferences.getString(aVar.a(str), null);
        if (string != null) {
            return ((((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) || (b2 = aVar.b(string, str, this.f2010c)) == null) ? j : Long.parseLong(b2);
        }
        return j;
    }
}

package com.bytedance.android.openbroadcast.broadcast;

import com.bytedance.geckox.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: HeaderParams.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/HeaderParams;", "", "builder", "Lcom/bytedance/android/openbroadcast/broadcast/HeaderParams$Builder;", "(Lcom/bytedance/android/openbroadcast/broadcast/HeaderParams$Builder;)V", "authorization", "", "getAuthorization", "()Ljava/lang/String;", "clientKey", "getClientKey", "odinTT", "getOdinTT", "openId", "getOpenId", "userAgent", "getUserAgent", "xDeviceId", "getXDeviceId", "output", "", "Builder", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HeaderParams {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;

    public /* synthetic */ HeaderParams(a aVar, g gVar) {
        this(aVar);
    }

    private HeaderParams(a aVar) {
        this.a = aVar.getA();
        this.b = aVar.getB();
        this.c = aVar.getC();
        this.d = aVar.getD();
        this.e = aVar.getE();
        this.f = aVar.getF();
    }

    public final Map<String, String> a() {
        HashMap hashMap = new HashMap();
        String str = this.a;
        if (!(str == null || str.length() == 0)) {
            hashMap.put("Authorization", this.a);
        }
        String str2 = this.b;
        if (!(str2 == null || str2.length() == 0)) {
            hashMap.put("user-agent", this.b);
        }
        String str3 = this.c;
        if (!(str3 == null || str3.length() == 0)) {
            hashMap.put("openid", this.c);
        }
        String str4 = this.d;
        if (!(str4 == null || str4.length() == 0)) {
            hashMap.put("clientKey", this.d);
        }
        String str5 = this.e;
        if (!(str5 == null || str5.length() == 0)) {
            hashMap.put("x-device-id", this.e);
        }
        String str6 = this.f;
        if (!(str6 == null || str6.length() == 0)) {
            hashMap.put("odin-tt", this.f);
        }
        return hashMap;
    }

    /* compiled from: HeaderParams.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\"\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\"\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/HeaderParams$Builder;", "", "()V", "<set-?>", "", "authorization", "getAuthorization", "()Ljava/lang/String;", "clientKey", "getClientKey", "odinTT", "getOdinTT", "openId", "getOpenId", "userAgent", "getUserAgent", "xDeviceId", "getXDeviceId", "build", "Lcom/bytedance/android/openbroadcast/broadcast/HeaderParams;", "setAuthorization", "setClientKey", "setOdinTT", "setOpenId", "setUserAgent", "setXDeviceId", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* renamed from: d, reason: from getter */
        public final String getD() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final String getE() {
            return this.e;
        }

        /* renamed from: f, reason: from getter */
        public final String getF() {
            return this.f;
        }

        public final a a(String str) {
            a aVar = this;
            aVar.a = str;
            return aVar;
        }

        public final a b(String str) {
            a aVar = this;
            aVar.c = str;
            return aVar;
        }

        public final a c(String str) {
            a aVar = this;
            aVar.d = str;
            return aVar;
        }

        public final HeaderParams g() {
            return new HeaderParams(this, null);
        }
    }
}

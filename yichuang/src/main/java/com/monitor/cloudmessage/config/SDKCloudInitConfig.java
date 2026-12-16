package com.monitor.cloudmessage.config;

import android.content.Context;
import android.text.TextUtils;
import com.monitor.cloudmessage.b.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SDKCloudInitConfig {
    private final String a;
    private final String b;
    private final String c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f138d;

    /* renamed from: e, reason: collision with root package name */
    private final String f139e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f140f;

    /* renamed from: g, reason: collision with root package name */
    private List<String> f141g;
    private List<String> h;
    private List<String> i;
    private SDKIDynamicParams j;

    /* synthetic */ SDKCloudInitConfig(Builder builder, byte b) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private SDKCloudInitConfig(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.f138d = builder.f142d;
        this.f140f = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.f143e, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.f139e = builder.f144f;
        this.f141g = builder.f145g;
        this.h = builder.h;
        this.i = builder.i;
        this.j = builder.j;
    }

    public String getAid() {
        return this.a;
    }

    public String getToken() {
        return this.b;
    }

    public String getChannel() {
        return this.c;
    }

    public boolean isDebug() {
        return this.f138d;
    }

    public SDKIDynamicParams getDynamicParams() {
        return this.j;
    }

    public List<String> getCloudRequestUrls() {
        return this.f141g;
    }

    public List<String> getCloudUploadUrls() {
        return this.h;
    }

    public List<String> getCloudUserUploadUrls() {
        return this.i;
    }

    public String getUpdateVersionCode() {
        return this.f139e;
    }

    public Context getContext() {
        return this.f140f;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class Builder {
        private String a;
        private String b;
        private String c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f142d;

        /* renamed from: e, reason: collision with root package name */
        private Context f143e;

        /* renamed from: f, reason: collision with root package name */
        private String f144f;

        /* renamed from: g, reason: collision with root package name */
        private List<String> f145g = a.o;
        private List<String> h = a.p;
        private List<String> i = a.q;
        private SDKIDynamicParams j;

        Builder() {
        }

        public final Builder context(Context context) {
            this.f143e = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            return this;
        }

        public final Builder updateVersionCode(String str) {
            this.f144f = str;
            return this;
        }

        public final Builder aid(String str) {
            this.a = str;
            return this;
        }

        public final Builder token(String str) {
            this.b = str;
            return this;
        }

        public final Builder channel(String str) {
            this.c = str;
            return this;
        }

        public final Builder debugMode(boolean z) {
            this.f142d = z;
            return this;
        }

        public final Builder defaultReportDomain(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.h = a(str, a.p, a.l);
                this.f145g = a(str, a.o, a.l);
                this.i = a(str, a.q, a.l);
            }
            return this;
        }

        public final Builder setDynamicParams(SDKIDynamicParams sDKIDynamicParams) {
            this.j = sDKIDynamicParams;
            return this;
        }

        private static List<String> a(String str, List<String> list, String str2) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str) && list2 != null && list2.size() > 0) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")).replace(str2, str));
                }
            }
            return arrayList;
        }

        public final SDKCloudInitConfig build() {
            if (TextUtils.isEmpty(this.a)) {
                throw new IllegalArgumentException("aid must not be empty");
            }
            if (this.f143e == null) {
                throw new IllegalArgumentException("context must not be empty");
            }
            if (this.j == null) {
                throw new IllegalArgumentException("SDKIDynamicParams must not be empty");
            }
            return new SDKCloudInitConfig(this, (byte) 0);
        }
    }
}

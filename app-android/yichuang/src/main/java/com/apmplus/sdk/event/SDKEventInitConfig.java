package com.apmplus.sdk.event;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.framwork.core.b.d_.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SDKEventInitConfig {

    /* renamed from: a, reason: collision with root package name */
    private final String f917a;

    /* renamed from: b, reason: collision with root package name */
    private final String f918b;

    /* renamed from: c, reason: collision with root package name */
    private final String f919c;
    private final boolean d;
    private final String e;
    private final Context f;
    private final String g;
    private final String h;
    private List<String> i;
    private List<String> j;
    private SDKEventIDynamicParams k;

    public static Builder builder() {
        return new Builder();
    }

    private SDKEventInitConfig(Builder builder) {
        this.f917a = builder.f920a;
        this.f918b = builder.f921b;
        this.f919c = builder.f922c;
        this.d = builder.e;
        this.f = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.e = builder.g;
        this.g = builder.h;
        this.h = builder.d;
        this.i = builder.i;
        this.j = builder.j;
        this.k = builder.k;
    }

    public String getAid() {
        return this.f917a;
    }

    public String getToken() {
        return this.f918b;
    }

    public String getChannel() {
        return this.f919c;
    }

    public boolean isDebug() {
        return this.d;
    }

    public SDKEventIDynamicParams getDynamicParams() {
        return this.k;
    }

    public List<String> getEventRequestUrls() {
        return this.i;
    }

    public List<String> getEventUploadUrls() {
        return this.j;
    }

    public String getUpdateVersionCode() {
        return this.e;
    }

    public String getAppVersion() {
        return this.g;
    }

    public String getHostAid() {
        return this.h;
    }

    public Context getContext() {
        return this.f;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f920a;

        /* renamed from: b, reason: collision with root package name */
        private String f921b;

        /* renamed from: c, reason: collision with root package name */
        private String f922c;
        private String d;
        private boolean e;
        private Context f;
        private String g;
        private String h;
        private List<String> i = glide.a_;
        private List<String> j = glide.b_;
        private SDKEventIDynamicParams k;

        Builder() {
        }

        public Builder context(Context context) {
            this.f = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            return this;
        }

        public Builder aid(String str) {
            this.f920a = str;
            return this;
        }

        public Builder token(String str) {
            this.f921b = str;
            return this;
        }

        public Builder channel(String str) {
            this.f922c = str;
            return this;
        }

        public Builder hostAid(String str) {
            this.d = str;
            return this;
        }

        public Builder appVersion(String str) {
            this.h = str;
            return this;
        }

        public Builder updateVersionCode(String str) {
            this.g = str;
            return this;
        }

        public Builder debugMode(boolean z) {
            this.e = z;
            return this;
        }

        public Builder defaultReportDomain(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.i = a(str, glide.a, "https://apmplus.volces.com");
                this.j = a(str, glide.b, "https://apmplus.volces.com");
            }
            return this;
        }

        public Builder setDynamicParams(SDKEventIDynamicParams sDKEventIDynamicParams) {
            this.k = sDKEventIDynamicParams;
            return this;
        }

        private List<String> a(String str, List<String> list, String str2) {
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

        public SDKEventInitConfig build() {
            if (TextUtils.isEmpty(this.f920a)) {
                throw new IllegalArgumentException("aid must not be empty");
            }
            if (this.f == null) {
                throw new IllegalArgumentException("context must not be empty");
            }
            if (this.k == null) {
                throw new IllegalArgumentException("SDKEventIDynamicParams must not be empty");
            }
            return new SDKEventInitConfig(this);
        }
    }
}

package android.adservices.appsetid;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AppSetId {
    public static final int SCOPE_APP = 1;
    public static final int SCOPE_DEVELOPER = 2;
    private final String mAppSetId;
    private final int mAppSetIdScope;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface AppSetIdScope {
    }

    public AppSetId(String appSetId, int appSetIdScope) {
        this.mAppSetId = appSetId;
        this.mAppSetIdScope = appSetIdScope;
    }

    public String getId() {
        return this.mAppSetId;
    }

    public int getScope() {
        return this.mAppSetIdScope;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AppSetId)) {
            return false;
        }
        AppSetId that = (AppSetId) o;
        return this.mAppSetId.equals(that.mAppSetId) && this.mAppSetIdScope == that.mAppSetIdScope;
    }

    public int hashCode() {
        return Objects.hash(this.mAppSetId, Integer.valueOf(this.mAppSetIdScope));
    }
}

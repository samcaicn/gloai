package android.service.autofill;

import android.annotation.IntRange;
import android.annotation.NonNull;
import com.android.internal.util.AnnotationValidations;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class SavedDatasetsInfo {
    public static final String TYPE_OTHER = "other";
    public static final String TYPE_PASSWORDS = "passwords";
    private final int mCount;
    private final String mType;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public @interface Type {
    }

    public SavedDatasetsInfo(String type, int count) {
        this.mType = type;
        if (!Objects.equals(this.mType, TYPE_OTHER) && !Objects.equals(this.mType, TYPE_PASSWORDS)) {
            throw new IllegalArgumentException("type was " + this.mType + " but must be one of: TYPE_OTHER(" + TYPE_OTHER + "), TYPE_PASSWORDS(" + TYPE_PASSWORDS + ")");
        }
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mType);
        this.mCount = count;
        AnnotationValidations.validate(IntRange.class, (IntRange) null, this.mCount, "from", 0L);
    }

    public String getType() {
        return this.mType;
    }

    public int getCount() {
        return this.mCount;
    }

    public String toString() {
        return "SavedDatasetsInfo { type = " + this.mType + ", count = " + this.mCount + " }";
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SavedDatasetsInfo that = (SavedDatasetsInfo) o;
        if (Objects.equals(this.mType, that.mType) && this.mCount == that.mCount) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int _hash = (1 * 31) + Objects.hashCode(this.mType);
        return (_hash * 31) + this.mCount;
    }

    @Deprecated
    private void __metadata() {
    }
}

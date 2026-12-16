package android.view.autofill;

import android.annotation.SuppressLint;
import com.android.ims.ImsConfig;
import com.android.internal.util.AnnotationValidations;
import java.lang.annotation.Annotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class VirtualViewFillInfo {
    private String[] mAutofillHints;

    /* renamed from: -$$Nest$smdefaultAutofillHints, reason: not valid java name */
    static /* bridge */ /* synthetic */ String[] m975$$Nest$smdefaultAutofillHints() {
        return defaultAutofillHints();
    }

    private static String[] defaultAutofillHints() {
        return null;
    }

    VirtualViewFillInfo(String[] autofillHints) {
        this.mAutofillHints = autofillHints;
        AnnotationValidations.validate(SuppressLint.class, (Annotation) null, this.mAutofillHints, new Object[]{ImsConfig.EXTRA_NEW_VALUE, "NullableCollection"});
    }

    public String[] getAutofillHints() {
        return this.mAutofillHints;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static final class Builder {
        private String[] mAutofillHints;
        private long mBuilderFieldsSet = 0;

        public Builder setAutofillHints(String... value) {
            checkNotUsed();
            this.mBuilderFieldsSet |= 1;
            this.mAutofillHints = value;
            return this;
        }

        public VirtualViewFillInfo build() {
            checkNotUsed();
            this.mBuilderFieldsSet |= 2;
            if ((this.mBuilderFieldsSet & 1) == 0) {
                this.mAutofillHints = VirtualViewFillInfo.m975$$Nest$smdefaultAutofillHints();
            }
            VirtualViewFillInfo o = new VirtualViewFillInfo(this.mAutofillHints);
            return o;
        }

        private void checkNotUsed() {
            if ((this.mBuilderFieldsSet & 2) != 0) {
                throw new IllegalStateException("This Builder should not be reused. Use a new Builder instance instead");
            }
        }
    }

    @Deprecated
    private void __metadata() {
    }
}

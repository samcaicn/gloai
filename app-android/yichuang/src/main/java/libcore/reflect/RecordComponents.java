package libcore.reflect;

import dalvik.annotation.Signature;
import java.lang.annotation.Annotation;
import libcore.util.EmptyArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class RecordComponents {
    private static final byte DEX_ANNOTATION_VISIBILITY_RUNTIME = 1;
    private byte[][] componentAnnotationVisibilities;
    private Annotation[][] componentAnnotations;
    private final Class<?> declaringClass;
    private final String[] componentNames = (String[]) readElement("componentNames", String[].class);
    private final Class<?>[] componentTypes = (Class[]) readElement("componentTypes", Class[].class);
    private final Signature[] componentSignatures = (Signature[]) readElement("componentSignatures", Signature[].class);

    public RecordComponents(Class<?> declaringClass) {
        this.declaringClass = declaringClass;
    }

    private <T> T[] readElement(String str, Class<T[]> cls) {
        return (T[]) this.declaringClass.getRecordAnnotationElement(str, cls);
    }

    public String[] getNames() {
        return this.componentNames;
    }

    public Class<?>[] getTypes() {
        return this.componentTypes;
    }

    public String getGenericSignature(int index) {
        Signature signature = null;
        if (this.componentSignatures != null && index >= 0 && index < this.componentSignatures.length) {
            signature = this.componentSignatures[index];
        }
        if (signature == null) {
            return null;
        }
        StringBuilder result = new StringBuilder();
        for (String s : signature.value()) {
            result.append(s);
        }
        return result.toString();
    }

    public Annotation[] getVisibleAnnotations(int index) {
        synchronized (this) {
            if (this.componentAnnotations == null) {
                Annotation[][] allAnnotations = (Annotation[][]) readElement("componentAnnotations", Annotation[][].class);
                byte[][] allVisibilities = (byte[][]) readElement("componentAnnotationVisibilities", byte[][].class);
                if (allAnnotations == null) {
                    allAnnotations = new Annotation[0];
                }
                if (allVisibilities == null) {
                    allVisibilities = new byte[0];
                }
                this.componentAnnotationVisibilities = allVisibilities;
                this.componentAnnotations = allAnnotations;
            }
        }
        Annotation[][] allAnnotations2 = this.componentAnnotations;
        byte[][] allVisibilities2 = this.componentAnnotationVisibilities;
        if (index < 0 || index >= allAnnotations2.length || allAnnotations2[index] == null) {
            return EmptyArray.ANNOTATION;
        }
        Annotation[] annotations = allAnnotations2[index];
        int size = annotations.length;
        if (size == 0) {
            return annotations;
        }
        byte[] visibilities = index < allVisibilities2.length ? allVisibilities2[index] : null;
        if (visibilities == null) {
            return EmptyArray.ANNOTATION;
        }
        int minSize = Math.min(visibilities.length, size);
        int visibleAnnotationsSize = 0;
        for (int i = 0; i < minSize; i++) {
            if (visibilities[i] == 1) {
                visibleAnnotationsSize++;
            }
        }
        if (visibleAnnotationsSize == size) {
            return annotations;
        }
        Annotation[] visibleAnnotations = new Annotation[visibleAnnotationsSize];
        int j = 0;
        for (int i2 = 0; i2 < minSize; i2++) {
            if (visibilities[i2] == 1) {
                visibleAnnotations[j] = annotations[i2];
                j++;
            }
        }
        return visibleAnnotations;
    }
}

package com.android.adservices;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdServicesParcelableUtil {

    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public interface ParcelReader<T> {
        T read(Parcel parcel);
    }

    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public interface ParcelWriter<T> {
        void write(Parcel parcel, T t);
    }

    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public interface StringToObjectConverter<T> {
        T convertFromString(String str);
    }

    public static <T> void writeNullableToParcel(Parcel targetParcel, T nullableField, ParcelWriter<T> parcelWriter) {
        Objects.requireNonNull(targetParcel);
        Objects.requireNonNull(parcelWriter);
        boolean isFieldPresent = nullableField != null;
        targetParcel.writeBoolean(isFieldPresent);
        if (isFieldPresent) {
            parcelWriter.write(targetParcel, nullableField);
        }
    }

    public static <T> T readNullableFromParcel(Parcel sourceParcel, ParcelReader<T> parcelReader) {
        Objects.requireNonNull(sourceParcel);
        Objects.requireNonNull(parcelReader);
        if (sourceParcel.readBoolean()) {
            return parcelReader.read(sourceParcel);
        }
        return null;
    }

    public static <K, V extends Parcelable> void writeMapToParcel(Parcel targetParcel, Map<K, V> sourceMap) {
        Objects.requireNonNull(targetParcel);
        Objects.requireNonNull(sourceMap);
        Bundle tempBundle = new Bundle();
        for (Map.Entry<K, V> entry : sourceMap.entrySet()) {
            tempBundle.putParcelable(entry.getKey().toString(), entry.getValue());
        }
        targetParcel.writeBundle(tempBundle);
    }

    public static <K, V extends Parcelable> Map<K, V> readMapFromParcel(Parcel sourceParcel, StringToObjectConverter<K> stringToKeyConverter, Class<V> valueClass) {
        Parcelable parcelable;
        Objects.requireNonNull(sourceParcel);
        Objects.requireNonNull(stringToKeyConverter);
        Objects.requireNonNull(valueClass);
        Bundle tempBundle = (Bundle) Bundle.CREATOR.createFromParcel(sourceParcel);
        tempBundle.setClassLoader(valueClass.getClassLoader());
        HashMap hashMap = new HashMap();
        for (String key : tempBundle.keySet()) {
            if (Build.VERSION.SDK_INT < 33) {
                parcelable = tempBundle.getParcelable(key);
            } else {
                parcelable = (Parcelable) tempBundle.getParcelable(key, valueClass);
            }
            hashMap.put(stringToKeyConverter.convertFromString(key), parcelable);
        }
        return hashMap;
    }

    public static <T extends Parcelable> void writeSetToParcel(Parcel targetParcel, Set<T> sourceSet) {
        Objects.requireNonNull(targetParcel);
        Objects.requireNonNull(sourceSet);
        ArrayList<T> tempList = new ArrayList<>(sourceSet);
        targetParcel.writeTypedList(tempList);
    }

    public static <T extends Parcelable> Set<T> readSetFromParcel(Parcel sourceParcel, Parcelable.Creator<T> creator) {
        Objects.requireNonNull(sourceParcel);
        Objects.requireNonNull(creator);
        return new HashSet((Collection) Objects.requireNonNull(sourceParcel.createTypedArrayList(creator)));
    }

    public static void writeStringSetToParcel(Parcel targetParcel, Set<String> sourceSet) {
        Objects.requireNonNull(targetParcel);
        Objects.requireNonNull(sourceSet);
        ArrayList<String> tempList = new ArrayList<>(sourceSet);
        targetParcel.writeStringList(tempList);
    }

    public static Set<String> readStringSetFromParcel(Parcel sourceParcel) {
        Objects.requireNonNull(sourceParcel);
        return new HashSet((Collection) Objects.requireNonNull(sourceParcel.createStringArrayList()));
    }

    public static void writeIntegerSetToParcel(Parcel targetParcel, Set<Integer> sourceSet) {
        Objects.requireNonNull(targetParcel);
        Objects.requireNonNull(sourceSet);
        int[] tempArray = new int[sourceSet.size()];
        int actualArraySize = 0;
        for (Integer integer : sourceSet) {
            if (integer == null) {
                LogUtil.w("Null value encountered while parceling Integer to int array; skipping element");
            } else {
                tempArray[actualArraySize] = integer.intValue();
                actualArraySize++;
            }
        }
        int[] writeArray = new int[actualArraySize];
        System.arraycopy(tempArray, 0, writeArray, 0, actualArraySize);
        targetParcel.writeInt(actualArraySize);
        targetParcel.writeIntArray(writeArray);
    }

    public static Set<Integer> readIntegerSetFromParcel(Parcel sourceParcel) {
        Objects.requireNonNull(sourceParcel);
        int setSize = sourceParcel.readInt();
        int[] tempArray = new int[setSize];
        HashSet<Integer> targetSet = new HashSet<>();
        sourceParcel.readIntArray(tempArray);
        for (int index = 0; index < setSize; index++) {
            targetSet.add(Integer.valueOf(tempArray[index]));
        }
        return targetSet;
    }

    public static void writeInstantListToParcel(Parcel targetParcel, List<Instant> sourceList) {
        Objects.requireNonNull(targetParcel);
        Objects.requireNonNull(sourceList);
        long[] tempArray = new long[sourceList.size()];
        int actualArraySize = 0;
        for (Instant instant : sourceList) {
            try {
                long instantAsEpochMilli = instant.toEpochMilli();
                tempArray[actualArraySize] = instantAsEpochMilli;
                actualArraySize++;
            } catch (Exception exception) {
                LogUtil.w(exception, "Error encountered while parceling Instant %s to long; skipping element", instant);
            }
        }
        long[] writeArray = new long[actualArraySize];
        System.arraycopy(tempArray, 0, writeArray, 0, actualArraySize);
        targetParcel.writeInt(actualArraySize);
        targetParcel.writeLongArray(writeArray);
    }

    public static List<Instant> readInstantListFromParcel(Parcel sourceParcel) {
        Objects.requireNonNull(sourceParcel);
        int listSize = sourceParcel.readInt();
        long[] tempArray = new long[listSize];
        ArrayList<Instant> targetList = new ArrayList<>(listSize);
        sourceParcel.readLongArray(tempArray);
        for (int ii = 0; ii < listSize; ii++) {
            try {
                Instant instantFromMilli = Instant.ofEpochMilli(tempArray[ii]);
                targetList.add(instantFromMilli);
            } catch (Exception exception) {
                LogUtil.w(exception, "Error encountered while unparceling Instant from long %d; skipping element", Long.valueOf(tempArray[ii]));
            }
        }
        return targetList;
    }
}

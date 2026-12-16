package com.oplus.dynamicframerate;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class OplusDynamicFrameRateConfig implements Parcelable {
    public static final String ATTR_COMMON = "common";
    public static final String ATTR_ENABLE = "enable";
    public static final String ATTR_IS_OPEN = "isOpen";
    public static final String ATTR_ITEM = "item";
    public static final String ATTR_SPECIAL = "special";
    public static final String ATTR_THERMAL_LIMIT = "thermalLimit";
    public static final String ATTR_VERSION = "version";
    public static final Parcelable.Creator<OplusDynamicFrameRateConfig> CREATOR = new Parcelable.Creator<OplusDynamicFrameRateConfig>() { // from class: com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusDynamicFrameRateConfig createFromParcel(Parcel in) {
            return new OplusDynamicFrameRateConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusDynamicFrameRateConfig[] newArray(int size) {
            return new OplusDynamicFrameRateConfig[size];
        }
    };
    public PackageItem commonItem;
    public boolean mEnable;
    public int mOpen;
    public int mThermalLimit;
    public long mVersion;
    public ArrayMap<String, PackageItem> packageItems;

    public OplusDynamicFrameRateConfig() {
        this.packageItems = new ArrayMap<>();
        this.commonItem = new PackageItem();
        this.mEnable = false;
        this.mThermalLimit = 47;
    }

    protected OplusDynamicFrameRateConfig(Parcel in) {
        this.packageItems = new ArrayMap<>();
        this.commonItem = new PackageItem();
        this.mVersion = in.readLong();
        this.mOpen = in.readInt();
        this.mEnable = in.readByte() != 0;
        this.mThermalLimit = in.readInt();
        this.packageItems = in.createTypedArrayMap(PackageItem.CREATOR);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("OplusDynamicFrameRateConfig{\n");
        sb.append("    mVersion= ").append(this.mVersion).append("\n");
        sb.append("    mOpen= ").append(this.mOpen).append("\n");
        sb.append("    mEnable= ").append(this.mEnable).append("\n");
        sb.append("    mThermalLimit= ").append(this.mThermalLimit).append("\n");
        sb.append("    common= ").append(this.commonItem).append("\n");
        sb.append("    packageItems= [\n");
        for (int i = 0; i < this.packageItems.size(); i++) {
            String key = this.packageItems.keyAt(i);
            PackageItem value = this.packageItems.valueAt(i);
            sb.append("\t\t").append(key).append(": ").append(value).append("\n");
        }
        sb.append("    ]\n");
        sb.append("}");
        return sb.toString();
    }

    public PackageItem getPackageItem(String pkgName) {
        return this.packageItems.get(pkgName);
    }

    public void clear() {
        this.packageItems.clear();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.mVersion);
        parcel.writeInt(this.mOpen);
        parcel.writeByte(this.mEnable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mThermalLimit);
        parcel.writeTypedArrayMap(this.packageItems, 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class PackageItem implements Parcelable {
        public static final String ATTR_PACKAGE = "package";
        public static final Parcelable.Creator<PackageItem> CREATOR = new Parcelable.Creator<PackageItem>() { // from class: com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PackageItem createFromParcel(Parcel in) {
                return new PackageItem(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PackageItem[] newArray(int size) {
                return new PackageItem[size];
            }
        };
        public List<TypeItem> mTypeItems;

        public PackageItem() {
            this.mTypeItems = new ArrayList();
        }

        protected PackageItem(Parcel in) {
            this.mTypeItems = new ArrayList();
            this.mTypeItems = in.createTypedArrayList(TypeItem.CREATOR);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("PackageItem{\n");
            sb.append("    mTypeItems= [\n");
            for (TypeItem activityItem : this.mTypeItems) {
                sb.append("        ").append(activityItem).append("\n");
            }
            sb.append("    ]\n");
            sb.append("}");
            return sb.toString();
        }

        public PackageItem addTypeItem(PackageItem clonedItem) {
            List<TypeItem> toAddTypeItems = new ArrayList<>();
            for (TypeItem activityItem : clonedItem.mTypeItems) {
                boolean isDifferent = true;
                Iterator<TypeItem> it = this.mTypeItems.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TypeItem thisItem = it.next();
                    if (thisItem.type == activityItem.type) {
                        isDifferent = false;
                        break;
                    }
                }
                if (isDifferent) {
                    toAddTypeItems.add(activityItem);
                }
            }
            for (TypeItem addTypeItem : toAddTypeItems) {
                this.mTypeItems.add(addTypeItem);
            }
            return this;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedList(this.mTypeItems);
        }

        public TypeItem getType(int type) {
            for (TypeItem item : this.mTypeItems) {
                if (type == item.type) {
                    return item;
                }
            }
            return new TypeItem();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class TypeItem implements Parcelable {
        public static final String ATTR_ENABLE = "enable";
        public static final String ATTR_ENABLE_ACTIVITY_LIST = "enableActivityList";
        public static final String ATTR_ENABLE_BREAK_APP_RATE_LIMIT60 = "enableBreakAppRate60";
        public static final String ATTR_ENABLE_BREAK_APP_RATE_LIMIT90 = "enableBreakAppRate90";
        public static final String ATTR_ENABLE_END_LOW_RATE = "enableEndLowRate";
        public static final String ATTR_IS_INGAME_ANIM = "isInGameAnim";
        public static final String ATTR_IS_WIDESPREAD_ANIM = "isWidespreadAnim";
        public static final String ATTR_PACKAGE = "package";
        public static final String ATTR_TARGET_FRAMERATE = "targetFramerate";
        public static final String ATTR_TYPE = "type";
        public static final String ATTR_VELOCITY_FRAMERATE = "velocityFramerate";
        public static final Parcelable.Creator<TypeItem> CREATOR = new Parcelable.Creator<TypeItem>() { // from class: com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TypeItem createFromParcel(Parcel in) {
                return new TypeItem(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TypeItem[] newArray(int size) {
                return new TypeItem[size];
            }
        };
        public boolean enable;
        public Set<String> enableActivities;
        public String enableActivitiyList;
        public boolean enableBreakAppRate60;
        public boolean enableBreakAppRate90;
        public boolean enableEndLowRate;
        public boolean isInGameAnim;
        public boolean isWidespreadAnim;
        public int targetFramerate;
        public int type;
        public boolean velocityFramerate;

        public TypeItem() {
            this.type = 0;
            this.enable = false;
            this.targetFramerate = 120;
            this.velocityFramerate = false;
            this.enableEndLowRate = true;
            this.enableBreakAppRate60 = true;
            this.enableBreakAppRate90 = false;
            this.isWidespreadAnim = false;
            this.isInGameAnim = false;
            this.enableActivitiyList = null;
            this.enableActivities = null;
        }

        protected TypeItem(Parcel in) {
            this.enable = in.readByte() != 0;
            this.enableBreakAppRate60 = in.readByte() != 0;
            this.enableBreakAppRate90 = in.readByte() != 0;
            this.enableEndLowRate = in.readByte() != 0;
            this.isInGameAnim = in.readByte() != 0;
            this.isWidespreadAnim = in.readByte() != 0;
            this.targetFramerate = in.readInt();
            this.type = in.readInt();
            this.velocityFramerate = in.readByte() != 0;
            this.enableActivitiyList = in.readString();
        }

        public String toString() {
            return "TypeItem{ enable=" + this.enable + ", type=" + this.type + ", enableBreakAppRate60=" + this.enableBreakAppRate60 + ", enableBreakAppRate90=" + this.enableBreakAppRate90 + ", enableEndLowRate=" + this.enableEndLowRate + ", isInGameAnim=" + this.isInGameAnim + ", isWidespreadAnim=" + this.isWidespreadAnim + ", targetFramerate=" + this.targetFramerate + ", velocityFramerate=" + this.velocityFramerate + ", enableActivitiyList=" + this.enableActivitiyList + "}";
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.enableBreakAppRate60 ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.enableBreakAppRate90 ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.enableEndLowRate ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isInGameAnim ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isWidespreadAnim ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.targetFramerate);
            parcel.writeInt(this.type);
            parcel.writeByte(this.velocityFramerate ? (byte) 1 : (byte) 0);
            parcel.writeString(this.enableActivitiyList);
        }

        public TypeItem copy(TypeItem clonedItem) {
            this.enable = clonedItem.enable;
            this.enableBreakAppRate60 = clonedItem.enableBreakAppRate60;
            this.enableBreakAppRate90 = clonedItem.enableBreakAppRate90;
            this.enableEndLowRate = clonedItem.enableEndLowRate;
            this.isInGameAnim = clonedItem.isInGameAnim;
            this.isWidespreadAnim = clonedItem.isWidespreadAnim;
            this.targetFramerate = clonedItem.targetFramerate;
            this.type = clonedItem.type;
            this.velocityFramerate = clonedItem.velocityFramerate;
            return this;
        }
    }
}

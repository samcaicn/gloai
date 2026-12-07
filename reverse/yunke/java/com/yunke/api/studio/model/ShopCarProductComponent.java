package com.yunke.api.studio.model;
public final class ShopCarProductComponent implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String componentId;
    private final String componentName;
    private final java.util.List vo;

    static ShopCarProductComponent()
    {
        com.yunke.api.studio.model.ShopCarProductComponent.CREATOR = new com.yunke.api.studio.model.ShopCarProductComponent$Creator();
        return;
    }

    public ShopCarProductComponent(java.util.List p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "componentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "componentName");
        this.vo = p2;
        this.componentId = p3;
        this.componentName = p4;
        return;
    }

    public synthetic ShopCarProductComponent(java.util.List p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.api.studio.model.ShopCarProductComponent copy$default(com.yunke.api.studio.model.ShopCarProductComponent p0, java.util.List p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.vo;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.componentId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.componentName;
        }
        return p0.copy(p1, p2, p3);
    }

    public final java.util.List component1()
    {
        return this.vo;
    }

    public final String component2()
    {
        return this.componentId;
    }

    public final String component3()
    {
        return this.componentName;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent copy(java.util.List p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "componentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "componentName");
        com.yunke.api.studio.model.ShopCarProductComponent v0_2 = new com.yunke.api.studio.model.ShopCarProductComponent;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public final java.util.List deepCopy(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "originalList");
        java.util.ArrayList v7_1 = new java.util.ArrayList;
        v7_1(kotlin.collections.p.t(p8, 10));
        java.util.Iterator v8_1 = p8.iterator();
        while (v8_1.hasNext()) {
            v7_1.add(com.yunke.api.studio.model.ShopCarProductComponentVO.copy$default(((com.yunke.api.studio.model.ShopCarProductComponentVO) v8_1.next()), 0, 0, 0, 7, 0));
        }
        return v7_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.studio.model.ShopCarProductComponent)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.vo, ((com.yunke.api.studio.model.ShopCarProductComponent) p5).vo)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.componentId, ((com.yunke.api.studio.model.ShopCarProductComponent) p5).componentId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.componentName, ((com.yunke.api.studio.model.ShopCarProductComponent) p5).componentName)) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getComponentId()
    {
        return this.componentId;
    }

    public final String getComponentName()
    {
        return this.componentName;
    }

    public final java.util.List getVo()
    {
        return this.vo;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.vo;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        return ((((v0_3 * 31) + this.componentId.hashCode()) * 31) + this.componentName.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.vo;
        String v1 = this.componentId;
        String v4_3 = this.componentName;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ShopCarProductComponent(vo=");
        v2_1.append(v0_0);
        v2_1.append(", componentId=");
        v2_1.append(v1);
        v2_1.append(", componentName=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        java.util.Iterator v0_2 = this.vo;
        if (v0_2 != null) {
            p3.writeInt(1);
            p3.writeInt(v0_2.size());
            java.util.Iterator v0_1 = v0_2.iterator();
            while (v0_1.hasNext()) {
                ((com.yunke.api.studio.model.ShopCarProductComponentVO) v0_1.next()).writeToParcel(p3, p4);
            }
        } else {
            p3.writeInt(0);
        }
        p3.writeString(this.componentId);
        p3.writeString(this.componentName);
        return;
    }
}

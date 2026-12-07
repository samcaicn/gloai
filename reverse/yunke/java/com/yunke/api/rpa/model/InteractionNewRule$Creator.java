package com.yunke.api.rpa.model;
public final class InteractionNewRule$Creator implements android.os.Parcelable$Creator {

    public InteractionNewRule$Creator()
    {
        return;
    }

    public final com.yunke.api.rpa.model.InteractionNewRule createFromParcel(android.os.Parcel p15)
    {
        int v3_0;
        int v14_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "parcel");
        int v1 = 0;
        if (p15.readInt() == 0) {
            v14_1 = 0;
            v3_0 = 1;
        } else {
            v14_1 = 0;
            v1 = 1;
            v3_0 = 1;
        }
        com.yunke.api.rpa.model.CommonInteractionRule v6_2;
        int v2_0 = p15.readInt();
        String v4_0 = v3_0;
        int v3_1 = p15.readInt();
        com.yunke.api.rpa.model.CommonInteractionRule v5_0 = v4_0;
        String v4_1 = p15.readString();
        com.yunke.api.rpa.model.CommonInteractionRule v7_0 = 0;
        if (p15.readInt() != 0) {
            v6_2 = com.yunke.api.rpa.model.KeywordRule.CREATOR.createFromParcel(p15);
        } else {
            v6_2 = 0;
        }
        com.yunke.api.rpa.model.CommonInteractionRule v8_2;
        com.yunke.api.rpa.model.CommonInteractionRule v6_3 = ((com.yunke.api.rpa.model.KeywordRule) v6_2);
        if (p15.readInt() != 0) {
            v8_2 = com.yunke.api.rpa.model.CommonInteractionRule.CREATOR.createFromParcel(p15);
        } else {
            v8_2 = 0;
        }
        int v9_2;
        com.yunke.api.rpa.model.CommonInteractionRule v8_3 = ((com.yunke.api.rpa.model.CommonInteractionRule) v8_2);
        if (p15.readInt() != 0) {
            v9_2 = com.yunke.api.rpa.model.CommonInteractionRule.CREATOR.createFromParcel(p15);
        } else {
            v9_2 = 0;
        }
        com.yunke.api.rpa.model.CommonInteractionRule v10_2;
        int v9_3 = ((com.yunke.api.rpa.model.CommonInteractionRule) v9_2);
        if (p15.readInt() != 0) {
            v10_2 = com.yunke.api.rpa.model.CommonInteractionRule.CREATOR.createFromParcel(p15);
        } else {
            v10_2 = 0;
        }
        int v11_2;
        com.yunke.api.rpa.model.CommonInteractionRule v10_3 = ((com.yunke.api.rpa.model.CommonInteractionRule) v10_2);
        if (p15.readInt() != 0) {
            v11_2 = com.yunke.api.rpa.model.CommonInteractionRule.CREATOR.createFromParcel(p15);
        } else {
            v11_2 = 0;
        }
        int v11_3 = ((com.yunke.api.rpa.model.CommonInteractionRule) v11_2);
        if (p15.readInt() != 0) {
            v7_0 = com.yunke.api.rpa.model.CommonInteractionRule.CREATOR.createFromParcel(p15);
        }
        com.yunke.api.rpa.model.CommonInteractionRule v10_4;
        com.yunke.api.rpa.model.CommonInteractionRule v7_3;
        int v11_4;
        com.yunke.api.rpa.model.CommonInteractionRule v8_4;
        com.yunke.api.rpa.model.CommonInteractionRule v6_4;
        int v9_4;
        com.yunke.api.rpa.model.CommonInteractionRule v5_1;
        com.yunke.api.rpa.model.CommonInteractionRule v7_2 = ((com.yunke.api.rpa.model.CommonInteractionRule) v7_0);
        if (p15.readInt() == 0) {
            v5_1 = v6_3;
            v6_4 = v8_3;
            v8_4 = v10_3;
            v10_4 = v7_2;
            v7_3 = v9_3;
            v9_4 = v11_3;
            v11_4 = v14_1;
        } else {
            v11_4 = v5_0;
            v5_1 = v6_3;
            v6_4 = v8_3;
            v8_4 = v10_3;
            v10_4 = v7_2;
            v7_3 = v9_3;
            v9_4 = v11_3;
        }
        return new com.yunke.api.rpa.model.InteractionNewRule(v1, v2_0, v3_1, v4_1, v5_1, v6_4, v7_3, v8_4, v9_4, v10_4, v11_4);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.rpa.model.InteractionNewRule[] newArray(int p1)
    {
        this = new com.yunke.api.rpa.model.InteractionNewRule[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}

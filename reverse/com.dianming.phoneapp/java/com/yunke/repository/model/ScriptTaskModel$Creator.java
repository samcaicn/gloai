package com.yunke.repository.model;
public final class ScriptTaskModel$Creator implements android.os.Parcelable$Creator {

    public ScriptTaskModel$Creator()
    {
        return;
    }

    public final com.yunke.repository.model.ScriptTaskModel createFromParcel(android.os.Parcel p5)
    {
        int v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "parcel");
        if (p5.readInt() == 0) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        return new com.yunke.repository.model.ScriptTaskModel(v1_1, p5.readString(), p5.readString(), p5.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.repository.model.ScriptTaskModel[] newArray(int p1)
    {
        com.yunke.repository.model.ScriptTaskModel[] v1_1 = new com.yunke.repository.model.ScriptTaskModel[p1];
        return v1_1;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}

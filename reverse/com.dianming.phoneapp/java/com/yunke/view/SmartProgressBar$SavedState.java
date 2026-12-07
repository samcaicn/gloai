package com.yunke.view;
public final class SmartProgressBar$SavedState extends android.view.View$BaseSavedState {
    public static final com.yunke.view.SmartProgressBar$SavedState$CREATOR CREATOR;
    private float a;

    static SmartProgressBar$SavedState()
    {
        com.yunke.view.SmartProgressBar$SavedState.CREATOR = new com.yunke.view.SmartProgressBar$SavedState$CREATOR(0);
        return;
    }

    private SmartProgressBar$SavedState(android.os.Parcel p1)
    {
        super(p1);
        super.a = p1.readFloat();
        return;
    }

    public synthetic SmartProgressBar$SavedState(android.os.Parcel p1, kotlin.jvm.internal.DefaultConstructorMarker p2)
    {
        this(p1);
        return;
    }

    public SmartProgressBar$SavedState(android.os.Parcelable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "superState");
        super(p2);
        return;
    }

    public final float a()
    {
        return this.a;
    }

    public final void b(float p1)
    {
        this.a = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        super.writeToParcel(p2, p3);
        p2.writeFloat(this.a);
        return;
    }
}

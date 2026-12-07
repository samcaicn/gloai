package com.yunke.lib_call.dialer.widget;
final class CheckableLabeledButton$SavedState extends android.view.View$BaseSavedState {
    public static final com.yunke.lib_call.dialer.widget.a CREATOR;
    public final boolean a;

    static CheckableLabeledButton$SavedState()
    {
        com.yunke.lib_call.dialer.widget.CheckableLabeledButton$SavedState.CREATOR = new com.yunke.lib_call.dialer.widget.a();
        return;
    }

    public CheckableLabeledButton$SavedState(android.os.Parcel p1)
    {
        int v1_2;
        super(p1);
        if (p1.readByte() == 0) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        super.a = v1_2;
        return;
    }

    public CheckableLabeledButton$SavedState(boolean p1, android.os.Parcelable p2)
    {
        super(p2);
        super.a = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.getClass();
        super.writeToParcel(p1, p2);
        p1.writeByte(this.a);
        return;
    }
}

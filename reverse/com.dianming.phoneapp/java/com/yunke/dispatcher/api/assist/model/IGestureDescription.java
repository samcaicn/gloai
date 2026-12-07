package com.yunke.dispatcher.api.assist.model;
public final class IGestureDescription implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    private static final long MAX_GESTURE_DURATION_MS = 60000;
    private static final int MAX_STROKE_COUNT = 20;
    private static final java.util.concurrent.atomic.AtomicLong sSequence;
    private String mKey;
    private final java.util.List mStrokes;

    static IGestureDescription()
    {
        com.yunke.dispatcher.api.assist.model.IGestureDescription.sSequence = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.dispatcher.api.assist.model.IGestureDescription.CREATOR = new com.yunke.dispatcher.api.assist.model.IGestureDescription$1();
        return;
    }

    private IGestureDescription(android.os.Parcel p2)
    {
        this.mStrokes = p2.createTypedArrayList(com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription.CREATOR);
        this.mKey = p2.readString();
        return;
    }

    synthetic IGestureDescription(android.os.Parcel p1, com.yunke.dispatcher.api.assist.model.a p2)
    {
        this(p1);
        return;
    }

    private IGestureDescription(java.util.List p1)
    {
        this.mStrokes = p1;
        this.mKey = com.yunke.dispatcher.api.assist.model.IGestureDescription.generateKey();
        return;
    }

    synthetic IGestureDescription(java.util.List p1, com.yunke.dispatcher.api.assist.model.a p2)
    {
        this(p1);
        return;
    }

    public static com.yunke.dispatcher.api.assist.model.IGestureDescription fromAndroid(android.accessibilityservice.GestureDescription p10)
    {
        if (p10 != null) {
            com.yunke.dispatcher.api.assist.model.IGestureDescription$Builder v0_1 = new com.yunke.dispatcher.api.assist.model.IGestureDescription$Builder();
            int v2 = 0;
            while (v2 < p10.getStrokeCount()) {
                android.accessibilityservice.GestureDescription$StrokeDescription v3_0 = p10.getStroke(v2);
                android.graphics.Path v5_1 = new android.graphics.Path(v3_0.getPath());
                if (new android.graphics.PathMeasure(v5_1, 0).getLength() == 0) {
                    v5_1.rLineTo(1056964608, 1056964608);
                }
                v0_1.addStroke(new com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription(v5_1, v3_0.getStartTime(), v3_0.getDuration()));
                v2++;
            }
            return v0_1.build();
        } else {
            return 0;
        }
    }

    private static String generateKey()
    {
        String v0_4;
        if (com.yunke.dispatcher.api.base.AppEnv.getAppContext() == null) {
            v0_4 = "";
        } else {
            v0_4 = com.yunke.dispatcher.api.base.AppEnv.getAppContext().getPackageName();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_4);
        v1_1.append("_");
        v1_1.append(com.yunke.dispatcher.api.assist.model.IGestureDescription.sSequence.incrementAndGet());
        return v1_1.toString();
    }

    public static long getMaxGestureDuration()
    {
        return 60000;
    }

    public static int getMaxStrokeCount()
    {
        return 20;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getKey()
    {
        return this.mKey;
    }

    public com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription getStroke(int p2)
    {
        return ((com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription) this.mStrokes.get(p2));
    }

    public int getStrokeCount()
    {
        return this.mStrokes.size();
    }

    public android.accessibilityservice.GestureDescription toAndroid()
    {
        android.accessibilityservice.GestureDescription v0_1 = new android.accessibilityservice.GestureDescription$Builder();
        java.util.Iterator v1_1 = this.mStrokes.iterator();
        while (v1_1.hasNext()) {
            com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription v2_1 = ((com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription) v1_1.next());
            v0_1.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_1.getPath(), v2_1.getStartTime(), v2_1.getDuration()));
        }
        return v0_1.build();
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("IGestureDescription{key=\'");
        v0_1.append(this.mKey);
        v0_1.append("\', strokes=");
        v0_1.append(this.mStrokes.size());
        v0_1.append("}");
        return v0_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeTypedList(this.mStrokes);
        p1.writeString(this.mKey);
        return;
    }
}

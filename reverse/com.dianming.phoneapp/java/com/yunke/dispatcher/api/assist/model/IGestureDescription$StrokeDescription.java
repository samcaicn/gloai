package com.yunke.dispatcher.api.assist.model;
public final class IGestureDescription$StrokeDescription implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final long mEndTime;
    private final float[] mPathPoints;
    private final long mStartTime;

    static IGestureDescription$StrokeDescription()
    {
        com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription.CREATOR = new com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription$1();
        return;
    }

    public IGestureDescription$StrokeDescription(android.graphics.Path p4, long p5, long p7)
    {
        if (p7 <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        } else {
            if (p5 < 0) {
                throw new IllegalArgumentException("Start time must not be negative");
            } else {
                if ((p4 == null) || (p4.isEmpty())) {
                    throw new IllegalArgumentException("Path is empty");
                } else {
                    this.mPathPoints = com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription.extractPathPoints(p4);
                    this.mStartTime = p5;
                    this.mEndTime = (p5 + p7);
                    return;
                }
            }
        }
    }

    private IGestureDescription$StrokeDescription(android.os.Parcel p3)
    {
        this.mPathPoints = p3.createFloatArray();
        this.mStartTime = p3.readLong();
        this.mEndTime = p3.readLong();
        return;
    }

    synthetic IGestureDescription$StrokeDescription(android.os.Parcel p1, com.yunke.dispatcher.api.assist.model.a p2)
    {
        this(p1);
        return;
    }

    static bridge synthetic long a(com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription p2)
    {
        return p2.mStartTime;
    }

    private static float[] extractPathPoints(android.graphics.Path p15)
    {
        float v0_1 = new android.graphics.PathMeasure(p15, 0);
        float[] v15_1 = v0_1.getLength();
        if (v15_1 != 0) {
            float[] v2_6 = (v15_1 / ((float) Math.min(20, Math.max(2, ((int) (v15_1 / 1092616192))))));
            int v3_2 = ((int) (v15_1 / v2_6));
            int v7 = (v3_2 + 2);
            int v8 = (v7 * 2);
            float[] v9 = new float[v8];
            float[] v10 = new float[2];
            int v11 = 0;
            int v12 = 0;
            while ((v11 < v7) && (v12 < v8)) {
                int v13_2 = Math.min((((float) v11) * v2_6), v15_1);
                if (v11 == (v3_2 + 1)) {
                    v13_2 = v15_1;
                }
                v0_1.getPosTan(v13_2, v10, 0);
                int v13_3 = (v12 + 1);
                v9[v12] = v10[0];
                v12 += 2;
                v9[v13_3] = v10[1];
                v11++;
            }
            return v9;
        } else {
            float[] v15_3 = new android.graphics.Path();
            if (!v0_1.getSegment(0, 0, v15_3, 1)) {
                float[] v15_4 = new float[2];
                v15_4 = {0, 0};
                return v15_4;
            } else {
                v15_3.rLineTo(1056964608, 1056964608);
                float[] v15_5 = new float[2];
                new android.graphics.PathMeasure(v15_3, 0).getPosTan(0, v15_5, 0);
                float[] v15_6 = v15_5[1];
                float[] v2_8 = new float[2];
                v2_8[0] = v15_5[int v1];
                v2_8[1] = v15_6;
                return v2_8;
            }
        }
    }

    public int describeContents()
    {
        return 0;
    }

    public long getDuration()
    {
        return (this.mEndTime - this.mStartTime);
    }

    public android.graphics.Path getPath()
    {
        android.graphics.Path v0_1 = new android.graphics.Path();
        float v1_3 = this.mPathPoints;
        if (v1_3 != 0) {
            int v3 = 2;
            if (v1_3.length >= 2) {
                v0_1.moveTo(v1_3[0], v1_3[1]);
                while(true) {
                    float v1_1 = this.mPathPoints;
                    if (v3 >= v1_1.length) {
                        break;
                    }
                    v0_1.lineTo(v1_1[v3], v1_1[(v3 + 1)]);
                    v3 += 2;
                }
            }
        }
        return v0_1;
    }

    public float[] getPathPoints()
    {
        return this.mPathPoints;
    }

    public long getStartTime()
    {
        return this.mStartTime;
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        p3.writeFloatArray(this.mPathPoints);
        p3.writeLong(this.mStartTime);
        p3.writeLong(this.mEndTime);
        return;
    }
}

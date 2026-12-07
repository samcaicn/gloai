package com.yunke.home.view.stickerlibrary;
public class Sticker extends com.yunke.home.view.stickerlibrary.BaseSticker {
    private android.graphics.PointF mDistanceVector;
    private android.graphics.PointF mFirstPoint;
    private float mLastDistance;
    private android.graphics.PointF mLastDistanceVector;
    private android.graphics.PointF mLastSinglePoint;
    private android.graphics.PointF mSecondPoint;
    private String url;

    public Sticker(android.content.Context p1, android.graphics.Bitmap p2)
    {
        super(p1, p2);
        super.mLastSinglePoint = new android.graphics.PointF();
        super.mLastDistanceVector = new android.graphics.PointF();
        super.mDistanceVector = new android.graphics.PointF();
        super.mFirstPoint = new android.graphics.PointF();
        super.mSecondPoint = new android.graphics.PointF();
        return;
    }

    public Sticker(android.content.Context p1, android.graphics.Bitmap p2, String p3)
    {
        super(p1, p2);
        super.mLastSinglePoint = new android.graphics.PointF();
        super.mLastDistanceVector = new android.graphics.PointF();
        super.mDistanceVector = new android.graphics.PointF();
        super.mFirstPoint = new android.graphics.PointF();
        super.mSecondPoint = new android.graphics.PointF();
        super.url = p3;
        return;
    }

    public Sticker(android.content.Context p1, android.graphics.Bitmap p2, String p3, int p4)
    {
        super(p1, p2, p4);
        super.mLastSinglePoint = new android.graphics.PointF();
        super.mLastDistanceVector = new android.graphics.PointF();
        super.mDistanceVector = new android.graphics.PointF();
        super.mFirstPoint = new android.graphics.PointF();
        super.mSecondPoint = new android.graphics.PointF();
        super.url = p3;
        return;
    }

    public float calculateDegrees(android.graphics.PointF p3, android.graphics.PointF p4)
    {
        return ((float) Math.toDegrees(((double) (((float) Math.atan2(((double) p4.y), ((double) p4.x))) - ((float) Math.atan2(((double) p3.y), ((double) p3.x)))))));
    }

    public float calculateDistance(android.graphics.PointF p2, android.graphics.PointF p3)
    {
        return ((float) Math.sqrt(((double) (((p2.x - p3.x) * (p2.x - p3.x)) + ((p2.y - p3.y) * (p2.y - p3.y))))));
    }

    public String getUrl()
    {
        return this.url;
    }

    public android.graphics.PointF getmDistanceVector()
    {
        return this.mDistanceVector;
    }

    public android.graphics.PointF getmFirstPoint()
    {
        return this.mFirstPoint;
    }

    public float getmLastDistance()
    {
        return this.mLastDistance;
    }

    public android.graphics.PointF getmLastDistanceVector()
    {
        return this.mLastDistanceVector;
    }

    public android.graphics.PointF getmLastSinglePoint()
    {
        return this.mLastSinglePoint;
    }

    public android.graphics.PointF getmSecondPoint()
    {
        return this.mSecondPoint;
    }

    public void onTouch(android.view.MotionEvent p7)
    {
        float v0_6 = (p7.getAction() & 255);
        if (v0_6 == 0) {
            this.mMode = 1;
            this.mLastSinglePoint.set(p7.getX(), p7.getY());
            return;
        } else {
            if (v0_6 == 1) {
                this.reset();
                return;
            } else {
                if (v0_6 == 2) {
                    if (this.mMode == 1) {
                        this.translate((p7.getX() - this.mLastSinglePoint.x), (p7.getY() - this.mLastSinglePoint.y));
                        this.mLastSinglePoint.set(p7.getX(), p7.getY());
                    }
                    if ((this.mMode == 2) && (p7.getPointerCount() == 2)) {
                        this.mFirstPoint.set(p7.getX(0), p7.getY(0));
                        this.mSecondPoint.set(p7.getX(1), p7.getY(1));
                        android.graphics.PointF v7_7 = this.calculateDistance(this.mFirstPoint, this.mSecondPoint);
                        this.scale((v7_7 / this.mLastDistance), (v7_7 / this.mLastDistance));
                        this.mLastDistance = v7_7;
                        float v0_17 = this.mFirstPoint;
                        float v2_5 = this.mSecondPoint;
                        this.mDistanceVector.set((v0_17.x - v2_5.x), (v0_17.y - v2_5.y));
                        this.rotate(this.calculateDegrees(this.mLastDistanceVector, this.mDistanceVector));
                        float v6_2 = this.mDistanceVector;
                        this.mLastDistanceVector.set(v6_2.x, v6_2.y);
                    }
                } else {
                    if ((v0_6 == 5) && (p7.getPointerCount() == 2)) {
                        this.mMode = 2;
                        this.mFirstPoint.set(p7.getX(0), p7.getY(0));
                        this.mSecondPoint.set(p7.getX(1), p7.getY(1));
                        float v0_1 = this.mFirstPoint;
                        float v2_0 = this.mSecondPoint;
                        this.mLastDistanceVector.set((v0_1.x - v2_0.x), (v0_1.y - v2_0.y));
                        this.mLastDistance = this.calculateDistance(this.mFirstPoint, this.mSecondPoint);
                        return;
                    }
                }
                return;
            }
        }
    }

    public void reset()
    {
        this.mLastSinglePoint.set(0, 0);
        this.mLastDistanceVector.set(0, 0);
        this.mDistanceVector.set(0, 0);
        this.mLastDistance = 0;
        this.mMode = 0;
        return;
    }

    public void setOldData(com.yunke.home.model.SaveStickerBean p3)
    {
        this.translate(p3.getOldX(), p3.getOldY());
        this.scale(p3.getLastScale(), p3.getLastScale());
        return;
    }

    public void setmDistanceVector(android.graphics.PointF p1)
    {
        this.mDistanceVector = p1;
        return;
    }

    public void setmFirstPoint(android.graphics.PointF p1)
    {
        this.mFirstPoint = p1;
        return;
    }

    public void setmLastDistance(float p1)
    {
        this.mLastDistance = p1;
        return;
    }

    public void setmLastDistanceVector(android.graphics.PointF p1)
    {
        this.mLastDistanceVector = p1;
        return;
    }

    public void setmSecondPoint(android.graphics.PointF p1)
    {
        this.mSecondPoint = p1;
        return;
    }

    public void updateMatrix(com.yunke.home.model.SaveStickerBean p1)
    {
        return;
    }
}

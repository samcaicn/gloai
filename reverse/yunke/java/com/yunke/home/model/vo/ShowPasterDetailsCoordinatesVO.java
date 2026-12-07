package com.yunke.home.model.vo;
public final class ShowPasterDetailsCoordinatesVO {
    private float bottom;
    private float left;
    private float right;
    private float top;

    public ShowPasterDetailsCoordinatesVO(float p1, float p2, float p3, float p4)
    {
        this.left = p1;
        this.top = p2;
        this.right = p3;
        this.bottom = p4;
        return;
    }

    public final float getBottom()
    {
        return this.bottom;
    }

    public final float getLeft()
    {
        return this.left;
    }

    public final float getRight()
    {
        return this.right;
    }

    public final float getTop()
    {
        return this.top;
    }

    public final void setBottom(float p1)
    {
        this.bottom = p1;
        return;
    }

    public final void setLeft(float p1)
    {
        this.left = p1;
        return;
    }

    public final void setRight(float p1)
    {
        this.right = p1;
        return;
    }

    public final void setTop(float p1)
    {
        this.top = p1;
        return;
    }
}

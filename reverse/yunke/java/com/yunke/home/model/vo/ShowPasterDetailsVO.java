package com.yunke.home.model.vo;
public final class ShowPasterDetailsVO {
    private com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO bgCoordinates;
    private com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO contentCoordinates;
    private com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO photoCoordinates;

    public ShowPasterDetailsVO()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ShowPasterDetailsVO(com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p1, com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p2, com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p3)
    {
        this.bgCoordinates = p1;
        this.contentCoordinates = p2;
        this.photoCoordinates = p3;
        return;
    }

    public synthetic ShowPasterDetailsVO(com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p2, com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p3, com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public final com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO getBgCoordinates()
    {
        return this.bgCoordinates;
    }

    public final com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO getContentCoordinates()
    {
        return this.contentCoordinates;
    }

    public final com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO getPhotoCoordinates()
    {
        return this.photoCoordinates;
    }

    public final void setBgCoordinates(com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p1)
    {
        this.bgCoordinates = p1;
        return;
    }

    public final void setContentCoordinates(com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p1)
    {
        this.contentCoordinates = p1;
        return;
    }

    public final void setPhotoCoordinates(com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO p1)
    {
        this.photoCoordinates = p1;
        return;
    }
}

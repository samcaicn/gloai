package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLayerUIHelper$d implements java.util.Comparator {

    public StudioLayerUIHelper$d()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return b4.a.a(Integer.valueOf(((com.yunke.api.studio.model.BaseComponent) p2).getZIndex()), Integer.valueOf(((com.yunke.api.studio.model.BaseComponent) p1).getZIndex()));
    }
}

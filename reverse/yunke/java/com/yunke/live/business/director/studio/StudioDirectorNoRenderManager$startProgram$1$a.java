package com.yunke.live.business.director.studio;
public final class StudioDirectorNoRenderManager$startProgram$1$a implements java.util.Comparator {

    public StudioDirectorNoRenderManager$startProgram$1$a()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return b4.a.a(Integer.valueOf(((com.yunke.api.studio.model.BaseComponent) p1).getZIndex()), Integer.valueOf(((com.yunke.api.studio.model.BaseComponent) p2).getZIndex()));
    }
}

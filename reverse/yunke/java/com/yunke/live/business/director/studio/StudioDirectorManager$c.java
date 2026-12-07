package com.yunke.live.business.director.studio;
public final class StudioDirectorManager$c implements java.util.Comparator {
    public final synthetic com.yunke.live.business.director.studio.StudioDirectorManager a;

    public StudioDirectorManager$c(com.yunke.live.business.director.studio.StudioDirectorManager p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p8, Object p9)
    {
        Integer v0_5 = this.a.e().getComponents().iterator();
        do {
            java.util.Iterator v1_0;
            Object v2_0 = 0;
            if (!v0_5.hasNext()) {
                v1_0 = 0;
                break;
            } else {
                v1_0 = v0_5.next();
                Object v4_4 = ((com.yunke.live.business.director.studio.engine.BaseRenderEngine) com.yunke.live.business.director.studio.StudioDirectorManager.l(this.a).get(((com.yunke.api.studio.model.BaseComponent) v1_0).getId()));
                if (v4_4 != null) {
                    Object v4_5 = v4_4.j();
                }
            }
        } while((v4_5 == null) || (v4_5.contains(((com.LanSongSDK.box.LSOCamLayer) p8)) != 1));
        Integer v0_2;
        java.util.Iterator v1_1 = ((com.yunke.api.studio.model.BaseComponent) v1_0);
        int v8_2 = 0;
        if (v1_1 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v1_1.getZIndex();
        }
        Integer v0_3 = Integer.valueOf(v0_2);
        java.util.Iterator v1_5 = this.a.e().getComponents().iterator();
        while (v1_5.hasNext()) {
            Object v4_8 = v1_5.next();
            boolean v5_6 = ((com.yunke.live.business.director.studio.engine.BaseRenderEngine) com.yunke.live.business.director.studio.StudioDirectorManager.l(this.a).get(((com.yunke.api.studio.model.BaseComponent) v4_8).getId()));
            if (v5_6) {
                boolean v5_7 = v5_6.j();
                if ((v5_7) && (v5_7.contains(((com.LanSongSDK.box.LSOCamLayer) p9)) == 1)) {
                    v2_0 = v4_8;
                    break;
                }
            }
        }
        Object v2_1 = ((com.yunke.api.studio.model.BaseComponent) v2_0);
        if (v2_1 != null) {
            v8_2 = v2_1.getZIndex();
        }
        return b4.a.a(v0_3, Integer.valueOf(v8_2));
    }
}

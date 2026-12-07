package com.yunke.home.ui.main.room;
public final class ChooseLiveTemplateDialog$Companion {

    private ChooseLiveTemplateDialog$Companion()
    {
        return;
    }

    public synthetic ChooseLiveTemplateDialog$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic java.util.List access$buildTemplateOptions(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$Companion p0)
    {
        return p0.buildTemplateOptions();
    }

    private final java.util.List buildTemplateOptions()
    {
        java.util.List v4_0 = new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b;
        v4_0("自由搭建直播间", com.yunke.api.live.model.RoomType.NORMAL, "自由搭建直播间布局，支持多种组件：视频、相机、图片等");
        java.util.List v4_2 = kotlin.collections.o.o(new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b[] {v4_0}));
        if (com.yunke.api.home.e.a.n()) {
            v4_2.add(new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b("剧本直播间", com.yunke.api.live.model.RoomType.CAMERA_SCENE, "真实摄像头+剧本实时转语音+智能回复"));
        }
        v4_2.add(new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b("赛事直播间", com.yunke.api.live.model.RoomType.SPORT_GAME, "扫码添加赛事信息，一键开播"));
        return v4_2;
    }
}

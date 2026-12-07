package com.yunke.home.ui.main.room;
public abstract synthetic class ChooseLiveTemplateDialog$loadVideoVIewByIndex$1$a {
    public static final synthetic int[] a;

    static ChooseLiveTemplateDialog$loadVideoVIewByIndex$1$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.RoomType.values().length];
        com.yunke.api.live.model.RoomType.NORMAL.ordinal()[int v1_4] = 1;
        com.yunke.api.live.model.RoomType.CAMERA_SCENE.ordinal()[int v1_0] = 2;
        try {
            com.yunke.api.live.model.RoomType.SPORT_GAME.ordinal()[int v1_2] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$loadVideoVIewByIndex$1$a.a = v0_2;
        return;
    }
}

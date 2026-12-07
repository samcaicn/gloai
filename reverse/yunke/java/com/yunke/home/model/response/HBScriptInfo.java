package com.yunke.home.model.response;
public final class HBScriptInfo {
    private final com.yunke.home.model.response.HBCarouselInfo carousel;
    private final String ctime;
    private final com.yunke.home.model.response.HBExternalRoomInfo external_room_info;
    private final int id;
    private boolean isSelected;
    private final String mtime;
    private final String script_title;
    private final int script_type;

    public HBScriptInfo(int p2, String p3, String p4, String p5, int p6, com.yunke.home.model.response.HBExternalRoomInfo p7, com.yunke.home.model.response.HBCarouselInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "script_title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "mtime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "ctime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "external_room_info");
        this.id = p2;
        this.script_title = p3;
        this.mtime = p4;
        this.ctime = p5;
        this.script_type = p6;
        this.external_room_info = p7;
        this.carousel = p8;
        return;
    }

    public synthetic HBScriptInfo(int p10, String p11, String p12, String p13, int p14, com.yunke.home.model.response.HBExternalRoomInfo p15, com.yunke.home.model.response.HBCarouselInfo p16, int p17, kotlin.jvm.internal.DefaultConstructorMarker p18)
    {
        com.yunke.home.model.response.HBCarouselInfo v8;
        if ((p17 & 64) == 0) {
            v8 = p16;
        } else {
            v8 = 0;
        }
        this(p10, p11, p12, p13, p14, p15, v8);
        return;
    }

    public final com.yunke.home.model.response.HBCarouselInfo getCarousel()
    {
        return this.carousel;
    }

    public final String getCtime()
    {
        return this.ctime;
    }

    public final com.yunke.home.model.response.HBExternalRoomInfo getExternal_room_info()
    {
        return this.external_room_info;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getMtime()
    {
        return this.mtime;
    }

    public final String getScript_title()
    {
        return this.script_title;
    }

    public final int getScript_type()
    {
        return this.script_type;
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }
}

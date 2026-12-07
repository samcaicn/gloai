package com.yunke.api.live.model;
public final class TaskPictureInPicture {
    private final String camera;
    private final int greenMatting;
    private final int height;
    private final int posX;
    private final int posY;
    private final int rotation;
    private final int width;

    public TaskPictureInPicture(String p2, int p3, int p4, int p5, int p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "camera");
        this.camera = p2;
        this.width = p3;
        this.height = p4;
        this.posX = p5;
        this.posY = p6;
        this.rotation = p7;
        this.greenMatting = p8;
        return;
    }

    public static synthetic com.yunke.api.live.model.TaskPictureInPicture copy$default(com.yunke.api.live.model.TaskPictureInPicture p0, String p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.camera;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.width;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.height;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.posX;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.posY;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.rotation;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.greenMatting;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.camera;
    }

    public final int component2()
    {
        return this.width;
    }

    public final int component3()
    {
        return this.height;
    }

    public final int component4()
    {
        return this.posX;
    }

    public final int component5()
    {
        return this.posY;
    }

    public final int component6()
    {
        return this.rotation;
    }

    public final int component7()
    {
        return this.greenMatting;
    }

    public final com.yunke.api.live.model.TaskPictureInPicture copy(String p9, int p10, int p11, int p12, int p13, int p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "camera");
        return new com.yunke.api.live.model.TaskPictureInPicture(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.TaskPictureInPicture)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.camera, ((com.yunke.api.live.model.TaskPictureInPicture) p5).camera)) {
                    if (this.width == ((com.yunke.api.live.model.TaskPictureInPicture) p5).width) {
                        if (this.height == ((com.yunke.api.live.model.TaskPictureInPicture) p5).height) {
                            if (this.posX == ((com.yunke.api.live.model.TaskPictureInPicture) p5).posX) {
                                if (this.posY == ((com.yunke.api.live.model.TaskPictureInPicture) p5).posY) {
                                    if (this.rotation == ((com.yunke.api.live.model.TaskPictureInPicture) p5).rotation) {
                                        if (this.greenMatting == ((com.yunke.api.live.model.TaskPictureInPicture) p5).greenMatting) {
                                            return 1;
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCamera()
    {
        return this.camera;
    }

    public final int getGreenMatting()
    {
        return this.greenMatting;
    }

    public final int getHeight()
    {
        return this.height;
    }

    public final int getPosX()
    {
        return this.posX;
    }

    public final int getPosY()
    {
        return this.posY;
    }

    public final int getRotation()
    {
        return this.rotation;
    }

    public final int getWidth()
    {
        return this.width;
    }

    public int hashCode()
    {
        return ((((((((((((this.camera.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.posX)) * 31) + Integer.hashCode(this.posY)) * 31) + Integer.hashCode(this.rotation)) * 31) + Integer.hashCode(this.greenMatting));
    }

    public String toString()
    {
        String v0_0 = this.camera;
        int v1 = this.width;
        int v2 = this.height;
        int v3 = this.posX;
        int v4 = this.posY;
        int v5 = this.rotation;
        String v8_3 = this.greenMatting;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("TaskPictureInPicture(camera=");
        v6_1.append(v0_0);
        v6_1.append(", width=");
        v6_1.append(v1);
        v6_1.append(", height=");
        v6_1.append(v2);
        v6_1.append(", posX=");
        v6_1.append(v3);
        v6_1.append(", posY=");
        v6_1.append(v4);
        v6_1.append(", rotation=");
        v6_1.append(v5);
        v6_1.append(", greenMatting=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}

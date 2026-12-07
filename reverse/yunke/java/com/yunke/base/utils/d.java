package com.yunke.base.utils;
public final class d implements com.google.gson.JsonSerializer {
    public final com.google.gson.Gson a;

    public d()
    {
        this.a = new com.google.gson.GsonBuilder().excludeFieldsWithModifiers(new int[] {128, 8})).serializeNulls().create();
        return;
    }

    public com.google.gson.JsonElement a(com.yunke.api.studio.model.BaseComponent p3, reflect.Type p4, com.google.gson.JsonSerializationContext p5)
    {
        if (p3 != null) {
            timber.log.Timber$a v5_3;
            timber.log.Timber$a v5_2 = this.a.toJsonTree(p3);
            if (!(v5_2 instanceof com.google.gson.JsonObject)) {
                v5_3 = 0;
            } else {
                v5_3 = ((com.google.gson.JsonObject) v5_2);
            }
            if (v5_3 != null) {
                v5_3.addProperty("x", Float.valueOf(p3.getX()));
                v5_3.addProperty("y", Float.valueOf(p3.getY()));
                v5_3.addProperty("width", Float.valueOf(p3.getWidth()));
                v5_3.addProperty("height", Float.valueOf(p3.getHeight()));
                v5_3.addProperty("rotation", Float.valueOf(p3.getRotation()));
                v5_3.addProperty("zIndex", Integer.valueOf(p3.getZIndex()));
                v5_3.addProperty("isVisible", Boolean.valueOf(p3.isVisible()));
                v5_3.addProperty("isLocked", Boolean.valueOf(p3.isLocked()));
                v5_3.addProperty("isGreenMattingEnabled", Boolean.valueOf(p3.isGreenMattingEnabled()));
                v5_3.addProperty("greenMattingLevel", Integer.valueOf(p3.getGreenMattingLevel()));
                v5_3.addProperty("mattingGreenMinThreshold", Integer.valueOf(p3.getMattingGreenMinThreshold()));
                v5_3.addProperty("mattingGreenMaxThreshold", Integer.valueOf(p3.getMattingGreenMaxThreshold()));
                v5_3.addProperty("alpha", Float.valueOf(p3.getAlpha()));
                v5_3.addProperty("isFlipHorizontal", Boolean.valueOf(p3.isFlipHorizontal()));
                v5_3.addProperty("isFlipVertical", Boolean.valueOf(p3.isFlipVertical()));
                v5_3.addProperty("canvasWidth", Integer.valueOf(p3.getCanvasWidth()));
                v5_3.addProperty("canvasHeight", Integer.valueOf(p3.getCanvasHeight()));
                v5_3.addProperty("isFullScreen", Boolean.valueOf(p3.isFullScreen()));
                v5_3.addProperty("hasLayer", Boolean.valueOf(p3.getHasLayer()));
                if ((p3 instanceof com.yunke.api.studio.model.VideoComponent)) {
                    v5_3.add("videoList", this.a.toJsonTree(((com.yunke.api.studio.model.VideoComponent) p3).getVideoList()));
                    v5_3.addProperty("isLandscapeOrientation", Boolean.valueOf(((com.yunke.api.studio.model.VideoComponent) p3).isLandscapeOrientation()));
                    v5_3.addProperty("speakerDelayMs", Integer.valueOf(((com.yunke.api.studio.model.VideoComponent) p3).getSpeakerDelayMs()));
                }
                return v5_3;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public bridge synthetic com.google.gson.JsonElement serialize(Object p1, reflect.Type p2, com.google.gson.JsonSerializationContext p3)
    {
        return this.a(((com.yunke.api.studio.model.BaseComponent) p1), p2, p3);
    }
}

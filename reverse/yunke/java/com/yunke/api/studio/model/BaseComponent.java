package com.yunke.api.studio.model;
public abstract class BaseComponent implements android.os.Parcelable {
    public static final com.yunke.api.studio.model.BaseComponent$Companion Companion;
    private static final kotlin.c DEFAULT_CANVAS_HEIGHT$delegate;
    private static final kotlin.c DEFAULT_CANVAS_WIDTH$delegate;
    private float alpha;
    private int canvasHeight;
    private int canvasWidth;
    private int greenMattingLevel;
    private boolean hasLayer;
    private float height;
    private final String id;
    private boolean isFlipHorizontal;
    private boolean isFlipVertical;
    private boolean isFullScreen;
    private boolean isGreenMattingEnabled;
    private boolean isLocked;
    private boolean isVisible;
    private int mattingGreenMaxThreshold;
    private int mattingGreenMinThreshold;
    private String name;
    private float rotation;
    private final com.yunke.api.studio.model.ComponentType type;
    private float width;
    private float x;
    private float y;
    private int zIndex;

    static BaseComponent()
    {
        com.yunke.api.studio.model.BaseComponent.Companion = new com.yunke.api.studio.model.BaseComponent$Companion(0);
        com.yunke.api.studio.model.BaseComponent.DEFAULT_CANVAS_WIDTH$delegate = kotlin.d.a(com.yunke.api.studio.model.BaseComponent$Companion$DEFAULT_CANVAS_WIDTH$2.INSTANCE);
        com.yunke.api.studio.model.BaseComponent.DEFAULT_CANVAS_HEIGHT$delegate = kotlin.d.a(com.yunke.api.studio.model.BaseComponent$Companion$DEFAULT_CANVAS_HEIGHT$2.INSTANCE);
        return;
    }

    public BaseComponent(String p2, String p3, com.yunke.api.studio.model.ComponentType p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        this.id = p2;
        this.name = p3;
        this.type = p4;
        this.width = 1133903872;
        this.height = 1133903872;
        this.isVisible = 1;
        int v3_1 = com.yunke.api.studio.model.BaseComponent.Companion;
        this.greenMattingLevel = v3_1.defaultGreenMattingLevel();
        this.mattingGreenMinThreshold = v3_1.defaultMattingGreenMinThreshold();
        this.mattingGreenMaxThreshold = v3_1.defaultMattingGreenMaxThreshold();
        this.alpha = 1065353216;
        this.canvasWidth = v3_1.getDEFAULT_CANVAS_WIDTH();
        this.canvasHeight = ((int) ((((float) v3_1.getDEFAULT_CANVAS_WIDTH()) / 1091567616) * 1098907648));
        this.hasLayer = 1;
        return;
    }

    public static final synthetic kotlin.c access$getDEFAULT_CANVAS_HEIGHT$delegate$cp()
    {
        return com.yunke.api.studio.model.BaseComponent.DEFAULT_CANVAS_HEIGHT$delegate;
    }

    public static final synthetic kotlin.c access$getDEFAULT_CANVAS_WIDTH$delegate$cp()
    {
        return com.yunke.api.studio.model.BaseComponent.DEFAULT_CANVAS_WIDTH$delegate;
    }

    public final void adjustZIndex(int p2)
    {
        this.setZIndex((this.getZIndex() + p2));
        if (this.getZIndex() < 0) {
            this.setZIndex(0);
        }
        return;
    }

    public final void flipHorizontal()
    {
        this.setFlipHorizontal((this.isFlipHorizontal() ^ 1));
        return;
    }

    public final void flipVertical()
    {
        this.setFlipVertical((this.isFlipVertical() ^ 1));
        return;
    }

    public float getAlpha()
    {
        return this.alpha;
    }

    public int getCanvasHeight()
    {
        return this.canvasHeight;
    }

    public int getCanvasWidth()
    {
        return this.canvasWidth;
    }

    public int getGreenMattingLevel()
    {
        return this.greenMattingLevel;
    }

    public boolean getHasLayer()
    {
        return this.hasLayer;
    }

    public float getHeight()
    {
        return this.height;
    }

    public String getId()
    {
        return this.id;
    }

    public int getMattingGreenMaxThreshold()
    {
        return this.mattingGreenMaxThreshold;
    }

    public int getMattingGreenMinThreshold()
    {
        return this.mattingGreenMinThreshold;
    }

    public String getName()
    {
        return this.name;
    }

    public float getRotation()
    {
        return this.rotation;
    }

    public com.yunke.api.studio.model.ComponentType getType()
    {
        return this.type;
    }

    public float getWidth()
    {
        return this.width;
    }

    public float getX()
    {
        return this.x;
    }

    public float getY()
    {
        return this.y;
    }

    public int getZIndex()
    {
        return this.zIndex;
    }

    public boolean isFlipHorizontal()
    {
        return this.isFlipHorizontal;
    }

    public boolean isFlipVertical()
    {
        return this.isFlipVertical;
    }

    public boolean isFullScreen()
    {
        return this.isFullScreen;
    }

    public boolean isGreenMattingEnabled()
    {
        return this.isGreenMattingEnabled;
    }

    public boolean isLocked()
    {
        return this.isLocked;
    }

    public boolean isVisible()
    {
        return this.isVisible;
    }

    public final void rotateLeft90()
    {
        this.setRotation(((this.getRotation() - 1119092736) % 1135869952));
        if (this.getRotation() < 0) {
            this.setRotation((this.getRotation() + 1135869952));
        }
        return;
    }

    public void setAlpha(float p1)
    {
        this.alpha = p1;
        return;
    }

    public void setCanvasHeight(int p1)
    {
        this.canvasHeight = p1;
        return;
    }

    public void setCanvasWidth(int p1)
    {
        this.canvasWidth = p1;
        return;
    }

    public void setFlipHorizontal(boolean p1)
    {
        this.isFlipHorizontal = p1;
        return;
    }

    public void setFlipVertical(boolean p1)
    {
        this.isFlipVertical = p1;
        return;
    }

    public final void setFullScreen(float p2, float p3)
    {
        this.setX(0);
        this.setY(0);
        this.setWidth(p2);
        this.setHeight(p3);
        this.setFullScreen(1);
        return;
    }

    public void setFullScreen(boolean p1)
    {
        this.isFullScreen = p1;
        return;
    }

    public void setGreenMattingEnabled(boolean p1)
    {
        this.isGreenMattingEnabled = p1;
        return;
    }

    public void setGreenMattingLevel(int p1)
    {
        this.greenMattingLevel = p1;
        return;
    }

    public void setHasLayer(boolean p1)
    {
        this.hasLayer = p1;
        return;
    }

    public void setHeight(float p1)
    {
        this.height = p1;
        return;
    }

    public void setLocked(boolean p1)
    {
        this.isLocked = p1;
        return;
    }

    public void setMattingGreenMaxThreshold(int p1)
    {
        this.mattingGreenMaxThreshold = p1;
        return;
    }

    public void setMattingGreenMinThreshold(int p1)
    {
        this.mattingGreenMinThreshold = p1;
        return;
    }

    public void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setNonFullScreen(float p1, float p2, float p3, float p4)
    {
        this.setWidth(p1);
        this.setHeight(p2);
        this.setX(p3);
        this.setY(p4);
        this.setFullScreen(0);
        return;
    }

    public void setRotation(float p1)
    {
        this.rotation = p1;
        return;
    }

    public void setVisible(boolean p1)
    {
        this.isVisible = p1;
        return;
    }

    public void setWidth(float p1)
    {
        this.width = p1;
        return;
    }

    public void setX(float p1)
    {
        this.x = p1;
        return;
    }

    public void setY(float p1)
    {
        this.y = p1;
        return;
    }

    public void setZIndex(int p1)
    {
        this.zIndex = p1;
        return;
    }
}

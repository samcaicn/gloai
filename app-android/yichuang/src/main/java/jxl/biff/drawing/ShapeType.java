package jxl.biff.drawing;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class ShapeType {
    public int value;
    private static ShapeType[] types = new ShapeType[0];
    public static final ShapeType MIN = new ShapeType(0);
    public static final ShapeType PICTURE_FRAME = new ShapeType(75);
    public static final ShapeType HOST_CONTROL = new ShapeType(201);
    public static final ShapeType TEXT_BOX = new ShapeType(202);
    public static final ShapeType UNKNOWN = new ShapeType(-1);

    public ShapeType(int i2) {
        this.value = i2;
        ShapeType[] shapeTypeArr = types;
        ShapeType[] shapeTypeArr2 = new ShapeType[shapeTypeArr.length + 1];
        types = shapeTypeArr2;
        System.arraycopy(shapeTypeArr, 0, shapeTypeArr2, 0, shapeTypeArr.length);
        types[shapeTypeArr.length] = this;
    }

    public static ShapeType getType(int i2) {
        ShapeType shapeType = UNKNOWN;
        int i3 = 0;
        boolean z = false;
        while (true) {
            ShapeType[] shapeTypeArr = types;
            if (i3 >= shapeTypeArr.length || z) {
                break;
            }
            if (shapeTypeArr[i3].value == i2) {
                shapeType = shapeTypeArr[i3];
                z = true;
            }
            i3++;
        }
        return shapeType;
    }
}

package com.noober.background.drawable;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import com.noober.background.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GradientDrawableCreator implements ICreateDrawable {
    private TypedArray typedArray;

    public GradientDrawableCreator(TypedArray typedArray) {
        this.typedArray = typedArray;
    }

    private boolean hasSetRadius(float[] fArr) {
        for (float f2 : fArr) {
            if (f2 != 0.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.noober.background.drawable.ICreateDrawable
    public GradientDrawable create() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        GradientDrawable gradientDrawable = new GradientDrawable();
        float[] fArr = new float[8];
        Rect rect = new Rect();
        int i3 = 0;
        int i4 = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i5 = 0;
        float f4 = -1.0f;
        float f5 = 0.0f;
        int i6 = 0;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i4 < this.typedArray.getIndexCount()) {
            int index = this.typedArray.getIndex(i4);
            if (index == R.styleable.background_bl_shape) {
                gradientDrawable.setShape(this.typedArray.getInt(index, i3));
                i = i6;
            } else {
                if (index == R.styleable.background_bl_solid_color) {
                    i5 = this.typedArray.getColor(index, i3);
                } else {
                    if (index == R.styleable.background_bl_corners_radius) {
                        gradientDrawable.setCornerRadius(this.typedArray.getDimension(index, 0.0f));
                        i = i6;
                    } else if (index == R.styleable.background_bl_corners_bottomLeftRadius) {
                        i = i6;
                        fArr[6] = this.typedArray.getDimension(index, 0.0f);
                        fArr[7] = this.typedArray.getDimension(index, 0.0f);
                    } else {
                        i = i6;
                        if (index == R.styleable.background_bl_corners_bottomRightRadius) {
                            fArr[4] = this.typedArray.getDimension(index, 0.0f);
                            fArr[5] = this.typedArray.getDimension(index, 0.0f);
                        } else if (index == R.styleable.background_bl_corners_topLeftRadius) {
                            fArr[0] = this.typedArray.getDimension(index, 0.0f);
                            fArr[1] = this.typedArray.getDimension(index, 0.0f);
                        } else if (index == R.styleable.background_bl_corners_topRightRadius) {
                            fArr[2] = this.typedArray.getDimension(index, 0.0f);
                            fArr[3] = this.typedArray.getDimension(index, 0.0f);
                        } else {
                            if (index == R.styleable.background_bl_gradient_angle) {
                                i11 = this.typedArray.getInteger(index, 0);
                            } else if (index == R.styleable.background_bl_gradient_centerX) {
                                f7 = this.typedArray.getFloat(index, -1.0f);
                            } else if (index == R.styleable.background_bl_gradient_centerY) {
                                f8 = this.typedArray.getFloat(index, -1.0f);
                            } else if (index == R.styleable.background_bl_gradient_centerColor) {
                                i7 = this.typedArray.getColor(index, 0);
                            } else if (index == R.styleable.background_bl_gradient_endColor) {
                                i9 = this.typedArray.getColor(index, 0);
                            } else if (index == R.styleable.background_bl_gradient_startColor) {
                                i8 = this.typedArray.getColor(index, 0);
                            } else if (index == R.styleable.background_bl_gradient_gradientRadius) {
                                gradientDrawable.setGradientRadius(this.typedArray.getDimension(index, 0.0f));
                            } else if (index == R.styleable.background_bl_gradient_type) {
                                int i12 = this.typedArray.getInt(index, 0);
                                gradientDrawable.setGradientType(i12);
                                i10 = i12;
                            } else if (index == R.styleable.background_bl_gradient_useLevel) {
                                gradientDrawable.setUseLevel(this.typedArray.getBoolean(index, false));
                            } else if (index == R.styleable.background_bl_padding_left) {
                                rect.left = (int) this.typedArray.getDimension(index, 0.0f);
                            } else if (index == R.styleable.background_bl_padding_top) {
                                rect.top = (int) this.typedArray.getDimension(index, 0.0f);
                            } else if (index == R.styleable.background_bl_padding_right) {
                                rect.right = (int) this.typedArray.getDimension(index, 0.0f);
                            } else if (index == R.styleable.background_bl_padding_bottom) {
                                rect.bottom = (int) this.typedArray.getDimension(index, 0.0f);
                            } else if (index == R.styleable.background_bl_size_width) {
                                f2 = this.typedArray.getDimension(index, 0.0f);
                            } else if (index == R.styleable.background_bl_size_height) {
                                f3 = this.typedArray.getDimension(index, 0.0f);
                            } else if (index == R.styleable.background_bl_stroke_width) {
                                f4 = this.typedArray.getDimension(index, 0.0f);
                            } else if (index == R.styleable.background_bl_stroke_color) {
                                i6 = this.typedArray.getColor(index, 0);
                                i4++;
                                i3 = 0;
                            } else if (index == R.styleable.background_bl_stroke_dashWidth) {
                                f5 = this.typedArray.getDimension(index, 0.0f);
                            } else if (index == R.styleable.background_bl_stroke_dashGap) {
                                f6 = this.typedArray.getDimension(index, 0.0f);
                            }
                            i6 = i;
                        }
                    }
                    i6 = i;
                    i4++;
                    i3 = 0;
                }
                i4++;
                i3 = 0;
            }
            i6 = i;
            i4++;
            i3 = 0;
        }
        int i13 = i6;
        if (hasSetRadius(fArr)) {
            gradientDrawable.setCornerRadii(fArr);
        }
        if (this.typedArray.hasValue(R.styleable.background_bl_size_width) && this.typedArray.hasValue(R.styleable.background_bl_size_height)) {
            gradientDrawable.setSize((int) f2, (int) f3);
        }
        if (i2 >= 21) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            TypedArray typedArray = this.typedArray;
            int i14 = R.styleable.background_bl_pressed_solid_color;
            if (typedArray.hasValue(i14)) {
                arrayList.add(Integer.valueOf(android.R.attr.state_pressed));
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i14, 0)));
            }
            TypedArray typedArray2 = this.typedArray;
            int i15 = R.styleable.background_bl_unPressed_solid_color;
            if (typedArray2.hasValue(i15)) {
                arrayList.add(-16842919);
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i15, 0)));
            }
            TypedArray typedArray3 = this.typedArray;
            int i16 = R.styleable.background_bl_checkable_solid_color;
            if (typedArray3.hasValue(i16)) {
                arrayList.add(Integer.valueOf(android.R.attr.state_checkable));
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i16, 0)));
            }
            TypedArray typedArray4 = this.typedArray;
            int i17 = R.styleable.background_bl_unCheckable_solid_color;
            if (typedArray4.hasValue(i17)) {
                arrayList.add(-16842911);
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i17, 0)));
            }
            TypedArray typedArray5 = this.typedArray;
            int i18 = R.styleable.background_bl_checked_solid_color;
            if (typedArray5.hasValue(i18)) {
                arrayList.add(Integer.valueOf(android.R.attr.state_checked));
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i18, 0)));
            }
            TypedArray typedArray6 = this.typedArray;
            int i19 = R.styleable.background_bl_unChecked_solid_color;
            if (typedArray6.hasValue(i19)) {
                arrayList.add(-16842912);
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i19, 0)));
            }
            TypedArray typedArray7 = this.typedArray;
            int i20 = R.styleable.background_bl_enabled_solid_color;
            if (typedArray7.hasValue(i20)) {
                arrayList.add(Integer.valueOf(android.R.attr.state_enabled));
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i20, 0)));
            }
            TypedArray typedArray8 = this.typedArray;
            int i21 = R.styleable.background_bl_unEnabled_solid_color;
            if (typedArray8.hasValue(i21)) {
                arrayList.add(-16842910);
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i21, 0)));
            }
            TypedArray typedArray9 = this.typedArray;
            int i22 = R.styleable.background_bl_selected_solid_color;
            if (typedArray9.hasValue(i22)) {
                arrayList.add(Integer.valueOf(android.R.attr.state_selected));
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i22, 0)));
            }
            TypedArray typedArray10 = this.typedArray;
            int i23 = R.styleable.background_bl_unSelected_solid_color;
            if (typedArray10.hasValue(i23)) {
                arrayList.add(-16842913);
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i23, 0)));
            }
            TypedArray typedArray11 = this.typedArray;
            int i24 = R.styleable.background_bl_focused_solid_color;
            if (typedArray11.hasValue(i24)) {
                arrayList.add(Integer.valueOf(android.R.attr.state_focused));
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i24, 0)));
            }
            TypedArray typedArray12 = this.typedArray;
            int i25 = R.styleable.background_bl_unFocused_solid_color;
            if (typedArray12.hasValue(i25)) {
                arrayList.add(-16842908);
                arrayList2.add(Integer.valueOf(this.typedArray.getColor(i25, 0)));
            }
            if (arrayList.size() > 0) {
                int size = arrayList.size();
                if (this.typedArray.hasValue(R.styleable.background_bl_solid_color)) {
                    size++;
                }
                int[][] iArr = new int[size];
                int[] iArr2 = new int[size];
                Iterator it = arrayList.iterator();
                int i26 = 0;
                while (it.hasNext()) {
                    int[] iArr3 = new int[1];
                    iArr3[0] = ((Integer) it.next()).intValue();
                    iArr[i26] = iArr3;
                    iArr2[i26] = ((Integer) arrayList2.get(i26)).intValue();
                    i26++;
                }
                if (this.typedArray.hasValue(R.styleable.background_bl_solid_color)) {
                    iArr[i26] = new int[0];
                    iArr2[i26] = i5;
                }
                gradientDrawable.setColor(new ColorStateList(iArr, iArr2));
            } else if (this.typedArray.hasValue(R.styleable.background_bl_solid_color)) {
                gradientDrawable.setColor(i5);
            }
        } else if (this.typedArray.hasValue(R.styleable.background_bl_solid_color)) {
            gradientDrawable.setColor(i5);
        }
        if (this.typedArray.hasValue(R.styleable.background_bl_stroke_width)) {
            if (i2 >= 21) {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                TypedArray typedArray13 = this.typedArray;
                int i27 = R.styleable.background_bl_pressed_stroke_color;
                if (typedArray13.hasValue(i27)) {
                    TypedArray typedArray14 = this.typedArray;
                    int i28 = R.styleable.background_bl_unPressed_stroke_color;
                    if (typedArray14.hasValue(i28)) {
                        arrayList3.add(Integer.valueOf(android.R.attr.state_pressed));
                        arrayList3.add(-16842919);
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i27, 0)));
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i28, 0)));
                    }
                }
                TypedArray typedArray15 = this.typedArray;
                int i29 = R.styleable.background_bl_checkable_stroke_color;
                if (typedArray15.hasValue(i29)) {
                    TypedArray typedArray16 = this.typedArray;
                    int i30 = R.styleable.background_bl_unCheckable_stroke_color;
                    if (typedArray16.hasValue(i30)) {
                        arrayList3.add(Integer.valueOf(android.R.attr.state_checkable));
                        arrayList3.add(-16842911);
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i29, 0)));
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i30, 0)));
                    }
                }
                TypedArray typedArray17 = this.typedArray;
                int i31 = R.styleable.background_bl_checked_stroke_color;
                if (typedArray17.hasValue(i31)) {
                    TypedArray typedArray18 = this.typedArray;
                    int i32 = R.styleable.background_bl_unChecked_stroke_color;
                    if (typedArray18.hasValue(i32)) {
                        arrayList3.add(Integer.valueOf(android.R.attr.state_checked));
                        arrayList3.add(-16842912);
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i31, 0)));
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i32, 0)));
                    }
                }
                TypedArray typedArray19 = this.typedArray;
                int i33 = R.styleable.background_bl_enabled_stroke_color;
                if (typedArray19.hasValue(i33)) {
                    TypedArray typedArray20 = this.typedArray;
                    int i34 = R.styleable.background_bl_unEnabled_stroke_color;
                    if (typedArray20.hasValue(i34)) {
                        arrayList3.add(Integer.valueOf(android.R.attr.state_enabled));
                        arrayList3.add(-16842910);
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i33, 0)));
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i34, 0)));
                    }
                }
                TypedArray typedArray21 = this.typedArray;
                int i35 = R.styleable.background_bl_selected_stroke_color;
                if (typedArray21.hasValue(i35)) {
                    TypedArray typedArray22 = this.typedArray;
                    int i36 = R.styleable.background_bl_unSelected_stroke_color;
                    if (typedArray22.hasValue(i36)) {
                        arrayList3.add(Integer.valueOf(android.R.attr.state_selected));
                        arrayList3.add(-16842913);
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i35, 0)));
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i36, 0)));
                    }
                }
                TypedArray typedArray23 = this.typedArray;
                int i37 = R.styleable.background_bl_focused_stroke_color;
                if (typedArray23.hasValue(i37)) {
                    TypedArray typedArray24 = this.typedArray;
                    int i38 = R.styleable.background_bl_unFocused_stroke_color;
                    if (typedArray24.hasValue(i38)) {
                        arrayList3.add(Integer.valueOf(android.R.attr.state_focused));
                        arrayList3.add(-16842908);
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i37, 0)));
                        arrayList4.add(Integer.valueOf(this.typedArray.getColor(i38, 0)));
                    }
                }
                if (arrayList3.size() > 0) {
                    int[][] iArr4 = new int[arrayList3.size()];
                    int[] iArr5 = new int[arrayList3.size()];
                    Iterator it2 = arrayList3.iterator();
                    int i39 = 0;
                    while (it2.hasNext()) {
                        int[] iArr6 = new int[1];
                        iArr6[0] = ((Integer) it2.next()).intValue();
                        iArr4[i39] = iArr6;
                        iArr5[i39] = ((Integer) arrayList4.get(i39)).intValue();
                        i39++;
                    }
                    gradientDrawable.setStroke((int) f4, new ColorStateList(iArr4, iArr5), f5, f6);
                } else if (this.typedArray.hasValue(R.styleable.background_bl_stroke_color)) {
                    gradientDrawable.setStroke((int) f4, i13, f5, f6);
                }
            } else if (this.typedArray.hasValue(R.styleable.background_bl_stroke_color)) {
                gradientDrawable.setStroke((int) f4, i13, f5, f6);
            }
        }
        if (this.typedArray.hasValue(R.styleable.background_bl_gradient_centerX) && this.typedArray.hasValue(R.styleable.background_bl_gradient_centerY)) {
            gradientDrawable.setGradientCenter(f7, f8);
        }
        if (this.typedArray.hasValue(R.styleable.background_bl_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_gradient_endColor) && i2 >= 16) {
            gradientDrawable.setColors(this.typedArray.hasValue(R.styleable.background_bl_gradient_centerColor) ? new int[]{i8, i7, i9} : new int[]{i8, i9});
        }
        if (i10 == 0 && this.typedArray.hasValue(R.styleable.background_bl_gradient_angle) && i2 >= 16) {
            int i40 = i11 % 360;
            if (i40 % 45 == 0) {
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                if (i40 != 0) {
                    if (i40 == 45) {
                        orientation = GradientDrawable.Orientation.BL_TR;
                    } else if (i40 == 90) {
                        orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                    } else if (i40 == 135) {
                        orientation = GradientDrawable.Orientation.BR_TL;
                    } else if (i40 == 180) {
                        orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                    } else if (i40 == 225) {
                        orientation = GradientDrawable.Orientation.TR_BL;
                    } else if (i40 == 270) {
                        orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    } else if (i40 == 315) {
                        orientation = GradientDrawable.Orientation.TL_BR;
                    }
                }
                gradientDrawable.setOrientation(orientation);
            } else {
                throw new XmlPullParserException(this.typedArray.getPositionDescription() + "<gradient> tag requires 'angle' attribute to be a multiple of 45");
            }
        }
        if (this.typedArray.hasValue(R.styleable.background_bl_padding_left) && this.typedArray.hasValue(R.styleable.background_bl_padding_top) && this.typedArray.hasValue(R.styleable.background_bl_padding_right) && this.typedArray.hasValue(R.styleable.background_bl_padding_bottom)) {
            if (i2 >= 29) {
                gradientDrawable.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            } else {
                try {
                    Field declaredField = gradientDrawable.getClass().getDeclaredField("mPadding");
                    declaredField.setAccessible(true);
                    declaredField.set(gradientDrawable, rect);
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (NoSuchFieldException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return gradientDrawable;
    }
}
